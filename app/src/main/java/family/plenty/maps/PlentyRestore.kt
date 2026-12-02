package family.plenty.maps

import android.app.Activity
import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.provider.DocumentsContract
import android.util.Log
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import app.organicmaps.R
import app.organicmaps.sdk.bookmarks.data.BookmarkManager
import app.organicmaps.sdk.settings.StoragePathManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import org.json.JSONObject
import java.io.File

/**
 * "Restore from a backup" on first start: pick a folder (a copy of another phone's Plenty Maps or CoMaps files,
 * or a folder of backups) and everything usable in it comes in: downloaded maps (.mwm) so you don't have to
 * download them again, and saved places and tracks (.kml, .kmz, .gpx, .kmb). Maps are copied before the map
 * engine starts, so it finds them straight away; places are added once the map is open ([importPending]).
 */
class PlentyRestoreActivity : AppCompatActivity() {
    private val pick = registerForActivityResult(ActivityResultContracts.OpenDocumentTree()) { uri ->
        if (uri == null) finish() else copy(uri)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (savedInstanceState == null) {
            MaterialAlertDialogBuilder(this)
                .setTitle(R.string.plenty_restore_title)
                .setMessage(R.string.plenty_restore_how)
                .setPositiveButton(R.string.plenty_restore_pick) { _, _ ->
                    try {
                        pick.launch(null)
                    } catch (_: Exception) {
                        finish()
                    }
                }
                .setNegativeButton(android.R.string.cancel) { _, _ -> finish() }
                .setOnCancelListener { finish() }
                .show()
        }
    }

    private fun copy(tree: Uri) {
        val wait = MaterialAlertDialogBuilder(this)
            .setTitle(R.string.plenty_restore_title)
            .setMessage(R.string.plenty_restore_copying)
            .setCancelable(false)
            .show()
        Thread {
            val result = try {
                PlentyRestore.copyFrom(applicationContext, tree)
            } catch (e: Exception) {
                Log.w("PlentyRestore", "Restore failed", e)
                null
            }
            runOnUiThread {
                wait.dismiss()
                if (isFinishing || isDestroyed) return@runOnUiThread
                val msg = when {
                    result == null -> getString(R.string.plenty_restore_failed)
                    result.first == 0 && result.second == 0 -> getString(R.string.plenty_restore_nothing)
                    else -> getString(R.string.plenty_restore_done, result.first, result.second)
                }
                MaterialAlertDialogBuilder(this)
                    .setTitle(R.string.plenty_restore_title)
                    .setMessage(msg)
                    .setPositiveButton(android.R.string.ok) { _, _ -> finish() }
                    .setOnCancelListener { finish() }
                    .show()
            }
        }.start()
    }
}

object PlentyRestore {
    private const val TAG = "PlentyRestore"
    private const val PENDING = "plenty-restore"
    private val PLACES = setOf("kml", "kmz", "gpx", "kmb", "geojson")
    private val VERSION = Regex("^\\d{6}$")

    /** The maps' data version this app's engine uses (countries.txt), like 251107. */
    private fun dataVersion(c: Context): String? = try {
        c.assets.open("countries.txt").use { JSONObject(it.reader().readText()).opt("v")?.toString() }
    } catch (_: Exception) {
        null
    }

    /** Copies maps and saved places out of [tree]. Returns (maps, places files). Runs off the main thread. */
    fun copyFrom(c: Context, tree: Uri): Pair<Int, Int> {
        val storage = File(StoragePathManager.findMapsStorage(c))
        val version = dataVersion(c) ?: throw IllegalStateException("no data version")
        val pending = File(c.filesDir, PENDING).apply { mkdirs() }
        var maps = 0
        var places = 0
        val resolver = c.contentResolver

        fun walk(doc: String, parentName: String, depth: Int) {
            if (depth > 6) return
            val children = DocumentsContract.buildChildDocumentsUriUsingTree(tree, doc)
            resolver.query(children, arrayOf(
                DocumentsContract.Document.COLUMN_DOCUMENT_ID,
                DocumentsContract.Document.COLUMN_DISPLAY_NAME,
                DocumentsContract.Document.COLUMN_MIME_TYPE,
            ), null, null, null)?.use { cur ->
                while (cur.moveToNext()) {
                    val id = cur.getString(0) ?: continue
                    val name = (cur.getString(1) ?: continue).substringAfterLast('/')
                    val mime = cur.getString(2)
                    if (mime == DocumentsContract.Document.MIME_TYPE_DIR) {
                        walk(id, name, depth + 1)
                        continue
                    }
                    val ext = name.substringAfterLast('.', "").lowercase()
                    val target = when {
                        ext == "mwm" -> {
                            // keep maps in their own version's folder; loose ones go with this app's version
                            val folder = if (VERSION.matches(parentName)) parentName else version
                            File(File(storage, folder).apply { mkdirs() }, name).takeIf { !it.exists() }
                        }
                        ext in PLACES -> File(pending, name).takeIf { !it.exists() }
                        else -> null
                    } ?: continue
                    val tmp = File(target.parentFile, ".$name.part")
                    resolver.openInputStream(DocumentsContract.buildDocumentUriUsingTree(tree, id))?.use { input ->
                        tmp.outputStream().use { input.copyTo(it, 256 * 1024) }
                    } ?: continue
                    if (!tmp.renameTo(target)) {
                        tmp.delete()
                        continue
                    }
                    if (ext == "mwm") maps++ else places++
                }
            }
        }
        walk(DocumentsContract.getTreeDocumentId(tree), DocumentsContract.getTreeDocumentId(tree).substringAfterLast('/'), 0)
        return maps to places
    }

    /** Adds the saved places and tracks a restore brought in, once the map is open. */
    fun importPending(activity: Activity) {
        val pending = File(activity.filesDir, PENDING)
        val files = pending.listFiles()?.filter { it.isFile } ?: return
        if (files.isEmpty()) return
        for (f in files) {
            try {
                // "temporary": the engine deletes our copy once it has the places in its own files
                BookmarkManager.INSTANCE.loadBookmarksFile(f.absolutePath, true)
            } catch (e: Exception) {
                Log.w(TAG, "Couldn't add ${f.name}", e)
                f.delete()
            }
        }
        Toast.makeText(activity, activity.getString(R.string.plenty_restore_adding, files.size), Toast.LENGTH_LONG).show()
    }
}
