package family.plenty.maps.sync

import android.content.Context
import android.util.Log
import app.organicmaps.sdk.bookmarks.data.KmlFileType
import family.plenty.maps.data.Prefs
import family.plenty.maps.engine.Saved
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File
import java.security.MessageDigest
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream
import kotlin.coroutines.resume

/**
 * A snapshot of everything one device has saved, and how two snapshots are merged.
 *
 * Each list is compared with what it looked like at the last sync with that device:
 * - changed only on the other device: theirs replaces ours
 * - changed only here: ours stays (they'll take ours)
 * - changed on both: we keep ours and add theirs as "Name (from Their phone)"
 * - new on the other device: added here
 * - deleted on the other device and unchanged here: deleted here too
 */
object Snapshot {
    private const val TAG = "PlentySnapshot"

    data class ListData(val name: String, val hash: String, val kml: ByteArray)
    data class Data(val deviceId: String, val deviceName: String, val lists: List<ListData>, val places: Map<String, String>)

    private fun sha(b: ByteArray) = MessageDigest.getInstance("SHA-256").digest(b).joinToString("") { "%02x".format(it) }

    /** Lines that change on every export even when nothing did. */
    private fun normalised(kml: ByteArray): ByteArray =
        String(kml).lines().filterNot { it.contains("<mwm:lastModified>") || it.contains("<TimeStamp>") && it.contains("lastModified") }
            .joinToString("\n").toByteArray()

    /** Make this phone's snapshot. Call on the main thread. */
    suspend fun mine(context: Context): Data {
        val prefs = Prefs.get(context)
        val lists = Saved.lists().mapNotNull { l ->
            val f = Saved.exportList(l.id, KmlFileType.Text) ?: return@mapNotNull null
            val bytes = withContext(Dispatchers.IO) { f.readBytes() }
            ListData(l.name, sha(normalised(bytes)), bytes)
        }
        val places = mapOf(
            "home" to prefs.flowOnce(Prefs.HomePlace),
            "work" to prefs.flowOnce(Prefs.WorkPlace),
            "parked" to prefs.flowOnce(Prefs.ParkedCar),
        )
        return Data(Identity.id(context), Identity.name(context), lists, places)
    }

    fun pack(d: Data): ByteArray {
        val out = ByteArrayOutputStream()
        ZipOutputStream(out).use { z ->
            val manifest = JSONObject().put("kind", "plenty-maps-sync").put("v", 1).put("id", d.deviceId).put("name", d.deviceName)
            val arr = JSONArray()
            d.lists.forEachIndexed { i, l ->
                arr.put(JSONObject().put("name", l.name).put("hash", l.hash).put("file", "lists/$i.kml"))
                z.putNextEntry(ZipEntry("lists/$i.kml")); z.write(l.kml); z.closeEntry()
            }
            manifest.put("lists", arr)
            manifest.put("places", JSONObject(d.places))
            z.putNextEntry(ZipEntry("manifest.json")); z.write(manifest.toString().toByteArray()); z.closeEntry()
        }
        return out.toByteArray()
    }

    fun unpack(bytes: ByteArray): Data {
        val files = mutableMapOf<String, ByteArray>()
        ZipInputStream(ByteArrayInputStream(bytes)).use { z ->
            var e = z.nextEntry; var total = 0L
            while (e != null) {
                if (!e.isDirectory) { val b = z.readBytes(); total += b.size; require(total < 200L * 1024 * 1024); files[e.name] = b }
                e = z.nextEntry
            }
        }
        val m = JSONObject(String(files["manifest.json"] ?: error("Not a Plenty Maps sync file")))
        require(m.optString("kind") == "plenty-maps-sync")
        val lists = m.optJSONArray("lists") ?: JSONArray()
        val places = m.optJSONObject("places") ?: JSONObject()
        return Data(
            m.getString("id"), m.optString("name", "Another device"),
            (0 until lists.length()).mapNotNull { i ->
                val o = lists.getJSONObject(i)
                files[o.getString("file")]?.let { ListData(o.getString("name"), o.getString("hash"), it) }
            },
            places.keys().asSequence().associateWith { places.optString(it) },
        )
    }

    /** What we remember about the last sync with one device: list name → (our hash, their hash). */
    private suspend fun records(context: Context): JSONObject =
        runCatching { JSONObject(Prefs.get(context).flowOnce(Prefs.SyncRecords)) }.getOrDefault(JSONObject())

    /**
     * Merge [theirs] into this phone. Call on the main thread. Returns a short summary.
     * [mineBefore] is this phone's snapshot taken just before.
     */
    suspend fun merge(context: Context, mineBefore: Data, theirs: Data): String {
        val all = records(context)
        val rec = all.optJSONObject(theirs.deviceId) ?: JSONObject()
        val mineByName = mineBefore.lists.associateBy { it.name }
        val theirsByName = theirs.lists.associateBy { it.name }
        var added = 0; var updated = 0; var removed = 0; var both = 0
        val work = File(context.cacheDir, "sync-in").apply { deleteRecursively(); mkdirs() }

        for (t in theirs.lists) {
            val mine = mineByName[t.name]
            val last = rec.optJSONObject(t.name)
            val theyChanged = last == null || last.optString("theirs") != t.hash
            val weChanged = mine != null && (last == null || last.optString("mine") != mine.hash)
            when {
                mine == null && last != null && last.optString("theirs") == t.hash -> Unit // we deleted it; they'll delete it too
                mine == null -> { if (import(work, t.kml, null)) added++ }
                mine.hash == t.hash -> Unit
                theyChanged && !weChanged -> { if (replace(work, t)) updated++ }
                theyChanged && weChanged -> { if (import(work, t.kml, "${t.name} (from ${theirs.deviceName})")) both++ }
                else -> Unit // only we changed it: they'll take ours
            }
        }
        // Lists they had last time but have deleted since, which we haven't touched.
        for (name in rec.keys().asSequence().toList()) {
            if (theirsByName.containsKey(name)) continue
            val mine = mineByName[name] ?: continue
            if (rec.getJSONObject(name).optString("mine") == mine.hash) {
                Saved.lists().firstOrNull { it.name == name }?.let { Saved.delete(it.id); removed++ }
            }
        }
        // Home, Work and parked car: fill in what we don't have.
        val prefs = Prefs.get(context)
        mapOf("home" to Prefs.HomePlace, "work" to Prefs.WorkPlace, "parked" to Prefs.ParkedCar).forEach { (k, key) ->
            val theirsVal = theirs.places[k].orEmpty()
            if (theirsVal.isNotBlank() && prefs.flowOnce(key).isBlank()) prefs.set(key, theirsVal)
        }
        // Remember how things look now, for next time.
        val after = mine(context)
        val newRec = JSONObject()
        val afterByName = after.lists.associateBy { it.name }
        for (t in theirs.lists) {
            val m = afterByName[t.name] ?: continue
            newRec.put(t.name, JSONObject().put("mine", m.hash).put("theirs", t.hash))
        }
        // Lists only we have: they'll get them, and their copy will match ours.
        for (m in after.lists) if (!newRec.has(m.name) && !theirsByName.containsKey(m.name)) newRec.put(m.name, JSONObject().put("mine", m.hash).put("theirs", m.hash))
        all.put(theirs.deviceId, newRec)
        prefs.set(Prefs.SyncRecords, all.toString())
        Saved.bump()
        return buildList {
            if (added > 0) add("$added added")
            if (updated > 0) add("$updated updated")
            if (both > 0) add("$both changed on both, kept both")
            if (removed > 0) add("$removed removed")
        }.joinToString(", ").ifBlank { "Already up to date" }
    }

    private suspend fun replace(work: File, t: ListData): Boolean {
        val old = Saved.lists().firstOrNull { it.name == t.name } ?: return import(work, t.kml, null)
        if (!import(work, t.kml, "${t.name} (syncing)")) return false
        Saved.delete(old.id)
        Saved.lists().firstOrNull { it.name == "${t.name} (syncing)" }?.let { Saved.rename(it.id, t.name) }
        return true
    }

    private suspend fun import(work: File, kml: ByteArray, newName: String?): Boolean {
        val bytes = if (newName == null) kml else renameKml(kml, newName)
        val f = File(work, "in-${System.nanoTime()}.kml"); f.writeBytes(bytes)
        return suspendCancellableCoroutine { c -> Saved.importFile(f) { ok -> if (c.isActive) c.resume(ok) } }
    }

    /** Change the list name inside a KML (the first <name> after <Document>). */
    private fun renameKml(kml: ByteArray, name: String): ByteArray {
        val s = String(kml)
        val doc = s.indexOf("<Document")
        if (doc < 0) return kml
        val a = s.indexOf("<name>", doc); val b = s.indexOf("</name>", a)
        if (a < 0 || b < 0) return kml
        val esc = name.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
        return (s.substring(0, a + 6) + esc + s.substring(b)).toByteArray()
    }

    fun forget(context: Context, deviceId: String, records: JSONObject): JSONObject {
        records.remove(deviceId)
        Log.d(TAG, "Forgot sync records for $deviceId")
        return records
    }
}
