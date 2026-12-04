package org.plentysoftware.maps

import androidx.annotation.Keep
import androidx.annotation.MainThread

/**
 * Adding a saved place without a place page open. CoMaps' own BookmarkManager.addNewBookmark only works on the place
 * page's selection: with none open it adds nothing, and with one open it would take that place's details. Plenty
 * adds places for lists shared with you, your own coming back, and the recycle bin, so it has its own call in the
 * engine (tools/plenty/apply_engine.py adds it at build time).
 */
@Keep
object PlentyBookmarks {
    /**
     * Adds a place to the list [catId] at [lat], [lon], with its name, colour (BookmarkManager's colour number) and
     * notes. Main thread, with the engine up. Returns the new place's id, or null if the list isn't there.
     */
    @MainThread
    fun add(catId: Long, lat: Double, lon: Double, name: String, color: Int, notes: String): Long? {
        val id = nativeAddBookmark(catId, lat, lon, name, color, notes)
        return id.takeIf { it >= 0 }
    }

    @JvmStatic
    @Keep
    private external fun nativeAddBookmark(catId: Long, lat: Double, lon: Double, name: String, color: Int, descr: String): Long
}
