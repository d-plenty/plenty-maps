package family.plenty.maps

import android.content.Context
import android.os.Handler
import android.os.Looper
import app.organicmaps.sdk.bookmarks.data.BookmarkManager
import family.plenty.connect.Connect
import family.plenty.connect.ConnectPull
import family.plenty.connect.ConnectPush
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.doubleOrNull
import kotlinx.serialization.json.intOrNull
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.put
import java.security.MessageDigest
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean

/**
 * Saved places with Plenty Connect, like the other Plenty apps: every place in your lists goes to your
 * household server (backed up, and on its web page), private to you unless you share a list with the household
 * (Settings › Plenty Connect › Share lists). Lists others share with you show up here as "… · Household" lists,
 * kept up to date from the server; change them on the phone they belong to.
 */
object PlentyMapsSync {
    const val PLACES = "places"
    private const val EVERY = 15 * 60 * 1000L
    private const val PREFS = "plenty_maps_sync"
    private const val SHARED = "shared_lists"
    private const val HOUSEHOLD = " · Household"
    private val running = AtomicBoolean(false)
    private val main = Handler(Looper.getMainLooper())

    private fun prefs(c: Context) = c.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    /** Your lists you share with the household (by name). */
    fun shared(c: Context): Set<String> = prefs(c).getStringSet(SHARED, emptySet())!!

    fun setShared(c: Context, list: String, on: Boolean) {
        val now = shared(c).toMutableSet()
        if (on) now.add(list) else now.remove(list)
        prefs(c).edit().putStringSet(SHARED, now).apply()
    }

    /** Lists here that only show someone else's places. */
    fun isMirror(name: String) = name.endsWith(HOUSEHOLD)

    /** Runs [block] on the main thread (where the map engine expects its calls) and waits for it. */
    private fun <T> onMain(block: () -> T): T? {
        if (Looper.myLooper() == Looper.getMainLooper()) return block()
        val latch = CountDownLatch(1)
        var out: T? = null
        main.post {
            try {
                out = block()
            } finally {
                latch.countDown()
            }
        }
        latch.await(30, TimeUnit.SECONDS)
        return out
    }

    private fun idOf(list: String, lat: Double, lon: Double, name: String): String {
        val key = "$list\n${"%.6f".format(lat)}\n${"%.6f".format(lon)}\n$name"
        return MessageDigest.getInstance("SHA-256").digest(key.toByteArray()).take(12).joinToString("") { "%02x".format(it) }
    }

    fun maybeSync(context: Context, force: Boolean = false, done: ((String?) -> Unit)? = null) {
        val app = context.applicationContext
        val client = Connect.client(app)
        if (!client.isJoined || (!force && System.currentTimeMillis() - Connect.lastSync(app) < EVERY) || !running.compareAndSet(false, true)) {
            done?.invoke(null)
            return
        }
        Thread {
            val problem = try {
                if (Connect.sends(app, PLACES)) {
                    push(app, client)
                    pull(app, client)
                }
                Connect.setLastSync(app, System.currentTimeMillis())
                null
            } catch (e: Exception) {
                e.message ?: e.javaClass.simpleName
            } finally {
                running.set(false)
            }
            Connect.setLastProblem(app, problem)
            done?.invoke(problem)
        }.start()
    }

    private class Saved(val list: String, val name: String, val lat: Double, val lon: Double, val notes: String, val color: Int)

    private fun push(app: Context, client: family.plenty.connect.ConnectClient) {
        val places = onMain {
            val bm = BookmarkManager.INSTANCE
            val out = ArrayList<Saved>()
            for (cat in bm.categories) {
                if (isMirror(cat.name)) continue
                for (pos in 0 until cat.bookmarksCount) {
                    val id = bm.getBookmarkIdByPosition(cat.id, pos)
                    val info = bm.getBookmarkInfo(id) ?: continue
                    out.add(Saved(cat.name, info.name, info.lat, info.lon, bm.getBookmarkDescription(id), bm.getBookmarkColor(id)))
                }
            }
            out
        } ?: return
        val shared = shared(app)
        val records = places.associate { p ->
            idOf(p.list, p.lat, p.lon, p.name) to buildJsonObject {
                put("name", p.name)
                put("list", p.list)
                put("lat", p.lat)
                put("lon", p.lon)
                put("notes", p.notes)
                put("color", p.color)
            }
        }
        val listOf = records.mapValues { it.value["list"]?.jsonPrimitive?.contentOrNull ?: "" }
        ConnectPush(app, client).push(PLACES, records) { local -> if (listOf[local] in shared) "household:view" else "private" }
    }

    private fun pull(app: Context, client: family.plenty.connect.ConnectClient) {
        val me = client.personId
        ConnectPull(app, client, "maps_places").pull(listOf(PLACES)) { changes ->
            val mine = changes.filter { it.owner != me }
            if (mine.isEmpty()) return@pull
            onMain {
                val bm = BookmarkManager.INSTANCE
                for (ch in mine) {
                    val d: JsonObject? = ch.data
                    val visible = ch.share.startsWith("household") || ch.share.startsWith("people:")
                    // find what this record put here before (by its place), to change or remove it
                    val known = prefs(app).getString("rec.${ch.id}", null)?.split("\n")
                    if (known != null && known.size == 4) {
                        removeMirror(known[0], known[1], known[2].toDoubleOrNull() ?: 0.0, known[3].toDoubleOrNull() ?: 0.0)
                        prefs(app).edit().remove("rec.${ch.id}").apply()
                    }
                    if (ch.deleted || d == null || !visible) continue
                    val name = d["name"]?.jsonPrimitive?.contentOrNull.orEmpty().take(300)
                    val list = (d["list"]?.jsonPrimitive?.contentOrNull ?: "Places").take(80) + HOUSEHOLD
                    val lat = d["lat"]?.jsonPrimitive?.doubleOrNull ?: continue
                    val lon = d["lon"]?.jsonPrimitive?.doubleOrNull ?: continue
                    if (lat !in -90.0..90.0 || lon !in -180.0..180.0) continue
                    val catId = bm.categories.firstOrNull { it.name == list }?.id ?: bm.createCategory(list)
                    val b = bm.addNewBookmark(lat, lon) ?: continue
                    bm.setBookmarkParams(b.bookmarkId, name, d["color"]?.jsonPrimitive?.intOrNull ?: 0, d["notes"]?.jsonPrimitive?.contentOrNull.orEmpty().take(5000))
                    if (b.categoryId != catId) bm.changeBookmarkCategory(b.categoryId, catId, b.bookmarkId)
                    prefs(app).edit().putString("rec.${ch.id}", "$list\n$name\n$lat\n$lon").apply()
                }
            }
        }
    }

    private fun removeMirror(list: String, name: String, lat: Double, lon: Double) {
        val bm = BookmarkManager.INSTANCE
        val cat = bm.categories.firstOrNull { it.name == list } ?: return
        for (pos in 0 until cat.bookmarksCount) {
            val id = bm.getBookmarkIdByPosition(cat.id, pos)
            val info = bm.getBookmarkInfo(id) ?: continue
            if (info.name == name && kotlin.math.abs(info.lat - lat) < 1e-6 && kotlin.math.abs(info.lon - lon) < 1e-6) {
                bm.deleteBookmark(id)
                break
            }
        }
        if (bm.getCategoryById(cat.id)?.bookmarksCount == 0) bm.deleteCategory(cat.id)
    }

    /** After leaving the server: the household lists go from this phone. */
    fun forget(context: Context) {
        onMain {
            val bm = BookmarkManager.INSTANCE
            bm.categories.filter { isMirror(it.name) }.forEach { bm.deleteCategory(it.id) }
        }
        val p = prefs(context)
        p.edit().apply { p.all.keys.filter { it.startsWith("rec.") }.forEach { remove(it) } }.apply()
        ConnectPull(context, Connect.client(context), "maps_places").reset()
    }
}
