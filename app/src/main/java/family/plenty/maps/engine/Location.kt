package family.plenty.maps.engine

import android.annotation.SuppressLint
import android.content.Context
import android.util.Log
import app.organicmaps.sdk.Map
import app.organicmaps.sdk.location.LocationState
import app.organicmaps.sdk.routing.RoutingController
import app.organicmaps.sdk.util.LocationUtils
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Turns the phone's location on and off at the right times, the way CoMaps does:
 * on while the app is open, kept on in the background only while navigating,
 * and off when you switch "my location" off on the map.
 */
object LocationControl : LocationState.ModeChangeListener {
    private const val TAG = "PlentyLocation"

    private val _mode = MutableStateFlow(LocationState.PENDING_POSITION)
    /** The blue-dot mode: following, following and turning, not following, or off. */
    val mode: StateFlow<Int> = _mode.asStateFlow()

    private val _needPermission = MutableSharedFlow<Unit>(extraBufferCapacity = 1)
    /** Fires when the map wants location but the permission hasn't been given. The activity asks for it. */
    val needPermission: SharedFlow<Unit> = _needPermission.asSharedFlow()

    private var listening = false

    private val helper get() = Engine.organicMaps.locationHelper

    /** Start listening to the blue-dot mode. Call once the map is on screen. */
    fun listen() {
        if (listening) return
        LocationState.nativeSetListener(this)
        listening = true
    }

    /** Stop listening, unless navigation needs it to keep going. */
    fun stopListening() {
        if (!listening || RoutingController.get().isNavigating || Recorder.isRecording) return
        LocationState.nativeRemoveListener()
        listening = false
    }

    @SuppressLint("MissingPermission") // checked just before
    override fun onMyPositionModeChanged(newMode: Int) {
        _mode.value = newMode
        if (newMode == LocationState.NOT_FOLLOW_NO_POSITION) {
            if (helper.isActive && !RoutingController.get().isNavigating && !Recorder.isRecording) helper.stop()
            return
        }
        if (!LocationUtils.checkLocationPermission(appContext)) {
            LocationState.nativeOnLocationError(LocationState.ERROR_DENIED)
            _needPermission.tryEmit(Unit)
            return
        }
        helper.restartWithNewMode()
    }

    /** The app came to the front, or the map has just been drawn for the first time. */
    fun onForeground() {
        if (Engine.state.value != Engine.State.Ready) return
        try {
            helper.resumeLocationInForeground()
        } catch (e: SecurityException) {
            Log.w(TAG, "No location permission yet", e)
        }
    }

    /** The app went to the back. Keep location on only while it's needed. */
    fun onBackground() {
        if (Engine.state.value != Engine.State.Ready) return
        val routing = RoutingController.get()
        when {
            routing.isNavigating -> Unit
            Recorder.isRecording -> Unit
            // Android Auto is showing the map: it needs your location even with the phone app closed.
            family.plenty.maps.car.CarDisplay.manager.isCarConnected -> Unit
            !Map.isEngineCreated() || LocationState.getMode() == LocationState.PENDING_POSITION -> Unit
            else -> helper.stop()
        }
    }

    /** The person has just allowed location. */
    @SuppressLint("MissingPermission")
    fun onPermissionGranted() {
        if (Engine.state.value != Engine.State.Ready) return
        if (!Map.isEngineCreated()) return
        LocationState.nativeSwitchToNextMode()
        helper.restartWithNewMode()
    }

    /** Ask the engine to find where we are (used before planning a route). */
    fun findMe() {
        if (Engine.state.value != Engine.State.Ready || !Map.isEngineCreated()) return
        if (LocationState.getMode() == LocationState.NOT_FOLLOW_NO_POSITION) LocationState.nativeStartPendingPositionMode()
        onForeground()
    }

    /** Ask the activity to show the location permission prompt. */
    fun askPermission() { _needPermission.tryEmit(Unit) }

    fun hasPermission(context: Context) = LocationUtils.checkLocationPermission(context)

    private val appContext: Context get() = Engine.context
}
