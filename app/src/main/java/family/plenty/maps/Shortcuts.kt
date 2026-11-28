package family.plenty.maps

import android.content.Context
import android.content.Intent
import androidx.core.content.pm.ShortcutInfoCompat
import androidx.core.content.pm.ShortcutManagerCompat
import androidx.core.graphics.drawable.IconCompat

/** The shortcuts you get by long-pressing the app icon. */
object Shortcuts {
    fun publish(context: Context) {
        fun make(id: String, label: String, icon: Int, action: String) = ShortcutInfoCompat.Builder(context, id)
            .setShortLabel(label)
            .setIcon(IconCompat.createWithResource(context, icon))
            .setIntent(Intent(context, MainActivity::class.java).setAction(action))
            .build()
        val list = listOf(
            make("search", "Search", R.drawable.ic_shortcut_search, MainActivity.ACTION_SEARCH),
            make("home", "Directions home", R.drawable.ic_shortcut_home, MainActivity.ACTION_DIRECTIONS_HOME),
            make("work", "Directions to work", R.drawable.ic_shortcut_work, MainActivity.ACTION_DIRECTIONS_WORK),
            make("record", "Record a track", R.drawable.ic_shortcut_record, MainActivity.ACTION_RECORD),
        )
        try {
            ShortcutManagerCompat.setDynamicShortcuts(context, list)
        } catch (e: Exception) {
            android.util.Log.w("PlentyShortcuts", "Couldn't add shortcuts", e)
        }
    }
}
