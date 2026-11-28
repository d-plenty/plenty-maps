package family.plenty.maps.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.store: DataStore<Preferences> by preferencesDataStore(name = "plenty")

/** Plenty Maps' own settings, kept on the device. Engine settings (voice, routing) stay in the engine. */
class Prefs(private val context: Context) {
    sealed class Key<T>(val key: Preferences.Key<T>, val default: T)
    object SetupDone : Key<Boolean>(booleanPreferencesKey("setup_done"), false)
    object Accent : Key<String>(stringPreferencesKey("accent"), "Plenty")
    object Theme : Key<String>(stringPreferencesKey("theme"), "system") // system | light | dark
    object MapStyle : Key<String>(stringPreferencesKey("map_style"), "plenty") // plenty | classic | contrast | outdoors
    object UpdateCheck : Key<String>(stringPreferencesKey("update_check"), "weekly") // weekly | daily | never
    object UpdateMode : Key<String>(stringPreferencesKey("update_mode"), "notify") // notify | wifi | wifi_charging
    object NotifyMaps : Key<Boolean>(booleanPreferencesKey("notify_maps"), true)
    object NotifyApp : Key<Boolean>(booleanPreferencesKey("notify_app"), true)
    object NotifySync : Key<Boolean>(booleanPreferencesKey("notify_sync"), false)
    object KeepSearchHistory : Key<Boolean>(booleanPreferencesKey("keep_search_history"), true)
    object KeepRecents : Key<Boolean>(booleanPreferencesKey("keep_recents"), true)
    object AutoSync : Key<Boolean>(booleanPreferencesKey("auto_sync"), true)
    object WallpaperColours : Key<Boolean>(booleanPreferencesKey("wallpaper_colours"), false)
    object ReduceMotion : Key<Boolean>(booleanPreferencesKey("reduce_motion"), false)
    object BigButtons : Key<Boolean>(booleanPreferencesKey("big_buttons"), false)
    object VibrateTurns : Key<Boolean>(booleanPreferencesKey("vibrate_turns"), true)
    object BackgroundChecks : Key<Boolean>(booleanPreferencesKey("background_checks"), true)
    /** Saved as "lat,lon,name"; empty when not set. */
    object HomePlace : Key<String>(stringPreferencesKey("home_place"), "")
    object WorkPlace : Key<String>(stringPreferencesKey("work_place"), "")
    /** Where you left the car, saved from the "You've arrived" card. Same format as Home and Work. */
    object ParkedCar : Key<String>(stringPreferencesKey("parked_car"), "")
    /** Turn your speed red when you go over the limit. */
    object SpeedWarning : Key<Boolean>(booleanPreferencesKey("speed_warning"), true)
    object SpeedCams : Key<String>(stringPreferencesKey("speed_cams"), "auto") // auto | always | never

    fun <T> flow(k: Key<T>): Flow<T> = context.store.data.map { it[k.key] ?: k.default }

    suspend fun <T> set(k: Key<T>, value: T) {
        context.store.edit { it[k.key] = value }
    }

    /** Home or Work, read back from its saved text. */
    data class Place(val lat: Double, val lon: Double, val name: String) {
        fun encode() = "$lat,$lon,$name"
        companion object {
            fun decode(s: String): Place? {
                val parts = s.split(",", limit = 3)
                if (parts.size < 2) return null
                val lat = parts[0].toDoubleOrNull() ?: return null
                val lon = parts[1].toDoubleOrNull() ?: return null
                return Place(lat, lon, parts.getOrElse(2) { "" })
            }
        }
    }

    companion object {
        @Volatile private var instance: Prefs? = null
        fun get(context: Context): Prefs = instance ?: synchronized(this) {
            instance ?: Prefs(context.applicationContext).also { instance = it }
        }
    }
}
