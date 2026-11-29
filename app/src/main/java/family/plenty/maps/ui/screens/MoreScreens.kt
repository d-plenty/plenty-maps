package family.plenty.maps.ui.screens

import android.text.format.Formatter
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddLocationAlt
import androidx.compose.material.icons.rounded.BugReport
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.automirrored.rounded.Login
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.QrCode2
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import app.organicmaps.sdk.Framework
import app.organicmaps.sdk.maplayer.Mode
import app.organicmaps.sdk.settings.MapLanguageCode
import app.organicmaps.sdk.settings.StoragePathManager
import app.organicmaps.sdk.util.Config
import family.plenty.maps.BuildConfig
import family.plenty.maps.data.Links
import family.plenty.maps.data.Prefs
import family.plenty.maps.data.Share
import family.plenty.maps.engine.Engine
import family.plenty.maps.ui.components.Group
import family.plenty.maps.ui.components.GroupHeader
import family.plenty.maps.ui.components.ListRow
import family.plenty.maps.ui.components.PrimaryButton
import family.plenty.maps.ui.components.RadioRow
import family.plenty.maps.ui.components.SecondaryButton
import family.plenty.maps.ui.components.SheetHandle
import family.plenty.maps.ui.components.SwitchRow
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

private val engineReady get() = Engine.state.value == Engine.State.Ready

@Composable
private fun NeedsEngine(content: @Composable () -> Unit) {
    val st by Engine.state.collectAsState()
    if (st == Engine.State.Ready) content() else Explain("This is available once the map has started.")
}

/** The layers button on the map: map look and extra layers. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LayersSheet(onDismiss: () -> Unit, onLegend: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val prefs = Prefs.get(context)
    val look by prefs.flow(Prefs.MapLook).collectAsState(initial = "auto")
    var tick by remember { mutableStateOf(0) }
    ModalBottomSheet(onDismissRequest = onDismiss, sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        dragHandle = { SheetHandle() }) {
        Text("Map layers", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(horizontal = 16.dp))
        GroupHeader("Look")
        Group {
            listOf("auto" to "Follow the theme", "light" to "Light", "dark" to "Dark").forEachIndexed { i, (v, l) ->
                RadioRow(l, look == v, { scope.launch { prefs.set(Prefs.MapLook, v) } }, divider = i < 2)
            }
        }
        GroupHeader("Show on the map")
        Group {
            val layers = listOf(
                Triple(Mode.OUTDOORS, "Outdoors", "Hiking and cycling routes, peaks and huts"),
                Triple(Mode.ISOLINES, "Contour lines", "How steep the ground is"),
                Triple(Mode.SUBWAY, "Public transport", "Train, metro and tram lines"),
            )
            layers.forEachIndexed { i, (mode, title, sub) ->
                val on = remember(tick) { runCatching { mode.isEnabled(context) }.getOrDefault(false) }
                SwitchRow(title, on, { v -> runCatching { mode.setEnabled(context, v) }; tick++ }, sub, divider = i < layers.lastIndex)
            }
        }
        Explain("No live traffic or satellite: Plenty Maps only uses the offline map on this phone.")
        ListRow("What the map colours mean", null, divider = false, onClick = onLegend)
        Spacer(Modifier.navigationBarsPadding().height(12.dp))
    }
}

/** Settings › Map display › What the map colours mean. */
@Composable
fun LegendScreen(onBack: () -> Unit) {
    val items = listOf(
        Triple(Color(0xFFE8A33D), "Motorways and highways", "The thickest orange lines"),
        Triple(Color(0xFFF2D27A), "Main roads", "Yellow"),
        Triple(Color(0xFFFFFFFF), "Streets", "White, with a grey edge"),
        Triple(Color(0xFFB9A27F), "Tracks and dirt roads", "Brown, often dashed"),
        Triple(Color(0xFFD1584A), "Footpaths and hiking trails", "Thin red or dashed lines"),
        Triple(Color(0xFF6E9EC8), "Cycleways", "Thin blue lines"),
        Triple(Color(0xFFB7D9A8), "Parks and nature reserves", "Light green"),
        Triple(Color(0xFF8DBB7A), "Forest and bush", "Darker green"),
        Triple(Color(0xFFA9CFE8), "Water", "Blue"),
        Triple(Color(0xFFD9D4CC), "Buildings", "Grey-beige"),
        Triple(Color(0xFFF1D6D6), "Hospitals and health", "Pink areas"),
        Triple(Color(0xFF7A6A5A), "Railways", "Dark grey with ticks"),
    )
    PageFrame("What the map colours mean", onBack, "Map display") {
        Group {
            items.forEachIndexed { i, (c, title, sub) ->
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(28.dp).background(c, RoundedCornerShape(6.dp)).border(1.dp, Color(0x33000000), RoundedCornerShape(6.dp)))
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Text(title, style = MaterialTheme.typography.bodyLarge)
                        Text(sub, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                if (i < items.lastIndex) Box(Modifier.fillMaxWidth().height(1.dp).background(Color(0x14000000)))
            }
        }
        Explain("Colours are a guide: they can look a little different in dark mode and at different zoom levels.")
    }
}

/** Settings › Map display › Map text size. */
@Composable
fun TextSizeScreen(onBack: () -> Unit) {
    PageFrame("Map text size", onBack, "Map display") {
        NeedsEngine {
            var scale by remember { mutableStateOf(Config.getFontScaleFactor()) }
            Group {
                listOf(1.0 to "Normal", 1.25 to "Bigger", 1.5 to "Biggest", 1.75 to "Huge").forEachIndexed { i, (v, l) ->
                    RadioRow(l, kotlin.math.abs(scale - v) < 0.01, { Config.setFontScaleFactor(v); scale = v }, divider = i < 3)
                }
            }
            Explain("This changes the names on the map. The rest of the app follows your phone's text size.")
        }
    }
}

/** Settings › Map display › Map language. */
@Composable
fun MapLanguageScreen(onBack: () -> Unit) {
    PageFrame("Map language", onBack, "Map display") {
        NeedsEngine {
            var code by remember { mutableStateOf(runCatching { MapLanguageCode.getMapLanguageCode() }.getOrDefault("auto")) }
            var latin by remember { mutableStateOf(runCatching { Config.isTransliteration() }.getOrDefault(false)) }
            val langs = remember {
                runCatching { app.organicmaps.sdk.editor.Editor.nativeGetSupportedLanguages(false).toList() }.getOrDefault(emptyList())
                    .filter { it.code != "default" && it.code != "auto" }.sortedBy { it.name }
            }
            Group {
                SwitchRow("Show names in Latin letters too", latin, { Config.setTransliteration(it); latin = it },
                    "Helps where you can't read the local script", divider = false)
            }
            GroupHeader("Names on the map")
            Group {
                RadioRow("Your phone's language", code == "auto", { MapLanguageCode.setMapLanguageCode("auto"); code = "auto" },
                    "Falls back to local names")
                RadioRow("Local names", code == "default", { MapLanguageCode.setMapLanguageCode("default"); code = "default" },
                    "As people there write them", divider = langs.isNotEmpty())
                langs.forEachIndexed { i, l ->
                    RadioRow(l.name, code == l.code, { MapLanguageCode.setMapLanguageCode(l.code); code = l.code }, divider = i < langs.lastIndex)
                }
            }
        }
    }
}

/** Settings › Offline maps › Where maps are kept. */
@Composable
fun StorageScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var manager by remember { mutableStateOf<StoragePathManager?>(null) }
    var tick by remember { mutableStateOf(0) }
    var moving by remember { mutableStateOf(false) }
    var confirm by remember { mutableStateOf<app.organicmaps.sdk.settings.StorageItem?>(null) }
    var message by remember { mutableStateOf<String?>(null) }
    LaunchedEffect(tick) {
        manager = withContext(Dispatchers.IO) { runCatching { StoragePathManager(context).also { it.scanAvailableStorages() } }.getOrNull() }
    }
    PageFrame("Where maps are kept", onBack, "Offline maps") {
        NeedsEngine {
            val m = manager
            if (m == null || moving) { CircularProgressIndicator(Modifier.padding(24.dp)); if (moving) Explain("Moving your maps. Keep the app open."); return@NeedsEngine }
            Group {
                m.mStorages.forEachIndexed { i, s ->
                    RadioRow(s.mLabel, i == m.mCurrentStorageIndex, { if (i != m.mCurrentStorageIndex && !s.mIsReadonly) confirm = s },
                        Formatter.formatShortFileSize(context, s.mFreeSize) + " free of " + Formatter.formatShortFileSize(context, s.mTotalSize),
                        divider = i < m.mStorages.lastIndex)
                }
            }
            Explain("Moving maps to a memory card frees up space on the phone. It can take a few minutes.")
            message?.let { Explain(it) }
        }
    }
    confirm?.let { target ->
        AlertDialog(onDismissRequest = { confirm = null }, title = { Text("Move maps to ${target.mLabel}?") },
            text = { Text("Your downloaded maps will be moved. Don't close the app until it's done.") },
            confirmButton = { TextButton(onClick = {
                confirm = null
                val m = manager ?: return@TextButton
                val old = m.mStorages.getOrNull(m.mCurrentStorageIndex)?.mPath ?: return@TextButton
                moving = true
                scope.launch {
                    val ok = withContext(Dispatchers.IO) { StoragePathManager.moveStorage(target.mPath, old) }
                    Framework.nativeChangeWritableDir(target.mPath)
                    Config.setStoragePath(target.mPath)
                    message = if (ok) "Done. Your maps are now on ${target.mLabel}." else "Some maps couldn't be moved. Check Offline maps."
                    moving = false; tick++
                }
            }) { Text("Move") } },
            dismissButton = { TextButton(onClick = { confirm = null }) { Text("Cancel") } })
    }
}

/** Settings › Offline maps › Map server. */
@Composable
fun MapServerScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val prefs = Prefs.get(context)
    val saved by prefs.flow(Prefs.MapServer).collectAsState(initial = "")
    var text by remember(saved) { mutableStateOf(saved) }
    var message by remember { mutableStateOf<String?>(null) }
    PageFrame("Map server", onBack, "Offline maps") {
        Explain("Maps normally come from CoMaps' servers. If you run your own mirror, enter its address here. Leave it empty to use CoMaps.")
        Column(Modifier.padding(horizontal = 16.dp)) {
            OutlinedTextField(text, { text = it }, label = { Text("Server address") }, singleLine = true,
                placeholder = { Text("https://maps.example.com/") }, modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri))
            Spacer(Modifier.height(12.dp))
            PrimaryButton("Save", {
                val url = text.trim()
                if (url.isNotEmpty() && !url.startsWith("https://") && !url.startsWith("http://")) { message = "The address must start with https://"; return@PrimaryButton }
                scope.launch {
                    val norm = if (url.isEmpty()) "" else Framework.normalizeServerUrl(url)
                    prefs.set(Prefs.MapServer, norm)
                    if (engineReady) Framework.applyCustomMapDownloadUrl(context, norm)
                    message = if (norm.isEmpty()) "Using CoMaps' servers." else "Saved. New downloads come from $norm"
                }
            })
            Spacer(Modifier.height(8.dp))
            SecondaryButton("Use CoMaps' servers", { text = "" ; scope.launch {
                prefs.set(Prefs.MapServer, ""); if (engineReady) Framework.applyCustomMapDownloadUrl(context, ""); message = "Using CoMaps' servers."
            } })
            message?.let { Text(it, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 12.dp)) }
        }
    }
}

/** Settings › Advanced › Logs. */
@Composable
fun LogsScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var busy by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }
    PageFrame("Logs", onBack, "Advanced") {
        Explain("If something goes wrong, a log helps find out why. It's made only when you tap the button, stays on this phone, " +
            "and you choose where to send it. It can include places you searched for, so look before you share it.")
        Column(Modifier.padding(16.dp)) {
            if (busy) CircularProgressIndicator() else PrimaryButton("Make a log and share it", {
                busy = true
                scope.launch {
                    val f = withContext(Dispatchers.IO) {
                        runCatching {
                            val out = File(context.cacheDir, "logs").apply { mkdirs() }.resolve("plenty-maps-log.txt")
                            val p = Runtime.getRuntime().exec(arrayOf("logcat", "-d", "-v", "time", "--pid=" + android.os.Process.myPid()))
                            val text = p.inputStream.bufferedReader().readText()
                            out.writeText("Plenty Maps ${BuildConfig.VERSION_NAME} on Android ${android.os.Build.VERSION.RELEASE} " +
                                "(${android.os.Build.MANUFACTURER} ${android.os.Build.MODEL})\n\n" + text)
                            out
                        }.getOrNull()
                    }
                    busy = false
                    if (f == null) message = "Couldn't make the log." else Share.file(context, f, "text/plain")
                }
            }, icon = Icons.Rounded.BugReport)
            message?.let { Text(it, modifier = Modifier.padding(top = 12.dp)) }
        }
    }
}

/** Menu › Share my location. */
@Composable
fun ShareLocationScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    var loc by remember { mutableStateOf(runCatching { Engine.organicMaps.locationHelper.savedLocation }.getOrNull()) }
    var showQr by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        family.plenty.maps.engine.LocationControl.findMe()
        repeat(20) { if (loc == null) { kotlinx.coroutines.delay(1000); loc = runCatching { Engine.organicMaps.locationHelper.savedLocation }.getOrNull() } }
    }
    PageFrame("Share my location", onBack) {
        val l = loc
        if (l == null) {
            Explain("Finding where you are… Make sure location is on and allowed for Plenty Maps.")
            CircularProgressIndicator(Modifier.padding(24.dp))
            return@PageFrame
        }
        val here = Share.coordinates(l.latitude, l.longitude)
        Explain("This sends where you are right now, once. It doesn't keep sharing as you move.")
        Group {
            ListRow(here, "Accurate to about ${l.accuracy.toInt()} m", Icons.Rounded.MyLocation, trailing = null, divider = false)
        }
        Column(Modifier.padding(16.dp)) {
            PrimaryButton("Send a link", { Share.text(context, "I'm here:\n" + Share.osmLink(l.latitude, l.longitude), "My location") },
                icon = Icons.Rounded.Share)
            Spacer(Modifier.height(10.dp))
            SecondaryButton("Show a QR code", { showQr = true }, icon = Icons.Rounded.QrCode2)
            Spacer(Modifier.height(10.dp))
            SecondaryButton("Copy coordinates", { Share.copy(context, "My location", here) }, icon = Icons.Rounded.ContentCopy)
        }
    }
    val l = loc
    if (showQr && l != null) ShareSheet("my location", l.latitude, l.longitude, onDismiss = { showQr = false }, onToast = { })
}

/** Menu › Add a place to OpenStreetMap. */
@Composable
fun AddPlaceScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val links = LocalUriHandler.current
    val loc = remember { runCatching { Engine.organicMaps.locationHelper.savedLocation }.getOrNull() }
    PageFrame("Add a place to OpenStreetMap", onBack) {
        Explain("Plenty Maps' maps come from OpenStreetMap, which anyone can improve. Your change reaches everyone's maps, " +
            "including yours, after the next map update.")
        GroupHeader("Easiest: leave a note")
        Group {
            ListRow("Leave a note here", "No account needed. Say what's missing or wrong and a local mapper adds it.",
                Icons.Rounded.AddLocationAlt, divider = false, onClick = {
                    if (loc != null) openWeb(context, Links.osmNote(loc.latitude, loc.longitude)) else links.openUri(Links.OSM)
                })
        }
        GroupHeader("Add it yourself")
        Group {
            ListRow("Open the OpenStreetMap editor here", "Needs a free OpenStreetMap account", Icons.Rounded.Edit, onClick = {
                if (loc != null) openWeb(context, Links.osmEdit(loc.latitude, loc.longitude)) else links.openUri(Links.OSM)
            })
            ListRow("New to mapping?", "OpenStreetMap's beginner's guide", Icons.Rounded.Public, divider = false,
                onClick = { links.openUri(Links.OSM_EDITING_GUIDE) })
        }
        Explain("Tip: tap any place on the map, open its details, and choose \"Fix it on OpenStreetMap\" to leave a note right there.")
    }
}

/** Settings › OpenStreetMap account. Sign-in happens on openstreetmap.org in your browser. */
@Composable
fun OsmLoginScreen(onBack: () -> Unit) {
    val links = LocalUriHandler.current
    PageFrame("OpenStreetMap account", onBack, "Settings") {
        Explain("Adding and fixing places happens on openstreetmap.org, so you sign in there, in your browser. " +
            "Plenty Maps never sees your password.")
        Group {
            ListRow("Sign in on openstreetmap.org", null, Icons.AutoMirrored.Rounded.Login, onClick = { links.openUri(Links.OSM_LOGIN) })
            ListRow("Create a free account", null, Icons.Rounded.Public, onClick = { links.openUri(Links.OSM_SIGNUP) })
            ListRow("See your edits", "Your history on openstreetmap.org", Icons.Rounded.History, divider = false,
                onClick = { links.openUri(Links.OSM_HISTORY) })
        }
    }
}

/** Storage used by the app's own files, for the Stored page and Advanced. */
fun appFilesSize(context: android.content.Context): Long =
    runCatching { context.filesDir.walkTopDown().filter { it.isFile }.sumOf { it.length() } }.getOrDefault(0L)

/** Settings › Navigation › Voice language. */
@Composable
fun VoiceScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    PageFrame("Voice language", onBack, "Navigation") {
        NeedsEngine {
            var tick by remember { mutableStateOf(0) }
            val (voices, selected) = remember(tick) { family.plenty.maps.engine.Routing.voices() }
            if (voices.isEmpty()) {
                Explain("Your phone doesn't have a text-to-speech voice Plenty Maps can use. Install one (for example Speech Services by Google) " +
                    "in Android Settings › System › Languages › Text-to-speech, then come back here.")
                Column(Modifier.padding(16.dp)) {
                    SecondaryButton("Open text-to-speech settings", {
                        runCatching { context.startActivity(android.content.Intent("com.android.settings.TTS_SETTINGS").addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)) }
                    })
                }
                return@NeedsEngine
            }
            Group {
                voices.forEachIndexed { i, v ->
                    RadioRow(v.name, v.code == selected, { family.plenty.maps.engine.Routing.setVoiceLanguage(v.code); tick++ },
                        if (v.installed) null else "Your phone will download this voice first", divider = i < voices.lastIndex)
                }
            }
            Column(Modifier.padding(16.dp)) {
                SecondaryButton("Play a test", { family.plenty.maps.engine.Routing.testVoice() })
            }
        }
    }
}

private val OsmGreen = androidx.compose.ui.graphics.Color(0xFF7EBC6F)
private val OsmDark = androidx.compose.ui.graphics.Color(0xFF2F5A27)

/** Settings › OpenStreetMap: what it is, your account, and how to add and fix places. */
@Composable
fun OsmScreen(onBack: () -> Unit, onAddPlace: () -> Unit) {
    val context = LocalContext.current
    val links = LocalUriHandler.current
    val loc = remember { runCatching { Engine.organicMaps.locationHelper.savedLocation }.getOrNull() }
    PageFrame("OpenStreetMap", onBack, "Settings") {
        androidx.compose.material3.Surface(color = OsmGreen, shape = RoundedCornerShape(24.dp),
            modifier = Modifier.padding(12.dp).fillMaxWidth()) {
            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                androidx.compose.foundation.Image(androidx.compose.ui.res.painterResource(family.plenty.maps.R.drawable.ic_osm_logo),
                    "OpenStreetMap logo", Modifier.size(72.dp))
                Spacer(Modifier.width(14.dp))
                Column {
                    Text("OpenStreetMap", style = MaterialTheme.typography.titleLarge, color = OsmDark)
                    Text("The free map of the world, made by millions of volunteers. Every road, path and place in Plenty Maps comes from it.",
                        style = MaterialTheme.typography.bodyMedium, color = androidx.compose.ui.graphics.Color(0xFF1B3417))
                }
            }
        }
        GroupHeader("Your account")
        Group {
            ListRow("Sign in", "On openstreetmap.org, in your browser", Icons.AutoMirrored.Rounded.Login, onClick = { links.openUri(Links.OSM_LOGIN) })
            ListRow("Create a free account", "Takes a minute; needed to edit the map yourself", Icons.Rounded.Public,
                onClick = { links.openUri(Links.OSM_SIGNUP) })
            ListRow("Your edits", "Your history on openstreetmap.org", Icons.Rounded.History, divider = false,
                onClick = { links.openUri(Links.OSM_HISTORY) })
        }
        GroupHeader("Help the map")
        Group {
            ListRow("Add a place", "A shop, toilet, track or anything missing", Icons.Rounded.AddLocationAlt, onClick = onAddPlace)
            ListRow("Leave a note where you are", "No account needed: a local mapper sorts it out", Icons.Rounded.Edit, divider = false, onClick = {
                if (loc != null) openWeb(context, Links.osmNote(loc.latitude, loc.longitude)) else links.openUri(Links.OSM)
            })
        }
        GroupHeader("How editing works")
        Group {
            HowTo("1", "Notes are the easy way", "Say what's missing or wrong, and where. Anyone can leave one, no account needed. A volunteer who knows the area checks it and updates the map.")
            HowTo("2", "Or edit it yourself", "With a free account you can add and change places in OpenStreetMap's editor in your browser. Tap any place in Plenty Maps, open its details and choose \"Fix it on OpenStreetMap\" to go straight there.")
            HowTo("3", "When you'll see it", "Changes are on openstreetmap.org within minutes. CoMaps turns them into offline maps about once a week, so they reach Plenty Maps with your next map update.")
            HowTo("4", "Keep it real", "Only add what's really there, from what you've seen yourself. Don't copy from Google Maps or other maps: that's not allowed.")
        }
        GroupHeader("Learn more")
        Group {
            ListRow("Beginner's guide", "wiki.openstreetmap.org", Icons.Rounded.Public, onClick = { links.openUri(Links.OSM_EDITING_GUIDE) })
            ListRow("Copyright and licence", "Map data © OpenStreetMap contributors, ODbL", Icons.Rounded.Public,
                onClick = { links.openUri(Links.OSM_COPYRIGHT) })
            ListRow("Support OpenStreetMap", "Donate to the OpenStreetMap Foundation", Icons.Rounded.Public, divider = false,
                onClick = { links.openUri(Links.OSM_DONATE) })
        }
        Explain("Plenty Maps never sees your OpenStreetMap password: you always sign in on openstreetmap.org.")
    }
}

@Composable
private fun HowTo(n: String, title: String, text: String) {
    Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp)) {
        Box(Modifier.size(28.dp).background(OsmGreen, androidx.compose.foundation.shape.CircleShape), contentAlignment = Alignment.Center) {
            Text(n, style = MaterialTheme.typography.labelLarge, color = OsmDark)
        }
        Spacer(Modifier.width(12.dp))
        Column {
            Text(title, style = MaterialTheme.typography.titleSmall)
            Text(text, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
