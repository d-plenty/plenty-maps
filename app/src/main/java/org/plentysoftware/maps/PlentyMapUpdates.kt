package org.plentysoftware.maps

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.BatteryManager
import app.organicmaps.R

/**
 * Updating your downloaded maps by themselves (off to start with): when the app opens and CoMaps has newer maps,
 * on Wi-Fi, or only on Wi-Fi while the phone charges. Never on mobile data, and at most twice a day.
 */
object PlentyMapUpdates {
    const val OFF = "off"
    const val WIFI = "wifi"
    const val WIFI_CHARGING = "wifi_charging"
    private const val KEY = "plenty_auto_update_maps"
    private const val LAST = "plenty_auto_update_last"
    private const val GAP = 12 * 60 * 60 * 1000L

    private fun prefs(c: Context) = c.getSharedPreferences("plenty_maps", Context.MODE_PRIVATE)

    fun mode(c: Context) = prefs(c).getString(KEY, OFF) ?: OFF
    fun setMode(c: Context, v: String) = prefs(c).edit().putString(KEY, v).apply()

    /** From the map's onResume. */
    @JvmStatic
    fun maybeUpdate(activity: Activity) {
        try {
            val mode = mode(activity)
            if (mode == OFF) return
            val now = System.currentTimeMillis()
            if (now - prefs(activity).getLong(LAST, 0) < GAP) return
            if (!onWifi(activity)) return
            if (mode == WIFI_CHARGING && !charging(activity)) return
            if (app.organicmaps.sdk.downloader.MapManager.nativeIsDownloading()) return
            val info = app.organicmaps.sdk.downloader.MapManager.nativeGetUpdateInfo(null) ?: return
            prefs(activity).edit().putLong(LAST, now).apply()
            if (info.filesCount <= 0) return
            app.organicmaps.downloader.MapManagerHelper.startUpdate(app.organicmaps.sdk.downloader.CountryItem.getRootId())
            android.widget.Toast.makeText(activity, activity.getString(R.string.pm_updating_maps, info.filesCount), android.widget.Toast.LENGTH_LONG).show()
        } catch (_: Throwable) {
        }
    }

    private fun onWifi(c: Context): Boolean {
        val cm = c.getSystemService(ConnectivityManager::class.java) ?: return false
        val caps = cm.getNetworkCapabilities(cm.activeNetwork) ?: return false
        return caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_NOT_METERED) && caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }

    private fun charging(c: Context): Boolean {
        val b = c.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED)) ?: return false
        val s = b.getIntExtra(BatteryManager.EXTRA_STATUS, -1)
        return s == BatteryManager.BATTERY_STATUS_CHARGING || s == BatteryManager.BATTERY_STATUS_FULL
    }
}
