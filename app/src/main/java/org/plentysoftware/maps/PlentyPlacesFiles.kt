package org.plentysoftware.maps

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import app.organicmaps.R
import app.organicmaps.sdk.bookmarks.data.BookmarkManager
import app.organicmaps.sdk.bookmarks.data.BookmarkSharingResult
import app.organicmaps.sdk.bookmarks.data.KmlFileType
import app.organicmaps.sdk.util.StorageUtils
import app.organicmaps.sdk.util.concurrency.ThreadPool
import app.organicmaps.sdk.util.concurrency.UiThread
import org.plentysoftware.ui.PlentyChoice
import org.plentysoftware.ui.PlentyDialogs
import org.plentysoftware.ui.choose
import java.io.File
import java.util.concurrent.atomic.AtomicInteger

/**
 * Import saved places and Export all saved places, in Settings › Your data (they used to be at the bottom of
 * Saved). Importing takes a file or a folder of KML, KMZ and GPX files; exporting makes one file of every list and
 * track and offers it the Plenty way (QR code, another Plenty Maps over Wi-Fi, Bluetooth or another app).
 *
 * Make one in the activity's constructor or as a property (Android needs the file pickers set up before it starts).
 */
class PlentyPlacesFiles(private val activity: ComponentActivity) {
    private val pickFile: ActivityResultLauncher<Array<String>> =
        activity.registerForActivityResult(ActivityResultContracts.OpenMultipleDocuments()) { uris ->
            if (!uris.isNullOrEmpty()) import(uris, folder = false)
        }

    private val pickFolder: ActivityResultLauncher<Uri?> =
        activity.registerForActivityResult(ActivityResultContracts.OpenDocumentTree()) { uri ->
            if (uri != null) import(listOf(uri), folder = true)
        }

    /** Asks whether it's one file or a folder of them, then opens Android's picker. */
    fun askImport() {
        PlentyDialogs.choose(activity, activity.getString(R.string.pm_data_import), activity.getString(R.string.pm_data_import_info), listOf(
            PlentyChoice(activity.getString(R.string.pm_data_import_file), activity.getString(R.string.pm_data_import_file_info)) {
                launch { pickFile.launch(arrayOf("*/*")) }
            },
            PlentyChoice(activity.getString(R.string.pm_data_import_folder), activity.getString(R.string.pm_data_import_folder_info)) {
                launch { pickFolder.launch(null) }
            },
        ))
    }

    private fun launch(block: () -> Unit) = try {
        block()
    } catch (_: android.content.ActivityNotFoundException) {
        MapsDialogs.message(activity, activity.getString(R.string.pm_data_import), activity.getString(R.string.error_no_file_manager_app),
            activity.getString(android.R.string.ok), {})
    }

    private fun import(uris: List<Uri>, folder: Boolean) {
        if (!PlentyEngine.start(activity)) {
            Toast.makeText(activity, R.string.pm_engine_not_ready, Toast.LENGTH_LONG).show()
            return
        }
        val wait = MapsDialogs.progress(activity, activity.getString(R.string.pm_data_importing))
        val resolver = activity.contentResolver
        val temp = File(StorageUtils.getTempPath(activity.applicationContext))
        ThreadPool.getStorage().execute {
            val found = AtomicInteger(0)
            for (uri in uris) {
                try {
                    if (folder) {
                        StorageUtils.listContentProviderFilesRecursively(resolver, uri) { u ->
                            if (BookmarkManager.INSTANCE.importBookmarksFile(resolver, u, temp)) found.incrementAndGet()
                        }
                    } else if (BookmarkManager.INSTANCE.importBookmarksFile(resolver, uri, temp)) found.incrementAndGet()
                } catch (_: Exception) {
                }
            }
            UiThread.run {
                if (!activity.isDestroyed) wait.dismiss()
                val n = found.get()
                val message = if (n == 0) activity.getString(R.string.pm_data_import_none)
                else activity.resources.getQuantityString(R.plurals.bookmarks_detect_message, n, n)
                Toast.makeText(activity, message, Toast.LENGTH_LONG).show()
            }
        }
    }

    /** Every list and track in one file, offered the Plenty way. */
    fun exportAll() {
        if (!PlentyEngine.start(activity) || !PlentyEngine.placesReady()) {
            Toast.makeText(activity, R.string.pm_engine_not_ready, Toast.LENGTH_LONG).show()
            return
        }
        // CoMaps won't put an empty list in a file: only the lists with places or tracks
        val ids = BookmarkManager.INSTANCE.categories.filter { it.bookmarksCount + it.tracksCount > 0 }.map { it.id }.toLongArray()
        if (ids.isEmpty()) {
            MapsDialogs.message(activity, activity.getString(R.string.bookmarks_error_title_share_empty),
                activity.getString(R.string.bookmarks_error_message_share_empty), activity.getString(android.R.string.ok), {})
            return
        }
        val wait = MapsDialogs.progress(activity, activity.getString(R.string.please_wait))
        val main = Handler(Looper.getMainLooper())
        lateinit var listener: BookmarkManager.BookmarksSharingListener
        listener = BookmarkManager.BookmarksSharingListener { r: BookmarkSharingResult ->
            if (r.categoriesIds.none { it in ids }) return@BookmarksSharingListener
            // Not while CoMaps is going through its listeners
            main.post { BookmarkManager.INSTANCE.removeSharingListener(listener) }
            if (activity.isDestroyed) return@BookmarksSharingListener
            wait.dismiss()
            if (r.code == BookmarkSharingResult.SUCCESS) PlentyMapsShare.file(activity, r.sharingPath, r.mimeType)
            else MapsDialogs.message(activity, activity.getString(R.string.dialog_routing_system_error),
                activity.getString(R.string.bookmarks_error_message_share_general), activity.getString(android.R.string.ok), {})
        }
        BookmarkManager.INSTANCE.addSharingListener(listener)
        BookmarkManager.INSTANCE.prepareCategoriesForSharing(ids, KmlFileType.Text)
    }

    companion object {
        /** For a screen that isn't a ComponentActivity (shouldn't happen): opens Saved, where the lists are. */
        fun openSaved(a: Activity) = a.startActivity(Intent(a, app.organicmaps.bookmarks.BookmarkCategoriesActivity::class.java))
    }
}
