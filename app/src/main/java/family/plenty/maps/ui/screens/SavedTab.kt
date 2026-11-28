package family.plenty.maps.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LocalParking
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.Place
import androidx.compose.material.icons.rounded.Route
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import family.plenty.maps.data.Prefs
import family.plenty.maps.data.Share
import family.plenty.maps.data.DataFiles
import family.plenty.maps.engine.Engine
import family.plenty.maps.engine.Saved
import family.plenty.maps.ui.components.Group
import family.plenty.maps.ui.components.GroupHeader
import family.plenty.maps.ui.components.ListRow
import family.plenty.maps.ui.components.PlentyTopBar
import family.plenty.maps.ui.theme.LocalPlentyColors
import kotlinx.coroutines.launch

/** What the Saved tab wants the map to do. */
sealed interface SavedAction {
    data class GoTo(val place: Prefs.Place) : SavedAction
    data class ShowPlace(val id: Long) : SavedAction
    data class ShowTrack(val id: Long) : SavedAction
    data class ShowList(val id: Long) : SavedAction
}

/** The Saved tab: big Home and Work buttons, then your lists, then places you looked at recently. */
@Composable
fun SavedTab(onAction: (SavedAction) -> Unit, onToast: (String) -> Unit) {
    val context = LocalContext.current
    val prefs = Prefs.get(context)
    val scope = rememberCoroutineScope()
    val home by prefs.flow(Prefs.HomePlace).collectAsState(initial = "")
    val work by prefs.flow(Prefs.WorkPlace).collectAsState(initial = "")
    val parked by prefs.flow(Prefs.ParkedCar).collectAsState(initial = "")
    val recentText by prefs.flow(Prefs.RecentPlaces).collectAsState(initial = "")
    val engine by Engine.state.collectAsState()
    val version by Saved.version.collectAsState()
    val lists = remember(engine, version) { Saved.lists() }
    var openList by remember { mutableStateOf<Long?>(null) }
    var naming by remember { mutableStateOf(false) }

    openList?.let { id ->
        ListPage(id, onBack = { openList = null }, onAction = onAction, onToast = onToast)
        return
    }

    Column(Modifier.fillMaxSize().background(LocalPlentyColors.current.ground).statusBarsPadding()) {
        PlentyTopBar("Saved", null) {
            IconButton(onClick = { naming = true }) { Icon(Icons.Rounded.Add, "New list") }
        }
        Column(Modifier.verticalScroll(rememberScrollState()).padding(bottom = 96.dp)) {
            Row(Modifier.padding(horizontal = 16.dp, vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                val h = Prefs.Place.decode(home)
                val w = Prefs.Place.decode(work)
                QuickButton(Icons.Rounded.Home, "Home", h?.name?.ifBlank { null } ?: if (h == null) "Tap a place, then Set as Home" else "Set",
                    Modifier.weight(1f)) { if (h != null) onAction(SavedAction.GoTo(h)) else onToast("Tap a place on the map, then Set as Home") }
                QuickButton(Icons.Rounded.Work, "Work", w?.name?.ifBlank { null } ?: if (w == null) "Tap a place, then Set as Work" else "Set",
                    Modifier.weight(1f)) { if (w != null) onAction(SavedAction.GoTo(w)) else onToast("Tap a place on the map, then Set as Work") }
            }
            Prefs.Place.decode(parked)?.let { car ->
                Group(Modifier.padding(bottom = 4.dp)) {
                    ListRow("Parked car", "Where you said you parked", Icons.Rounded.LocalParking, divider = false,
                        onClick = { onAction(SavedAction.GoTo(car)) })
                }
            }
            GroupHeader("Your lists")
            Group {
                if (lists.isEmpty()) {
                    ListRow("No lists yet", "Save a place from its card, or tap + to start a list", trailing = null, divider = false)
                } else {
                    lists.forEachIndexed { i, c ->
                        ListRow(c.name, countLine(c.places, c.tracks),
                            if (c.tracks > 0 && c.places == 0) Icons.Rounded.Route else Icons.Rounded.Star,
                            divider = i < lists.lastIndex, onClick = { openList = c.id })
                    }
                }
            }
            val recents = Prefs.recents(recentText)
            if (recents.isNotEmpty()) {
                GroupHeader("Recently viewed")
                Group {
                    recents.forEachIndexed { i, r ->
                        ListRow(r.name.ifBlank { "Dropped pin" }, null, Icons.Rounded.History, divider = i < recents.lastIndex,
                            onClick = { onAction(SavedAction.GoTo(r)) })
                    }
                }
                TextButton(onClick = { scope.launch { prefs.set(Prefs.RecentPlaces, "") } }, modifier = Modifier.padding(horizontal = 8.dp)) {
                    Text("Clear recently viewed")
                }
            }
        }
    }

    if (naming) NameDialog("New list", "", "Create", onDone = { naming = false; openList = Saved.createList(it) }, onDismiss = { naming = false })
}

fun countLine(places: Int, tracks: Int): String = buildList {
    add(if (places == 1) "1 place" else "$places places")
    if (tracks > 0) add(if (tracks == 1) "1 track" else "$tracks tracks")
}.joinToString(" · ")

@Composable
private fun QuickButton(icon: ImageVector, title: String, sub: String, modifier: Modifier, onClick: () -> Unit) {
    Surface(onClick = onClick, shape = RoundedCornerShape(22.dp), color = MaterialTheme.colorScheme.primary, modifier = modifier.height(96.dp)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.Center) {
            Icon(icon, null, tint = MaterialTheme.colorScheme.onPrimary, modifier = Modifier.size(26.dp))
            Spacer(Modifier.height(4.dp))
            Text(title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onPrimary)
            Text(sub, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onPrimary.copy(alpha = .85f), maxLines = 1)
        }
    }
}

/** One list: its places and tracks, and what you can do with them. */
@Composable
private fun ListPage(id: Long, onBack: () -> Unit, onAction: (SavedAction) -> Unit, onToast: (String) -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val version by Saved.version.collectAsState()
    val info = remember(version) { Saved.list(id) }
    val places = remember(version) { Saved.places(id) }
    val tracks = remember(version) { Saved.tracks(id) }
    var menu by remember { mutableStateOf(false) }
    var renaming by remember { mutableStateOf(false) }
    var deleting by remember { mutableStateOf(false) }
    var editPlace by remember { mutableStateOf<Saved.SavedPlace?>(null) }
    var editTrack by remember { mutableStateOf<Saved.SavedTrack?>(null) }
    var moving by remember { mutableStateOf<Any?>(null) }
    var renamingItem by remember { mutableStateOf<Any?>(null) }
    BackHandler(onBack = onBack)

    if (info == null) {
        // The list was deleted (maybe by a sync): go back to all lists.
        androidx.compose.runtime.LaunchedEffect(Unit) { onBack() }
        return
    }

    Column(Modifier.fillMaxSize().background(LocalPlentyColors.current.ground).statusBarsPadding()) {
        PlentyTopBar(info.name, onBack, countLine(info.places, info.tracks)) {
            IconButton(onClick = { onAction(SavedAction.ShowList(id)) }) { Icon(Icons.Rounded.Map, "Show all on the map") }
            Box {
                IconButton(onClick = { menu = true }) { Icon(Icons.Rounded.MoreVert, "More") }
                DropdownMenu(expanded = menu, onDismissRequest = { menu = false }) {
                    DropdownMenuItem(text = { Text(if (info.visible) "Hide on the map" else "Show on the map") },
                        leadingIcon = { Icon(if (info.visible) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility, null) },
                        onClick = { menu = false; Saved.setVisible(id, !info.visible) })
                    DropdownMenuItem(text = { Text("Rename") }, leadingIcon = { Icon(Icons.Rounded.Edit, null) },
                        onClick = { menu = false; renaming = true })
                    DropdownMenuItem(text = { Text("Share as a file") }, leadingIcon = { Icon(Icons.Rounded.Share, null) },
                        onClick = {
                            menu = false
                            scope.launch {
                                val f = DataFiles.shareList(context, id, info.name)
                                if (f == null) onToast("Couldn't make the file. Is the list empty?")
                            }
                        })
                    DropdownMenuItem(text = { Text("Delete list") }, leadingIcon = { Icon(Icons.Rounded.Delete, null) },
                        onClick = { menu = false; deleting = true })
                }
            }
        }
        Column(Modifier.verticalScroll(rememberScrollState()).padding(bottom = 96.dp)) {
            if (places.isEmpty() && tracks.isEmpty()) {
                Text("Nothing in this list yet. Tap a place on the map and choose Save.", style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(16.dp))
            }
            if (places.isNotEmpty()) {
                GroupHeader("Places")
                Group {
                    places.forEachIndexed { i, p ->
                        ListRow(p.name.ifBlank { "Saved place" }, listOf(p.kind, p.address).filter { it.isNotBlank() }.joinToString(" · ").ifBlank { null },
                            Icons.Rounded.Place, divider = i < places.lastIndex, onClick = { onAction(SavedAction.ShowPlace(p.id)) },
                            trailing = { IconButton(onClick = { editPlace = p }) { Icon(Icons.Rounded.MoreVert, "Options for ${p.name}") } })
                    }
                }
            }
            if (tracks.isNotEmpty()) {
                GroupHeader("Tracks")
                Group {
                    tracks.forEachIndexed { i, t ->
                        val sub = buildList {
                            if (t.length.isNotBlank()) add(t.length)
                            if (t.durationSeconds > 0) add(formatDuration(t.durationSeconds.toInt()))
                            if (t.ascent > 1) add("↑ ${t.ascent.toInt()} m")
                        }.joinToString(" · ").ifBlank { null }
                        ListRow(t.name.ifBlank { "Track" }, sub, Icons.Rounded.Route, divider = i < tracks.lastIndex,
                            onClick = { onAction(SavedAction.ShowTrack(t.id)) },
                            trailing = { IconButton(onClick = { editTrack = t }) { Icon(Icons.Rounded.MoreVert, "Options for ${t.name}") } })
                    }
                }
            }
        }
    }

    if (renaming) NameDialog("Rename list", info.name, "Save", onDone = { renaming = false; Saved.rename(id, it) }, onDismiss = { renaming = false })
    if (deleting) AlertDialog(
        onDismissRequest = { deleting = false },
        title = { Text("Delete ${info.name}?") },
        text = { Text("Its ${countLine(info.places, info.tracks)} will be deleted from this phone. Export it first if you might want it back.") },
        confirmButton = { TextButton(onClick = { deleting = false; Saved.delete(id); onBack() }) { Text("Delete") } },
        dismissButton = { TextButton(onClick = { deleting = false }) { Text("Cancel") } },
    )
    editPlace?.let { p ->
        ItemOptions(p.name, onDismiss = { editPlace = null },
            onRename = { editPlace = null; renamingItem = p },
            onMove = { editPlace = null; moving = p },
            onShare = { editPlace = null; Share.text(context, Share.placeText(p.lat, p.lon, p.name), p.name) },
            onDelete = { editPlace = null; Saved.deletePlace(p.id); onToast("Deleted") })
    }
    editTrack?.let { t ->
        ItemOptions(t.name, onDismiss = { editTrack = null },
            onRename = { editTrack = null; renamingItem = t },
            onMove = { editTrack = null; moving = t },
            onShare = {
                editTrack = null
                scope.launch { if (DataFiles.shareTrack(context, t.id, t.name) == null) onToast("Couldn't make the file") }
            },
            onDelete = { editTrack = null; Saved.deleteTrack(t.id); onToast("Deleted") })
    }
    renamingItem?.let { item ->
        val (title, current) = when (item) {
            is Saved.SavedPlace -> "Rename place" to item.name
            is Saved.SavedTrack -> "Rename track" to item.name
            else -> "Rename" to ""
        }
        NameDialog(title, current, "Save", onDone = { name ->
            renamingItem = null
            when (item) { is Saved.SavedPlace -> Saved.renamePlace(item.id, name); is Saved.SavedTrack -> Saved.renameTrack(item.id, name) }
        }, onDismiss = { renamingItem = null })
    }
    moving?.let { item ->
        SaveToListSheet(savedId = 0L, onPick = { to ->
            moving = null
            when (item) { is Saved.SavedPlace -> Saved.movePlace(item, to); is Saved.SavedTrack -> Saved.moveTrack(item, to) }
            onToast("Moved")
        }, onRemove = null, onDismiss = { moving = null })
    }
}

@Composable
private fun ItemOptions(name: String, onDismiss: () -> Unit, onRename: () -> Unit, onMove: () -> Unit, onShare: () -> Unit, onDelete: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(name.ifBlank { "Saved item" }) },
        text = {
            Column {
                ListRow("Rename", null, Icons.Rounded.Edit, onClick = onRename, trailing = null)
                ListRow("Move to another list", null, Icons.Rounded.SwapHoriz, onClick = onMove, trailing = null)
                ListRow("Share", null, Icons.Rounded.Share, onClick = onShare, trailing = null)
                ListRow("Delete", null, Icons.Rounded.Delete, divider = false, onClick = onDelete, trailing = null)
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Close") } },
    )
}
