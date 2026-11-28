package family.plenty.maps.ui.screens

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.unit.dp
import family.plenty.maps.data.Links
import family.plenty.maps.data.Prefs
import family.plenty.maps.ui.components.PlentyLogo
import family.plenty.maps.ui.components.PrimaryButton
import family.plenty.maps.ui.components.SecondaryButton
import family.plenty.maps.ui.theme.LocalPlentyColors
import kotlinx.coroutines.launch

/** First run: welcome, privacy, location, map updates. Four short pages. */
@Composable
fun SetupScreen(onDone: () -> Unit) {
    val context = LocalContext.current
    val prefs = Prefs.get(context)
    val scope = rememberCoroutineScope()
    val links = LocalUriHandler.current
    var page by remember { mutableIntStateOf(0) }
    val location = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { page = 3 }
    val notify = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { onDone() }

    fun finish(autoUpdate: Boolean) {
        scope.launch {
            prefs.set(Prefs.UpdateMode, if (autoUpdate) "wifi" else "notify")
            if (android.os.Build.VERSION.SDK_INT >= 33) notify.launch(Manifest.permission.POST_NOTIFICATIONS) else onDone()
        }
    }

    when (page) {
        0 -> SetupPage(0, { PlentyLogo(96.dp) }, "Plenty to explore.",
            "Free offline maps and navigation. No account, no ads, no tracking. Everything stays on your phone.",
            "Get started", { page = 1 })
        1 -> SetupPage(1, { BigIcon(Icons.Rounded.Shield) }, "Your privacy",
            "Plenty Maps never sends your location, searches or places anywhere. Maps download from CoMaps, made from OpenStreetMap.",
            "I agree", { page = 2 }) {
            Column(Modifier.padding(top = 18.dp)) {
                listOf("Privacy policy" to Links.PRIVACY, "Terms of use" to Links.TERMS,
                    "CoMaps and OpenStreetMap policies" to Links.UPSTREAM_POLICIES).forEach { (label, url) ->
                    TextButton(onClick = { links.openUri(url) }) { Text(label, style = MaterialTheme.typography.labelLarge) }
                }
            }
        }
        2 -> SetupPage(2, { BigIcon(Icons.Rounded.MyLocation) }, "Show where you are",
            "So you can see yourself on the map and get directions. Your location stays on this phone.",
            "Allow location", {
                location.launch(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION))
            }, secondary = "Not now", onSecondary = { page = 3 })
        else -> SetupPage(3, { BigIcon(Icons.Rounded.Download) }, "Keep maps fresh?",
            "New map data comes out about once a week. Plenty Maps can update your maps by itself on Wi-Fi.",
            "Yes, update on Wi-Fi", { finish(true) }, secondary = "No, just tell me", onSecondary = { finish(false) })
    }
}

@Composable
private fun BigIcon(icon: ImageVector) {
    Box(Modifier.size(96.dp).clip(RoundedCornerShape(28.dp)).background(LocalPlentyColors.current.tint), contentAlignment = Alignment.Center) {
        Icon(icon, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(48.dp))
    }
}

@Composable
private fun SetupPage(
    index: Int,
    art: @Composable () -> Unit,
    title: String,
    text: String,
    button: String,
    onButton: () -> Unit,
    secondary: String? = null,
    onSecondary: () -> Unit = {},
    extra: @Composable () -> Unit = {},
) {
    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.surface).safeDrawingPadding().padding(horizontal = 24.dp, vertical = 16.dp)) {
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(top = 40.dp)) {
            art()
            Text(title, style = MaterialTheme.typography.displaySmall, modifier = Modifier.padding(top = 28.dp))
            Text(text, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 14.dp))
            extra()
        }
        Row(Modifier.fillMaxWidth().padding(vertical = 16.dp), horizontalArrangement = Arrangement.Center) {
            repeat(4) { k ->
                Box(Modifier.padding(horizontal = 3.dp).height(8.dp).width(if (k == index) 22.dp else 8.dp).clip(RoundedCornerShape(4.dp))
                    .background(if (k == index) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant))
            }
        }
        PrimaryButton(button, onButton)
        if (secondary != null) { Spacer(Modifier.height(10.dp)); SecondaryButton(secondary, onSecondary) }
    }
}
