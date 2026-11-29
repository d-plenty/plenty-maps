package family.plenty.maps.ui

import android.net.Uri
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Things other apps, widgets, shortcuts and notifications ask the app to do.
 * MainActivity puts them here; the home screen picks them up once the map is ready.
 */
object Incoming {
    sealed interface Request {
        /** Open a place someone sent (geo: link, map link, QR code). */
        data class ShowPlace(val lat: Double, val lon: Double, val name: String?) : Request
        /** Import a file of places or tracks (KML, KMZ, GPX, GeoJSON, CSV or a Plenty Maps backup). */
        data class ImportFile(val uri: Uri) : Request
        data object StopRecording : Request
        data object StartRecording : Request
        data object Search : Request
        data object OfflineMaps : Request
        /** "home" or "work". */
        data class DirectionsTo(val where: String) : Request
        data object Directions : Request
        /** Open a screen by its route. "home/…" opens something on the map screen itself. Screenshot builds only. */
        data class Open(val route: String) : Request
    }

    private val _pending = MutableStateFlow<Request?>(null)
    val pending: StateFlow<Request?> = _pending.asStateFlow()

    fun post(r: Request) { _pending.value = r }
    fun consume(r: Request) { if (_pending.value == r) _pending.value = null }
}
