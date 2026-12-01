package family.plenty.maps.sync

import android.content.Context
import android.net.Uri
import android.net.nsd.NsdManager
import android.net.nsd.NsdServiceInfo
import android.os.Build
import android.util.Base64
import android.util.Log
import family.plenty.maps.data.Prefs
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import org.json.JSONArray
import org.json.JSONObject
import java.io.DataInputStream
import java.io.DataOutputStream
import java.net.Inet4Address
import java.net.InetSocketAddress
import java.net.NetworkInterface
import java.net.ServerSocket
import java.net.Socket
import java.security.MessageDigest
import java.security.SecureRandom
import java.util.UUID
import javax.crypto.Cipher
import javax.crypto.Mac
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.SecretKeySpec

/** This phone's sync identity. */
object Identity {
    suspend fun id(context: Context): String {
        val prefs = Prefs.get(context)
        val cur = prefs.flowOnce(Prefs.DeviceId)
        if (cur.isNotBlank()) return cur
        val made = UUID.randomUUID().toString()
        prefs.set(Prefs.DeviceId, made)
        return made
    }

    suspend fun name(context: Context): String =
        Prefs.get(context).flowOnce(Prefs.DeviceName).ifBlank { (Build.MANUFACTURER.replaceFirstChar { it.uppercase() } + " " + Build.MODEL).trim() }
}

/**
 * Phone-to-phone sync over your own Wi-Fi. Nothing goes through the internet.
 *
 * Pairing: one phone shows a QR code holding its address and a new random secret; the other scans it.
 * Every connection after that proves both sides know the secret (HMAC), and everything sent is
 * encrypted with a key made from it (AES-GCM). Paired phones find each other again with mDNS.
 */
object Sync {
    private const val TAG = "PlentySync"
    private const val SERVICE_TYPE = "_plentymaps._tcp."

    data class Peer(val id: String, val name: String, val secret: String, val host: String, val port: Int, val lastSync: Long)

    data class Status(val listening: Boolean = false, val busy: Boolean = false, val message: String? = null,
                      val pairCode: String? = null, val pairedJustNow: String? = null)

    private val _status = MutableStateFlow(Status())
    val status: StateFlow<Status> = _status.asStateFlow()

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private var server: ServerSocket? = null
    private var serverJob: Job? = null
    private var pendingPairSecret: String? = null
    private val syncing = Mutex()
    private var nsdReg: NsdManager.RegistrationListener? = null
    private var nsdDisc: NsdManager.DiscoveryListener? = null
    private val random = SecureRandom()

    // ---------------- Paired devices ----------------

    suspend fun peers(context: Context): List<Peer> {
        val arr = runCatching { JSONArray(Prefs.get(context).flowOnce(Prefs.Peers)) }.getOrDefault(JSONArray())
        return (0 until arr.length()).map { i ->
            val o = arr.getJSONObject(i)
            Peer(o.getString("id"), o.optString("name"), o.getString("secret"), o.optString("host"), o.optInt("port"), o.optLong("last"))
        }
    }

    private suspend fun savePeers(context: Context, list: List<Peer>) {
        val arr = JSONArray()
        list.forEach { p -> arr.put(JSONObject().put("id", p.id).put("name", p.name).put("secret", p.secret)
            .put("host", p.host).put("port", p.port).put("last", p.lastSync)) }
        Prefs.get(context).set(Prefs.Peers, arr.toString())
    }

    private suspend fun upsert(context: Context, p: Peer) = savePeers(context, peers(context).filter { it.id != p.id } + p)

    suspend fun forget(context: Context, id: String) {
        savePeers(context, peers(context).filter { it.id != id })
        val prefs = Prefs.get(context)
        val rec = runCatching { JSONObject(prefs.flowOnce(Prefs.SyncRecords)) }.getOrDefault(JSONObject())
        rec.remove(id); prefs.set(Prefs.SyncRecords, rec.toString())
    }

    // ---------------- Listening (while the app is open) ----------------

    /** Start listening so paired devices can sync with this one. Safe to call more than once. */
    fun listen(context: Context) {
        if (server != null) return
        val app = context.applicationContext
        try {
            val s = ServerSocket(); s.reuseAddress = true; s.bind(InetSocketAddress(0)); server = s
            serverJob = scope.launch {
                while (true) {
                    val c = try { s.accept() } catch (e: Exception) { break }
                    launch { handleIncoming(app, c) }
                }
            }
            advertise(app, s.localPort)
            _status.value = _status.value.copy(listening = true)
        } catch (e: Exception) {
            Log.w(TAG, "Couldn't listen", e)
        }
    }

    fun stop(context: Context) {
        try { server?.close() } catch (e: Exception) { /* closing */ }
        server = null; serverJob?.cancel(); serverJob = null
        val nsd = context.getSystemService(NsdManager::class.java)
        nsdReg?.let { runCatching { nsd?.unregisterService(it) } }; nsdReg = null
        nsdDisc?.let { runCatching { nsd?.stopServiceDiscovery(it) } }; nsdDisc = null
        pendingPairSecret = null
        _status.value = _status.value.copy(listening = false, pairCode = null)
    }

    private fun advertise(context: Context, port: Int) {
        val nsd = context.getSystemService(NsdManager::class.java) ?: return
        scope.launch {
            val id = Identity.id(context)
            val info = NsdServiceInfo().apply { serviceName = "plentymaps-" + id.take(12); serviceType = SERVICE_TYPE; this.port = port }
            val l = object : NsdManager.RegistrationListener {
                override fun onServiceRegistered(i: NsdServiceInfo) {}
                override fun onRegistrationFailed(i: NsdServiceInfo, code: Int) { Log.w(TAG, "mDNS register failed $code") }
                override fun onServiceUnregistered(i: NsdServiceInfo) {}
                override fun onUnregistrationFailed(i: NsdServiceInfo, code: Int) {}
            }
            nsdReg = l
            runCatching { nsd.registerService(info, NsdManager.PROTOCOL_DNS_SD, l) }
        }
    }

    /** Look for paired devices on this Wi-Fi and sync with any found (the "automatic" part). */
    fun discoverAndSync(context: Context) {
        val app = context.applicationContext
        val nsd = app.getSystemService(NsdManager::class.java) ?: return
        if (nsdDisc != null) return
        val l = object : NsdManager.DiscoveryListener {
            override fun onDiscoveryStarted(t: String) {}
            override fun onDiscoveryStopped(t: String) {}
            override fun onStartDiscoveryFailed(t: String, code: Int) { nsdDisc = null }
            override fun onStopDiscoveryFailed(t: String, code: Int) {}
            override fun onServiceLost(i: NsdServiceInfo) {}
            override fun onServiceFound(i: NsdServiceInfo) {
                if (!i.serviceName.startsWith("plentymaps-")) return
                scope.launch {
                    val prefix = i.serviceName.removePrefix("plentymaps-")
                    if (Identity.id(app).startsWith(prefix)) return@launch
                    val peer = peers(app).firstOrNull { it.id.startsWith(prefix) } ?: return@launch
                    // Only one side starts an automatic sync, so the two phones don't wait on each other.
                    if (Identity.id(app) > peer.id) return@launch
                    if (System.currentTimeMillis() - peer.lastSync < 15 * 60 * 1000) return@launch
                    @Suppress("DEPRECATION")
                    nsd.resolveService(i, object : NsdManager.ResolveListener {
                        override fun onResolveFailed(s: NsdServiceInfo, code: Int) {}
                        override fun onServiceResolved(s: NsdServiceInfo) {
                            @Suppress("DEPRECATION") val host = s.host?.hostAddress ?: return
                            scope.launch { syncWith(app, peer.copy(host = host, port = s.port)) }
                        }
                    })
                }
            }
        }
        nsdDisc = l
        runCatching { nsd.discoverServices(SERVICE_TYPE, NsdManager.PROTOCOL_DNS_SD, l) }.onFailure { nsdDisc = null }
    }

    // ---------------- Pairing ----------------

    /** Show this on screen as a QR code for the other device to scan. */
    suspend fun startPairing(context: Context): String? {
        listen(context)
        val s = server ?: return null
        val host = localAddress() ?: return null
        val secret = newSecret()
        pendingPairSecret = secret
        val code = Uri.Builder().scheme("plentymaps-pair").authority("v1")
            .appendQueryParameter("id", Identity.id(context)).appendQueryParameter("name", Identity.name(context))
            .appendQueryParameter("host", host).appendQueryParameter("port", s.localPort.toString())
            .appendQueryParameter("secret", secret).build().toString()
        _status.value = _status.value.copy(pairCode = code, pairedJustNow = null, message = null)
        return code
    }

    fun isPairCode(text: String) = text.startsWith("plentymaps-pair:")

    /** We scanned another device's code: save it and sync straight away. */
    suspend fun pairWith(context: Context, code: String): String {
        val u = Uri.parse(code)
        val id = u.getQueryParameter("id") ?: return "That code isn't a Plenty Maps pairing code."
        val peer = Peer(id, u.getQueryParameter("name") ?: "Another device", u.getQueryParameter("secret") ?: return "Code is incomplete.",
            u.getQueryParameter("host") ?: return "Code is incomplete.", u.getQueryParameter("port")?.toIntOrNull() ?: return "Code is incomplete.", 0)
        upsert(context, peer)
        return syncWith(context, peer, pairing = true)
    }

    // ---------------- One sync ----------------

    suspend fun syncAll(context: Context): String {
        val list = peers(context)
        if (list.isEmpty()) return "No paired devices yet."
        val lines = mutableListOf<String>()
        for (p in list) lines += "${p.name}: " + syncWith(context, p)
        return lines.joinToString("\n")
    }

    /** Connect to [peer] and swap snapshots. Returns a sentence for the screen. */
    suspend fun syncWith(context: Context, peer: Peer, pairing: Boolean = false): String = syncing.withLock {
        _status.value = _status.value.copy(busy = true, message = "Syncing with ${peer.name}…")
        val msg = try {
            withTimeout(120_000) {
                withContext(Dispatchers.IO) {
                    Socket().use { sock ->
                        sock.connect(InetSocketAddress(peer.host, peer.port), 8000); sock.soTimeout = 60_000
                        val input = DataInputStream(sock.getInputStream()); val output = DataOutputStream(sock.getOutputStream())
                        val n1 = nonce()
                        line(output, JSONObject().put("t", "hello").put("id", Identity.id(context)).put("name", Identity.name(context))
                            .put("nonce", n1).put("pairing", pairing))
                        val ch = JSONObject(readLine(input))
                        require(ch.optString("t") == "challenge") { ch.optString("error", "The other device said no.") }
                        require(same(ch.optString("proof"), hmac(peer.secret, n1))) { "The other device didn't prove it's the one you paired with." }
                        line(output, JSONObject().put("t", "proof").put("proof", hmac(peer.secret, ch.getString("nonce"))))
                        val key = keyFor(peer.secret)
                        val mine = withContext(Dispatchers.Main) { Snapshot.mine(context) }
                        sendBlob(output, encrypt(key, Snapshot.pack(mine)))
                        val theirs = Snapshot.unpack(decrypt(key, readBlob(input)))
                        val summary = withContext(Dispatchers.Main) { Snapshot.merge(context, mine, theirs) }
                        upsert(context, peer.copy(name = theirs.deviceName, lastSync = System.currentTimeMillis()))
                        summary
                    }
                }
            }
        } catch (e: Exception) {
            Log.w(TAG, "Sync with ${peer.name} failed", e)
            "Couldn't reach ${peer.name}. Make sure both are on the same Wi-Fi with Plenty Maps open. (${e.message ?: e.javaClass.simpleName})"
        }
        _status.value = _status.value.copy(busy = false, message = msg)
        msg
    }

    private suspend fun handleIncoming(context: Context, sock: Socket) {
        try {
            sock.use {
                sock.soTimeout = 60_000
                val input = DataInputStream(sock.getInputStream()); val output = DataOutputStream(sock.getOutputStream())
                val hello = JSONObject(readLine(input))
                if (hello.optString("t") != "hello") return
                val theirId = hello.getString("id")
                val known = peers(context).firstOrNull { it.id == theirId }
                val secret = known?.secret ?: pendingPairSecret.takeIf { hello.optBoolean("pairing") }
                if (secret == null) { line(output, JSONObject().put("t", "error").put("error", "Not paired with this device.")); return }
                val n2 = nonce()
                line(output, JSONObject().put("t", "challenge").put("id", Identity.id(context)).put("name", Identity.name(context))
                    .put("nonce", n2).put("proof", hmac(secret, hello.getString("nonce"))))
                val proof = JSONObject(readLine(input))
                if (!same(proof.optString("proof"), hmac(secret, n2))) return
                val peer = Peer(theirId, hello.optString("name", "Another device"), secret, sock.inetAddress.hostAddress ?: "", known?.port ?: 0,
                    known?.lastSync ?: 0)
                if (known == null) { upsert(context, peer); pendingPairSecret = null; _status.value = _status.value.copy(pairedJustNow = peer.name, pairCode = null) }
                syncing.withLock {
                    _status.value = _status.value.copy(busy = true, message = "Syncing with ${peer.name}…")
                    val key = keyFor(secret)
                    val theirs = Snapshot.unpack(decrypt(key, readBlob(input)))
                    val mine = withContext(Dispatchers.Main) { Snapshot.mine(context) }
                    sendBlob(output, encrypt(key, Snapshot.pack(mine)))
                    val summary = withContext(Dispatchers.Main) { Snapshot.merge(context, mine, theirs) }
                    upsert(context, peer.copy(name = theirs.deviceName, lastSync = System.currentTimeMillis()))
                    _status.value = _status.value.copy(busy = false, message = "${peer.name}: $summary")
                }
            }
        } catch (e: Exception) {
            Log.w(TAG, "Incoming sync failed", e)
            _status.value = _status.value.copy(busy = false)
        }
    }

    // ---------------- Wire format ----------------

    private fun line(out: DataOutputStream, o: JSONObject) { val b = (o.toString() + "\n").toByteArray(); out.writeInt(b.size); out.write(b); out.flush() }
    private fun readLine(input: DataInputStream): String { val n = input.readInt(); require(n in 1..65536); val b = ByteArray(n); input.readFully(b); return String(b).trim() }
    private fun sendBlob(out: DataOutputStream, b: ByteArray) { out.writeInt(b.size); out.write(b); out.flush() }
    private fun readBlob(input: DataInputStream): ByteArray { val n = input.readInt(); require(n in 1..(256 * 1024 * 1024)); val b = ByteArray(n); input.readFully(b); return b }

    private fun newSecret(): String { val b = ByteArray(32); random.nextBytes(b); return Base64.encodeToString(b, Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING) }
    private fun nonce(): String { val b = ByteArray(16); random.nextBytes(b); return Base64.encodeToString(b, Base64.NO_WRAP) }

    private fun hmac(secret: String, msg: String): String {
        val mac = Mac.getInstance("HmacSHA256"); mac.init(SecretKeySpec(secret.toByteArray(), "HmacSHA256"))
        return Base64.encodeToString(mac.doFinal(msg.toByteArray()), Base64.NO_WRAP)
    }

    /** Compared in constant time, so a proof can't be guessed a piece at a time. */
    private fun same(a: String, b: String) = MessageDigest.isEqual(a.toByteArray(), b.toByteArray())

    private fun keyFor(secret: String) = SecretKeySpec(MessageDigest.getInstance("SHA-256").digest((secret + "|plenty-sync-key").toByteArray()), "AES")

    private fun encrypt(key: SecretKeySpec, plain: ByteArray): ByteArray {
        val iv = ByteArray(12); random.nextBytes(iv)
        val c = Cipher.getInstance("AES/GCM/NoPadding"); c.init(Cipher.ENCRYPT_MODE, key, GCMParameterSpec(128, iv))
        return iv + c.doFinal(plain)
    }

    private fun decrypt(key: SecretKeySpec, data: ByteArray): ByteArray {
        val c = Cipher.getInstance("AES/GCM/NoPadding"); c.init(Cipher.DECRYPT_MODE, key, GCMParameterSpec(128, data, 0, 12))
        return c.doFinal(data, 12, data.size - 12)
    }

    /** This phone's address on the local network (Wi-Fi or hotspot). */
    fun localAddress(): String? = try {
        NetworkInterface.getNetworkInterfaces().toList().filter { it.isUp && !it.isLoopback }
            .sortedBy { if (it.name.startsWith("wlan")) 0 else if (it.name.startsWith("ap") || it.name.startsWith("swlan")) 1 else 2 }
            .flatMap { it.inetAddresses.toList() }.firstOrNull { it is Inet4Address && it.isSiteLocalAddress }?.hostAddress
    } catch (e: Exception) { null }
}
