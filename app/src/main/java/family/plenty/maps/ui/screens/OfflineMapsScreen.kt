package family.plenty.maps.ui.screens

import android.text.format.Formatter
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import app.organicmaps.sdk.downloader.CountryItem
import family.plenty.maps.engine.rememberOfflineMaps
import family.plenty.maps.ui.components.Group
import family.plenty.maps.ui.components.GroupHeader
import family.plenty.maps.ui.components.ListRow
import family.plenty.maps.ui.components.PlentyTopBar
import family.plenty.maps.ui.components.PrimaryButton
import family.plenty.maps.ui.theme.LocalPlentyColors

/** Menu › Offline maps: what's on this phone, updates, and the map for where you are. */
@Composable
fun OfflineMapsScreen(onBack: () -> Unit, onSettings: () -> Unit) {
    val context = LocalContext.current
    val maps = rememberOfflineMaps()
    var confirmDelete by remember { mutableStateOf<CountryItem?>(null) }
    // Re-read whenever the engine says something changed.
    val v = maps.version
    val downloaded = remember(v) { maps.downloaded() }
    val update = remember(v) { maps.updateSize() }
    val nearby = remember(v) { maps.aroundMe() }
    fun size(b: Long) = Formatter.formatShortFileSize(context, b)

    Column(Modifier.fillMaxSize().background(LocalPlentyColors.current.ground).statusBarsPadding()) {
        PlentyTopBar("Offline maps", onBack) {
            IconButton(onClick = onSettings) { Icon(Icons.Rounded.Settings, "Map update settings") }
        }
        Column(Modifier.verticalScroll(rememberScrollState()).navigationBarsPadding().padding(bottom = 24.dp)) {
            if (update != null && update.first > 0) {
                Surface(shape = RoundedCornerShape(20.dp), color = Color(0xFFFFF4E5), modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp).fillMaxWidth()) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Download, null, tint = Color(0xFF8A5300))
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text("New maps are ready", style = MaterialTheme.typography.titleMedium, color = Color(0xFF3D2A07))
                            Text("${update.first} ${if (update.first == 1) "map" else "maps"} · ${size(update.second)}",
                                style = MaterialTheme.typography.bodySmall, color = Color(0xFF6B4A12))
                        }
                        FilledTonalButton(onClick = { maps.updateAll() }) { Text("Update all") }
                    }
                }
            }
            if (nearby != null) {
                GroupHeader("Where you are")
                Group {
                    ListRow(nearby.name ?: nearby.id, size(nearby.totalSize), Icons.Rounded.MyLocation, divider = false,
                        trailing = { FilledTonalButton(onClick = { maps.download(nearby.id) }) { Text("Download") } })
                }
            }
            GroupHeader("On this phone")
            Group {
                if (downloaded.isEmpty()) {
                    ListRow("No maps yet", "Search for a place or use the map for where you are", trailing = null, divider = false)
                }
                downloaded.forEachIndexed { i, item ->
                    val p = maps.progress[item.id]
                    val busy = item.status == CountryItem.STATUS_PROGRESS || item.status == CountryItem.STATUS_ENQUEUED || item.status == CountryItem.STATUS_APPLYING
                    Column {
                        ListRow(item.name ?: item.id, when {
                            busy -> "Downloading…"
                            item.status == CountryItem.STATUS_UPDATABLE -> "${size(item.totalSize)} · update ready"
                            item.status == CountryItem.STATUS_FAILED -> "Download failed · tap to try again"
                            else -> "${size(item.totalSize)} · up to date"
                        }, Icons.Rounded.Map, divider = i < downloaded.lastIndex && !busy,
                            onClick = { if (item.status == CountryItem.STATUS_FAILED) maps.download(item.id) },
                            trailing = {
                                when {
                                    busy -> TextButton(onClick = { maps.cancel(item.id) }) { Text("Cancel") }
                                    item.status == CountryItem.STATUS_UPDATABLE -> FilledTonalButton(onClick = { maps.update(item.id) }) { Text("Update") }
                                    else -> TextButton(onClick = { confirmDelete = item }) { Text("Delete") }
                                }
                            })
                        if (busy) LinearProgressIndicator(progress = { p ?: 0f }, modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp))
                    }
                }
            }
            Text("Map data comes from OpenStreetMap, made into offline maps about once a week by CoMaps.",
                style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(16.dp))
            if (downloaded.isEmpty() && nearby == null) {
                Column(Modifier.padding(horizontal = 16.dp)) {
                    PrimaryButton("Find maps by searching", onClick = onBack, icon = Icons.Rounded.Download)
                }
            }
        }
    }

    confirmDelete?.let { item ->
        AlertDialog(
            onDismissRequest = { confirmDelete = null },
            title = { Text("Delete ${item.name ?: "this map"}?") },
            text = { Text("You can download it again later. Your saved places stay.") },
            confirmButton = { TextButton(onClick = { maps.delete(item.id); confirmDelete = null }) { Text("Delete") } },
            dismissButton = { TextButton(onClick = { confirmDelete = null }) { Text("Cancel") } },
        )
    }
}
