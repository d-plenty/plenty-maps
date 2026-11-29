package family.plenty.maps.car

import app.organicmaps.sdk.display.DisplayChangedListener
import app.organicmaps.sdk.display.DisplayManager
import app.organicmaps.sdk.display.DisplayType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * The map engine can only draw on one screen at a time: the phone or the car (Android Auto).
 * This hands it between the two. The phone shows a placeholder while the car has the map.
 */
object CarDisplay : DisplayChangedListener {
    /** Shared by the phone and the car session. */
    val manager = DisplayManager()

    private val _onCar = MutableStateFlow(false)
    val onCar: StateFlow<Boolean> = _onCar.asStateFlow()

    private var deviceMaps = 0
    private var pending: Runnable? = null
    private var attached = false
    private val main = android.os.Handler(android.os.Looper.getMainLooper())

    /** The phone's screen is ready to show the map. Call from the activity. */
    fun attachDevice() {
        if (attached) return
        manager.addListener(DisplayType.Device, this)
        attached = true
        _onCar.value = manager.isCarDisplayUsed
    }

    /** The activity is going away for good. */
    fun detachDevice() {
        if (!attached) return
        manager.removeListener(DisplayType.Device, this)
        attached = false
    }

    /** A phone map was just made. */
    fun deviceMapCreated() { deviceMaps++ }

    /** A phone map was taken off the screen: if the car is waiting for it, let it go ahead. */
    fun deviceMapGone() {
        deviceMaps = (deviceMaps - 1).coerceAtLeast(0)
        if (deviceMaps == 0) { pending?.run(); pending = null }
    }

    override fun onDisplayChangedToCar(onTaskFinishedCallback: Runnable) {
        _onCar.value = true
        if (deviceMaps == 0) { onTaskFinishedCallback.run(); return }
        pending = onTaskFinishedCallback
        // If the phone app is in the background it may not redraw to let go of its map, so don't wait forever.
        main.postDelayed({ pending?.run(); pending = null }, 1500)
    }

    override fun onDisplayChangedToDevice(onTaskFinishedCallback: Runnable) {
        _onCar.value = false
        onTaskFinishedCallback.run()
    }

    /** "Show it on the phone instead". */
    fun useDevice() = manager.changeDisplay(DisplayType.Device)
}
