package family.plenty.maps.engine

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import app.organicmaps.sdk.downloader.CountryItem
import app.organicmaps.sdk.downloader.MapManager

/** Offline map files: what's downloaded, what can be updated, and downloads in progress. */
class OfflineMaps {
    /** Bumped whenever the engine reports a change, so screens re-read the lists. */
    var version by mutableIntStateOf(0)
        private set
    var progress by mutableStateOf<Map<String, Float>>(emptyMap())
        private set
    private var slot = 0

    private val callback = object : MapManager.StorageCallback {
        override fun onStatusChanged(data: MutableList<MapManager.StorageCallbackData>) { version++ }
        override fun onProgress(countryId: String, localSize: Long, remoteSize: Long) {
            progress = progress + (countryId to if (remoteSize > 0) localSize.toFloat() / remoteSize else 0f)
        }
    }

    fun attach() { slot = MapManager.nativeSubscribe(callback) }
    fun detach() { MapManager.nativeUnsubscribe(slot) }

    fun downloaded(): List<CountryItem> {
        val out = ArrayList<CountryItem>()
        MapManager.nativeListItems(null, 0.0, 0.0, false, true, out)
        return out.filter { it.id != MapManager.nativeGetRoot() }
    }

    /** The map that covers where you are, if it isn't downloaded yet. */
    fun aroundMe(): CountryItem? {
        val loc = Engine.organicMaps.locationHelper.savedLocation ?: return null
        val id = MapManager.nativeFindCountry(loc.latitude, loc.longitude) ?: return null
        val item = CountryItem(id)
        MapManager.nativeGetAttributes(item)
        return item.takeIf { it.status == CountryItem.STATUS_DOWNLOADABLE || it.status == CountryItem.STATUS_PARTLY }
    }

    fun updateSize(): Pair<Int, Long>? = MapManager.nativeGetUpdateInfo(null)?.let { it.filesCount to it.totalSize }

    fun updateAll() = MapManager.startUpdate(MapManager.nativeGetRoot())
    fun download(id: String) = MapManager.startDownload(id)
    fun update(id: String) = MapManager.startUpdate(id)
    fun cancel(id: String) = MapManager.nativeCancel(id)
    fun delete(id: String) = MapManager.nativeDelete(id)

    companion object {
        /** The countries in the world (pass the root), or the states and regions inside one. Sorted by name. */
        fun children(parentId: String): List<CountryItem> {
            val out = ArrayList<CountryItem>()
            val loc = runCatching { Engine.organicMaps.locationHelper.savedLocation }.getOrNull()
            MapManager.nativeListItems(parentId, loc?.latitude ?: 0.0, loc?.longitude ?: 0.0, false, false, out)
            return out.filter { it.id != parentId }.sortedBy { (it.name ?: it.id).lowercase() }
        }

        /** Every downloaded map, for the storage page and Delete everything. */
        fun downloadedNow(): List<CountryItem> {
            val out = ArrayList<CountryItem>()
            MapManager.nativeListItems(null, 0.0, 0.0, false, true, out)
            return out.filter { it.id != MapManager.nativeGetRoot() }
        }

        fun updateAllNow() = MapManager.startUpdate(MapManager.nativeGetRoot())
        fun isDownloading(): Boolean = try { MapManager.nativeIsDownloading() } catch (e: Throwable) { false }

        fun deleteAll() = downloadedNow().forEach { MapManager.nativeDelete(it.id) }

        /** Maps that have an update waiting: (how many, total bytes). */
        fun updateInfo(): Pair<Int, Long>? = MapManager.nativeGetUpdateInfo(null)?.let { it.filesCount to it.totalSize }
    }
}

@Composable
fun rememberOfflineMaps(): OfflineMaps {
    val m = remember { OfflineMaps() }
    DisposableEffect(m) { m.attach(); onDispose { m.detach() } }
    return m
}
