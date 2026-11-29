package family.plenty.maps.engine

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.lifecycle.Lifecycle
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.ui.unit.dp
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
    /** How far down from the top of the screen the engine's compass sits (it shows when the map is turned; tap it for north). */
    compassTop: androidx.compose.ui.unit.Dp = 0.dp,
    /** How far up from the bottom the scale bar and copyright sit, so they aren't hidden behind the bottom bar. */
    bottomWidgets: androidx.compose.ui.unit.Dp = 0.dp,
) {
    val density = androidx.compose.ui.platform.LocalDensity.current
    val statusTop = WindowInsets.statusBars.getTop(density)
    val compassPx = with(density) { compassTop.roundToPx() } + statusTop
    val bottomPx = with(density) { bottomWidgets.roundToPx() } + WindowInsets.navigationBars.getBottom(density)
    val context = LocalContext.current
    val currentOnPlace = rememberUpdatedState(onPlace)
    val owner = LocalLifecycleOwner.current
    val lifecycle = owner.lifecycle
    val view = remember { family.plenty.maps.car.CarDisplay.deviceMapCreated(); MapView(context) }
    compassRef = compassPx
    val controller = remember {
        MapController(view, Engine.organicMaps.locationHelper, object : MapRenderingListener {
            // The map is drawn: now location and routing can be switched on.
            override fun onRenderingCreated() {
                runCatching { controllerRef?.updateCompassOffset(0, compassRef) }
                runCatching { controllerRef?.updateBottomWidgetsOffset(0, bottomRef) }
                LocationControl.listen()
                LocationControl.onForeground()
                Routing.attach()
                Saved.attach()
            }
            override fun onRenderingRestored() {
                LocationControl.listen()
                LocationControl.onForeground()
                Routing.attach()
                Saved.attach()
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
            // Leaving the screen (or handing the map to the car): wind the map down properly.
            runCatching {
                if (lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) controller.onPause(owner)
                if (lifecycle.currentState.isAtLeast(Lifecycle.State.STARTED)) controller.onStop(owner)
                controller.onDestroy(owner)
            }
            family.plenty.maps.car.CarDisplay.deviceMapGone()
        }
    }
    controllerRef = controller
    androidx.compose.runtime.LaunchedEffect(compassPx) { runCatching { controller.updateCompassOffset(0, compassPx) } }
    bottomRef = bottomPx
    androidx.compose.runtime.LaunchedEffect(bottomPx) { runCatching { controller.updateBottomWidgetsOffset(0, bottomPx) } }
    AndroidView(factory = { view }, modifier = modifier)
}

private var controllerRef: MapController? = null
private var compassRef = 0
private var bottomRef = 0

/** Small, named wrappers so screens never call the engine directly. */
object MapActions {
    fun zoomIn() = app.organicmaps.sdk.Map.zoomIn()
    fun zoomOut() = app.organicmaps.sdk.Map.zoomOut()
    fun myLocation() = app.organicmaps.sdk.location.LocationState.nativeSwitchToNextMode()
    /** Close the card, and take away a pin we dropped for a shared or saved place. */
    fun deselect() {
        Framework.nativeDeactivatePopup()
        runCatching { Framework.nativeClearApiPoints() }
    }
    /** Drop a pin at a point and open its card, as if it came from a geo: link. */
    fun showPin(lat: Double, lon: Double, name: String?): Boolean = try {
        val uri = family.plenty.maps.data.Share.geoUri(lat, lon, name)
        if (Framework.nativeParseAndSetApiUrl(uri) == app.organicmaps.sdk.api.RequestType.MAP) {
            app.organicmaps.sdk.Map.executeMapApiRequest(); true
        } else false
    } catch (e: Exception) { false }

    /** Move the map to a point. No animation when Reduce motion is on. */
    fun zoomTo(lat: Double, lon: Double, zoom: Int = 16) =
        Framework.nativeZoomToPoint(lat, lon, zoom, !family.plenty.maps.data.Live.reduceMotion)
}
