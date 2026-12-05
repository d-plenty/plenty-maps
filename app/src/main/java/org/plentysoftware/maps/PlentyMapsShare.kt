package org.plentysoftware.maps

import android.app.Activity
import android.content.Context
import android.os.Handler
import android.os.Looper
import app.organicmaps.R
import app.organicmaps.sdk.bookmarks.data.BookmarkManager
import app.organicmaps.sdk.bookmarks.data.BookmarkSharingResult
import app.organicmaps.sdk.bookmarks.data.KmlFileType
import org.plentysoftware.bin.PlentyBin
import org.plentysoftware.share.PlentyDataSource
import org.plentysoftware.share.PlentyExport
import org.plentysoftware.share.PlentyFileProvider
import org.plentysoftware.share.SendOnce
import org.json.JSONObject
import java.io.File
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

/**
 * Plenty's sharing for maps, the same as the other Plenty apps: a place as a QR code any phone's camera opens
 * (geo: link), a list or track as a QR code another Plenty Maps scans to fetch it over Wi-Fi (encrypted, once),
 * or Bluetooth or another app. Plus Move your data (everything, password-protected if you like) and the
 * recycle bin for deleted lists, places and tracks.
 */
object PlentyMapsShare {
    /** A place: QR code holds its geo: link (any phone's camera offers to open it in a maps app). */
    @JvmStatic
    fun place(activity: Activity, name: String, geoUrl: String, message: String) {
        SendOnce(activity, name.ifBlank { activity.getString(R.string.plenty_a_place) }, geoUrl, shareText = message)
    }

    /** A list or track file CoMaps made (KML, KMZ or GPX). */
    @JvmStatic
    fun file(activity: Activity, path: String, mime: String) {
        val src = File(path)
        val copy = PlentyFileProvider.file(activity, src.name)
        src.copyTo(copy, overwrite = true)
        // What the code carries (or, when it's too big for a code, what's fetched over Wi-Fi): the list as KML
        // text, which another Plenty Maps adds straight in. Bluetooth or another app sends the file itself.
        val text = kmlText(copy) ?: ""
        SendOnce(activity, src.nameWithoutExtension, text, copy, mime)
    }

    /** The KML inside a .kml, .gpx or .kmz file, as text (null for anything else). */
    /**
     * A file that's about to be shared, in the cache folder (the only folder the app's file provider shares): as it
     * is if it's there already, otherwise copied into cache/share first. Java callers (SharingUtils).
     */
    @JvmStatic
    fun inCache(context: Context, path: String): String {
        val src = File(path)
        val cache = context.cacheDir.canonicalFile
        return try {
            if (src.canonicalFile.startsWith(cache)) return src.path
            val dir = File(cache, "share").apply { mkdirs() }
            val out = File(dir, src.name.ifEmpty { "file" })
            src.inputStream().use { i -> out.outputStream().use { o -> i.copyTo(o) } }
            out.path
        } catch (_: Exception) {
            src.path
        }
    }

    private fun kmlText(f: File): String? = try {
        when (f.extension.lowercase()) {
            "kml", "gpx" -> f.readText()
            "kmz" -> java.util.zip.ZipFile(f).use { z ->
                z.entries().asSequence().firstOrNull { it.name.endsWith(".kml", true) }?.let { e -> z.getInputStream(e).use { it.reader().readText() } }
            }
            else -> null
        }
    } catch (_: Exception) {
        null
    }

    // ---------------------------------------------------------------- waiting for CoMaps' file maker

    /** Files CoMaps is making for Plenty (not for the share sheet): their category or track ids. */
    private val ours = HashSet<Long>()
    @Volatile
    private var trackPending = false

    /** True if this finished file was asked for by Plenty (so CoMaps' screens don't open the share sheet). */
    @JvmStatic
    fun claims(result: BookmarkSharingResult): Boolean =
        trackPending || synchronized(ours) { result.categoriesIds.any { it in ours } }

    /** Asks CoMaps to write these lists as one file and waits for it (off the main thread). */
    private fun prepare(ids: LongArray, type: KmlFileType, track: Long? = null): File? {
        val latch = CountDownLatch(1)
        var out: File? = null
        if (track == null && ids.isEmpty()) return null
        val listener = BookmarkManager.BookmarksSharingListener { r ->
            val mine = if (track != null) true else r.categoriesIds.any { it in ids }
            if (mine) {
                if (r.code == BookmarkSharingResult.SUCCESS) out = File(r.sharingPath)
                latch.countDown()
            }
        }
        val main = Handler(Looper.getMainLooper())
        synchronized(ours) { ours.addAll(ids.toList()) }
        if (track != null) trackPending = true
        main.post {
            BookmarkManager.INSTANCE.addSharingListener(listener)
            if (track != null) BookmarkManager.INSTANCE.prepareTrackForSharing(track, type)
            else BookmarkManager.INSTANCE.prepareCategoriesForSharing(ids, type)
        }
        latch.await(90, TimeUnit.SECONDS)
        main.post {
            BookmarkManager.INSTANCE.removeSharingListener(listener)
            synchronized(ours) { ours.removeAll(ids.toSet()) }
            if (track != null) trackPending = false
        }
        return out?.takeIf { it.exists() }
    }

    // ---------------------------------------------------------------- Move your data

    /** The places file Export everything makes when nothing is saved: a KML with no places or tracks in it. */
    internal const val EMPTY_KML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" +
        "<kml xmlns=\"http://www.opengis.net/kml/2.2\"><Document></Document></kml>\n"

    /** True if this KML file has no places or tracks (read a piece at a time; files can be big). */
    @JvmStatic
    fun isEmptyKml(f: File): Boolean = try {
        f.bufferedReader().useLines { lines -> lines.none { it.contains("<Placemark", ignoreCase = true) } }
    } catch (_: Exception) {
        false
    }

    object Data : PlentyDataSource {
        override val appName = "Plenty Maps"
        override val kind = "places"

        override fun export(context: Context): PlentyExport {
            // from a background thread; the map engine may not be up yet (a screen Android brought back on its own)
            val lists = PlentyEngine.run(context) {
                BookmarkManager.INSTANCE.categories.map { Triple(it.id, it.bookmarksCount, it.tracksCount) }
            }
            // Nothing saved yet (a new phone, or only an empty My Places): an empty places file, so Export everything
            // still saves your settings instead of stopping. Bringing it back in adds nothing (see [isEmptyKml]).
            if (lists.none { it.second > 0 || it.third > 0 }) {
                val empty = org.plentysoftware.share.PlentyFiles.temp(context, ".kml")
                empty.writeText(EMPTY_KML)
                return PlentyExport("plenty-maps-places.kml", "application/vnd.google-earth.kml+xml", empty)
            }
            // CoMaps won't put an empty list in a file, so only the lists with something in them
            val ids = lists.filter { it.second > 0 || it.third > 0 }.map { it.first }.toLongArray()
            val file = prepare(ids, KmlFileType.Text) ?: throw IllegalStateException(context.getString(R.string.plenty_export_failed))
            // as a file, a piece at a time (years of places and tracks can be big)
            val out = org.plentysoftware.share.PlentyFiles.temp(context, "." + file.extension.ifEmpty { "kmz" })
            file.inputStream().use { i -> out.outputStream().use { o -> i.copyTo(o) } }
            return PlentyExport("plenty-maps-places.${file.extension.ifEmpty { "kmz" }}", "application/octet-stream", out)
        }

        /** A file from Move your data or Import: copied a piece at a time, never read whole into memory. */
        override fun importFile(context: Context, file: File, name: String?): String {
            val head = ByteArray(2)
            val n = file.inputStream().use { it.read(head) }
            val ext = name?.substringAfterLast('.', "")?.lowercase()?.takeIf { it in setOf("kml", "kmz", "gpx", "kmb", "geojson") }
                ?: if (n == 2 && head[0] == 'P'.code.toByte() && head[1] == 'K'.code.toByte()) "kmz" else "kml"
            if (ext == "kml" && isEmptyKml(file)) return context.getString(R.string.pm_data_import_none)
            val f = File(context.cacheDir, "plenty-import-${System.currentTimeMillis()}.$ext")
            file.inputStream().use { i -> f.outputStream().use { o -> i.copyTo(o) } }
            PlentyEngine.run(context) { BookmarkManager.INSTANCE.loadBookmarksFile(f.absolutePath, true) }
            return context.getString(R.string.plenty_places_adding)
        }

        override fun import(context: Context, bytes: ByteArray, name: String?): String {
            val ext = name?.substringAfterLast('.', "")?.lowercase()?.takeIf { it in setOf("kml", "kmz", "gpx", "kmb", "geojson") }
                ?: if (bytes.size > 2 && bytes[0] == 'P'.code.toByte() && bytes[1] == 'K'.code.toByte()) "kmz" else "kml"
            val f = File(context.cacheDir, "plenty-import-${System.currentTimeMillis()}.$ext")
            f.writeBytes(bytes)
            if (ext == "kml" && isEmptyKml(f)) {
                f.delete()
                return context.getString(R.string.pm_data_import_none)
            }
            PlentyEngine.run(context) { BookmarkManager.INSTANCE.loadBookmarksFile(f.absolutePath, true) }
            return context.getString(R.string.plenty_places_adding)
        }

        override fun importText(context: Context, text: String): String? {
            val t = text.trim()
            if (t.startsWith("<?xml") || t.contains("<kml", true) || t.contains("<gpx", true)) {
                return import(context, t.toByteArray(), if (t.contains("<gpx", true)) "shared.gpx" else "shared.kml")
            }
            return null
        }
    }

    // ---------------------------------------------------------------- recycle bin

    private const val BIN_LIST = "maps.list"
    private const val BIN_PLACE = "maps.place"

    fun setUpBin() {
        PlentyBin.restorers[BIN_LIST] = { c, e ->
            val f = File(c.cacheDir, "plenty-restore-${System.currentTimeMillis()}.${JSONObject(e.data).optString("ext", "kml")}")
            f.writeBytes(android.util.Base64.decode(JSONObject(e.data).getString("file"), android.util.Base64.NO_WRAP))
            PlentyEngine.run(c) { BookmarkManager.INSTANCE.loadBookmarksFile(f.absolutePath, true) }
            true
        }
        PlentyBin.restorers[BIN_PLACE] = { c, e ->
            val o = JSONObject(e.data)
            val lat = o.getDouble("lat")
            val lon = o.getDouble("lon")
            if (lat !in -90.0..90.0 || lon !in -180.0..180.0) false
            else PlentyEngine.run(c) {
                val bm = BookmarkManager.INSTANCE
                // back in its list if that's still here, otherwise the first one (or a new one)
                val cat = o.optLong("cat", -1).takeIf { id -> bm.categories.any { it.id == id } }
                    ?: bm.categories.firstOrNull { !PlentyMapsSync.isMirror(c, it.name) }?.id
                    ?: bm.createCategory(c.getString(R.string.pm_restored_list))
                PlentyBookmarks.add(cat, lat, lon, o.optString("name").take(300), o.optInt("color", 0), o.optString("desc").take(5000)) != null
            }
        }
    }

    /** Deleting a list (or a track): a copy goes to the recycle bin first, then [delete] runs. */
    @JvmStatic
    fun binList(activity: Activity, id: Long, name: String, track: Boolean, delete: Runnable) {
        Thread {
            val file = try {
                if (track) prepare(longArrayOf(), KmlFileType.Text, id) else prepare(longArrayOf(id), KmlFileType.Text)
            } catch (_: Exception) {
                null
            }
            activity.runOnUiThread {
                if (file != null && file.length() < 8_000_000) {
                    PlentyBin.put(
                        activity, BIN_LIST, name, activity.getString(if (track) R.string.plenty_bin_track else R.string.plenty_bin_list),
                        JSONObject().put("ext", file.extension.ifEmpty { "kml" })
                            .put("file", android.util.Base64.encodeToString(file.readBytes(), android.util.Base64.NO_WRAP)).toString(),
                    )
                }
                delete.run()
                PlentyBin.tellIfPending(activity)
            }
        }.start()
    }

    /** Deleting one saved place: a copy goes to the recycle bin. Call before deleting it. */
    @JvmStatic
    fun binPlace(context: Context, bookmarkId: Long) {
        try {
            val bm = BookmarkManager.INSTANCE
            val info = bm.getBookmarkInfo(bookmarkId) ?: return
            PlentyBin.put(
                context, BIN_PLACE, info.name.ifBlank { context.getString(R.string.plenty_a_place) },
                context.getString(R.string.plenty_bin_place),
                JSONObject().put("lat", info.lat).put("lon", info.lon).put("name", info.name)
                    .put("desc", bm.getBookmarkDescription(bookmarkId)).put("color", bm.getBookmarkColor(bookmarkId))
                    .put("cat", info.categoryId).toString(),
            )
        } catch (_: Exception) {
        }
    }
}
