package family.plenty.maps

import android.content.Intent
import android.os.Bundle
import family.plenty.maps.data.Share
import family.plenty.maps.ui.Incoming
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import app.organicmaps.sdk.OrganicMaps
import family.plenty.maps.data.Prefs
import family.plenty.maps.engine.Engine
import family.plenty.maps.engine.LocationControl
import android.Manifest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.launch
import family.plenty.maps.ui.AppRoot
import family.plenty.maps.ui.theme.Accent
import family.plenty.maps.ui.theme.PlentyTheme

class MainActivity : ComponentActivity() {
    private val askLocation = registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { granted ->
        if (granted.values.any { it }) LocationControl.onPermissionGranted()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        Engine.start()
        family.plenty.maps.car.CarDisplay.attachDevice()
        if (savedInstanceState == null) handle(intent)
        // The map asks for location when you tap "my location" without having allowed it.
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                LocationControl.needPermission.collect {
                    askLocation.launch(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION))
                }
            }
        }
        val prefs = Prefs.get(this)
        setContent {
            val accentName by prefs.flow(Prefs.Accent).collectAsState(initial = Prefs.Accent.default)
            val theme by prefs.flow(Prefs.Theme).collectAsState(initial = Prefs.Theme.default)
            val trueBlack by prefs.flow(Prefs.TrueBlack).collectAsState(initial = false)
            val dark = when (theme) { "light" -> false; "dark" -> true; else -> isSystemInDarkTheme() }
            // Status and navigation bar icons follow the app's theme, not just the phone's.
            androidx.compose.runtime.DisposableEffect(dark) {
                val style = if (dark) androidx.activity.SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
                    else androidx.activity.SystemBarStyle.light(android.graphics.Color.TRANSPARENT, android.graphics.Color.TRANSPARENT)
                enableEdgeToEdge(statusBarStyle = style, navigationBarStyle = style)
                onDispose { }
            }
            PlentyTheme(accent = Accent.entries.firstOrNull { it.name == accentName } ?: Accent.Plenty, dark = dark,
                trueBlack = dark && trueBlack) {
                AppRoot()
            }
        }
    }

    override fun onDestroy() {
        if (!isChangingConfigurations) family.plenty.maps.car.CarDisplay.detachDevice()
        super.onDestroy()
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        handle(intent)
    }

    /** Links, files, shortcuts, widgets and notifications all arrive here. */
    private fun handle(intent: Intent?) {
        intent ?: return
        if (family.plenty.maps.ui.ScreenshotHook.handle(this, intent)) return
        val req: Incoming.Request? = when (intent.action) {
            ACTION_STOP_RECORDING -> Incoming.Request.StopRecording
            ACTION_RECORD -> Incoming.Request.StartRecording
            ACTION_OFFLINE_MAPS -> Incoming.Request.OfflineMaps
            ACTION_SEARCH -> Incoming.Request.Search
            ACTION_DIRECTIONS -> Incoming.Request.Directions
            ACTION_DIRECTIONS_HOME -> Incoming.Request.DirectionsTo("home")
            ACTION_DIRECTIONS_WORK -> Incoming.Request.DirectionsTo("work")
            Intent.ACTION_VIEW -> {
                val data = intent.data
                when {
                    data == null -> null
                    data.scheme == "content" || data.scheme == "file" -> Incoming.Request.ImportFile(data)
                    else -> Share.parsePlace(data.toString())?.let { Incoming.Request.ShowPlace(it.lat, it.lon, it.name) }
                }
            }
            Intent.ACTION_SEND -> {
                @Suppress("DEPRECATION")
                val stream = intent.getParcelableExtra<android.net.Uri>(Intent.EXTRA_STREAM)
                val text = intent.getStringExtra(Intent.EXTRA_TEXT)
                when {
                    stream != null -> Incoming.Request.ImportFile(stream)
                    text != null -> Regex("(geo:\\S+|https?://\\S+)").findAll(text).mapNotNull { Share.parsePlace(it.value) }
                        .firstOrNull()?.let { Incoming.Request.ShowPlace(it.lat, it.lon, it.name) }
                    else -> null
                }
            }
            else -> null
        }
        if (req != null) Incoming.post(req)
    }

    companion object {
        const val ACTION_STOP_RECORDING = "family.plenty.maps.action.STOP_RECORDING"
        const val ACTION_RECORD = "family.plenty.maps.action.RECORD"
        const val ACTION_OFFLINE_MAPS = "family.plenty.maps.action.OFFLINE_MAPS"
        const val ACTION_SEARCH = "family.plenty.maps.action.SEARCH"
        const val ACTION_DIRECTIONS = "family.plenty.maps.action.DIRECTIONS"
        const val ACTION_DIRECTIONS_HOME = "family.plenty.maps.action.DIRECTIONS_HOME"
        const val ACTION_DIRECTIONS_WORK = "family.plenty.maps.action.DIRECTIONS_WORK"
    }

    override fun onResume() {
        super.onResume()
        // The engine uses the visible screen for language and dialogs.
        if (Engine.state.value == Engine.State.Ready) OrganicMaps.nativeSetContext(this)
    }

    override fun onPause() {
        if (Engine.state.value == Engine.State.Ready) OrganicMaps.nativeSetContext(applicationContext)
        super.onPause()
    }
}
