package family.plenty.maps.nav

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import android.text.format.Formatter
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.app.ServiceCompat
import androidx.core.content.ContextCompat
import app.organicmaps.sdk.downloader.CountryItem
import app.organicmaps.sdk.downloader.MapManager
import family.plenty.maps.MainActivity
import family.plenty.maps.R
import family.plenty.maps.engine.MapDownloads

/**
 * Keeps map downloads going when you leave the app or turn the screen off, with a progress
 * notification that has Pause and Cancel. The downloading itself is done by the CoMaps engine;
 * this keeps the app alive while it does and stops itself when the queue is empty.
 */
class DownloadService : Service(), MapManager.StorageCallback {
    private var slot = 0
    private val sizes = LinkedHashMap<String, Pair<Long, Long>>() // id -> (done, total)
    private var lastNotify = 0L
    private var failed = false

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        slot = MapManager.nativeSubscribe(this)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_PAUSE -> { MapDownloads.pauseAll(this); stopSelf(); return START_NOT_STICKY }
            ACTION_CANCEL -> { MapDownloads.cancelAll(this); stopSelf(); return START_NOT_STICKY }
        }
        channel(this)
        try {
            ServiceCompat.startForeground(this, NOTIFICATION_ID, progress("Starting…", 0, 0),
                if (Build.VERSION.SDK_INT >= 29) ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC else 0)
        } catch (e: Exception) {
            // Not allowed from the background on newer Android: downloads still run while the app is open.
            Log.w(TAG, "Couldn't keep downloads going in the background", e)
        }
        if (!MapManager.nativeIsDownloading()) stopSelf()
        return START_NOT_STICKY
    }

    override fun onStatusChanged(data: MutableList<MapManager.StorageCallbackData>) {
        if (data.any { it.newStatus == CountryItem.STATUS_FAILED }) failed = true
        data.filter { it.isLeafNode && it.newStatus == CountryItem.STATUS_DONE }.forEach { sizes.remove(it.countryId); MapDownloads.forgetPaused(this, it.countryId) }
        if (!MapManager.nativeIsDownloading()) finishUp()
    }

    override fun onProgress(countryId: String, localSize: Long, remoteSize: Long) {
        val item = CountryItem(countryId)
        MapManager.nativeGetAttributes(item)
        if (item.totalChildCount > 1) return // a whole country: its regions report on their own
        sizes[countryId] = localSize to remoteSize
        val now = System.currentTimeMillis()
        if (now - lastNotify < 800) return
        lastNotify = now
        val done = sizes.values.sumOf { it.first }
        val total = sizes.values.sumOf { it.second }
        val label = if (sizes.size == 1) (item.name ?: "Map") else "${sizes.size} maps"
        notifyNow(progress(label, done, total))
    }

    private fun finishUp() {
        val nm = NotificationManagerCompat.from(this)
        ServiceCompat.stopForeground(this, ServiceCompat.STOP_FOREGROUND_REMOVE)
        val open = PendingIntent.getActivity(this, 21, Intent(this, MainActivity::class.java).setAction(MainActivity.ACTION_OFFLINE_MAPS),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
        val n = NotificationCompat.Builder(this, CHANNEL)
            .setSmallIcon(R.drawable.ic_stat_download)
            .setColor(ContextCompat.getColor(this, R.color.plenty_green))
            .setContentTitle(if (failed) "A map download stopped" else "Maps downloaded")
            .setContentText(if (failed) "Tap to try again in Offline maps." else "They're ready to use offline.")
            .setAutoCancel(true).setContentIntent(open).build()
        if (canNotify()) try { nm.notify(DONE_ID, n) } catch (e: SecurityException) { Log.w(TAG, "Notify", e) }
        stopSelf()
    }

    private fun progress(label: String, done: Long, total: Long): android.app.Notification {
        val pct = if (total > 0) (done * 100 / total).toInt() else 0
        val open = PendingIntent.getActivity(this, 20, Intent(this, MainActivity::class.java).setAction(MainActivity.ACTION_OFFLINE_MAPS),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
        fun action(a: String, code: Int) = PendingIntent.getService(this, code, Intent(this, DownloadService::class.java).setAction(a),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
        return NotificationCompat.Builder(this, CHANNEL)
            .setSmallIcon(R.drawable.ic_stat_download)
            .setColor(ContextCompat.getColor(this, R.color.plenty_green))
            .setContentTitle("Downloading maps · $label")
            .setContentText(if (total > 0) "$pct% · ${Formatter.formatShortFileSize(this, done)} of ${Formatter.formatShortFileSize(this, total)}" else "Starting…")
            .setProgress(100, pct, total <= 0)
            .setOngoing(true).setOnlyAlertOnce(true).setSilent(true)
            .setContentIntent(open)
            .addAction(0, "Pause", action(ACTION_PAUSE, 22))
            .addAction(0, "Cancel", action(ACTION_CANCEL, 23))
            .build()
    }

    private fun canNotify() = Build.VERSION.SDK_INT < 33 ||
        ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED

    private fun notifyNow(n: android.app.Notification) {
        if (!canNotify()) return
        try { NotificationManagerCompat.from(this).notify(NOTIFICATION_ID, n) } catch (e: SecurityException) { Log.w(TAG, "Notify", e) }
    }

    override fun onDestroy() {
        MapManager.nativeUnsubscribe(slot)
        super.onDestroy()
    }

    companion object {
        private const val TAG = "PlentyDownloads"
        const val CHANNEL = "downloads"
        private const val NOTIFICATION_ID = 4401
        private const val DONE_ID = 4402
        private const val ACTION_PAUSE = "family.plenty.maps.PAUSE_DOWNLOADS"
        private const val ACTION_CANCEL = "family.plenty.maps.CANCEL_DOWNLOADS"

        fun start(context: Context) {
            try {
                ContextCompat.startForegroundService(context, Intent(context, DownloadService::class.java))
            } catch (e: Exception) {
                Log.w(TAG, "Couldn't start the download service", e)
            }
        }

        fun channel(context: Context) {
            if (Build.VERSION.SDK_INT < 26) return
            val nm = context.getSystemService(NotificationManager::class.java) ?: return
            if (nm.getNotificationChannel(CHANNEL) != null) return
            nm.createNotificationChannel(NotificationChannel(CHANNEL, "Map downloads", NotificationManager.IMPORTANCE_LOW).apply {
                description = "Progress while maps download"
                setShowBadge(false)
            })
        }
    }
}
