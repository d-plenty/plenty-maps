package family.plenty.maps.engine

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.util.Log
import androidx.work.Constraints
import androidx.work.CoroutineWorker
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import app.organicmaps.sdk.downloader.CountryItem
import app.organicmaps.sdk.downloader.MapManager
import family.plenty.maps.data.Prefs
import family.plenty.maps.nav.DownloadService
import family.plenty.maps.work.Background
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext

/**
 * Every map download goes through here, so they all keep going in the background, all warn
 * before using mobile data, and can be paused and picked up again.
 */
object MapDownloads {
    private const val TAG = "PlentyMapDownloads"
    private const val WIFI_WORK = "maps-on-wifi"

    /** True when the phone is on a connection that may cost money (mobile data, a metered hotspot). */
    fun onMeteredNetwork(context: Context): Boolean {
        val cm = context.getSystemService(ConnectivityManager::class.java) ?: return false
        val caps = cm.getNetworkCapabilities(cm.activeNetwork) ?: return false
        return !caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_NOT_METERED)
    }

    fun isOnline(context: Context): Boolean {
        val cm = context.getSystemService(ConnectivityManager::class.java) ?: return false
        val caps = cm.getNetworkCapabilities(cm.activeNetwork) ?: return false
        return caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }

    /** How much these maps would download (what's left of each). */
    fun sizeOf(ids: List<String>): Long = ids.sumOf { id ->
        val c = CountryItem(id); MapManager.nativeGetAttributes(c)
        (c.totalSize - c.size).coerceAtLeast(0)
    }

    /** Download maps now. Call [onMeteredNetwork] first and ask, if you need to. */
    fun download(context: Context, ids: List<String>) {
        if (ids.isEmpty()) return
        if (onMeteredNetwork(context)) runCatching { MapManager.nativeEnableDownloadOn3g() }
        ids.forEach { id ->
            val c = CountryItem(id); MapManager.nativeGetAttributes(c)
            if (c.status == CountryItem.STATUS_FAILED) MapManager.retryDownload(id) else MapManager.startDownload(id)
        }
        forgetPaused(context, *ids.toTypedArray())
        DownloadService.start(context)
    }

    fun update(context: Context, id: String) {
        if (onMeteredNetwork(context)) runCatching { MapManager.nativeEnableDownloadOn3g() }
        MapManager.startUpdate(id); DownloadService.start(context)
    }

    fun updateAll(context: Context) = update(context, MapManager.nativeGetRoot())

    fun retry(context: Context, id: String) { MapManager.retryDownload(id); DownloadService.start(context) }

    fun cancel(id: String) = MapManager.nativeCancel(id)

    /** Ids of maps that are downloading or waiting their turn. */
    fun queued(): List<String> {
        // The engine lists whole countries at the top. Walk down to the single maps that are actually
        // queued, so resuming Queensland doesn't turn into all of Australia.
        val root = MapManager.nativeGetRoot()
        val out = ArrayList<String>()
        fun busy(c: CountryItem) = c.status == CountryItem.STATUS_PROGRESS || c.status == CountryItem.STATUS_ENQUEUED ||
            c.status == CountryItem.STATUS_APPLYING
        fun walk(parent: String?, depth: Int) {
            val items = ArrayList<CountryItem>()
            MapManager.nativeListItems(parent, 0.0, 0.0, false, true, items)
            for (c in items) {
                if (c.id == root || c.id == parent || !busy(c)) continue
                if (c.totalChildCount > 1 && depth < 4) walk(c.id, depth + 1) else out += c.id
            }
        }
        runCatching { walk(null, 0) }
        return out.distinct()
    }

    /** Stop everything for now, remembering what was downloading so it can carry on later. */
    fun pauseAll(context: Context) {
        val ids = queued()
        if (ids.isNotEmpty()) runBlocking { Prefs.get(context).set(Prefs.PausedDownloads, (paused(context) + ids).distinct().joinToString(",")) }
        MapManager.nativeCancel(MapManager.nativeGetRoot())
    }

    fun cancelAll(context: Context) {
        MapManager.nativeCancel(MapManager.nativeGetRoot())
        runBlocking { Prefs.get(context).set(Prefs.PausedDownloads, "") }
    }

    fun paused(context: Context): List<String> = runBlocking {
        Prefs.get(context).flowOnce(Prefs.PausedDownloads).split(',').filter { it.isNotBlank() }
    }

    fun resumePaused(context: Context) = download(context, paused(context))

    fun forgetPaused(context: Context, vararg ids: String) {
        val left = paused(context).filter { it !in ids }
        runBlocking { Prefs.get(context).set(Prefs.PausedDownloads, left.joinToString(",")) }
    }

    /** Download these maps the next time the phone is on Wi-Fi (or another unmetered network). */
    fun queueForWifi(context: Context, ids: List<String>) {
        runBlocking { Prefs.get(context).set(Prefs.PausedDownloads, (paused(context) + ids).distinct().joinToString(",")) }
        WorkManager.getInstance(context).enqueueUniqueWork(WIFI_WORK, ExistingWorkPolicy.REPLACE,
            OneTimeWorkRequestBuilder<WifiDownloadWorker>()
                .setConstraints(Constraints.Builder().setRequiredNetworkType(NetworkType.UNMETERED).build())
                .setInputData(workDataOf("ids" to ids.joinToString(",")))
                .build())
    }

    class WifiDownloadWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
        override suspend fun doWork(): Result {
            if (!Background.engineReady()) return Result.retry()
            val ids = paused(applicationContext)
            if (ids.isEmpty()) return Result.success()
            // Android doesn't let a background job start the download service, so this job shows
            // its own notification and stays running until the maps are in.
            Background.channel(applicationContext)
            val n = androidx.core.app.NotificationCompat.Builder(applicationContext, Background.CHANNEL_UPDATES)
                .setSmallIcon(family.plenty.maps.R.drawable.ic_stat_download)
                .setContentTitle("Downloading your maps on Wi-Fi").setOngoing(true).setSilent(true).build()
            runCatching {
                setForeground(if (android.os.Build.VERSION.SDK_INT >= 29)
                    androidx.work.ForegroundInfo(4203, n, android.content.pm.ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC)
                else androidx.work.ForegroundInfo(4203, n))
            }.onFailure { Log.w(TAG, "Couldn't show the download notification", it) }
            return try {
                withContext(Dispatchers.Main) { download(applicationContext, ids) }
                kotlinx.coroutines.withTimeoutOrNull(2 * 60 * 60 * 1000L) {
                    while (true) {
                        kotlinx.coroutines.delay(10_000)
                        if (withContext(Dispatchers.Main) { queued() }.isEmpty()) break
                    }
                }
                Result.success()
            } catch (e: Exception) {
                Log.w(TAG, "Wi-Fi download failed to start", e); Result.retry()
            }
        }
    }
}
