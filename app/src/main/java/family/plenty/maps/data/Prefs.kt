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
import kotlinx.coroutines.flow.first

private val Context.store: DataStore<Preferences> by preferencesDataStore(name = "plenty")

/** Plenty Maps' own settings, kept on the device. Engine settings (voice, routing) stay in the engine. */
class Prefs(private val context: Context) {
    sealed class Key<T>(val key: Preferences.Key<T>, val default: T)
    object SetupDone : Key<Boolean>(booleanPreferencesKey("setup_done"), false)
    object Accent : Key<String>(stringPreferencesKey("accent"), "Plenty")
    object Theme : Key<String>(stringPreferencesKey("theme"), "system") // system | light | dark
    /** Pure black backgrounds in dark mode (saves battery on OLED screens). */
    object TrueBlack : Key<Boolean>(booleanPreferencesKey("true_black"), false)
    object MapStyle : Key<String>(stringPreferencesKey("map_style"), "plenty") // plenty | classic | contrast | outdoors
    object UpdateCheck : Key<String>(stringPreferencesKey("update_check"), "weekly") // weekly | daily | never
    object UpdateMode : Key<String>(stringPreferencesKey("update_mode"), "notify") // notify | wifi | wifi_charging
    object NotifyMaps : Key<Boolean>(booleanPreferencesKey("notify_maps"), true)
    object NotifyApp : Key<Boolean>(booleanPreferencesKey("notify_app"), false) // off by default: it asks GitHub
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
    /** A dark map while navigating after sunset. */
    object NightNavigation : Key<Boolean>(booleanPreferencesKey("night_navigation"), true)
    object SpeedCams : Key<String>(stringPreferencesKey("speed_cams"), "auto") // auto | always | never
    /** Places whose card you opened, newest first, one Place per line. Only kept if Keep recent places is on. */
    object RecentPlaces : Key<String>(stringPreferencesKey("recent_places"), "")
    /** Backups: a folder picked with the system picker (a content:// tree), how often, how many to keep. */
    object BackupFolder : Key<String>(stringPreferencesKey("backup_folder"), "")
    object BackupEvery : Key<String>(stringPreferencesKey("backup_every"), "off") // off | daily | weekly
    object BackupKeep : Key<String>(stringPreferencesKey("backup_keep"), "5")
    object LastBackup : Key<String>(stringPreferencesKey("last_backup"), "")
    /** Sync: this phone's id and name, the devices it's paired with (JSON), and folder sync. */
    object DeviceId : Key<String>(stringPreferencesKey("device_id"), "")
    object DeviceName : Key<String>(stringPreferencesKey("device_name"), "")
    object Peers : Key<String>(stringPreferencesKey("peers"), "[]")
    object SyncRecords : Key<String>(stringPreferencesKey("sync_records"), "{}")
    object FolderSyncKind : Key<String>(stringPreferencesKey("folder_sync_kind"), "off") // off | folder | webdav
    object FolderSyncUri : Key<String>(stringPreferencesKey("folder_sync_uri"), "")
    object WebDavUrl : Key<String>(stringPreferencesKey("webdav_url"), "")
    object WebDavUser : Key<String>(stringPreferencesKey("webdav_user"), "")
    object WebDavPassword : Key<String>(stringPreferencesKey("webdav_password"), "")
    object LastFolderSync : Key<String>(stringPreferencesKey("last_folder_sync"), "")
    /** How each list looks and is sorted in Saved: JSON {listId: {"colour": n, "icon": "name", "sort": "name"}}. */
    object ListStyles : Key<String>(stringPreferencesKey("list_styles"), "{}")
    /** Maps whose download was paused (or is waiting for Wi-Fi), comma-separated ids. */
    object PausedDownloads : Key<String>(stringPreferencesKey("paused_downloads"), "")
    /** Your own map server, or empty for CoMaps' servers. */
    object MapServer : Key<String>(stringPreferencesKey("map_server"), "")
    /** Light, dark, or follow the app's theme. */
    object MapLook : Key<String>(stringPreferencesKey("map_look"), "auto") // auto | light | dark

    fun <T> flow(k: Key<T>): Flow<T> = context.store.data.map { it[k.key] ?: k.default }

    suspend fun <T> set(k: Key<T>, value: T) {
        context.store.edit { it[k.key] = value }
    }

    /** Remember a place you looked at (keeps the last 12, no repeats). */
    suspend fun addRecent(p: Place) {
        if (!flowOnce(KeepRecents)) return
        context.store.edit { st ->
            val old = (st[RecentPlaces.key] ?: "").lines().filter { it.isNotBlank() }
                .filter { line -> Place.decode(line)?.let { it.name != p.name || kotlin.math.abs(it.lat - p.lat) > 1e-5 } ?: false }
            st[RecentPlaces.key] = (listOf(p.encode()) + old).take(12).joinToString("\n")
        }
    }

    /** Forget every setting (used by Delete everything). */
    suspend fun clearAll() { context.store.edit { it.clear() } }

    /** Read a setting once (for code that isn't on screen). */
    suspend fun <T> flowOnce(k: Key<T>): T = flow(k).first()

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
        /** The recently viewed places stored in [RecentPlaces]. */
        fun recents(text: String): List<Place> = text.lines().mapNotNull { Place.decode(it) }

        @Volatile private var instance: Prefs? = null
        fun get(context: Context): Prefs = instance ?: synchronized(this) {
            instance ?: Prefs(context.applicationContext).also { instance = it }
        }
    }
}
