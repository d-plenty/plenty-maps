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
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.app.ServiceCompat
import androidx.core.content.ContextCompat
import family.plenty.maps.MainActivity
import family.plenty.maps.R
import family.plenty.maps.engine.Routing
import family.plenty.maps.ui.screens.formatDuration
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

/**
 * Keeps navigation going when the screen is off or you switch to another app,
 * and shows the next turn in a notification. The route logic itself lives in [Routing].
 */
class NavigationService : Service() {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    private var watching: kotlinx.coroutines.Job? = null

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent?.action == ACTION_END) {
            Routing.cancel(this)
            stopSelf()
            return START_NOT_STICKY
        }
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
            ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            // Android won't let a location service start without the permission.
            stopSelf()
            return START_NOT_STICKY
        }
        makeChannel(this)
        try {
            ServiceCompat.startForeground(this, NOTIFICATION_ID, build("Navigating", "Starting…"),
                if (Build.VERSION.SDK_INT >= 29) ServiceInfo.FOREGROUND_SERVICE_TYPE_LOCATION else 0)
        } catch (e: Exception) {
            Log.w(TAG, "Couldn't keep navigation running in the background", e)
            stopSelf()
            return START_NOT_STICKY
        }
        watching?.cancel()
        watching = scope.launch {
            Routing.state
                .map { s -> Triple(s.phase, s.info?.distToTurn?.toString(this@NavigationService) ?: "", text(s)) }
                .distinctUntilChanged()
                .collect { (phase, dist, line) ->
                    if (phase != Routing.Phase.Navigating) { stopSelf(); return@collect }
                    update(dist.ifBlank { "Navigating" }, line)
                }
        }
        return START_NOT_STICKY
    }

    private fun text(s: Routing.State): String {
        val info = s.info ?: return "Finding your route…"
        val street = info.nextStreet?.ifBlank { null } ?: info.currentStreet?.ifBlank { null }
        val left = "${formatDuration(info.totalTimeInSeconds)} · ${info.distToTarget.toString(this)} to go"
        return if (street != null) "$street · $left" else left
    }

    private fun update(title: String, text: String) {
        if (Build.VERSION.SDK_INT >= 33 &&
            ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) return
        try {
            NotificationManagerCompat.from(this).notify(NOTIFICATION_ID, build(title, text))
        } catch (e: SecurityException) {
            Log.w(TAG, "Notifications not allowed", e)
        }
    }

    private fun build(title: String, text: String) = NotificationCompat.Builder(this, CHANNEL)
        .setSmallIcon(R.drawable.ic_stat_navigation)
        .setContentTitle(title)
        .setContentText(text)
        .setOngoing(true)
        .setOnlyAlertOnce(true)
        .setSilent(true)
        .setCategory(NotificationCompat.CATEGORY_NAVIGATION)
        .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
        .setColor(ContextCompat.getColor(this, R.color.plenty_green))
        .setContentIntent(PendingIntent.getActivity(this, 0,
            Intent(this, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT))
        .addAction(0, "End", PendingIntent.getService(this, 1,
            Intent(this, NavigationService::class.java).setAction(ACTION_END),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT))
        .build()

    override fun onDestroy() {
        scope.cancel()
        super.onDestroy()
    }

    companion object {
        private const val TAG = "PlentyNavService"
        private const val CHANNEL = "navigation"
        private const val NOTIFICATION_ID = 4101
        private const val ACTION_END = "family.plenty.maps.END_NAVIGATION"

        fun start(context: Context) {
            try {
                ContextCompat.startForegroundService(context, Intent(context, NavigationService::class.java))
            } catch (e: Exception) {
                // e.g. started from the background on newer Android. Navigation still works while the app is open.
                Log.w(TAG, "Couldn't start the navigation service", e)
            }
        }

        fun stop(context: Context) {
            context.stopService(Intent(context, NavigationService::class.java))
        }

        private fun makeChannel(context: Context) {
            if (Build.VERSION.SDK_INT < 26) return
            val nm = context.getSystemService(NotificationManager::class.java) ?: return
            if (nm.getNotificationChannel(CHANNEL) != null) return
            nm.createNotificationChannel(NotificationChannel(CHANNEL, "Navigation", NotificationManager.IMPORTANCE_LOW).apply {
                description = "Shows the next turn while you're navigating"
                setShowBadge(false)
            })
        }
    }
}
