package family.plenty.maps

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import app.organicmaps.MwmActivity
import app.organicmaps.MwmApplication
import app.organicmaps.R
import app.organicmaps.sdk.Framework
import app.organicmaps.sdk.bookmarks.data.BookmarkManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder

/**
 * Home and Work: two places of your own, shown as big buttons at the top of Saved. Tap one to get directions
 * there; hold it to change it. Kept on this phone only (with your other settings).
 */
object PlentyPlaces {
    const val HOME = "home"
    const val WORK = "work"

    /** Opening the map with these makes directions to that place (see MwmActivity.processIntent). */
    const val EXTRA_ROUTE_LAT = "plenty_route_lat"
    const val EXTRA_ROUTE_LON = "plenty_route_lon"
    const val EXTRA_ROUTE_NAME = "plenty_route_name"

    data class Place(val lat: Double, val lon: Double, val name: String) {
        fun encode() = "$lat,$lon,$name"

        companion object {
            /** "lat,lon,name", the same as Plenty Maps 0.2 saved them. */
            fun decode(s: String?): Place? {
                val parts = (s ?: return null).split(",", limit = 3)
                if (parts.size < 2) return null
                val lat = parts[0].trim().toDoubleOrNull() ?: return null
                val lon = parts[1].trim().toDoubleOrNull() ?: return null
                if (lat !in -90.0..90.0 || lon !in -180.0..180.0) return null
                return Place(lat, lon, parts.getOrElse(2) { "" }.trim())
            }
        }
    }

    private fun prefs(c: Context) = c.getSharedPreferences("plenty_places", Context.MODE_PRIVATE)

    fun get(c: Context, which: String): Place? = Place.decode(prefs(c).getString(which, null))

    fun set(c: Context, which: String, place: Place?) {
        if (place == null) prefs(c).edit().remove(which).apply()
        else prefs(c).edit().putString(which, place.encode()).apply()
    }

    private fun title(c: Context, which: String) = c.getString(if (which == HOME) R.string.plenty_home else R.string.plenty_work)

    /** Fills in the Home and Work buttons inside [root] (the Saved screen). */
    fun bind(activity: Activity, root: View) {
        for ((which, id) in listOf(HOME to R.id.plenty_home, WORK to R.id.plenty_work)) {
            val card = root.findViewById<View>(id) ?: continue
            val place = get(activity, which)
            card.findViewById<ImageView>(R.id.plenty_place_icon)
                .setImageResource(if (which == HOME) org.fossify.commons.R.drawable.plenty_ic_home else R.drawable.plenty_ic_work)
            card.findViewById<TextView>(R.id.plenty_place_title).text = title(activity, which)
            card.findViewById<TextView>(R.id.plenty_place_subtitle).text =
                place?.name?.takeIf { it.isNotBlank() && it != title(activity, which) } ?: activity.getString(
                    if (place == null) R.string.plenty_place_tap_to_set else R.string.plenty_place_directions
                )
            card.contentDescription = title(activity, which)
            card.setOnClickListener {
                val p = get(activity, which)
                if (p == null) choose(activity, which) { bind(activity, root) } else directions(activity, p, title(activity, which))
            }
            card.setOnLongClickListener {
                choose(activity, which) { bind(activity, root) }
                true
            }
        }
    }

    /** Directions from where you are to [place], on the map. */
    fun directions(activity: Activity, place: Place, fallbackName: String) {
        activity.startActivity(
            Intent(activity, MwmActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
                .putExtra(EXTRA_ROUTE_LAT, place.lat)
                .putExtra(EXTRA_ROUTE_LON, place.lon)
                .putExtra(EXTRA_ROUTE_NAME, place.name.ifBlank { fallbackName })
        )
    }

    /** Sets (or changes, or clears) Home or Work: where you are, where the map is, or one of your saved places. */
    fun choose(activity: Activity, which: String, done: () -> Unit) {
        val name = title(activity, which)
        val options = arrayListOf(
            activity.getString(R.string.plenty_place_here),
            activity.getString(R.string.plenty_place_map_centre),
            activity.getString(R.string.plenty_place_saved),
        )
        val isSet = get(activity, which) != null
        if (isSet) options.add(activity.getString(R.string.plenty_place_clear, name))
        MaterialAlertDialogBuilder(activity)
            .setTitle(activity.getString(R.string.plenty_place_set, name))
            .setItems(options.toTypedArray()) { _, i ->
                when (i) {
                    0 -> {
                        val me = MwmApplication.from(activity).locationHelper.myPosition
                        if (me == null) Toast.makeText(activity, R.string.plenty_place_no_location, Toast.LENGTH_LONG).show()
                        else {
                            set(activity, which, Place(me.lat, me.lon, name))
                            done()
                        }
                    }
                    1 -> {
                        val c = Framework.nativeGetScreenRectCenter()
                        set(activity, which, Place(c[0], c[1], name))
                        done()
                    }
                    2 -> pickSaved(activity, which, done)
                    else -> {
                        set(activity, which, null)
                        done()
                    }
                }
            }
            .setNegativeButton(android.R.string.cancel, null)
            .show()
    }

    private fun pickSaved(activity: Activity, which: String, done: () -> Unit) {
        val bm = BookmarkManager.INSTANCE
        val found = ArrayList<Place>()
        for (cat in bm.categories) {
            for (pos in 0 until cat.bookmarksCount) {
                val id = bm.getBookmarkIdByPosition(cat.id, pos)
                val info = bm.getBookmarkInfo(id) ?: continue
                found.add(Place(info.lat, info.lon, info.name))
                if (found.size >= 500) break
            }
        }
        if (found.isEmpty()) {
            Toast.makeText(activity, R.string.plenty_place_none_saved, Toast.LENGTH_LONG).show()
            return
        }
        found.sortBy { it.name.lowercase() }
        MaterialAlertDialogBuilder(activity)
            .setTitle(activity.getString(R.string.plenty_place_set, title(activity, which)))
            .setItems(found.map { it.name.ifBlank { "${"%.4f".format(it.lat)}, ${"%.4f".format(it.lon)}" } }.toTypedArray()) { _, i ->
                set(activity, which, found[i])
                done()
            }
            .setNegativeButton(android.R.string.cancel, null)
            .show()
    }
}
