package family.plenty.maps.ui.screens

import android.text.format.Formatter
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Storage
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import app.organicmaps.sdk.downloader.CountryItem
import app.organicmaps.sdk.downloader.MapManager
import app.organicmaps.sdk.search.MapSearchListener
import app.organicmaps.sdk.search.SearchEngine
import family.plenty.maps.engine.Engine
import family.plenty.maps.engine.MapDownloads
import family.plenty.maps.engine.OfflineMaps
import family.plenty.maps.engine.WorldMap
import family.plenty.maps.engine.rememberOfflineMaps
import family.plenty.maps.ui.components.Group
import family.plenty.maps.ui.components.GroupHeader
import family.plenty.maps.ui.components.ListRow
import family.plenty.maps.ui.components.PlentyTopBar
import family.plenty.maps.ui.components.PrimaryButton
import family.plenty.maps.ui.components.SecondaryButton
import family.plenty.maps.ui.theme.LocalPlentyColors

private fun CountryItem.busy() = status == CountryItem.STATUS_PROGRESS || status == CountryItem.STATUS_ENQUEUED || status == CountryItem.STATUS_APPLYING

/**
 * Asks before downloading on mobile data, then starts the download.
 * Returns a function to call with the map ids to download.
 */
@Composable
fun rememberMapDownloader(): (List<String>) -> Unit {
    val context = LocalContext.current
    var asking by remember { mutableStateOf<List<String>?>(null) }
    asking?.let { ids ->
        val bytes = remember(ids) { MapDownloads.sizeOf(ids) }
        AlertDialog(
            onDismissRequest = { asking = null },
            title = { Text("Download on mobile data?") },
            text = { Text("You're not on Wi-Fi. This will use about ${Formatter.formatShortFileSize(context, bytes)} of mobile data.") },
            confirmButton = { TextButton(onClick = { asking = null; MapDownloads.download(context, ids) }) { Text("Download now") } },
            dismissButton = { TextButton(onClick = { asking = null; MapDownloads.queueForWifi(context, ids) }) { Text("Wait for Wi-Fi") } },
        )
    }
    return { ids ->
        if (ids.isNotEmpty()) {
            if (MapDownloads.onMeteredNetwork(context)) asking = ids else MapDownloads.download(context, ids)
        }
    }
}

/** The world map card: shown until the world overview is downloaded. */
@Composable
fun WorldMapCard(modifier: Modifier = Modifier, compact: Boolean = false) {
    val context = LocalContext.current
    val state by WorldMap.state.collectAsState()
    val engine by Engine.state.collectAsState()
    LaunchedEffect(engine) { WorldMap.check() }
    val s = state
    if (s is WorldMap.State.Ready || s is WorldMap.State.Unknown) return
    Surface(shape = RoundedCornerShape(20.dp), color = MaterialTheme.colorScheme.primaryContainer, modifier = modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.Public, null, tint = MaterialTheme.colorScheme.onPrimaryContainer)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text("World map", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onPrimaryContainer)
                    Text(when (s) {
                        is WorldMap.State.Needed -> "Every country and coastline when zoomed out · ${Formatter.formatShortFileSize(context, s.bytes)}"
                        is WorldMap.State.Downloading -> "Downloading · ${Formatter.formatShortFileSize(context, s.done)} of ${Formatter.formatShortFileSize(context, s.total)}"
                        is WorldMap.State.Failed -> s.message
                        else -> ""
                    }, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onPrimaryContainer)
                }
                if (s !is WorldMap.State.Downloading && !compact) {
                    FilledTonalButton(onClick = { WorldMap.download() }) { Text(if (s is WorldMap.State.Failed) "Try again" else "Download") }
                }
            }
            if (s is WorldMap.State.Downloading) {
                LinearProgressIndicator(progress = { if (s.total > 0) s.done.toFloat() / s.total else 0f },
                    modifier = Modifier.fillMaxWidth().padding(top = 10.dp))
            } else if (compact) {
                TextButton(onClick = { WorldMap.download() }) { Text(if (s is WorldMap.State.Failed) "Try again" else "Download the world map") }
            }
        }
    }
}

/** Menu › Offline maps: what's on this phone, updates, paused downloads, and a way to find more. */
@Composable
fun OfflineMapsScreen(onBack: () -> Unit, onSettings: () -> Unit, onBrowse: () -> Unit, onStorage: () -> Unit) {
    val context = LocalContext.current
    val maps = rememberOfflineMaps()
    val download = rememberMapDownloader()
    var confirmDelete by remember { mutableStateOf<CountryItem?>(null) }
    var confirmUpdate by remember { mutableStateOf(false) }
    val v = maps.version
    val downloaded = remember(v) { maps.downloaded() }
    val update = remember(v) { maps.updateSize() }
    val nearby = remember(v) { maps.aroundMe() }
    val paused = remember(v) { MapDownloads.paused(context) }
    val used = downloaded.sumOf { it.size }
    fun size(b: Long) = Formatter.formatShortFileSize(context, b)

    Column(Modifier.fillMaxSize().background(LocalPlentyColors.current.ground).statusBarsPadding()) {
        PlentyTopBar("Offline maps", onBack, if (downloaded.isEmpty()) null else "${downloaded.size} maps · ${size(used)}") {
            IconButton(onClick = onSettings) { Icon(Icons.Rounded.Settings, "Map update settings") }
        }
        Column(Modifier.verticalScroll(rememberScrollState()).navigationBarsPadding().padding(bottom = 24.dp)) {
            WorldMapCard(Modifier.padding(horizontal = 12.dp, vertical = 8.dp))
            if (update != null && update.first > 0) {
                Surface(shape = RoundedCornerShape(20.dp), color = LocalPlentyColors.current.tint,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp).fillMaxWidth()) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Download, null, tint = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text("New maps are ready", style = MaterialTheme.typography.titleMedium)
                            Text("${update.first} ${if (update.first == 1) "map" else "maps"} · ${size(update.second)} in total",
                                style = MaterialTheme.typography.bodySmall)
                        }
                        FilledTonalButton(onClick = { confirmUpdate = true }) { Text("Update all") }
                    }
                }
            }
            if (paused.isNotEmpty()) {
                Surface(shape = RoundedCornerShape(20.dp), color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp).fillMaxWidth()) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Pause, null)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text("Paused or waiting for Wi-Fi", style = MaterialTheme.typography.titleMedium)
                            Text(paused.joinToString(", ") { runCatching { MapManager.nativeGetName(it) }.getOrDefault(it) },
                                style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2)
                        }
                        FilledTonalButton(onClick = { download(paused) }) { Text("Resume") }
                    }
                }
            }
            Column(Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                PrimaryButton("Download more maps", onBrowse, icon = Icons.Rounded.Add)
            }
            if (nearby != null) {
                GroupHeader("Where you are")
                Group {
                    ListRow(nearby.name ?: nearby.id, listOfNotNull(nearby.topmostParentName?.takeIf { it.isNotBlank() && it != nearby.name },
                        size(nearby.totalSize)).joinToString(" · "), Icons.Rounded.MyLocation, divider = false,
                        trailing = { FilledTonalButton(onClick = { download(listOf(nearby.id)) }) { Text("Download") } })
                }
            }
            GroupHeader("On this phone")
            Group {
                if (downloaded.isEmpty()) {
                    ListRow("No maps yet", "Tap Download more maps to pick a country or state", trailing = null, divider = false)
                }
                downloaded.forEachIndexed { i, item ->
                    MapRow(item, maps.progress[item.id], divider = i < downloaded.lastIndex,
                        onDownload = { download(listOf(item.id)) },
                        onUpdate = { MapDownloads.update(context, item.id) },
                        onCancel = { MapDownloads.cancel(item.id) },
                        onDelete = { confirmDelete = item })
                }
            }
            Group(Modifier.padding(top = 12.dp)) {
                ListRow("Where maps are kept", "Phone storage or a memory card", Icons.Rounded.Storage, divider = false, onClick = onStorage)
            }
            Explain("Map data comes from OpenStreetMap, made into offline maps about once a week by CoMaps. " +
                "Downloads keep going if you leave the app; you'll see their progress in your notifications.")
        }
    }

    if (confirmUpdate && update != null) AlertDialog(
        onDismissRequest = { confirmUpdate = false },
        title = { Text("Update ${update.first} ${if (update.first == 1) "map" else "maps"}?") },
        text = { Text("This downloads ${size(update.second)}. Your saved places stay as they are.") },
        confirmButton = { TextButton(onClick = {
            confirmUpdate = false
            if (MapDownloads.onMeteredNetwork(context)) MapDownloads.queueForWifi(context, listOf(MapManager.nativeGetRoot()))
            else MapDownloads.updateAll(context)
        }) { Text(if (MapDownloads.onMeteredNetwork(context)) "Update on Wi-Fi" else "Update") } },
        dismissButton = { TextButton(onClick = { confirmUpdate = false }) { Text("Not now") } },
    )
    confirmDelete?.let { item ->
        AlertDialog(
            onDismissRequest = { confirmDelete = null },
            title = { Text("Delete ${item.name ?: "this map"}?") },
            text = { Text("This frees ${size(item.size)}. You can download it again later, and your saved places stay.") },
            confirmButton = { TextButton(onClick = { maps.delete(item.id); confirmDelete = null }) { Text("Delete") } },
            dismissButton = { TextButton(onClick = { confirmDelete = null }) { Text("Cancel") } },
        )
    }
}

/** One map: its name, size and state, with the one button that makes sense right now. */
@Composable
fun MapRow(item: CountryItem, progress: Float?, divider: Boolean, onDownload: () -> Unit, onUpdate: () -> Unit,
           onCancel: () -> Unit, onDelete: () -> Unit, onOpen: (() -> Unit)? = null) {
    val context = LocalContext.current
    fun size(b: Long) = Formatter.formatShortFileSize(context, b)
    val group = item.totalChildCount > 1
    val sub = when {
        item.busy() -> if (progress != null && progress > 0f) "Downloading · ${(progress * 100).toInt()}%" else "Waiting to download"
        item.status == CountryItem.STATUS_UPDATABLE -> "${size(item.size)} · update ready"
        item.status == CountryItem.STATUS_FAILED -> "Download stopped · tap Try again"
        item.status == CountryItem.STATUS_DONE -> "${size(item.size)} · downloaded"
        item.status == CountryItem.STATUS_PARTLY -> "${size(item.size)} of ${size(item.totalSize)} downloaded"
        group -> "${item.totalChildCount} regions · ${size(item.totalSize)}"
        else -> size(item.totalSize)
    }
    val icon = when (item.status) {
        CountryItem.STATUS_DONE -> Icons.Rounded.CheckCircle
        CountryItem.STATUS_FAILED -> Icons.Rounded.ErrorOutline
        else -> Icons.Rounded.Map
    }
    Column {
        ListRow(item.name ?: item.id, sub, icon, divider = divider && !item.busy(), onClick = onOpen,
            trailing = {
                when {
                    item.busy() -> TextButton(onClick = onCancel) { Text("Cancel") }
                    item.status == CountryItem.STATUS_FAILED -> FilledTonalButton(onClick = onDownload) { Text("Try again") }
                    item.status == CountryItem.STATUS_UPDATABLE -> FilledTonalButton(onClick = onUpdate) { Text("Update") }
                    item.status == CountryItem.STATUS_DONE -> TextButton(onClick = onDelete) { Text("Delete") }
                    item.status == CountryItem.STATUS_PARTLY -> FilledTonalButton(onClick = onDownload) { Text("Get the rest") }
                    else -> FilledTonalButton(onClick = onDownload) { Text(if (group) "Get all" else "Download") }
                }
            })
        if (item.busy()) LinearProgressIndicator(progress = { progress ?: 0f },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp))
    }
}

/** Offline maps › Download more maps: every country, then its states or regions. Search by name too. */
@Composable
fun MapsBrowserScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val maps = rememberOfflineMaps()
    val download = rememberMapDownloader()
    var path by remember { mutableStateOf(listOf<CountryItem>()) }
    var continent by remember { mutableStateOf<String?>(null) }
    var query by remember { mutableStateOf("") }
    var found by remember { mutableStateOf<List<String>>(emptyList()) }
    val v = maps.version
    val parent = path.lastOrNull()
    val items = remember(v, parent, continent) {
        if (parent != null) OfflineMaps.children(parent.id)
        else continent?.let { c -> OfflineMaps.children(MapManager.nativeGetRoot()).filter { it.id in OfflineMaps.CONTINENTS[c].orEmpty() } }
            ?: emptyList()
    }
    val continentCounts = remember { OfflineMaps.CONTINENTS.mapValues { it.value.size } }
    val results = remember(v, found) { found.mapNotNull { id -> runCatching { CountryItem.fill(id) }.getOrNull() } }
    fun up() { if (path.isNotEmpty()) path = path.dropLast(1) else continent = null }
    BackHandler(enabled = path.isNotEmpty() || continent != null || query.isNotEmpty()) {
        if (query.isNotEmpty()) query = "" else up()
    }
    DisposableEffect(Unit) {
        val l = MapSearchListener { r, _, _ -> found = r.map { it.countryId() }.distinct() }
        SearchEngine.INSTANCE.addMapListener(l)
        onDispose { SearchEngine.INSTANCE.removeMapListener(l) }
    }
    LaunchedEffect(query) {
        if (query.isBlank()) { found = emptyList(); return@LaunchedEffect }
        kotlinx.coroutines.delay(250)
        SearchEngine.searchMaps(context, query, System.nanoTime())
    }
    val title = parent?.name ?: continent ?: "Download maps"
    Column(Modifier.fillMaxSize().background(LocalPlentyColors.current.ground).statusBarsPadding()) {
        PlentyTopBar(title, { if (path.isNotEmpty() || continent != null) up() else onBack() },
            parent?.let { "${it.totalChildCount} regions · ${Formatter.formatShortFileSize(context, it.totalSize)}" })
        if (parent == null && continent == null) {
            OutlinedTextField(query, { query = it }, singleLine = true, placeholder = { Text("Search for a country, state or region") },
                leadingIcon = { Icon(Icons.Rounded.Search, null) },
                trailingIcon = { if (query.isNotEmpty()) IconButton(onClick = { query = "" }) { Icon(Icons.Rounded.Close, "Clear") } },
                shape = RoundedCornerShape(28.dp), modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 6.dp))
        }
        if (Engine.state.collectAsState().value != Engine.State.Ready) {
            CircularProgressIndicator(Modifier.padding(24.dp)); return@Column
        }
        LazyColumn(Modifier.navigationBarsPadding()) {
            if (parent == null && continent == null && query.isBlank()) {
                item { WorldMapCard(Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) }
                item { GroupHeader("Continents") }
                item {
                    Group {
                        val names = OfflineMaps.CONTINENTS.keys.toList()
                        names.forEachIndexed { i, c ->
                            ListRow(c, "${continentCounts[c]} countries and territories", Icons.Rounded.Public,
                                divider = i < names.lastIndex, onClick = { continent = c })
                        }
                    }
                }
            }
            if (parent != null && parent.totalChildCount > 1 && parent.status != CountryItem.STATUS_DONE) item {
                Column(Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                    PrimaryButton("Download all of ${parent.name} · ${Formatter.formatShortFileSize(context, parent.totalSize - parent.size)}",
                        { download(listOf(parent.id)) }, icon = Icons.Rounded.Download)
                }
            }
            val shown = if (query.isNotBlank()) results else items
            if (query.isNotBlank() && shown.isEmpty()) item { Explain("No maps match \"$query\".") }
            items(shown, key = { it.id }) { c ->
                Group(Modifier.padding(vertical = 2.dp)) {
                    MapRow(c, maps.progress[c.id], divider = false,
                        onDownload = { download(listOf(c.id)) },
                        onUpdate = { MapDownloads.update(context, c.id) },
                        onCancel = { MapDownloads.cancel(c.id) },
                        onDelete = { maps.delete(c.id) },
                        onOpen = if (c.totalChildCount > 1) ({ query = ""; path = path + c }) else null)
                }
            }
            item { Explain("Tap a country to see its states or regions. Big countries are split up so you only download what you need.") }
        }
    }
}
