package org.plentysoftware.maps

import android.app.Activity
import android.content.Context
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.provider.ContactsContract
import android.widget.Toast
import app.organicmaps.MwmActivity
import app.organicmaps.R
import app.organicmaps.sdk.bookmarks.data.BookmarkManager
import org.plentysoftware.ui.PlentyDialogs
import org.plentysoftware.ui.ask

/**
 * After you look up a contact's address in search and pick the place it finds, Plenty Maps offers to keep it in
 * one of your lists (named after the person), so it's there next time. Nothing is made unless you say so, and it
 * goes in a list you choose (or a new one you name).
 */
object PlentyContactSave {
    /** The contact whose address is in the search box, while it's there. */
    private var looking: Looking? = null

    /** A place found from a contact's address, waiting for the map to come back to offer saving it. */
    private var pending: Found? = null

    private data class Looking(val person: String, val address: String)
    private data class Found(val person: String, val address: String, val lat: Double, val lon: Double)

    /** The contact's name for a picked address, from the same picker result. Null if it can't be read. */
    @JvmStatic
    fun contactName(context: Context, uri: Uri?): String? = try {
        if (uri == null) null
        else context.contentResolver.query(uri, arrayOf(ContactsContract.CommonDataKinds.StructuredPostal.DISPLAY_NAME), null, null, null)?.use { c ->
            if (c.moveToFirst()) c.getString(0)?.trim()?.takeIf { it.isNotEmpty() } else null
        }
    } catch (_: Exception) {
        null
    }

    /** Search was filled in with [address], [person]'s address from Contacts. */
    @JvmStatic
    fun lookingUp(person: String?, address: String?) {
        looking = if (person.isNullOrBlank() || address.isNullOrBlank()) null else Looking(person, address.trim())
    }

    /**
     * A search result was picked for [query]. If the query is still the contact's address, the map offers to save
     * the place once it's showing it (straight away when search is on the map's own screen).
     */
    @JvmStatic
    fun resultPicked(activity: Activity, query: String?, lat: Double, lon: Double) {
        val l = looking ?: return
        looking = null
        if (query?.trim() != l.address) return
        pending = Found(l.person, l.address, lat, lon)
        if (activity is MwmActivity) showPending(activity)
    }

    /** Called when the map comes back: offers to save a contact's place, if one is waiting. */
    @JvmStatic
    fun showPending(activity: Activity) {
        val p = pending ?: return
        pending = null
        // Once the place card is up, so the question is about the place you can see
        Handler(Looper.getMainLooper()).postDelayed({
            if (!activity.isFinishing && !activity.isDestroyed) offer(activity, p)
        }, 700)
    }

    private fun offer(activity: Activity, p: Found) {
        MapsDialogs.message(
            activity, activity.getString(R.string.pm_contact_save_title, p.person), activity.getString(R.string.pm_contact_save_body),
            activity.getString(R.string.pm_contact_save_yes), { pickList(activity, p) },
            no = activity.getString(R.string.pm_contact_save_no),
        )
    }

    private fun pickList(activity: Activity, p: Found) {
        if (!PlentyEngine.placesReady()) {
            Toast.makeText(activity, R.string.pm_engine_not_ready, Toast.LENGTH_LONG).show()
            return
        }
        val lists = BookmarkManager.INSTANCE.categories.filterNot { PlentyMapsSync.isMirror(activity, it.name) }
        val names = lists.map { it.name } + activity.getString(R.string.pm_contact_new_list)
        MapsDialogs.list(activity, activity.getString(R.string.pm_contact_pick_list), names) { i ->
            if (i < lists.size) save(activity, p, lists[i].id, lists[i].name)
            else PlentyDialogs.ask(activity, activity.getString(R.string.pm_contact_new_list), activity.getString(R.string.pm_contact_new_list_hint)) { name ->
                val id = try { BookmarkManager.INSTANCE.createCategory(name) } catch (_: Throwable) { -1L }
                if (id >= 0) save(activity, p, id, name)
            }
        }
    }

    private fun save(activity: Activity, p: Found, listId: Long, listName: String) {
        val added = try {
            PlentyBookmarks.add(listId, p.lat, p.lon, p.person, 0, p.address)
        } catch (_: Throwable) {
            null
        }
        if (added == null) {
            Toast.makeText(activity, R.string.pm_engine_not_ready, Toast.LENGTH_LONG).show()
            return
        }
        Toast.makeText(activity, activity.getString(R.string.pm_contact_saved, listName), Toast.LENGTH_SHORT).show()
        PlentyMapsSync.maybeSync(activity, force = true)
    }
}
