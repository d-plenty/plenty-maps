package family.plenty.maps.work

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.content.pm.ServiceInfo
import android.net.Uri
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.documentfile.provider.DocumentFile
import androidx.work.Constraints
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ForegroundInfo
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import family.plenty.maps.BuildConfig
import family.plenty.maps.MainActivity
import family.plenty.maps.PlentyApp
import family.plenty.maps.R
import family.plenty.maps.data.DataFiles
import family.plenty.maps.data.Links
import family.plenty.maps.data.Prefs
import family.plenty.maps.engine.Engine
import family.plenty.maps.engine.OfflineMaps
import family.plenty.maps.engine.Saved
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.TimeUnit

/**
 * Work that happens while the app is closed: checking for new maps, checking for a new
 * Plenty Maps release (only if you ask), and automatic backups. Each one follows its setting.
 */
object Background {
    private const val TAG = "PlentyBackground"
    const val CHANNEL_UPDATES = "updates"
    private const val MAPS = "map-updates"
    private const val APP = "app-updates"
    private const val BACKUP = "backups"

    /** Keep the scheduled work in step with the settings, for as long as the app runs. */
    fun schedule(context: Context) {
        val prefs = Prefs.get(context)
        val wm = WorkManager.getInstance(context)
        val scope = PlentyApp.instance.appScope
        scope.launch {
            combine(prefs.flow(Prefs.UpdateCheck), prefs.flow(Prefs.UpdateMode), prefs.flow(Prefs.BackgroundChecks)) { a, b, c -> Triple(a, b, c) }
                .distinctUntilChanged().collect { (check, mode, allowed) ->
                    if (check == "never" || !allowed) wm.cancelUniqueWork(MAPS) else {
                        val c = Constraints.Builder()
                            .setRequiredNetworkType(if (mode == "notify") NetworkType.CONNECTED else NetworkType.UNMETERED)
                            .setRequiresCharging(mode == "wifi_charging")
                            .build()
                        val req = PeriodicWorkRequestBuilder<MapUpdateWorker>(if (check == "daily") 1L else 7L, TimeUnit.DAYS)
                            .setConstraints(c).build()
                        wm.enqueueUniquePeriodicWork(MAPS, ExistingPeriodicWorkPolicy.UPDATE, req)
                    }
                }
        }
        scope.launch {
            combine(prefs.flow(Prefs.NotifyApp), prefs.flow(Prefs.BackgroundChecks)) { a, b -> a && b }.distinctUntilChanged().collect { on ->
                if (!on) wm.cancelUniqueWork(APP) else wm.enqueueUniquePeriodicWork(APP, ExistingPeriodicWorkPolicy.UPDATE,
                    PeriodicWorkRequestBuilder<AppUpdateWorker>(7, TimeUnit.DAYS)
                        .setConstraints(Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()).build())
            }
        }
        scope.launch {
            combine(prefs.flow(Prefs.BackupEvery), prefs.flow(Prefs.BackupFolder)) { a, b -> if (b.isBlank()) "off" else a }
                .distinctUntilChanged().collect { every ->
                    if (every == "off") wm.cancelUniqueWork(BACKUP) else wm.enqueueUniquePeriodicWork(BACKUP, ExistingPeriodicWorkPolicy.UPDATE,
                        PeriodicWorkRequestBuilder<BackupWorker>(if (every == "daily") 1L else 7L, TimeUnit.DAYS)
                            .setConstraints(Constraints.Builder().setRequiresBatteryNotLow(true).build()).build())
                }
        }
    }

    /** Start the engine from a background job and wait for your lists to load. */
    suspend fun engineReady(): Boolean {
        withContext(Dispatchers.Main) { Engine.start() }
        val state = withTimeoutOrNull(60_000) { Engine.state.first { it != Engine.State.Starting } }
        if (state != Engine.State.Ready) return false
        withContext(Dispatchers.Main) { Saved.attach() }
        withTimeoutOrNull(30_000) { while (withContext(Dispatchers.Main) { Saved.loading }) delay(250) }
        return true
    }

    /** Make a backup into the chosen folder now. Returns a sentence for the screen. */
    suspend fun backupNow(context: Context): String {
        val prefs = Prefs.get(context)
        val folder = prefs.flowOnce(Prefs.BackupFolder)
        if (folder.isBlank()) return "Choose a folder first."
        if (!engineReady()) return "The map engine didn't start, so no backup was made."
        val lists = withContext(Dispatchers.Main) { Saved.lists().map { it.id } }
        val file = withContext(Dispatchers.Main) {
            DataFiles.export(context, DataFiles.Choice(lists, setOf(DataFiles.Format.BACKUP), homeWork = true, settings = true))
        } ?: return "Couldn't make the backup."
        return withContext(Dispatchers.IO) {
            try {
                val dir = DocumentFile.fromTreeUri(context, Uri.parse(folder)) ?: return@withContext "Can't open the backup folder. Choose it again."
                if (!dir.canWrite()) return@withContext "Plenty Maps can't write to that folder any more. Choose it again."
                val target = dir.createFile("application/zip", file.nameWithoutExtension + " " + System.currentTimeMillis() % 100000)
                    ?: return@withContext "Couldn't create the backup file."
                context.contentResolver.openOutputStream(target.uri, "wt")?.use { out -> file.inputStream().use { it.copyTo(out) } }
                // Keep only the newest few.
                val keep = prefs.flowOnce(Prefs.BackupKeep).toIntOrNull() ?: 5
                dir.listFiles().filter { it.name?.startsWith("Plenty Maps backup") == true }
                    .sortedByDescending { it.lastModified() }.drop(keep).forEach { it.delete() }
                prefs.set(Prefs.LastBackup, System.currentTimeMillis().toString())
                "Backed up."
            } catch (e: Exception) {
                Log.w(TAG, "Backup failed", e)
                "The backup failed: ${e.message ?: "unknown error"}"
            }
        }
    }

    fun channel(context: Context) {
        if (Build.VERSION.SDK_INT < 26) return
        val nm = context.getSystemService(NotificationManager::class.java) ?: return
        if (nm.getNotificationChannel(CHANNEL_UPDATES) == null) {
            nm.createNotificationChannel(NotificationChannel(CHANNEL_UPDATES, "Updates", NotificationManager.IMPORTANCE_DEFAULT).apply {
                description = "New maps and new versions of Plenty Maps"
            })
        }
    }

    fun notify(context: Context, id: Int, title: String, text: String, intent: Intent) {
        if (Build.VERSION.SDK_INT >= 33 &&
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) return
        channel(context)
        val n = NotificationCompat.Builder(context, CHANNEL_UPDATES)
            .setSmallIcon(R.drawable.ic_stat_navigation)
            .setColor(ContextCompat.getColor(context, R.color.plenty_green))
            .setContentTitle(title).setContentText(text).setAutoCancel(true)
            .setContentIntent(PendingIntent.getActivity(context, id, intent, PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT))
            .build()
        try { NotificationManagerCompat.from(context).notify(id, n) } catch (e: SecurityException) { Log.w(TAG, "Notify", e) }
    }
}

/** Checks for newer offline maps. Tells you, or downloads them on Wi-Fi, as Settings › Offline maps says. */
class MapUpdateWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        val prefs = Prefs.get(applicationContext)
        if (!Background.engineReady()) return Result.retry()
        val info = withContext(Dispatchers.Main) { OfflineMaps.updateInfo() } ?: return Result.success()
        if (info.first <= 0) return Result.success()
        val mode = prefs.flowOnce(Prefs.UpdateMode)
        val open = Intent(applicationContext, MainActivity::class.java).setAction(MainActivity.ACTION_OFFLINE_MAPS)
        if (mode == "notify") {
            if (prefs.flowOnce(Prefs.NotifyMaps)) Background.notify(applicationContext, 4201, "New maps are ready",
                "${info.first} of your maps can be updated (${android.text.format.Formatter.formatShortFileSize(applicationContext, info.second)}).", open)
            return Result.success()
        }
        // Download now, keeping a notification up while it runs.
        Background.channel(applicationContext)
        val n = NotificationCompat.Builder(applicationContext, Background.CHANNEL_UPDATES)
            .setSmallIcon(R.drawable.ic_stat_navigation).setContentTitle("Updating your maps").setOngoing(true).setSilent(true).build()
        try {
            setForeground(if (Build.VERSION.SDK_INT >= 29) ForegroundInfo(4202, n, ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC) else ForegroundInfo(4202, n))
        } catch (e: Exception) {
            Log.w("PlentyMapUpdate", "Can't update in the background; telling you instead", e)
            if (prefs.flowOnce(Prefs.NotifyMaps)) Background.notify(applicationContext, 4201, "New maps are ready",
                "Open Plenty Maps to update ${info.first} maps.", open)
            return Result.success()
        }
        withContext(Dispatchers.Main) { OfflineMaps.updateAllNow() }
        withTimeoutOrNull(2 * 60 * 60 * 1000L) {
            while (true) {
                delay(10_000)
                val left = withContext(Dispatchers.Main) { OfflineMaps.updateInfo() }
                val busy = withContext(Dispatchers.Main) { OfflineMaps.isDownloading() }
                if ((left?.first ?: 0) == 0 || !busy) break
            }
        }
        if (prefs.flowOnce(Prefs.NotifyMaps)) Background.notify(applicationContext, 4201, "Maps updated", "Your offline maps are up to date.", open)
        return Result.success()
    }
}

/** Looks at GitHub for a newer Plenty Maps. Only runs if you turned on "App updates". */
class AppUpdateWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
        try {
            val c = URL(Links.GITHUB_LATEST).openConnection() as HttpURLConnection
            c.connectTimeout = 15_000; c.readTimeout = 15_000
            c.setRequestProperty("Accept", "application/vnd.github+json")
            c.setRequestProperty("User-Agent", "PlentyMaps/" + BuildConfig.VERSION_NAME)
            if (c.responseCode != 200) return@withContext Result.retry()
            val tag = JSONObject(c.inputStream.bufferedReader().readText()).optString("tag_name").removePrefix("v")
            if (tag.isNotBlank() && newer(tag, BuildConfig.VERSION_NAME)) {
                Background.notify(applicationContext, 4203, "Plenty Maps $tag is out",
                    "Update with Obtainium, F-Droid or from GitHub.", Intent(Intent.ACTION_VIEW, Uri.parse(Links.RELEASES)))
            }
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }

    private fun newer(a: String, b: String): Boolean {
        val x = a.split('.', '-').map { it.toIntOrNull() ?: 0 }
        val y = b.split('.', '-').map { it.toIntOrNull() ?: 0 }
        for (i in 0 until maxOf(x.size, y.size)) {
            val d = (x.getOrElse(i) { 0 }) - (y.getOrElse(i) { 0 })
            if (d != 0) return d > 0
        }
        return false
    }
}

/** Makes an automatic backup into your chosen folder. */
class BackupWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        val msg = Background.backupNow(applicationContext)
        return if (msg == "Backed up.") Result.success() else Result.retry()
    }
}
