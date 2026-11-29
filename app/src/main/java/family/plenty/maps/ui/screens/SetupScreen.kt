package family.plenty.maps.ui.screens

import android.Manifest
import android.annotation.SuppressLint
import android.text.format.Formatter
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
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CloudOff
import androidx.compose.material.icons.rounded.Directions
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.NoAccounts
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Sync
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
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
import app.organicmaps.sdk.downloader.CountryItem
import app.organicmaps.sdk.downloader.MapManager
import family.plenty.maps.data.Links
import family.plenty.maps.data.Prefs
import family.plenty.maps.engine.Engine
import family.plenty.maps.engine.LocationControl
import family.plenty.maps.engine.MapDownloads
import family.plenty.maps.engine.WorldMap
import family.plenty.maps.ui.components.PlentyLogo
import family.plenty.maps.ui.components.PrimaryButton
import family.plenty.maps.ui.components.SecondaryButton
import family.plenty.maps.ui.theme.LocalPlentyColors
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private const val PAGES = 5

/** First run: welcome, privacy, location, your maps, map updates. */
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
            "Free maps and navigation that work without signal. Download the maps you need once, then go anywhere.",
            "Get started", { page = 1 }) {
            Column(Modifier.padding(top = 20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Feature(Icons.Rounded.CloudOff, "Works offline", "Search, maps and directions with no internet at all.")
                Feature(Icons.Rounded.Directions, "Turn-by-turn", "Voice directions for driving, walking and cycling, with lanes and speed limits.")
                Feature(Icons.Rounded.Bookmark, "Save and record", "Lists of places, Home and Work, and tracks of your walks, rides and drives.")
                Feature(Icons.Rounded.Sync, "Share and sync", "QR codes, files, and phone-to-phone sync over Wi-Fi. No cloud.")
                Feature(Icons.Rounded.NoAccounts, "Yours alone", "No account, no ads, no tracking.")
            }
            Text("Built on the CoMaps map engine, with maps from OpenStreetMap.", style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 18.dp))
        }
        1 -> SetupPage(1, { BigIcon(Icons.Rounded.Shield) }, "Your privacy",
            "Plenty Maps is made so your information stays with you.", "I agree", { page = 2 }) {
            Column(Modifier.padding(top = 18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Feature(Icons.Rounded.Lock, "Stays on this phone", "Your location, searches, places and tracks are never sent anywhere.")
                Feature(Icons.Rounded.NoAccounts, "No account", "There's nothing to sign up for, and nobody to share your data with.")
                Feature(Icons.Rounded.Map, "Maps from CoMaps", "Map files download from CoMaps' servers, which only see which maps you asked for.")
                Feature(Icons.Rounded.Share, "You choose what leaves", "Nothing is shared, exported or synced unless you do it.")
            }
            Column(Modifier.padding(top = 12.dp)) {
                listOf("Read the privacy policy" to Links.PRIVACY, "Terms of use" to Links.TERMS,
                    "CoMaps and OpenStreetMap policies" to Links.UPSTREAM_POLICIES).forEach { (label, url) ->
                    TextButton(onClick = { links.openUri(url) }) { Text(label, style = MaterialTheme.typography.labelLarge) }
                }
            }
        }
        2 -> SetupPage(2, { BigIcon(Icons.Rounded.MyLocation) }, "Show where you are",
            "So you can see yourself on the map, get directions, and download the map for your area. " +
                "Choose \"Precise\" for turn-by-turn. Your location stays on this phone.",
            "Allow location", {
                location.launch(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION))
            }, secondary = "Not now", onSecondary = { page = 3 })
        3 -> MapsPage(onNext = { page = 4 })
        else -> SetupPage(4, { BigIcon(Icons.Rounded.Download) }, "Keep maps fresh?",
            "New map data comes out about once a week. Plenty Maps can update your maps by itself on Wi-Fi, " +
                "or just tell you so you can choose when. You can change this in Settings › Offline maps.",
            "Yes, update on Wi-Fi", { finish(true) }, secondary = "No, just tell me", onSecondary = { finish(false) })
    }
}

/** Setup page 4: the world map, the map for where you are, and optionally the whole country. */
@SuppressLint("MissingPermission")
@Composable
private fun MapsPage(onNext: () -> Unit) {
    val context = LocalContext.current
    val engine by Engine.state.collectAsState()
    val world by WorldMap.state.collectAsState()
    var area by remember { mutableStateOf<CountryItem?>(null) }
    var country by remember { mutableStateOf<CountryItem?>(null) }
    var looking by remember { mutableStateOf(true) }
    var wantWorld by remember { mutableStateOf(true) }
    var wantArea by remember { mutableStateOf(true) }
    var wantCountry by remember { mutableStateOf(false) }
    LaunchedEffect(engine) {
        if (engine != Engine.State.Ready) return@LaunchedEffect
        WorldMap.check()
        if (LocationControl.hasPermission(context)) runCatching { Engine.organicMaps.locationHelper.start() }
        repeat(15) {
            val loc = runCatching { Engine.organicMaps.locationHelper.savedLocation }.getOrNull()
            if (loc != null) {
                val id = MapManager.nativeFindCountry(loc.latitude, loc.longitude)
                if (id != null) {
                    val a = CountryItem.fill(id)
                    area = a
                    val top = a.topmostParentId
                    if (!top.isNullOrBlank() && top != id && !CountryItem.isRoot(top)) country = CountryItem.fill(top)
                }
                looking = false
                return@LaunchedEffect
            }
            delay(1000)
        }
        looking = false
    }
    fun size(b: Long) = Formatter.formatShortFileSize(context, b)
    val worldBytes = (world as? WorldMap.State.Needed)?.bytes ?: 0L
    SetupPage(3, { BigIcon(Icons.Rounded.Public) }, "Download your maps",
        "Plenty Maps works offline, so it needs maps on your phone first. Pick what to download now. " +
            "It keeps going if you leave the app, and you can get more any time in Menu › Offline maps. " +
            "On mobile data, everything except the world map waits for Wi-Fi.",
        "Download and continue", {
            if (wantWorld) WorldMap.download()
            val ids = buildList {
                if (wantCountry && country != null) add(country!!.id)
                else if (wantArea && area != null) add(area!!.id)
            }
            // On mobile data, the bigger maps wait for Wi-Fi by themselves.
            if (MapDownloads.onMeteredNetwork(context)) MapDownloads.queueForWifi(context, ids) else MapDownloads.download(context, ids)
            onNext()
        }, secondary = "Skip for now", onSecondary = onNext) {
        Column(Modifier.padding(top = 16.dp)) {
            if (world !is WorldMap.State.Ready) {
                TickRow("World map", wantWorld, { wantWorld = it },
                    "Every country and coastline when zoomed out" + if (worldBytes > 0) " · ${size(worldBytes)}" else "")
            }
            when {
                engine != Engine.State.Ready || looking -> Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp)
                    Spacer(Modifier.width(12.dp))
                    Text("Finding where you are…", style = MaterialTheme.typography.bodyMedium)
                }
                area == null -> Explain("Plenty Maps couldn't find where you are. After setup, tap Menu › Offline maps › " +
                    "Download more maps to pick your country or state.")
                else -> {
                    val a = area!!
                    if (a.status != CountryItem.STATUS_DONE) {
                        TickRow("${a.name} (where you are)", wantArea && !wantCountry, { wantArea = it; if (it) wantCountry = false },
                            size(a.totalSize), enabled = !wantCountry)
                    }
                    country?.let { c ->
                        if (c.status != CountryItem.STATUS_DONE) TickRow("All of ${c.name}", wantCountry, { wantCountry = it },
                            "${c.totalChildCount} regions · ${size(c.totalSize - c.size)}")
                    }
                }
            }
        }
    }
}

@Composable
private fun Feature(icon: ImageVector, title: String, text: String) {
    Row(verticalAlignment = Alignment.Top) {
        Box(Modifier.size(40.dp).clip(RoundedCornerShape(12.dp)).background(LocalPlentyColors.current.tint), contentAlignment = Alignment.Center) {
            Icon(icon, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(22.dp))
        }
        Spacer(Modifier.width(14.dp))
        Column {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(text, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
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
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(top = 32.dp)) {
            art()
            Text(title, style = MaterialTheme.typography.displaySmall, color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(top = 24.dp))
            Text(text, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 12.dp))
            extra()
        }
        Row(Modifier.fillMaxWidth().padding(vertical = 16.dp), horizontalArrangement = Arrangement.Center) {
            repeat(PAGES) { k ->
                Box(Modifier.padding(horizontal = 3.dp).height(8.dp).width(if (k == index) 22.dp else 8.dp).clip(RoundedCornerShape(4.dp))
                    .background(if (k == index) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant))
            }
        }
        PrimaryButton(button, onButton)
        if (secondary != null) { Spacer(Modifier.height(10.dp)); SecondaryButton(secondary, onSecondary) }
    }
}
