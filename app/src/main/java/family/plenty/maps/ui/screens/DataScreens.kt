package family.plenty.maps.ui.screens

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import android.text.format.DateUtils
import android.text.format.Formatter
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Backup
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.QrCodeScanner
import androidx.compose.material.icons.rounded.Route
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.UploadFile
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LifecycleResumeEffect
import family.plenty.maps.data.DataFiles
import family.plenty.maps.data.Prefs
import family.plenty.maps.data.Share
import family.plenty.maps.engine.Engine
import family.plenty.maps.engine.OfflineMaps
import family.plenty.maps.engine.Saved
import family.plenty.maps.ui.components.Group
import family.plenty.maps.ui.components.GroupHeader
import family.plenty.maps.ui.components.ListRow
import family.plenty.maps.ui.components.PrimaryButton
import family.plenty.maps.ui.components.PrivacyNote
import family.plenty.maps.ui.components.RadioRow
import family.plenty.maps.ui.components.SecondaryButton
import family.plenty.maps.work.Background
import kotlinx.coroutines.launch

/** Settings › Your data › Stored on this phone. */
@Composable
fun StoredScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val version by Saved.version.collectAsState()
    var inv by remember { mutableStateOf<DataFiles.Inventory?>(null) }
    var mapBytes by remember { mutableStateOf(0L) }
    var maps by remember { mutableStateOf(0) }
    LaunchedEffect(version) {
        inv = DataFiles.inventory(context)
        if (Engine.state.value == Engine.State.Ready) {
            val d = OfflineMaps.downloadedNow(); maps = d.size; mapBytes = d.sumOf { it.size }
        }
    }
    PageFrame("Stored on this phone", onBack, "Your data") {
        PrivacyNote(Icons.Rounded.Lock, "Plenty Maps has no account and no server. Everything below is kept only on this phone, " +
            "and leaves it only when you share, export, back up or sync it.", Modifier.padding(16.dp))
        val i = inv
        if (i == null) { CircularProgressIndicator(Modifier.padding(24.dp)); return@PageFrame }
        GroupHeader("What's kept")
        Group {
            ListRow("Lists", "${i.lists} lists with ${i.places} places", Icons.Rounded.Star, trailing = null)
            ListRow("Tracks", "${i.tracks} recorded or imported", Icons.Rounded.Route, trailing = null)
            ListRow("Home, Work and parked car", listOfNotNull("Home".takeIf { i.home }, "Work".takeIf { i.work }, "Parked car".takeIf { i.parked })
                .joinToString(", ").ifBlank { "None set" }, Icons.Rounded.Home, trailing = null)
            ListRow("Recently viewed places", "${i.recents}", Icons.Rounded.History, trailing = null)
            ListRow("Search history", "${i.searches} searches", Icons.Rounded.Search, trailing = null)
            ListRow("Offline maps", "$maps maps, ${Formatter.formatShortFileSize(context, mapBytes)}", Icons.Rounded.Map, trailing = null)
            ListRow("Settings", "Your choices in Settings", Icons.Rounded.Settings, divider = false, trailing = null)
        }
        GroupHeader("What isn't")
        Explain("No location history (unless you record a track), no tracking, no ads and no analytics. " +
            "Maps download from CoMaps' servers, which see only which map files you asked for.")
    }
}

/** Settings › Your data › Export. Tick what to include and which file types to make. */
@Composable
fun ExportScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val version by Saved.version.collectAsState()
    val lists = remember(version) { Saved.lists() }
    var picked by remember(lists) { mutableStateOf(lists.map { it.id }.toSet()) }
    var formats by remember { mutableStateOf(setOf(DataFiles.Format.KMZ)) }
    var homeWork by remember { mutableStateOf(true) }
    var settings by remember { mutableStateOf(false) }
    var busy by remember { mutableStateOf(false) }
    var made by remember { mutableStateOf<java.io.File?>(null) }
    var message by remember { mutableStateOf<String?>(null) }
    val save = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("*/*")) { uri ->
        val f = made ?: return@rememberLauncherForActivityResult
        if (uri != null) scope.launch { message = if (DataFiles.copyTo(context, f, uri)) "Saved." else "Couldn't save the file there." }
    }
    fun build(then: (java.io.File) -> Unit) {
        busy = true; message = null
        scope.launch {
            val f = DataFiles.export(context, DataFiles.Choice(picked.toList(), formats, homeWork, settings))
            busy = false
            if (f == null) message = "Nothing to export. Tick at least one list, or Home and Work, or settings." else { made = f; then(f) }
        }
    }

    PageFrame("Export", onBack, "Your data") {
        GroupHeader("Lists")
        Group {
            if (lists.isEmpty()) ListRow("No lists yet", null, trailing = null, divider = false)
            if (lists.size > 1) TickRow("All lists", picked.size == lists.size, { all -> picked = if (all) lists.map { it.id }.toSet() else emptySet() })
            lists.forEach { l ->
                TickRow(l.name, l.id in picked, { on -> picked = if (on) picked + l.id else picked - l.id }, countLine(l.places, l.tracks))
            }
        }
        GroupHeader("Also include")
        Group {
            TickRow("Home, Work and parked car", homeWork, { homeWork = it })
            TickRow("Settings", settings, { settings = it }, "Your choices in Settings")
        }
        GroupHeader("File types")
        Group {
            DataFiles.Format.entries.forEach { f ->
                TickRow(f.label + " (." + f.ext + ")", f in formats, { on -> formats = if (on) formats + f else formats - f }, f.about)
            }
        }
        Explain("Several types or lists come as one zip file. Home, Work and settings go in a small settings file, " +
            "or inside a Plenty Maps backup.")
        Column(Modifier.padding(16.dp)) {
            if (busy) CircularProgressIndicator() else {
                PrimaryButton("Share", { build { Share.file(context, it, DataFiles.mimeOf(it)) } }, icon = Icons.Rounded.Share)
                Spacer(Modifier.height(10.dp))
                SecondaryButton("Save to a file", { build { save.launch(it.name) } }, icon = Icons.Rounded.Save)
            }
            message?.let { Text(it, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 12.dp)) }
        }
    }
}

/** Settings › Your data › Import. Shows what's in a file before anything changes. */
@Composable
fun ImportScreen(onBack: () -> Unit, onScan: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var preview by remember { mutableStateOf<DataFiles.Preview?>(null) }
    var busy by remember { mutableStateOf(false) }
    var result by remember { mutableStateOf<String?>(null) }
    var lists by remember { mutableStateOf(true) }
    var homeWork by remember { mutableStateOf(true) }
    var settings by remember { mutableStateOf(true) }
    fun look(uri: Uri) {
        busy = true; result = null; preview = null
        scope.launch {
            val p = DataFiles.preview(context, uri)
            busy = false
            if (p == null) result = "Couldn't open that file." else { preview = p; homeWork = p.hasHomeWork; settings = false }
        }
    }
    val pick = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri -> if (uri != null) look(uri) }
    LaunchedEffect(Unit) { DataFiles.pendingImport?.let { DataFiles.pendingImport = null; look(it) } }

    PageFrame("Import", onBack, "Your data") {
        Explain("Bring in places and tracks from KML, KMZ, GPX, GeoJSON or CSV files, or restore a Plenty Maps backup. " +
            "You'll see what's inside before anything is added.")
        Column(Modifier.padding(horizontal = 16.dp)) {
            PrimaryButton("Choose a file", { pick.launch(arrayOf("*/*")) }, icon = Icons.Rounded.UploadFile)
            Spacer(Modifier.height(10.dp))
            SecondaryButton("Scan a QR code", onScan, icon = Icons.Rounded.QrCodeScanner)
        }
        if (busy) CircularProgressIndicator(Modifier.padding(24.dp))
        preview?.let { p ->
            GroupHeader("In this file")
            Group {
                ListRow(p.fileName, kindLabel(p.kind), trailing = null)
                if (p.kind != DataFiles.Kind.SETTINGS && p.kind != DataFiles.Kind.UNKNOWN)
                    ListRow(countLine(p.places, p.tracks), p.lists.take(5).joinToString(", ").ifBlank { null }, trailing = null, divider = false)
            }
            if (p.kind == DataFiles.Kind.UNKNOWN) {
                Explain("Plenty Maps can't read this kind of file. Try KML, KMZ, GPX, GeoJSON, CSV or a Plenty Maps backup.")
            } else {
                GroupHeader("Bring in")
                Group {
                    if (p.kind != DataFiles.Kind.SETTINGS) TickRow("Places and tracks", lists, { lists = it },
                        if (p.kind == DataFiles.Kind.BACKUP) "Added as lists; lists you already have stay as they are" else "Added as a new list")
                    if (p.hasHomeWork) TickRow("Home, Work and parked car", homeWork, { homeWork = it }, "Replaces yours")
                    if (p.hasSettings) TickRow("Settings", settings, { settings = it }, "Replaces your choices in Settings")
                }
                Column(Modifier.padding(16.dp)) {
                    PrimaryButton("Import", {
                        busy = true
                        scope.launch {
                            result = DataFiles.import(context, p, lists, homeWork, settings)
                            busy = false; preview = null
                        }
                    }, icon = Icons.Rounded.UploadFile)
                }
            }
        }
        result?.let { Text(it, style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(16.dp)) }
    }
}

private fun kindLabel(k: DataFiles.Kind) = when (k) {
    DataFiles.Kind.KML -> "KML file"
    DataFiles.Kind.KMZ -> "KMZ file"
    DataFiles.Kind.GPX -> "GPX file"
    DataFiles.Kind.GEOJSON -> "GeoJSON file"
    DataFiles.Kind.CSV -> "CSV file"
    DataFiles.Kind.BACKUP -> "Plenty Maps backup"
    DataFiles.Kind.SETTINGS -> "Plenty Maps settings"
    DataFiles.Kind.UNKNOWN -> "Unknown file type"
}

/** Settings › Your data › Backups. A folder you pick, how often, and how many to keep. */
@Composable
fun BackupsScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val prefs = Prefs.get(context)
    val folder by prefs.flow(Prefs.BackupFolder).collectAsState(initial = "")
    val every by prefs.flow(Prefs.BackupEvery).collectAsState(initial = "off")
    val keep by prefs.flow(Prefs.BackupKeep).collectAsState(initial = "5")
    val last by prefs.flow(Prefs.LastBackup).collectAsState(initial = "")
    var status by remember { mutableStateOf<String?>(null) }
    var busy by remember { mutableStateOf(false) }
    val pickFolder = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocumentTree()) { uri ->
        if (uri != null) {
            try {
                context.contentResolver.takePersistableUriPermission(uri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION)
            } catch (e: SecurityException) { /* some pickers don't offer it; we'll find out on the first backup */ }
            scope.launch { prefs.set(Prefs.BackupFolder, uri.toString()); if (every == "off") prefs.set(Prefs.BackupEvery, "weekly") }
        }
    }

    PageFrame("Backups", onBack, "Your data") {
        Explain("A backup is one zip file with all your lists, tracks, Home, Work and settings. Put it in a folder that's copied " +
            "somewhere safe (Nextcloud, Syncthing, a USB stick) and you can restore it on any phone with Import.")
        GroupHeader("Folder")
        Group {
            ListRow(if (folder.isBlank()) "Choose a folder" else folderLabel(folder), if (folder.isBlank()) null else "Tap to change",
                Icons.Rounded.Folder, divider = false, onClick = { pickFolder.launch(null) })
        }
        GroupHeader("Back up automatically")
        Group {
            listOf("off" to "Off", "daily" to "Every day", "weekly" to "Every week").forEachIndexed { i, (v, l) ->
                RadioRow(l, every == v, { scope.launch { prefs.set(Prefs.BackupEvery, v) } }, divider = i < 2)
            }
        }
        GroupHeader("Keep")
        Group {
            listOf("3", "5", "10").forEachIndexed { i, v ->
                RadioRow("The last $v backups", keep == v, { scope.launch { prefs.set(Prefs.BackupKeep, v) } }, divider = i < 2)
            }
        }
        Column(Modifier.padding(16.dp)) {
            if (busy) CircularProgressIndicator() else PrimaryButton("Back up now", {
                if (folder.isBlank()) { pickFolder.launch(null); return@PrimaryButton }
                busy = true
                scope.launch { status = Background.backupNow(context); busy = false }
            }, icon = Icons.Rounded.Backup)
            val lastText = last.toLongOrNull()?.let { "Last backup " + DateUtils.getRelativeTimeSpanString(it).toString().lowercase() }
            Text(status ?: lastText ?: "No backups yet", style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 12.dp))
        }
    }
}

fun folderLabel(uri: String): String = try {
    Uri.decode(Uri.parse(uri).lastPathSegment ?: uri).substringAfter(':').ifBlank { "Chosen folder" }
} catch (e: Exception) { "Chosen folder" }

/** Settings › Your data › Clear search history. */
@Composable
fun ClearHistoryScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var done by remember { mutableStateOf(false) }
    PageFrame("Clear search history", onBack, "Your data") {
        Explain("This forgets what you've searched for and the places you've recently looked at. Your lists, tracks and maps stay.")
        Column(Modifier.padding(16.dp)) {
            if (done) Text("Cleared.", style = MaterialTheme.typography.titleMedium)
            else PrimaryButton("Clear history", {
                scope.launch {
                    DataFiles.deleteEverything(context, lists = false, places = false, history = true, settings = false, maps = false)
                    done = true
                }
            }, icon = Icons.Rounded.History)
        }
    }
}

/** Settings › Your data › Delete everything. */
@Composable
fun DeleteAllScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var lists by remember { mutableStateOf(true) }
    var places by remember { mutableStateOf(true) }
    var history by remember { mutableStateOf(true) }
    var settings by remember { mutableStateOf(true) }
    var maps by remember { mutableStateOf(false) }
    var confirm by remember { mutableStateOf(false) }
    var done by remember { mutableStateOf(false) }
    PageFrame("Delete everything", onBack, "Your data") {
        Explain("Pick what to delete from this phone. There's no undo, so export or back up first if you might want it again.")
        Group {
            TickRow("Lists, places and tracks", lists, { lists = it })
            TickRow("Home, Work and parked car", places, { places = it })
            TickRow("Search history and recent places", history, { history = it })
            TickRow("Settings", settings, { settings = it })
            TickRow("Downloaded maps", maps, { maps = it }, "You'll need to download them again")
        }
        Column(Modifier.padding(16.dp)) {
            if (done) Text("Deleted.", style = MaterialTheme.typography.titleMedium)
            else PrimaryButton("Delete", { confirm = true }, icon = Icons.Rounded.DeleteForever,
                color = family.plenty.maps.ui.theme.LocalPlentyColors.current.danger)
        }
    }
    if (confirm) AlertDialog(
        onDismissRequest = { confirm = false },
        title = { Text("Delete for good?") },
        text = { Text("What you ticked will be deleted from this phone straight away.") },
        confirmButton = { TextButton(onClick = {
            confirm = false
            scope.launch { DataFiles.deleteEverything(context, lists, places, history, settings, maps); done = true }
        }) { Text("Delete") } },
        dismissButton = { TextButton(onClick = { confirm = false }) { Text("Cancel") } },
    )
}

/** Settings › Your data › Permissions: what the app is allowed, and a way to change it. */
@Composable
fun PermissionsScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    var tick by remember { mutableStateOf(0) }
    LifecycleResumeEffect(Unit) { tick++; onPauseOrDispose { } }
    fun has(p: String) = ContextCompat.checkSelfPermission(context, p) == PackageManager.PERMISSION_GRANTED
    val openSettings = {
        context.startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", context.packageName, null))
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    }
    PageFrame("Permissions", onBack, "Your data") {
        Explain("Plenty Maps only asks for what a feature needs, when you first use it. Change any of these in Android's settings.")
        androidx.compose.runtime.key(tick) { Group {
            ListRow("Location", when {
                has(Manifest.permission.ACCESS_FINE_LOCATION) -> "Allowed (precise): blue dot, directions, tracks"
                has(Manifest.permission.ACCESS_COARSE_LOCATION) -> "Allowed (approximate): turn on precise for directions"
                else -> "Not allowed"
            }, Icons.Rounded.MyLocation, onClick = openSettings)
            ListRow("Notifications", if (Build.VERSION.SDK_INT < 33 || has(Manifest.permission.POST_NOTIFICATIONS)) "Allowed: navigation, recording, new maps"
                else "Not allowed", Icons.Rounded.Notifications, onClick = openSettings)
            ListRow("Camera", if (has(Manifest.permission.CAMERA)) "Allowed: scanning QR codes" else "Asked for when you scan a QR code",
                Icons.Rounded.CameraAlt, divider = false, onClick = openSettings)
        } }
    }
}
