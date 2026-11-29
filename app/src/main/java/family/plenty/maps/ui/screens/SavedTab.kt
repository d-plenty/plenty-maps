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
import androidx.compose.foundation.layout.width
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.clickable
import androidx.compose.ui.graphics.Color
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.BeachAccess
import androidx.compose.material.icons.rounded.Park
import androidx.compose.material.icons.rounded.Hiking
import androidx.compose.material.icons.rounded.LocalCafe
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.automirrored.rounded.Sort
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
    val styles by prefs.flow(Prefs.ListStyles).collectAsState(initial = "{}")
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
                QuickButton(Icons.Rounded.Home, "Home", h?.name?.ifBlank { null } ?: if (h == null) "Tap a place, Save, Make this Home" else "Set",
                    Modifier.weight(1f)) { if (h != null) onAction(SavedAction.GoTo(h)) else onToast("Tap a place on the map, tap Save, then Make this Home") }
                QuickButton(Icons.Rounded.Work, "Work", w?.name?.ifBlank { null } ?: if (w == null) "Tap a place, Save, Make this Work" else "Set",
                    Modifier.weight(1f)) { if (w != null) onAction(SavedAction.GoTo(w)) else onToast("Tap a place on the map, tap Save, then Make this Work") }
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
                        val st = styleOf(styles, c.id)
                        ListRow(c.name, countLine(c.places, c.tracks),
                            listIcons[st.icon] ?: if (c.tracks > 0 && c.places == 0) Icons.Rounded.Route else Icons.Rounded.Star,
                            divider = i < lists.lastIndex, onClick = { openList = c.id },
                            trailing = { ColourDot(st.colour) })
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
    val prefs = Prefs.get(context)
    val styles by prefs.flow(Prefs.ListStyles).collectAsState(initial = "{}")
    val style = styleOf(styles, id)
    val here = remember { runCatching { family.plenty.maps.engine.Engine.organicMaps.locationHelper.savedLocation }.getOrNull() }
    val places = remember(version, style.sort) {
        val all = Saved.places(id)
        when (style.sort) {
            "name" -> all.sortedBy { it.name.lowercase() }
            "distance" -> if (here != null) all.sortedBy { metresBetween(here.latitude, here.longitude, it.lat, it.lon) } else all
            "type" -> all.sortedWith(compareBy({ it.kind.lowercase() }, { it.name.lowercase() }))
            "newest" -> all.reversed()
            else -> all
        }
    }
    val tracks = remember(version) { Saved.tracks(id) }
    var menu by remember { mutableStateOf(false) }
    var sorting by remember { mutableStateOf(false) }
    var styling by remember { mutableStateOf(false) }
    var openTrack by remember { mutableStateOf<Saved.SavedTrack?>(null) }
    var editingPlace by remember { mutableStateOf<Saved.SavedPlace?>(null) }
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
                    DropdownMenuItem(text = { Text("Sort places") }, leadingIcon = { Icon(Icons.AutoMirrored.Rounded.Sort, null) },
                        onClick = { menu = false; sorting = true })
                    DropdownMenuItem(text = { Text("Icon and colour") }, leadingIcon = { Icon(Icons.Rounded.Palette, null) },
                        onClick = { menu = false; styling = true })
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
                            onClick = { openTrack = t },
                            trailing = { IconButton(onClick = { editTrack = t }) { Icon(Icons.Rounded.MoreVert, "Options for ${t.name}") } })
                    }
                }
            }
        }
    }

    editingPlace?.let { p -> EditPlaceDialog(p.id, p.name, onDismiss = { editingPlace = null }, onToast = onToast) }
    openTrack?.let { t -> TrackSheet(t, onDismiss = { openTrack = null }, onShow = { openTrack = null; onAction(SavedAction.ShowTrack(t.id)) },
        onShare = { scope.launch { if (DataFiles.shareTrack(context, t.id, t.name) == null) onToast("Couldn't make the file") } }) }
    if (sorting) AlertDialog(
        onDismissRequest = { sorting = false },
        title = { Text("Sort places") },
        text = {
            Column {
                listOf("added" to "As added", "newest" to "Newest first", "name" to "By name", "distance" to "Nearest first", "type" to "By type")
                    .forEachIndexed { i, (v, l) ->
                        family.plenty.maps.ui.components.RadioRow(l, style.sort == v, {
                            sorting = false; scope.launch { prefs.set(Prefs.ListStyles, setStyle(styles, id, style.copy(sort = v))) }
                        }, divider = i < 4)
                    }
            }
        },
        confirmButton = { TextButton(onClick = { sorting = false }) { Text("Close") } },
    )
    if (styling) ListStyleDialog(style, onDismiss = { styling = false }, onSave = { st, recolour ->
        styling = false
        scope.launch { prefs.set(Prefs.ListStyles, setStyle(styles, id, st)) }
        if (recolour && st.colour > 0) Saved.recolourList(id, st.colour)
    })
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
            onRename = { editPlace = null; editingPlace = p },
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
                ListRow("Edit name, note and colour", null, Icons.Rounded.Edit, onClick = onRename, trailing = null)
                ListRow("Move to another list", null, Icons.Rounded.SwapHoriz, onClick = onMove, trailing = null)
                ListRow("Share", null, Icons.Rounded.Share, onClick = onShare, trailing = null)
                ListRow("Delete", null, Icons.Rounded.Delete, divider = false, onClick = onDelete, trailing = null)
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Close") } },
    )
}


/** How one list looks and sorts in Saved. Kept in Prefs.ListStyles. */
data class ListStyle(val colour: Int = 0, val icon: String = "", val sort: String = "added")

fun styleOf(json: String, id: Long): ListStyle = try {
    val o = org.json.JSONObject(json).optJSONObject(id.toString()) ?: return ListStyle()
    ListStyle(o.optInt("colour"), o.optString("icon"), o.optString("sort", "added"))
} catch (e: Exception) { ListStyle() }

fun setStyle(json: String, id: Long, st: ListStyle): String {
    val root = try { org.json.JSONObject(json) } catch (e: Exception) { org.json.JSONObject() }
    root.put(id.toString(), org.json.JSONObject().put("colour", st.colour).put("icon", st.icon).put("sort", st.sort))
    return root.toString()
}

/** Icons a list can have. */
val listIcons: Map<String, ImageVector> = linkedMapOf(
    "star" to Icons.Rounded.Star, "heart" to Icons.Rounded.Favorite, "food" to Icons.Rounded.Restaurant,
    "coffee" to Icons.Rounded.LocalCafe, "hike" to Icons.Rounded.Hiking, "camp" to Icons.Rounded.Park,
    "beach" to Icons.Rounded.BeachAccess, "car" to Icons.Rounded.DirectionsCar, "home" to Icons.Rounded.Home,
    "work" to Icons.Rounded.Work, "shop" to Icons.Rounded.ShoppingBag, "flag" to Icons.Rounded.Flag,
)

@Composable
private fun ColourDot(colour: Int) {
    val argb = remember(colour) { Saved.colours().firstOrNull { it.first == colour }?.second }
    if (argb != null) Box(Modifier.size(14.dp).background(Color(argb), androidx.compose.foundation.shape.CircleShape))
}

/** Pick a list's icon and colour, and optionally colour all its places to match. */
@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
private fun ListStyleDialog(current: ListStyle, onDismiss: () -> Unit, onSave: (ListStyle, Boolean) -> Unit) {
    var icon by remember { mutableStateOf(current.icon) }
    var colour by remember { mutableStateOf(current.colour) }
    var recolour by remember { mutableStateOf(true) }
    val colours = remember { Saved.colours() }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Icon and colour") },
        text = {
            Column {
                androidx.compose.foundation.layout.FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    listIcons.forEach { (key, vec) ->
                        val picked = key == icon
                        Box(Modifier.size(40.dp).background(if (picked) MaterialTheme.colorScheme.primary else LocalPlentyColors.current.tint,
                            androidx.compose.foundation.shape.RoundedCornerShape(12.dp)).clickable { icon = key },
                            contentAlignment = androidx.compose.ui.Alignment.Center) {
                            Icon(vec, key, tint = if (picked) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.primary)
                        }
                    }
                }
                if (colours.isNotEmpty()) {
                    Text("Colour", style = MaterialTheme.typography.labelLarge, modifier = Modifier.padding(top = 14.dp, bottom = 6.dp))
                    ColourChoices(colours, colour) { colour = it }
                    TickRow("Colour all its places on the map too", recolour, { recolour = it })
                }
            }
        },
        confirmButton = { TextButton(onClick = { onSave(current.copy(icon = icon, colour = colour), recolour) }) { Text("Save") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } },
    )
}

/** A track: its numbers, a height graph, and what you can do with it. */
@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
private fun TrackSheet(t: Saved.SavedTrack, onDismiss: () -> Unit, onShow: () -> Unit, onShare: () -> Unit) {
    val elevation = remember(t.id) { Saved.elevation(t.id) }
    androidx.compose.material3.ModalBottomSheet(onDismissRequest = onDismiss, dragHandle = { family.plenty.maps.ui.components.SheetHandle() }) {
        Column(Modifier.padding(horizontal = 16.dp).navigationBarsPadding().padding(bottom = 16.dp)) {
            Text(t.name.ifBlank { "Track" }, style = MaterialTheme.typography.titleLarge)
            Row(Modifier.padding(vertical = 12.dp), horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                Stat("Distance", t.length.ifBlank { "–" })
                Stat("Time", if (t.durationSeconds > 0) formatDuration(t.durationSeconds.toInt()) else "–")
                Stat("Climb", if (t.ascent > 0) "↑ ${t.ascent.toInt()} m" else "–")
                Stat("Descent", if (t.descent > 0) "↓ ${t.descent.toInt()} m" else "–")
            }
            if (elevation != null) {
                Text("Height: ${elevation.min} m to ${elevation.max} m", style = MaterialTheme.typography.labelLarge)
                ElevationChart(elevation, Modifier.fillMaxWidth().height(120.dp).padding(vertical = 8.dp))
            } else {
                Text("This track has no height information.", style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Spacer(Modifier.height(12.dp))
            family.plenty.maps.ui.components.PrimaryButton("Show on the map", onShow, icon = Icons.Rounded.Map)
            Spacer(Modifier.height(8.dp))
            family.plenty.maps.ui.components.SecondaryButton("Share as GPX", onShare, icon = Icons.Rounded.Share)
        }
    }
}

@Composable
private fun Stat(label: String, value: String) {
    Column {
        Text(value, style = MaterialTheme.typography.titleMedium)
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

/** A simple filled line of height against distance. */
@Composable
fun ElevationChart(e: Saved.Elevation, modifier: Modifier) {
    val line = MaterialTheme.colorScheme.primary
    val fill = MaterialTheme.colorScheme.primary.copy(alpha = 0.18f)
    androidx.compose.foundation.Canvas(modifier.semantics { contentDescription = "Height graph from ${e.min} to ${e.max} metres" }) {
        val maxD = e.points.last().first.coerceAtLeast(1.0)
        val range = (e.max - e.min).coerceAtLeast(10)
        fun x(d: Double) = (d / maxD * size.width).toFloat()
        fun y(a: Int) = size.height - ((a - e.min).toFloat() / range * size.height * 0.9f) - size.height * 0.05f
        val path = androidx.compose.ui.graphics.Path()
        e.points.forEachIndexed { i, (d, a) -> if (i == 0) path.moveTo(x(d), y(a)) else path.lineTo(x(d), y(a)) }
        val area = androidx.compose.ui.graphics.Path().apply {
            addPath(path); lineTo(size.width, size.height); lineTo(0f, size.height); close()
        }
        drawPath(area, fill)
        drawPath(path, line, style = androidx.compose.ui.graphics.drawscope.Stroke(width = 3f))
    }
}
