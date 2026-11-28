package family.plenty.maps.engine

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.compose.LocalLifecycleOwner
import app.organicmaps.sdk.Framework
import app.organicmaps.sdk.MapController
import app.organicmaps.sdk.MapRenderingListener
import app.organicmaps.sdk.MapView
import app.organicmaps.sdk.PlacePageActivationListener
import app.organicmaps.sdk.bookmarks.data.MapObject
import app.organicmaps.sdk.widget.placepage.PlacePageData

/** The CoMaps map, inside a Compose screen. Taps on places come back through [onPlace]. */
@Composable
fun MapSurface(
    modifier: Modifier = Modifier,
    onPlace: (MapObject?) -> Unit = {},
) {
    val context = LocalContext.current
    val currentOnPlace = rememberUpdatedState(onPlace)
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    val view = remember { MapView(context) }
    val controller = remember {
        MapController(view, Engine.organicMaps.locationHelper, object : MapRenderingListener {
            // The map is drawn: now location and routing can be switched on.
            override fun onRenderingCreated() {
                LocationControl.listen()
                LocationControl.onForeground()
                Routing.attach()
            }
            override fun onRenderingRestored() {
                LocationControl.listen()
                LocationControl.onForeground()
                Routing.attach()
            }
        }, null, false)
    }
    DisposableEffect(lifecycle) {
        lifecycle.addObserver(controller)
        val listener = object : PlacePageActivationListener {
            override fun onPlacePageActivated(data: PlacePageData) {
                currentOnPlace.value(data as? MapObject)
            }
            override fun onPlacePageDeactivated() = currentOnPlace.value(null)
            override fun onSwitchFullScreenMode() {}
        }
        Framework.nativePlacePageActivationListener(listener)
        onDispose {
            Framework.nativeRemovePlacePageActivationListener(listener)
            LocationControl.stopListening()
            lifecycle.removeObserver(controller)
        }
    }
    AndroidView(factory = { view }, modifier = modifier)
}

/** Small, named wrappers so screens never call the engine directly. */
object MapActions {
    fun zoomIn() = app.organicmaps.sdk.Map.zoomIn()
    fun zoomOut() = app.organicmaps.sdk.Map.zoomOut()
    fun myLocation() = app.organicmaps.sdk.location.LocationState.nativeSwitchToNextMode()
    fun deselect() = Framework.nativeDeactivatePopup()
}
