package family.plenty.maps

import android.os.Bundle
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
            val dark = when (theme) { "light" -> false; "dark" -> true; else -> isSystemInDarkTheme() }
            PlentyTheme(accent = Accent.entries.firstOrNull { it.name == accentName } ?: Accent.Plenty, dark = dark) {
                AppRoot()
            }
        }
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
