package family.plenty.maps.engine

import android.util.Log
import app.organicmaps.sdk.Framework
import app.organicmaps.sdk.bookmarks.data.BookmarkManager
import app.organicmaps.sdk.bookmarks.data.BookmarkSharingResult
import app.organicmaps.sdk.bookmarks.data.DataChangedListener
import app.organicmaps.sdk.bookmarks.data.KmlFileType
import app.organicmaps.sdk.bookmarks.data.MapObject
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withTimeoutOrNull
import java.io.File
import kotlin.coroutines.resume

/**
 * Your lists, saved places and tracks, as the screens see them. Everything here lives in the CoMaps
 * engine's own files on this phone; this is just a tidy way in.
 */
object Saved {
    private const val TAG = "PlentySaved"

    data class ListInfo(val id: Long, val name: String, val places: Int, val tracks: Int, val visible: Boolean)
    data class SavedPlace(val id: Long, val listId: Long, val name: String, val kind: String, val address: String,
                          val lat: Double, val lon: Double)
    data class SavedTrack(val id: Long, val listId: Long, val name: String, val length: String,
                          val durationSeconds: Double, val ascent: Double, val descent: Double)

    private val _version = MutableStateFlow(0)
    /** Goes up whenever anything saved changes, so screens know to read again. */
    val version: StateFlow<Int> = _version.asStateFlow()

    private var attached = false
    private val bm get() = BookmarkManager.INSTANCE

    private val changed = DataChangedListener { bump() }
    private val loadingListener = object : BookmarkManager.BookmarksLoadingListener {
        override fun onBookmarksLoadingFinished() = bump()
        override fun onBookmarksFileImportSuccessful() { importResult?.invoke(true); importResult = null; bump() }
        override fun onBookmarksFileImportFailed() { importResult?.invoke(false); importResult = null; bump() }
    }
    private val sharing = BookmarkManager.BookmarksSharingListener { r ->
        val waiting = pendingExports.remove(r.categoriesIds.firstOrNull() ?: -1L) ?: pendingTrack.also { pendingTrack = null }
        waiting?.let { if (it.isActive) it.resume(r) }
    }
    private var pendingTrack: CancellableContinuation<BookmarkSharingResult>? = null
    private val pendingExports = mutableMapOf<Long, CancellableContinuation<BookmarkSharingResult>>()
    private var importResult: ((Boolean) -> Unit)? = null

    /** Call once the engine is ready. */
    fun attach() {
        if (attached || Engine.state.value != Engine.State.Ready) return
        bm.addCategoriesUpdatesListener(changed)
        bm.addLoadingListener(loadingListener)
        bm.addSharingListener(sharing)
        attached = true
        bump()
    }

    fun bump() { _version.value = _version.value + 1 }

    private val ready get() = Engine.state.value == Engine.State.Ready

    fun lists(): List<ListInfo> = if (!ready) emptyList() else try {
        bm.categories.map { c -> ListInfo(c.id, c.name, c.bookmarksCount, c.tracksCount, c.isVisible) }
    } catch (e: Exception) { Log.w(TAG, "Lists", e); emptyList() }

    fun list(id: Long): ListInfo? = lists().firstOrNull { it.id == id }

    fun places(listId: Long): List<SavedPlace> {
        if (!ready) return emptyList()
        val c = try { bm.getCategoryById(listId) } catch (e: Exception) { return emptyList() }
        return (0 until c.bookmarksCount).mapNotNull { i ->
            try {
                val id = bm.getBookmarkIdByPosition(listId, i)
                val b = bm.getBookmarkInfo(id) ?: return@mapNotNull null
                SavedPlace(id, listId, b.name ?: "", b.featureType ?: "", b.address ?: "", b.lat, b.lon)
            } catch (e: Exception) { null }
        }
    }

    fun tracks(listId: Long): List<SavedTrack> {
        if (!ready) return emptyList()
        val c = try { bm.getCategoryById(listId) } catch (e: Exception) { return emptyList() }
        return (0 until c.tracksCount).mapNotNull { i ->
            try {
                val id = bm.getTrackIdByPosition(listId, i)
                val t = bm.getTrack(id) ?: return@mapNotNull null
                val st = try { t.trackStatistics } catch (e: Exception) { null }
                SavedTrack(id, listId, t.name ?: "", t.length?.toString(Engine.context) ?: "",
                    st?.duration ?: 0.0, st?.ascent ?: 0.0, st?.descent ?: 0.0)
            } catch (e: Exception) { null }
        }
    }

    fun allPlaces(): List<SavedPlace> = lists().flatMap { places(it.id) }

    fun createList(name: String): Long {
        val id = bm.createCategory(uniqueName(name))
        bump(); return id
    }

    fun uniqueName(name: String): String {
        val base = name.trim().ifBlank { "My places" }
        if (!bm.isUsedCategoryName(base)) return base
        var n = 2
        while (bm.isUsedCategoryName("$base $n")) n++
        return "$base $n"
    }

    fun rename(id: Long, name: String) { if (name.isNotBlank()) bm.setCategoryName(id, name.trim()); bump() }
    fun delete(id: Long) { bm.deleteCategory(id); bump() }
    fun setVisible(id: Long, visible: Boolean) { bm.setVisibility(id, visible); bump() }
    fun showList(id: Long) { bm.setVisibility(id, true); bm.showBookmarkCategoryOnMap(id) }
    fun showPlace(id: Long) = bm.showBookmarkOnMap(id)
    fun deletePlace(id: Long) { bm.deleteBookmark(id); bump() }
    fun deleteTrack(id: Long) { bm.deleteTrack(id); bump() }
    fun renamePlace(id: Long, name: String) {
        if (name.isBlank()) return
        bm.setBookmarkParams(id, name.trim(), bm.getBookmarkColor(id), bm.getBookmarkDescription(id) ?: ""); bump()
    }
    fun renameTrack(id: Long, name: String) {
        if (name.isBlank()) return
        val t = bm.getTrack(id) ?: return
        bm.setTrackParams(id, name.trim(), t.color, bm.getTrackDescription(id) ?: ""); bump()
    }
    fun showTrack(id: Long) = Framework.nativeShowTrackRect(id)

    // ---- Notes, colours and elevation ----

    /** The colours a saved place can be, as ARGB, with the engine's index for each. */
    fun colours(): List<Pair<Int, Int>> = try {
        app.organicmaps.sdk.bookmarks.data.PredefinedColors.getAllPredefinedColors().map { it to app.organicmaps.sdk.bookmarks.data.PredefinedColors.getColor(it) }
    } catch (e: Throwable) { emptyList() }

    fun colourOf(placeId: Long): Int = try { bm.getBookmarkColor(placeId) } catch (e: Exception) { 0 }
    fun noteOf(placeId: Long): String = try { bm.getBookmarkDescription(placeId) } catch (e: Exception) { "" }

    /** Change a saved place's name, note and colour in one go. */
    fun editPlace(id: Long, name: String, note: String, colour: Int) {
        bm.setBookmarkParams(id, name.trim().ifBlank { "Saved place" }, colour, note.trim()); bump()
    }

    /** Give every place in a list the same colour. */
    fun recolourList(listId: Long, colour: Int) {
        places(listId).forEach { p -> bm.setBookmarkParams(p.id, p.name, colour, noteOf(p.id)) }
        bump()
    }

    data class Elevation(val points: List<Pair<Double, Int>>, val min: Int, val max: Int)

    /** Distance (m) and height (m) along a track, if it has heights. */
    fun elevation(trackId: Long): Elevation? = try {
        val pts = BookmarkManager.nativeGetTrackElevationInfo(trackId)?.points?.map { it.distance to it.altitude } ?: emptyList()
        if (pts.size < 2) null else Elevation(pts, pts.minOf { it.second }, pts.maxOf { it.second })
    } catch (e: Throwable) { null }
    fun movePlace(p: SavedPlace, toList: Long) { if (p.listId != toList) bm.changeBookmarkCategory(p.listId, toList, p.id); bump() }
    fun moveTrack(t: SavedTrack, toList: Long) { if (t.listId != toList) bm.changeTrackCategory(t.listId, toList, t.id); bump() }

    /**
     * Save the place whose card is open into [listId] (or a new "My places" list if there are none).
     * Returns the saved place's id, or null if the engine couldn't do it.
     */
    fun savePlace(p: MapObject, listId: Long?): Long? {
        val target = listId ?: lists().firstOrNull()?.id ?: createList("My places")
        val b = bm.addNewBookmark(p.lat, p.lon) ?: return null
        if (b.categoryId != target) bm.changeBookmarkCategory(b.categoryId, target, b.bookmarkId)
        bump()
        return b.bookmarkId
    }

    /** The id of the saved place a card is showing, if it's one of yours. */
    fun savedIdOf(p: MapObject): Long? = (p as? app.organicmaps.sdk.bookmarks.data.Bookmark)?.bookmarkId

    // ---- Files: export and import through the engine ----

    /** Write one list as KML (text) or GPX. Returns the file the engine made, or null. */
    suspend fun exportList(id: Long, type: KmlFileType): File? {
        val r = withTimeoutOrNull(60_000) {
            suspendCancellableCoroutine<BookmarkSharingResult> { cont ->
                pendingExports[id] = cont
                cont.invokeOnCancellation { pendingExports.remove(id) }
                bm.prepareCategoriesForSharing(longArrayOf(id), type)
            }
        } ?: return null
        if (r.code != BookmarkSharingResult.SUCCESS) {
            Log.w(TAG, "Export of $id failed: ${r.code} ${r.errorString}")
            return null
        }
        return File(r.sharingPath).takeIf { it.exists() }
    }

    /** Write one track as GPX. */
    suspend fun exportTrack(trackId: Long): File? {
        val r = withTimeoutOrNull(60_000) {
            suspendCancellableCoroutine<BookmarkSharingResult> { cont ->
                pendingTrack = cont
                cont.invokeOnCancellation { pendingTrack = null }
                bm.prepareTrackForSharing(trackId, KmlFileType.Gpx)
            }
        } ?: return null
        if (r.code != BookmarkSharingResult.SUCCESS) return null
        return File(r.sharingPath).takeIf { it.exists() }
    }

    /** True while the engine is still reading your lists from storage. */
    val loading: Boolean get() = try { bm.isAsyncBookmarksLoadingInProgress } catch (e: Exception) { false }

    /** Load a KML, KMZ or GPX file into your lists. [done] is told whether it worked. */
    fun importFile(file: File, done: (Boolean) -> Unit) {
        importResult = done
        bm.loadBookmarksFile(file.absolutePath, true) // the engine deletes the copy afterwards
    }
}
