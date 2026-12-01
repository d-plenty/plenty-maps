package family.plenty.maps.sync

import android.content.Context
import android.net.Uri
import android.util.Base64
import android.util.Log
import androidx.documentfile.provider.DocumentFile
import androidx.work.Constraints
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import family.plenty.maps.data.Prefs
import family.plenty.maps.work.Background
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.TimeUnit

/**
 * Sync through a folder instead of directly: a folder that Syncthing or the Nextcloud app keeps in step,
 * or a WebDAV address (Nextcloud, ownCloud, most NAS boxes). Each device writes its own file
 * ("<device id>.plentysync") and merges everyone else's.
 */
object FolderSync {
    private const val TAG = "PlentyFolderSync"
    private const val EXT = ".plentysync"
    private const val WORK = "folder-sync"

    /** Run one folder sync now. Returns a sentence for the screen. */
    suspend fun run(context: Context): String {
        val prefs = Prefs.get(context)
        val kind = prefs.flowOnce(Prefs.FolderSyncKind)
        if (kind == "off") return "Folder sync is off."
        if (!Background.engineReady()) return "The map engine didn't start."
        val store: Store = when (kind) {
            "folder" -> SafStore(context, prefs.flowOnce(Prefs.FolderSyncUri).ifBlank { return "Choose a folder first." })
            "webdav" -> DavStore(prefs.flowOnce(Prefs.WebDavUrl).ifBlank { return "Enter the WebDAV address first." },
                prefs.flowOnce(Prefs.WebDavUser), prefs.flowOnce(Prefs.WebDavPassword))
            else -> return "Folder sync is off."
        }
        return try {
            val myId = Identity.id(context)
            val results = mutableListOf<String>()
            val others = withContext(Dispatchers.IO) { store.list() }.filter { it != myId }
            for (id in others) {
                val bytes = withContext(Dispatchers.IO) { store.read(id) } ?: continue
                val theirs = runCatching { Snapshot.unpack(bytes) }.getOrNull() ?: continue
                val mine = withContext(Dispatchers.Main) { Snapshot.mine(context) }
                val summary = withContext(Dispatchers.Main) { Snapshot.merge(context, mine, theirs) }
                results += "${theirs.deviceName}: $summary"
            }
            val mine = withContext(Dispatchers.Main) { Snapshot.mine(context) }
            withContext(Dispatchers.IO) { store.write(myId, Snapshot.pack(mine)) }
            prefs.set(Prefs.LastFolderSync, System.currentTimeMillis().toString())
            if (results.isEmpty()) "Synced. No other devices in this folder yet." else results.joinToString("\n")
        } catch (e: Exception) {
            Log.w(TAG, "Folder sync failed", e)
            "Folder sync failed: ${e.message ?: e.javaClass.simpleName}"
        }
    }

    /** Sync every few hours in the background while folder sync is on. */
    fun schedule(context: Context, on: Boolean, webdav: Boolean) {
        val wm = WorkManager.getInstance(context)
        if (!on) { wm.cancelUniqueWork(WORK); return }
        val c = Constraints.Builder().setRequiredNetworkType(if (webdav) NetworkType.CONNECTED else NetworkType.NOT_REQUIRED)
            .setRequiresBatteryNotLow(true).build()
        wm.enqueueUniquePeriodicWork(WORK, ExistingPeriodicWorkPolicy.UPDATE,
            PeriodicWorkRequestBuilder<FolderSyncWorker>(6, TimeUnit.HOURS).setConstraints(c).build())
    }

    private interface Store {
        fun list(): List<String>
        fun read(id: String): ByteArray?
        fun write(id: String, bytes: ByteArray)
    }

    private class SafStore(val context: Context, uri: String) : Store {
        val dir: DocumentFile = DocumentFile.fromTreeUri(context, Uri.parse(uri)) ?: error("Can't open the folder. Choose it again.")
        init { require(dir.canWrite()) { "Plenty Maps can't write to that folder any more. Choose it again." } }
        override fun list() = dir.listFiles().mapNotNull { it.name?.takeIf { n -> n.endsWith(EXT) }?.removeSuffix(EXT) }
        override fun read(id: String) = dir.findFile(id + EXT)?.let { f -> context.contentResolver.openInputStream(f.uri)?.use { it.readBytes() } }
        override fun write(id: String, bytes: ByteArray) {
            val f = dir.findFile(id + EXT) ?: dir.createFile("application/octet-stream", id + EXT) ?: error("Couldn't create the sync file.")
            context.contentResolver.openOutputStream(f.uri, "wt")?.use { it.write(bytes) } ?: error("Couldn't write the sync file.")
        }
    }

    /** Plain WebDAV with an index file, so it only needs GET and PUT. */
    private class DavStore(base: String, val user: String, val password: String) : Store {
        val root = if (base.endsWith("/")) base else "$base/"
        // The user name and password go with every request, so plain http is only allowed on your own network.
        init { require(root.startsWith("https://") || (root.startsWith("http://") && LocalNet.isLocal(Uri.parse(root).host.orEmpty()))) { "The address must start with https:// (http:// only works for a server on your own network)" } }

        private fun open(name: String, method: String): HttpURLConnection {
            val c = URL(root + Uri.encode(name)).openConnection() as HttpURLConnection
            c.requestMethod = method; c.connectTimeout = 20_000; c.readTimeout = 60_000
            if (user.isNotBlank()) c.setRequestProperty("Authorization",
                "Basic " + Base64.encodeToString("$user:$password".toByteArray(), Base64.NO_WRAP))
            return c
        }

        private fun get(name: String): ByteArray? {
            val c = open(name, "GET")
            return when (c.responseCode) {
                200 -> c.inputStream.use { it.readBytes() }
                404 -> null
                401, 403 -> error("The server refused the user name or password.")
                else -> error("The server answered ${c.responseCode}.")
            }
        }

        private fun put(name: String, bytes: ByteArray) {
            val c = open(name, "PUT"); c.doOutput = true
            c.setRequestProperty("Content-Type", "application/octet-stream")
            c.setFixedLengthStreamingMode(bytes.size)
            c.outputStream.use { it.write(bytes) }
            if (c.responseCode !in 200..299) error("The server wouldn't save the file (${c.responseCode}). Does the folder exist?")
        }

        override fun list(): List<String> {
            val idx = get("devices.json") ?: return emptyList()
            val arr = JSONArray(String(idx)); return (0 until arr.length()).map { arr.getString(it) }
        }
        override fun read(id: String) = get(id + EXT)
        override fun write(id: String, bytes: ByteArray) {
            put(id + EXT, bytes)
            val ids = (list() + id).distinct()
            put("devices.json", JSONArray(ids).toString().toByteArray())
        }
    }
}

class FolderSyncWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        val msg = FolderSync.run(applicationContext)
        if (Prefs.get(applicationContext).flowOnce(Prefs.NotifySync) && !msg.startsWith("Folder sync failed") && !msg.contains("up to date")) {
            Background.notify(applicationContext, 4301, "Sync finished", msg.lineSequence().first(),
                android.content.Intent(applicationContext, family.plenty.maps.MainActivity::class.java))
        }
        return if (msg.startsWith("Folder sync failed")) Result.retry() else Result.success()
    }
}

/** An address on your own network: private, link-local, loopback, Tailscale, or a local name. */
internal object LocalNet {
    fun isLocal(host: String): Boolean {
        val h = host.trim().trim('[', ']').lowercase().trimEnd('.')
        if (h.isEmpty()) return false
        if (h == "localhost" || h.endsWith(".local") || h.endsWith(".lan") || h.endsWith(".home.arpa") || h.endsWith(".internal") || h.endsWith(".ts.net")) return true
        val literal = Regex("^[0-9.]+$").matches(h) || h.contains(':')
        if (!literal) return !h.contains('.')
        val ip = try { java.net.InetAddress.getByName(h) } catch (_: Exception) { return false }
        if (ip.isLoopbackAddress || ip.isLinkLocalAddress || ip.isSiteLocalAddress) return true
        val b = ip.address
        return when (ip) {
            is java.net.Inet4Address -> (b[0].toInt() and 0xFF) == 100 && (b[1].toInt() and 0xC0) == 64
            is java.net.Inet6Address -> (b[0].toInt() and 0xFE) == 0xFC
            else -> false
        }
    }
}
