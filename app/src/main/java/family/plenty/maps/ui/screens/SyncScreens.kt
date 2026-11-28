package family.plenty.maps.ui.screens

import android.text.format.DateUtils
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Cloud
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Devices
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.QrCode2
import androidx.compose.material.icons.rounded.QrCodeScanner
import androidx.compose.material.icons.rounded.Sync
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanOptions
import family.plenty.maps.data.Prefs
import family.plenty.maps.data.Share
import family.plenty.maps.sync.FolderSync
import family.plenty.maps.sync.Identity
import family.plenty.maps.sync.Sync
import family.plenty.maps.ui.Incoming
import family.plenty.maps.ui.components.Group
import family.plenty.maps.ui.components.GroupHeader
import family.plenty.maps.ui.components.ListRow
import family.plenty.maps.ui.components.PrimaryButton
import family.plenty.maps.ui.components.RadioRow
import family.plenty.maps.ui.components.SecondaryButton
import kotlinx.coroutines.launch

/** Opens the camera to scan a QR code; [onResult] gets the text inside it. */
@Composable
fun rememberQrScanner(onResult: (String) -> Unit): () -> Unit {
    val launcher = rememberLauncherForActivityResult(ScanContract()) { r -> r.contents?.let(onResult) }
    return {
        launcher.launch(ScanOptions().setDesiredBarcodeFormats(ScanOptions.QR_CODE).setPrompt("Point at a Plenty Maps or map QR code")
            .setBeepEnabled(false).setOrientationLocked(false))
    }
}

/** Settings › Sync and sharing › Scan a code. Places open on the map; pairing codes pair. */
@Composable
fun ScanScreen(onBack: () -> Unit, onHome: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var message by remember { mutableStateOf<String?>(null) }
    var busy by remember { mutableStateOf(false) }
    val scan = rememberQrScanner { text ->
        when {
            Sync.isPairCode(text) -> { busy = true; scope.launch { message = Sync.pairWith(context, text); busy = false } }
            else -> {
                val p = Share.parsePlace(text)
                if (p != null) { Incoming.post(Incoming.Request.ShowPlace(p.lat, p.lon, p.name)); onHome() }
                else message = "That code doesn't hold a place or a Plenty Maps pairing code."
            }
        }
    }
    LaunchedEffect(Unit) { scan() }
    PageFrame("Scan a code", onBack, "Sync and sharing") {
        Explain("Scan a place someone shared, or another device's pairing code.")
        Column(Modifier.padding(16.dp)) {
            if (busy) CircularProgressIndicator() else PrimaryButton("Scan", scan, icon = Icons.Rounded.QrCodeScanner)
            message?.let { Text(it, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(top = 12.dp)) }
        }
    }
}

/** Settings › Sync and sharing › Pair a new device. */
@Composable
fun PairScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val status by Sync.status.collectAsState()
    var code by remember { mutableStateOf<String?>(null) }
    var showing by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }
    var busy by remember { mutableStateOf(false) }
    val scan = rememberQrScanner { text ->
        if (!Sync.isPairCode(text)) { message = "That isn't a Plenty Maps pairing code." }
        else { busy = true; scope.launch { message = Sync.pairWith(context, text); busy = false } }
    }

    PageFrame("Pair a new device", onBack, "Sync and sharing") {
        Explain("Pair two phones (or a phone and a tablet) on the same Wi-Fi. One shows a code, the other scans it. " +
            "After that they sync your lists, tracks, Home and Work whenever both have Plenty Maps open on the same Wi-Fi. " +
            "Nothing goes through the internet, and everything sent is encrypted.")
        Column(Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            if (!showing) {
                PrimaryButton("Show my code", {
                    showing = true
                    scope.launch {
                        code = Sync.startPairing(context)
                        if (code == null) message = "Connect to Wi-Fi (or turn on a hotspot) first, then try again."
                    }
                }, icon = Icons.Rounded.QrCode2)
                Spacer(Modifier.height(10.dp))
                SecondaryButton("Scan the other device's code", scan, icon = Icons.Rounded.QrCodeScanner)
            } else {
                code?.let { c ->
                    val img = remember(c) { Share.qr(c) }
                    Box(Modifier.background(Color.White, RoundedCornerShape(16.dp)).padding(12.dp)) {
                        Image(img, "Pairing code", Modifier.size(240.dp))
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(if (status.pairedJustNow != null) "Paired with ${status.pairedJustNow}." else "On the other device: Settings › Sync and sharing › " +
                        "Pair a new device › Scan the other device's code. Keep this screen open.",
                        style = MaterialTheme.typography.bodyMedium)
                }
                Spacer(Modifier.height(10.dp))
                TextButton(onClick = { showing = false; code = null }) { Text("Done") }
            }
            if (busy || status.busy) CircularProgressIndicator(Modifier.padding(12.dp))
            (message ?: status.message)?.let { Text(it, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(top = 12.dp)) }
        }
    }
}

/** Settings › Sync and sharing › Paired devices. */
@Composable
fun PairedDevicesScreen(onBack: () -> Unit, onPair: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val status by Sync.status.collectAsState()
    var peers by remember { mutableStateOf<List<Sync.Peer>>(emptyList()) }
    var myName by remember { mutableStateOf("") }
    var forgetting by remember { mutableStateOf<Sync.Peer?>(null) }
    var renaming by remember { mutableStateOf(false) }
    var tick by remember { mutableStateOf(0) }
    LaunchedEffect(tick, status.message) { peers = Sync.peers(context); myName = Identity.name(context) }

    PageFrame("Paired devices", onBack, "Sync and sharing") {
        GroupHeader("This device")
        Group { ListRow(myName, "Tap to rename", Icons.Rounded.Devices, divider = false, onClick = { renaming = true }) }
        GroupHeader("Paired with")
        Group {
            if (peers.isEmpty()) ListRow("No devices yet", "Pair one to start syncing", trailing = null, onClick = onPair, divider = false)
            peers.forEachIndexed { i, p ->
                ListRow(p.name, if (p.lastSync > 0) "Last synced " + DateUtils.getRelativeTimeSpanString(p.lastSync).toString().lowercase() else "Not synced yet",
                    Icons.Rounded.Devices, divider = i < peers.lastIndex,
                    onClick = { scope.launch { Sync.syncWith(context, p); tick++ } },
                    trailing = { IconButton(onClick = { forgetting = p }) { Icon(Icons.Rounded.Delete, "Forget ${p.name}") } })
            }
        }
        Explain("Tap a device to sync with it now. Both need Plenty Maps open on the same Wi-Fi.")
        Column(Modifier.padding(16.dp)) {
            if (status.busy) CircularProgressIndicator() else {
                PrimaryButton("Sync with all now", { scope.launch { Sync.syncAll(context); tick++ } }, icon = Icons.Rounded.Sync)
                Spacer(Modifier.height(10.dp))
                SecondaryButton("Pair a new device", onPair, icon = Icons.Rounded.QrCode2)
            }
            status.message?.let { Text(it, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 12.dp)) }
        }
    }
    forgetting?.let { p ->
        AlertDialog(onDismissRequest = { forgetting = null }, title = { Text("Forget ${p.name}?") },
            text = { Text("They'll stop syncing. Nothing is deleted from either device.") },
            confirmButton = { TextButton(onClick = { forgetting = null; scope.launch { Sync.forget(context, p.id); tick++ } }) { Text("Forget") } },
            dismissButton = { TextButton(onClick = { forgetting = null }) { Text("Cancel") } })
    }
    if (renaming) NameDialog("Name this device", myName, "Save", onDone = { n ->
        renaming = false; scope.launch { Prefs.get(context).set(Prefs.DeviceName, n); tick++ }
    }, onDismiss = { renaming = false })
}

/** Settings › Sync and sharing › Folder sync. */
@Composable
fun FolderSyncScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val prefs = Prefs.get(context)
    val kind by prefs.flow(Prefs.FolderSyncKind).collectAsState(initial = "off")
    val folder by prefs.flow(Prefs.FolderSyncUri).collectAsState(initial = "")
    val savedUrl by prefs.flow(Prefs.WebDavUrl).collectAsState(initial = "")
    val savedUser by prefs.flow(Prefs.WebDavUser).collectAsState(initial = "")
    val last by prefs.flow(Prefs.LastFolderSync).collectAsState(initial = "")
    var url by remember(savedUrl) { mutableStateOf(savedUrl) }
    var user by remember(savedUser) { mutableStateOf(savedUser) }
    var password by remember { mutableStateOf("") }
    var busy by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }
    val pick = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocumentTree()) { uri ->
        if (uri != null) {
            runCatching { context.contentResolver.takePersistableUriPermission(uri,
                android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION or android.content.Intent.FLAG_GRANT_WRITE_URI_PERMISSION) }
            scope.launch { prefs.set(Prefs.FolderSyncUri, uri.toString()); prefs.set(Prefs.FolderSyncKind, "folder"); FolderSync.schedule(context, true, false) }
        }
    }
    fun setKind(k: String) = scope.launch {
        prefs.set(Prefs.FolderSyncKind, k)
        FolderSync.schedule(context, k != "off" && (k == "webdav" || folder.isNotBlank()), k == "webdav")
    }

    PageFrame("Folder sync", onBack, "Sync and sharing") {
        Explain("Sync through a folder instead: one that Syncthing or the Nextcloud app keeps up to date, or straight to a " +
            "WebDAV server (Nextcloud, ownCloud and most NAS boxes). Each device keeps its own file there and merges the others'. " +
            "Runs every few hours, and whenever you tap Sync now.")
        Group {
            RadioRow("Off", kind == "off", { setKind("off") })
            RadioRow("A folder on this phone", kind == "folder", { if (folder.isBlank()) pick.launch(null) else setKind("folder") },
                "For Syncthing, or the Nextcloud app's synced folder")
            RadioRow("A WebDAV server", kind == "webdav", { setKind("webdav") }, "Nextcloud, ownCloud, a NAS", divider = false)
        }
        if (kind == "folder") {
            GroupHeader("Folder")
            Group { ListRow(if (folder.isBlank()) "Choose a folder" else folderLabel(folder), "Tap to change", Icons.Rounded.Folder,
                divider = false, onClick = { pick.launch(null) }) }
        }
        if (kind == "webdav") {
            GroupHeader("Server")
            Column(Modifier.padding(horizontal = 16.dp)) {
                OutlinedTextField(url, { url = it }, label = { Text("Folder address") }, singleLine = true, modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("https://cloud.example.com/remote.php/dav/files/you/Plenty Maps/") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri))
                OutlinedTextField(user, { user = it }, label = { Text("User name") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(password, { password = it }, label = { Text("Password or app password") }, singleLine = true,
                    visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password))
                Text("Make the folder on the server first. Use an app password if your server offers them. Saved only on this phone.",
                    style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(vertical = 6.dp))
                SecondaryButton("Save server details", {
                    scope.launch {
                        prefs.set(Prefs.WebDavUrl, url.trim()); prefs.set(Prefs.WebDavUser, user.trim())
                        if (password.isNotEmpty()) prefs.set(Prefs.WebDavPassword, password)
                        message = "Saved."
                    }
                }, icon = Icons.Rounded.Cloud)
            }
        }
        if (kind != "off") Column(Modifier.padding(16.dp)) {
            if (busy) CircularProgressIndicator() else PrimaryButton("Sync now", {
                busy = true; scope.launch { message = FolderSync.run(context); busy = false }
            }, icon = Icons.Rounded.Sync)
            val lastText = last.toLongOrNull()?.let { "Last synced " + DateUtils.getRelativeTimeSpanString(it).toString().lowercase() }
            (message ?: lastText)?.let { Text(it, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 12.dp)) }
        }
    }
}
