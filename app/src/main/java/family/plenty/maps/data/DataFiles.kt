package family.plenty.maps.data

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import android.util.Log
import android.util.Xml
import androidx.datastore.preferences.core.edit
import app.organicmaps.sdk.bookmarks.data.KmlFileType
import family.plenty.maps.BuildConfig
import family.plenty.maps.engine.Saved
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import org.xmlpull.v1.XmlPullParser
import java.io.File
import java.io.InputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream

/**
 * Exporting, importing and backing up everything you've saved. Files are made on this phone and
 * only leave it when you share or save them somewhere.
 */
object DataFiles {
    private const val TAG = "PlentyData"

    /** A file another app asked us to open, waiting for the Import screen. */
    @Volatile var pendingImport: Uri? = null

    enum class Format(val label: String, val ext: String, val mime: String, val about: String) {
        KML("KML", "kml", "application/vnd.google-earth.kml+xml", "Google Earth, most map apps"),
        KMZ("KMZ", "kmz", "application/vnd.google-earth.kmz", "KML, zipped: smaller"),
        GPX("GPX", "gpx", "application/gpx+xml", "GPS units, hiking and cycling apps"),
        GEOJSON("GeoJSON", "geojson", "application/geo+json", "Web maps and GIS"),
        CSV("CSV", "csv", "text/csv", "Spreadsheets (places only)"),
        BACKUP("Plenty Maps backup", "zip", "application/zip", "Everything, to restore on any phone"),
    }

    /** What to put in an export or backup. */
    data class Choice(
        val listIds: List<Long>,
        val formats: Set<Format>,
        val homeWork: Boolean = true,
        val settings: Boolean = true,
    )

    private fun dir(context: Context, name: String) = File(context.cacheDir, name).apply { deleteRecursively(); mkdirs() }

    private fun stamp() = SimpleDateFormat("yyyy-MM-dd", Locale.ROOT).format(Date())

    fun safeName(name: String) = name.replace(Regex("[\\\\/:*?\"<>|\\n\\r\\t]"), " ").trim().ifBlank { "list" }.take(60)

    // ---------------- Export ----------------

    /**
     * Make the export. Returns one file: the single file asked for, or a zip of several.
     * Runs the engine work on the main thread and the file work in the background.
     */
    suspend fun export(context: Context, choice: Choice): File? {
        val out = dir(context, "export")
        val lists = Saved.lists().filter { it.id in choice.listIds }
        val made = mutableListOf<File>()
        val kmls = mutableListOf<Pair<String, File>>()
        val gpxs = mutableListOf<Pair<String, File>>()
        val needKml = Format.KML in choice.formats || Format.KMZ in choice.formats || Format.BACKUP in choice.formats
        val needGpx = Format.GPX in choice.formats || Format.GEOJSON in choice.formats
        for (l in lists) {
            if (needKml) Saved.exportList(l.id, KmlFileType.Text)?.let { kmls += l.name to it.copyTo(File(out, "k_${l.id}.kml"), true) }
            if (needGpx) Saved.exportList(l.id, KmlFileType.Gpx)?.let { gpxs += l.name to it.copyTo(File(out, "g_${l.id}.gpx"), true) }
        }
        val placesByList = lists.associate { it.name to Saved.places(it.id) }
        val extras = if (choice.homeWork || choice.settings) settingsJson(context, choice.homeWork, choice.settings) else null

        return withContext(Dispatchers.IO) {
            if (Format.KML in choice.formats) kmls.forEach { (n, f) -> made += f.copyTo(File(out, safeName(n) + ".kml"), true) }
            if (Format.GPX in choice.formats) gpxs.forEach { (n, f) -> made += f.copyTo(File(out, safeName(n) + ".gpx"), true) }
            if (Format.KMZ in choice.formats && kmls.isNotEmpty()) {
                val kmz = File(out, if (kmls.size == 1) safeName(kmls[0].first) + ".kmz" else "Plenty Maps lists.kmz")
                zip(kmz, kmls.mapIndexed { i, (n, f) -> (if (i == 0) "doc.kml" else "files/${safeName(n)}.kml") to f.readBytes() })
                made += kmz
            }
            if (Format.GEOJSON in choice.formats && gpxs.isNotEmpty()) {
                val gj = File(out, if (gpxs.size == 1) safeName(gpxs[0].first) + ".geojson" else "Plenty Maps lists.geojson")
                gj.writeText(geoJson(gpxs.map { (n, f) -> n to readGpx(f.inputStream()) }).toString(1))
                made += gj
            }
            if (Format.CSV in choice.formats) {
                val csv = File(out, if (lists.size == 1) safeName(lists[0].name) + ".csv" else "Plenty Maps places.csv")
                csv.writeText(csv(placesByList))
                made += csv
            }
            if (Format.BACKUP in choice.formats) {
                val entries = mutableListOf<Pair<String, ByteArray>>()
                kmls.forEachIndexed { i, (n, f) -> entries += "lists/${i + 1} ${safeName(n)}.kml" to f.readBytes() }
                entries += "plenty-maps.json" to (extras ?: JSONObject()).put("kind", "plenty-maps-backup")
                    .put("version", BuildConfig.VERSION_NAME).put("made", System.currentTimeMillis()).toString(1).toByteArray()
                val zip = File(out, "Plenty Maps backup ${stamp()}.zip")
                zip(zip, entries)
                made += zip
            } else if (extras != null && (choice.homeWork || choice.settings)) {
                val f = File(out, "Plenty Maps settings.json")
                f.writeText(extras.put("kind", "plenty-maps-settings").toString(1))
                made += f
            }
            kmls.forEach { it.second.delete() }; gpxs.forEach { it.second.delete() }
            when {
                made.isEmpty() -> null
                made.size == 1 -> made[0]
                else -> File(out, "Plenty Maps export ${stamp()}.zip").also { z -> zip(z, made.map { it.name to it.readBytes() }) }
            }
        }
    }

    fun mimeOf(f: File): String = Format.entries.firstOrNull { f.name.endsWith("." + it.ext) }?.mime
        ?: if (f.name.endsWith(".json")) "application/json" else "application/octet-stream"

    /** Share one list as a KMZ-free KML file (the most widely understood). */
    suspend fun shareList(context: Context, id: Long, name: String): File? {
        val src = Saved.exportList(id, KmlFileType.Text) ?: return null
        val f = withContext(Dispatchers.IO) { src.copyTo(File(dir(context, "share"), safeName(name) + ".kml"), true) }
        Share.file(context, f, Format.KML.mime)
        return f
    }

    suspend fun shareTrack(context: Context, id: Long, name: String): File? {
        val src = Saved.exportTrack(id) ?: return null
        val f = withContext(Dispatchers.IO) { src.copyTo(File(dir(context, "share"), safeName(name) + ".gpx"), true) }
        Share.file(context, f, Format.GPX.mime)
        return f
    }

    /** Copy a finished export into a folder or file the person chose with the system picker. */
    suspend fun copyTo(context: Context, file: File, target: Uri): Boolean = withContext(Dispatchers.IO) {
        try {
            context.contentResolver.openOutputStream(target, "wt")?.use { out -> file.inputStream().use { it.copyTo(out) } } != null
        } catch (e: Exception) { Log.w(TAG, "Save failed", e); false }
    }

    private fun zip(target: File, entries: List<Pair<String, ByteArray>>) {
        ZipOutputStream(target.outputStream().buffered()).use { z ->
            val used = mutableSetOf<String>()
            entries.forEach { (name, bytes) ->
                var n = name; var i = 2
                while (!used.add(n)) { n = name.substringBeforeLast('.') + " $i." + name.substringAfterLast('.'); i++ }
                z.putNextEntry(ZipEntry(n)); z.write(bytes); z.closeEntry()
            }
        }
    }

    // ---------------- Settings in backups ----------------

    private val backedUpKeys: List<Prefs.Key<*>> = listOf(
        Prefs.Accent, Prefs.Theme, Prefs.MapStyle, Prefs.MapLook, Prefs.UpdateCheck, Prefs.UpdateMode, Prefs.NotifyMaps,
        Prefs.NotifyApp, Prefs.NotifySync, Prefs.KeepSearchHistory, Prefs.KeepRecents, Prefs.AutoSync, Prefs.WallpaperColours,
        Prefs.ReduceMotion, Prefs.BigButtons, Prefs.VibrateTurns, Prefs.BackgroundChecks, Prefs.SpeedWarning, Prefs.SpeedCams,
    )
    private val placeKeys: List<Prefs.Key<String>> = listOf(Prefs.HomePlace, Prefs.WorkPlace, Prefs.ParkedCar)

    suspend fun settingsJson(context: Context, homeWork: Boolean, settings: Boolean): JSONObject {
        val prefs = Prefs.get(context)
        val o = JSONObject()
        if (homeWork) {
            val places = JSONObject()
            placeKeys.forEach { k -> places.put(k.key.name, prefs.flowOnce(k)) }
            o.put("places", places)
        }
        if (settings) {
            val s = JSONObject()
            backedUpKeys.forEach { k -> s.put(k.key.name, prefs.flowOnce(k)) }
            o.put("settings", s)
        }
        return o
    }

    @Suppress("UNCHECKED_CAST")
    suspend fun restoreSettings(context: Context, o: JSONObject, homeWork: Boolean, settings: Boolean) {
        val prefs = Prefs.get(context)
        if (homeWork) o.optJSONObject("places")?.let { p ->
            placeKeys.forEach { k -> if (p.has(k.key.name)) prefs.set(k, p.getString(k.key.name)) }
        }
        if (settings) o.optJSONObject("settings")?.let { s ->
            backedUpKeys.forEach { k ->
                if (!s.has(k.key.name)) return@forEach
                when (k.default) {
                    is Boolean -> prefs.set(k as Prefs.Key<Boolean>, s.getBoolean(k.key.name))
                    is String -> prefs.set(k as Prefs.Key<String>, s.getString(k.key.name))
                }
            }
        }
    }

    // ---------------- Import ----------------

    enum class Kind { KML, KMZ, GPX, GEOJSON, CSV, BACKUP, SETTINGS, UNKNOWN }

    /** What's in a file, shown before anything is imported. */
    data class Preview(
        val fileName: String,
        val kind: Kind,
        val places: Int,
        val tracks: Int,
        val lists: List<String>,
        val hasHomeWork: Boolean,
        val hasSettings: Boolean,
        val copy: File,
    )

    fun nameOf(context: Context, uri: Uri): String {
        try {
            context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { c ->
                if (c.moveToFirst()) c.getString(0)?.let { return it }
            }
        } catch (e: Exception) { /* fall through */ }
        return uri.lastPathSegment?.substringAfterLast('/') ?: "file"
    }

    /** Copy the file in and look inside it. Nothing is changed yet. */
    suspend fun preview(context: Context, uri: Uri): Preview? = withContext(Dispatchers.IO) {
        try {
            val name = nameOf(context, uri)
            val copy = File(dir(context, "import"), safeName(name))
            context.contentResolver.openInputStream(uri)?.use { i -> copy.outputStream().use { i.copyTo(it) } } ?: return@withContext null
            previewFile(name, copy)
        } catch (e: Exception) {
            Log.w(TAG, "Couldn't read $uri", e); null
        }
    }

    fun previewFile(name: String, copy: File): Preview {
        val lower = name.lowercase(Locale.ROOT)
        val head = ByteArray(4)
        val got = copy.inputStream().use { it.read(head) }
        val isZip = got >= 2 && head[0] == 'P'.code.toByte() && head[1] == 'K'.code.toByte()
        return when {
            isZip -> {
                val entries = readZip(copy)
                val json = entries["plenty-maps.json"]?.let { runCatching { JSONObject(String(it)) }.getOrNull() }
                val kmlEntries = entries.filterKeys { it.endsWith(".kml", true) }
                var places = 0; var tracks = 0
                val names = mutableListOf<String>()
                kmlEntries.forEach { (n, b) ->
                    val c = countKml(b.inputStream()); places += c.first; tracks += c.second
                    names += c.third ?: n.substringAfterLast('/').removeSuffix(".kml")
                }
                if (json != null) Preview(name, Kind.BACKUP, places, tracks, names, json.has("places"), json.has("settings"), copy)
                else Preview(name, Kind.KMZ, places, tracks, names, false, false, copy)
            }
            lower.endsWith(".gpx") -> { val g = readGpx(copy.inputStream()); Preview(name, Kind.GPX, g.points.size, g.tracks.size, listOfNotNull(g.name), false, false, copy) }
            lower.endsWith(".geojson") || (lower.endsWith(".json") && !copy.readText().contains("plenty-maps-")) -> {
                val g = readGeoJson(copy.readText()); Preview(name, Kind.GEOJSON, g.points.size, g.tracks.size, listOfNotNull(g.name), false, false, copy)
            }
            lower.endsWith(".json") -> {
                val o = JSONObject(copy.readText())
                Preview(name, Kind.SETTINGS, 0, 0, emptyList(), o.has("places"), o.has("settings"), copy)
            }
            lower.endsWith(".csv") -> { val g = readCsv(copy.readText()); Preview(name, Kind.CSV, g.points.size, 0, listOfNotNull(g.name), false, false, copy) }
            else -> {
                // KML, or something that might be.
                val c = countKml(copy.inputStream())
                if (c.first + c.second > 0 || lower.endsWith(".kml")) Preview(name, Kind.KML, c.first, c.second, listOfNotNull(c.third), false, false, copy)
                else Preview(name, Kind.UNKNOWN, 0, 0, emptyList(), false, false, copy)
            }
        }
    }

    /**
     * Bring a previewed file in. [lists] adds its places and tracks; [homeWork] and [settings] apply to backups.
     * Returns a short message saying what happened.
     */
    suspend fun import(context: Context, p: Preview, lists: Boolean, homeWork: Boolean, settings: Boolean): String {
        var loaded = 0; var failed = 0
        suspend fun load(f: File) {
            val ok = withContext(Dispatchers.Main) {
                kotlinx.coroutines.suspendCancellableCoroutine<Boolean> { c -> Saved.importFile(f) { if (c.isActive) c.resumeWith(Result.success(it)) } }
            }
            if (ok) loaded++ else failed++
        }
        val work = dir(context, "import-work")
        when (p.kind) {
            Kind.KML, Kind.GPX -> if (lists) load(p.copy.copyTo(File(work, p.copy.name.let { if ('.' in it) it else "$it.${p.kind.name.lowercase()}" }), true))
            Kind.KMZ -> if (lists) load(p.copy.copyTo(File(work, p.copy.nameWithoutExtension + ".kmz"), true))
            Kind.GEOJSON -> if (lists) { val g = readGeoJson(p.copy.readText()); load(writeKml(File(work, "import.kml"), g.name ?: p.fileName.substringBeforeLast('.'), g)) }
            Kind.CSV -> if (lists) { val g = readCsv(p.copy.readText()); load(writeKml(File(work, "import.kml"), g.name ?: p.fileName.substringBeforeLast('.'), g)) }
            Kind.BACKUP -> {
                val entries = readZip(p.copy)
                if (lists) entries.filterKeys { it.endsWith(".kml", true) }.entries.forEachIndexed { i, (_, bytes) ->
                    val f = File(work, "backup-$i.kml"); f.writeBytes(bytes); load(f)
                }
                entries["plenty-maps.json"]?.let { restoreSettings(context, JSONObject(String(it)), homeWork, settings) }
            }
            Kind.SETTINGS -> restoreSettings(context, JSONObject(p.copy.readText()), homeWork, settings)
            Kind.UNKNOWN -> return "Plenty Maps can't read this kind of file."
        }
        Saved.bump()
        return when {
            failed > 0 && loaded == 0 -> "Couldn't import this file."
            failed > 0 -> "Imported $loaded, but $failed couldn't be read."
            p.kind == Kind.SETTINGS -> "Settings restored."
            p.kind == Kind.BACKUP -> "Backup restored."
            else -> "Imported. Find it in Saved."
        }
    }

    // ---------------- Readers and writers ----------------

    data class Pt(val name: String, val lat: Double, val lon: Double, val desc: String = "")
    data class Trk(val name: String, val points: List<Pair<Double, Double>>)
    data class Geo(val name: String?, val points: List<Pt>, val tracks: List<Trk>)

    private fun readZip(f: File): Map<String, ByteArray> {
        val out = linkedMapOf<String, ByteArray>()
        ZipInputStream(f.inputStream().buffered()).use { z ->
            var e = z.nextEntry
            var total = 0L
            while (e != null) {
                if (!e.isDirectory) {
                    val b = z.readBytes(); total += b.size
                    if (total > 200L * 1024 * 1024) throw IllegalStateException("Archive too large")
                    out[e.name] = b
                }
                e = z.nextEntry
            }
        }
        return out
    }

    /** (places, tracks, document name) in a KML. */
    private fun countKml(input: InputStream): Triple<Int, Int, String?> {
        var places = 0; var tracks = 0; var docName: String? = null
        try {
            val x = Xml.newPullParser(); x.setInput(input, null)
            var depthName = ""
            var inPlacemark = false; var placemarkIsTrack = false; var sawPoint = false
            while (x.next() != XmlPullParser.END_DOCUMENT) {
                if (x.eventType == XmlPullParser.START_TAG) {
                    val n = x.name.substringAfter(':')
                    when (n) {
                        "Placemark" -> { inPlacemark = true; placemarkIsTrack = false; sawPoint = false }

                    }
                } else if (x.eventType == XmlPullParser.END_TAG && x.name.substringAfter(':') == "Placemark") {
                    if (placemarkIsTrack) tracks++ else if (sawPoint) places++
                    inPlacemark = false
                }
            }
        } catch (e: Exception) { Log.w(TAG, "KML", e) }
        return Triple(places, tracks, docName)
    }

    fun readGpx(input: InputStream): Geo {
        val pts = mutableListOf<Pt>(); val trks = mutableListOf<Trk>(); var docName: String? = null
        try {
            val x = Xml.newPullParser(); x.setInput(input, null)
            var cur: MutableList<Pair<Double, Double>>? = null; var curName = ""
            var wpt: Triple<Double, Double, String>? = null; var wptDesc = ""
            var inMeta = false
            while (x.next() != XmlPullParser.END_DOCUMENT) {
                when (x.eventType) {
                    XmlPullParser.START_TAG -> when (x.name) {
                        "metadata" -> inMeta = true
                        "wpt" -> { wpt = Triple(x.getAttributeValue(null, "lat").toDouble(), x.getAttributeValue(null, "lon").toDouble(), ""); wptDesc = "" }
                        "trk", "rte" -> { cur = mutableListOf(); curName = "" }
                        "trkpt", "rtept" -> cur?.add(x.getAttributeValue(null, "lat").toDouble() to x.getAttributeValue(null, "lon").toDouble())
                        "name" -> {
                            val t = x.nextText().trim()
                            when {
                                wpt != null -> wpt = wpt.copy(third = t)
                                cur != null -> curName = t
                                inMeta -> docName = t
                            }
                        }
                        "desc" -> { val t = x.nextText().trim(); if (wpt != null) wptDesc = t }
                    }
                    XmlPullParser.END_TAG -> when (x.name) {
                        "metadata" -> inMeta = false
                        "wpt" -> { wpt?.let { pts += Pt(it.third, it.first, it.second, wptDesc) }; wpt = null }
                        "trk", "rte" -> { cur?.let { if (it.size > 1) trks += Trk(curName, it) }; cur = null }
                    }
                }
            }
        } catch (e: Exception) { Log.w(TAG, "GPX", e) }
        return Geo(docName, pts, trks)
    }

    fun readGeoJson(text: String): Geo {
        val pts = mutableListOf<Pt>(); val trks = mutableListOf<Trk>()
        val root = JSONObject(text)
        val name = root.optString("name").ifBlank { null }
        val features = when (root.optString("type")) {
            "FeatureCollection" -> root.optJSONArray("features") ?: JSONArray()
            "Feature" -> JSONArray().put(root)
            else -> JSONArray().put(JSONObject().put("type", "Feature").put("geometry", root))
        }
        for (i in 0 until features.length()) {
            val f = features.optJSONObject(i) ?: continue
            val g = f.optJSONObject("geometry") ?: continue
            val props = f.optJSONObject("properties") ?: JSONObject()
            val n = props.optString("name").ifBlank { props.optString("title") }
            val desc = props.optString("description")
            val c = g.optJSONArray("coordinates") ?: continue
            fun pair(a: JSONArray) = a.getDouble(1) to a.getDouble(0)
            when (g.optString("type")) {
                "Point" -> pts += Pt(n, c.getDouble(1), c.getDouble(0), desc)
                "MultiPoint" -> for (j in 0 until c.length()) pair(c.getJSONArray(j)).let { pts += Pt(n, it.first, it.second, desc) }
                "LineString" -> trks += Trk(n, (0 until c.length()).map { pair(c.getJSONArray(it)) })
                "MultiLineString" -> for (j in 0 until c.length()) {
                    val line = c.getJSONArray(j); trks += Trk(n, (0 until line.length()).map { pair(line.getJSONArray(it)) })
                }
            }
        }
        return Geo(name, pts, trks)
    }

    private fun geoJson(lists: List<Pair<String, Geo>>): JSONObject {
        val features = JSONArray()
        lists.forEach { (list, g) ->
            g.points.forEach { p ->
                features.put(JSONObject().put("type", "Feature")
                    .put("properties", JSONObject().put("name", p.name).put("list", list).put("description", p.desc))
                    .put("geometry", JSONObject().put("type", "Point").put("coordinates", JSONArray().put(p.lon).put(p.lat))))
            }
            g.tracks.forEach { t ->
                val coords = JSONArray(); t.points.forEach { coords.put(JSONArray().put(it.second).put(it.first)) }
                features.put(JSONObject().put("type", "Feature")
                    .put("properties", JSONObject().put("name", t.name).put("list", list))
                    .put("geometry", JSONObject().put("type", "LineString").put("coordinates", coords)))
            }
        }
        return JSONObject().put("type", "FeatureCollection").put("name", if (lists.size == 1) lists[0].first else "Plenty Maps")
            .put("features", features)
    }

    private fun csvCell(s: String) = if (s.any { it == ',' || it == '"' || it == '\n' }) "\"" + s.replace("\"", "\"\"") + "\"" else s

    private fun csv(byList: Map<String, List<Saved.SavedPlace>>): String = buildString {
        append("list,name,latitude,longitude,type,address\n")
        byList.forEach { (list, places) ->
            places.forEach { p ->
                append(listOf(list, p.name, String.format(Locale.ROOT, "%.6f", p.lat), String.format(Locale.ROOT, "%.6f", p.lon), p.kind, p.address)
                    .joinToString(",") { csvCell(it) }).append('\n')
            }
        }
    }

    /** Reads CSVs with latitude/longitude columns (lat/lon, y/x also work) and an optional name. */
    fun readCsv(text: String): Geo {
        val rows = parseCsv(text)
        if (rows.isEmpty()) return Geo(null, emptyList(), emptyList())
        val header = rows[0].map { it.trim().lowercase(Locale.ROOT) }
        fun col(vararg names: String) = header.indexOfFirst { it in names }
        val la = col("latitude", "lat", "y"); val lo = col("longitude", "lon", "lng", "long", "x")
        val nm = col("name", "title", "label"); val ds = col("description", "desc", "notes", "address")
        if (la < 0 || lo < 0) return Geo(null, emptyList(), emptyList())
        val pts = rows.drop(1).mapNotNull { r ->
            val lat = r.getOrNull(la)?.trim()?.toDoubleOrNull() ?: return@mapNotNull null
            val lon = r.getOrNull(lo)?.trim()?.toDoubleOrNull() ?: return@mapNotNull null
            if (lat !in -90.0..90.0 || lon !in -180.0..180.0) return@mapNotNull null
            Pt(r.getOrNull(nm)?.trim() ?: "", lat, lon, r.getOrNull(ds)?.trim() ?: "")
        }
        return Geo(null, pts, emptyList())
    }

    private fun parseCsv(text: String): List<List<String>> {
        val rows = mutableListOf<List<String>>(); var row = mutableListOf<String>(); val cell = StringBuilder(); var q = false
        var i = 0
        while (i < text.length) {
            val c = text[i]
            when {
                q && c == '"' && i + 1 < text.length && text[i + 1] == '"' -> { cell.append('"'); i++ }
                c == '"' -> q = !q
                !q && c == ',' -> { row += cell.toString(); cell.clear() }
                !q && (c == '\n' || c == '\r') -> {
                    if (c == '\r' && i + 1 < text.length && text[i + 1] == '\n') i++
                    row += cell.toString(); cell.clear(); if (row.any { it.isNotBlank() }) rows += row; row = mutableListOf()
                }
                else -> cell.append(c)
            }
            i++
        }
        row += cell.toString(); if (row.any { it.isNotBlank() }) rows += row
        return rows
    }

    private fun esc(s: String) = s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;")

    /** Write places and tracks as a KML the engine can import. */
    fun writeKml(f: File, listName: String, g: Geo): File {
        f.writeText(buildString {
            append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<kml xmlns=\"http://www.opengis.net/kml/2.2\">\n<Document>\n")
            append("<name>").append(esc(listName)).append("</name>\n")
            g.points.forEach { p ->
                append("<Placemark><name>").append(esc(p.name.ifBlank { "Place" })).append("</name>")
                if (p.desc.isNotBlank()) append("<description>").append(esc(p.desc)).append("</description>")
                append(String.format(Locale.ROOT, "<Point><coordinates>%.7f,%.7f</coordinates></Point></Placemark>\n", p.lon, p.lat))
            }
            g.tracks.forEach { t ->
                append("<Placemark><name>").append(esc(t.name.ifBlank { "Track" })).append("</name><LineString><coordinates>")
                t.points.forEach { append(String.format(Locale.ROOT, "%.7f,%.7f ", it.second, it.first)) }
                append("</coordinates></LineString></Placemark>\n")
            }
            append("</Document>\n</kml>\n")
        })
        return f
    }

    // ---------------- Privacy ----------------

    /** What's kept on this phone, for the "Stored on this phone" page. */
    data class Inventory(val lists: Int, val places: Int, val tracks: Int, val recents: Int, val searches: Int,
                         val home: Boolean, val work: Boolean, val parked: Boolean)

    suspend fun inventory(context: Context): Inventory {
        val prefs = Prefs.get(context)
        val lists = Saved.lists()
        val searches = try { app.organicmaps.sdk.search.SearchRecents.refresh(); app.organicmaps.sdk.search.SearchRecents.getSize() } catch (e: Throwable) { 0 }
        return Inventory(lists.size, lists.sumOf { it.places }, lists.sumOf { it.tracks },
            Prefs.recents(prefs.flowOnce(Prefs.RecentPlaces)).size, searches,
            prefs.flowOnce(Prefs.HomePlace).isNotBlank(), prefs.flowOnce(Prefs.WorkPlace).isNotBlank(), prefs.flowOnce(Prefs.ParkedCar).isNotBlank())
    }

    /** Wipe what's ticked. Maps are deleted through the Offline maps engine. */
    suspend fun deleteEverything(context: Context, lists: Boolean, places: Boolean, history: Boolean, settings: Boolean, maps: Boolean) {
        val prefs = Prefs.get(context)
        if (lists) Saved.lists().forEach { Saved.delete(it.id) }
        if (places) placeKeys.forEach { prefs.set(it, "") }
        if (history) {
            prefs.set(Prefs.RecentPlaces, "")
            try { app.organicmaps.sdk.search.SearchRecents.clear() } catch (e: Throwable) { Log.w(TAG, "History", e) }
        }
        if (settings) {
            val keepSetup = prefs.flowOnce(Prefs.SetupDone)
            val home = prefs.flowOnce(Prefs.HomePlace); val work = prefs.flowOnce(Prefs.WorkPlace); val car = prefs.flowOnce(Prefs.ParkedCar)
            prefs.clearAll()
            prefs.set(Prefs.SetupDone, keepSetup)
            if (!places) { prefs.set(Prefs.HomePlace, home); prefs.set(Prefs.WorkPlace, work); prefs.set(Prefs.ParkedCar, car) }
        }
        if (maps) family.plenty.maps.engine.OfflineMaps.deleteAll()
        Saved.bump()
    }
}
