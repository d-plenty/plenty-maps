package family.plenty.maps.engine

import android.util.Log
import app.organicmaps.sdk.DownloadResourcesLegacyActivity as Resources
import app.organicmaps.sdk.Framework
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * The world map: the small overview of every country and coastline that's shown when you're zoomed out,
 * and that search and routing need to find their way between countries. CoMaps downloads it on first run;
 * so does Plenty Maps, from the setup screens or the banner on the map.
 */
object WorldMap {
    private const val TAG = "PlentyWorldMap"

    sealed interface State {
        data object Unknown : State
        data object Ready : State
        data class Needed(val bytes: Long) : State
        data class Downloading(val done: Long, val total: Long) : State
        data class Failed(val message: String) : State
    }

    private val _state = MutableStateFlow<State>(State.Unknown)
    val state: StateFlow<State> = _state.asStateFlow()

    private var total = 0L

    /** Look whether the world map is still needed. Call once the engine is ready. */
    fun check() {
        if (Engine.state.value != Engine.State.Ready) return
        if (_state.value is State.Downloading) return
        val bytes = try { Resources.nativeGetBytesToDownload() } catch (e: Throwable) { Log.w(TAG, "Check", e); 0 }
        _state.value = when {
            bytes == 0 -> State.Ready
            bytes > 0 -> State.Needed(bytes.toLong())
            else -> State.Failed(message(bytes))
        }
    }

    private val listener = object : Resources.Listener {
        override fun onProgress(bytesDownloaded: Int) {
            _state.value = State.Downloading(bytesDownloaded.toLong(), total)
        }

        override fun onFinish(errorCode: Int) {
            if (errorCode == Resources.ERR_DOWNLOAD_SUCCESS) next() else finish(errorCode)
        }
    }

    private val afterWorld = linkedSetOf<String>()

    /**
     * Download these maps, but only once the world map is in if it's downloading now: finishing the world
     * map empties the engine's download queue, so maps started at the same time would be lost.
     */
    fun downloadAfter(ids: List<String>) {
        if (ids.isEmpty()) return
        if (_state.value is State.Downloading) afterWorld += ids
        else MapDownloads.download(Engine.appContext, ids)
    }

    /** Start (or carry on) downloading the world map. */
    fun download() {
        if (Engine.state.value != Engine.State.Ready || _state.value is State.Downloading) return
        val bytes = try { Resources.nativeGetBytesToDownload() } catch (e: Throwable) { -1 }
        if (bytes == 0) { _state.value = State.Ready; return }
        total = bytes.toLong().coerceAtLeast(1)
        _state.value = State.Downloading(0, total)
        next()
    }

    private fun next() {
        val res = try { Resources.nativeStartNextFileDownload(listener) } catch (e: Throwable) { Resources.ERR_DOWNLOAD_ERROR }
        if (res == Resources.ERR_NO_MORE_FILES) finish(res)
        else if (res != Resources.ERR_DOWNLOAD_SUCCESS && res != Resources.ERR_FILE_IN_PROGRESS) finish(res)
    }

    private fun finish(code: Int) {
        if (code == Resources.ERR_NO_MORE_FILES) {
            // The world map files are in: tell the engine to use them. Reloading empties the engine's
            // download queue, so note what was downloading (like the map for where you are, from setup)
            // and start it again straight after.
            val carryOn = runCatching { MapDownloads.queued() }.getOrDefault(emptyList())
            try { Framework.nativeReloadWorldMaps() } catch (e: Throwable) { Log.w(TAG, "Reload", e) }
            _state.value = State.Ready
            startWaiting(carryOn)
        } else {
            _state.value = State.Failed(message(code))
            startWaiting(emptyList()) // don't hold other maps back because the world map failed
        }
    }

    private fun startWaiting(carryOn: List<String>) {
        val ids = (carryOn + afterWorld).distinct()
        afterWorld.clear()
        if (ids.isEmpty()) return
        runCatching { MapDownloads.download(Engine.appContext, ids) }.onFailure { Log.w(TAG, "Couldn't start map downloads", it) }
    }

    fun cancel() {
        try { Resources.nativeCancelCurrentFile() } catch (e: Throwable) { Log.w(TAG, "Cancel", e) }
        check()
    }

    private fun message(code: Int) = when (code) {
        Resources.ERR_NOT_ENOUGH_FREE_SPACE -> "There isn't enough free space on this phone."
        Resources.ERR_STORAGE_DISCONNECTED -> "The storage the maps go on isn't available."
        Resources.ERR_DISK_ERROR -> "Couldn't save the map. Check there's free space."
        else -> "Couldn't download the world map. Check your internet connection and try again."
    }
}
