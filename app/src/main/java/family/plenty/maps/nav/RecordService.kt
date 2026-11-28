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
import androidx.core.app.ServiceCompat
import androidx.core.content.ContextCompat
import family.plenty.maps.MainActivity
import family.plenty.maps.R
import family.plenty.maps.engine.Recorder

/** Keeps a track recording going with the screen off, with a notification showing how long it's been. */
class RecordService : Service() {
    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
            ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            stopSelf(); return START_NOT_STICKY
        }
        makeChannel(this)
        val started = Recorder.startedAt.value ?: System.currentTimeMillis()
        val open = PendingIntent.getActivity(this, 10,
            Intent(this, MainActivity::class.java).setAction(MainActivity.ACTION_STOP_RECORDING).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
        val n = NotificationCompat.Builder(this, CHANNEL)
            .setSmallIcon(R.drawable.ic_stat_record)
            .setContentTitle("Recording a track")
            .setContentText("Tap to stop and save it")
            .setWhen(started)
            .setUsesChronometer(true)
            .setShowWhen(true)
            .setOngoing(true)
            .setSilent(true)
            .setColor(ContextCompat.getColor(this, R.color.plenty_green))
            .setContentIntent(open)
            .addAction(0, "Stop and save", open)
            .build()
        try {
            ServiceCompat.startForeground(this, NOTIFICATION_ID, n,
                if (Build.VERSION.SDK_INT >= 29) ServiceInfo.FOREGROUND_SERVICE_TYPE_LOCATION else 0)
        } catch (e: Exception) {
            Log.w(TAG, "Couldn't keep recording in the background", e)
            stopSelf()
        }
        return START_NOT_STICKY
    }

    companion object {
        private const val TAG = "PlentyRecordService"
        private const val CHANNEL = "recording"
        private const val NOTIFICATION_ID = 4102

        fun start(context: Context) {
            try {
                ContextCompat.startForegroundService(context, Intent(context, RecordService::class.java))
            } catch (e: Exception) {
                Log.w(TAG, "Couldn't start the recording service", e)
            }
        }

        fun stop(context: Context) {
            context.stopService(Intent(context, RecordService::class.java))
        }

        private fun makeChannel(context: Context) {
            if (Build.VERSION.SDK_INT < 26) return
            val nm = context.getSystemService(NotificationManager::class.java) ?: return
            if (nm.getNotificationChannel(CHANNEL) != null) return
            nm.createNotificationChannel(NotificationChannel(CHANNEL, "Track recording", NotificationManager.IMPORTANCE_LOW).apply {
                description = "Shows while Plenty Maps is recording a track"
                setShowBadge(false)
            })
        }
    }
}
