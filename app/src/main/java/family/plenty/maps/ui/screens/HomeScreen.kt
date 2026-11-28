package family.plenty.maps.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddLocationAlt
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Directions
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.ExploreOff
import androidx.compose.material.icons.rounded.FiberManualRecord
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Hotel
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.LocalCafe
import androidx.compose.material.icons.rounded.LocalGasStation
import androidx.compose.material.icons.rounded.LocalParking
import androidx.compose.material.icons.rounded.LocalPharmacy
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.Navigation
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import app.organicmaps.sdk.Framework
import app.organicmaps.sdk.bookmarks.data.BookmarkManager
import family.plenty.maps.data.Prefs
import kotlinx.coroutines.launch
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import app.organicmaps.sdk.bookmarks.data.MapObject
import family.plenty.maps.engine.Engine
import family.plenty.maps.engine.MapActions
import family.plenty.maps.engine.MapSurface
import family.plenty.maps.ui.Routes
import family.plenty.maps.ui.components.ActionPill
import family.plenty.maps.ui.components.BigAction
import family.plenty.maps.ui.components.ChipRow
import family.plenty.maps.ui.components.ListRow
import family.plenty.maps.ui.components.MapChip
import family.plenty.maps.ui.components.PlentyLogo
import family.plenty.maps.ui.components.RoundMapButton
import family.plenty.maps.ui.components.SearchPill
import family.plenty.maps.ui.components.SheetHandle
import family.plenty.maps.ui.theme.LocalPlentyColors

private enum class Tab { Explore, Saved }

/** Search opened from the bar (no category) or from a chip. */
private data class SearchStart(val category: SearchCategory?)

/** The main screen: the map with search on top, map buttons, and the Explore / Saved / Menu bar. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onOpen: (String) -> Unit) {
    val engine by Engine.state.collectAsState()
    var tab by remember { mutableStateOf(Tab.Explore) }
    var menuOpen by remember { mutableStateOf(false) }
    var place by remember { mutableStateOf<MapObject?>(null) }
    var search by remember { mutableStateOf<SearchStart?>(null) }
    val context = LocalContext.current
    val prefs = Prefs.get(context)
    val scope = rememberCoroutineScope()
    val homeText by prefs.flow(Prefs.HomePlace).collectAsState(initial = "")
    val workText by prefs.flow(Prefs.WorkPlace).collectAsState(initial = "")
    var toast by remember { mutableStateOf<String?>(null) }
    fun goTo(p: Prefs.Place?, label: String) {
        if (p == null) { toast = "Tap a place on the map, then $label"; return }
        tab = Tab.Explore
        Framework.nativeZoomToPoint(p.lat, p.lon, 16, true)
    }

    Box(Modifier.fillMaxSize()) {
        when (engine) {
            Engine.State.Ready -> MapSurface(Modifier.fillMaxSize(), onPlace = { place = it })
            Engine.State.Starting -> Placeholder("Getting the map ready…")
            Engine.State.Failed -> Placeholder("The map couldn't start. Try closing and opening Plenty Maps.")
        }

        if (tab == Tab.Explore) {
            Column(Modifier.statusBarsPadding().padding(top = 12.dp)) {
                SearchPill("Search here", onClick = { search = SearchStart(null) }, onVoice = { search = SearchStart(null) },
                    modifier = Modifier.padding(horizontal = 12.dp))
                Spacer(Modifier.height(10.dp))
                ChipRow {
                    MapChip(Icons.Rounded.Home, "Home") { goTo(Prefs.Place.decode(homeText), "Set as Home") }
                    MapChip(Icons.Rounded.Work, "Work") { goTo(Prefs.Place.decode(workText), "Set as Work") }
                    searchCategories.forEach { c -> MapChip(c.icon, c.label) { search = SearchStart(c) } }
                }
                Column(Modifier.fillMaxWidth().padding(top = 12.dp, end = 12.dp), horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    RoundMapButton(Icons.Rounded.Layers, "Map layers", 44.dp) { onOpen(Routes.screen("layers")) }
                    RoundMapButton(Icons.Rounded.Navigation, "Point north", 44.dp) { }
                }
            }
            Column(Modifier.align(Alignment.BottomEnd).navigationBarsPadding().padding(end = 12.dp, bottom = 96.dp),
                horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(14.dp)) {
                RoundMapButton(Icons.Rounded.MyLocation, "My location", 52.dp, tint = LocalPlentyColors.current.info) { MapActions.myLocation() }
                if (place == null) BigAction(Icons.Rounded.Directions, "Directions", onClick = { onOpen(Routes.screen("directions")) })
            }
            place?.let { p ->
                PlaceCard(p, onClose = { MapActions.deselect(); place = null }, onOpen = onOpen,
                    onSetHome = { scope.launch { prefs.set(Prefs.HomePlace, Prefs.Place(p.lat, p.lon, p.title ?: "").encode()) }; toast = "Saved as Home" },
                    onSetWork = { scope.launch { prefs.set(Prefs.WorkPlace, Prefs.Place(p.lat, p.lon, p.title ?: "").encode()) }; toast = "Saved as Work" },
                    modifier = Modifier.align(Alignment.BottomCenter))
            }
        } else {
            SavedTab(
                onHome = { goTo(it, "Set as Home") },
                onWork = { goTo(it, "Set as Work") },
                onShowList = { id -> BookmarkManager.INSTANCE.showBookmarkCategoryOnMap(id); tab = Tab.Explore },
            )
        }

        NavigationBar(Modifier.align(Alignment.BottomCenter), containerColor = MaterialTheme.colorScheme.surface) {
            NavigationBarItem(selected = tab == Tab.Explore, onClick = { tab = Tab.Explore },
                icon = { Icon(if (tab == Tab.Explore) Icons.Rounded.Explore else Icons.Rounded.ExploreOff, null) }, label = { Text("Explore") })
            NavigationBarItem(selected = tab == Tab.Saved, onClick = { tab = Tab.Saved },
                icon = { Icon(if (tab == Tab.Saved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder, null) }, label = { Text("Saved") })
            NavigationBarItem(selected = false, onClick = { menuOpen = true }, icon = { Icon(Icons.Rounded.Menu, null) }, label = { Text("Menu") })
        }
    }

    search?.let { start -> SearchOverlay(start.category, onClose = { search = null }) }

    toast?.let { msg ->
        LaunchedEffect(msg) { kotlinx.coroutines.delay(2500); toast = null }
        Box(Modifier.fillMaxSize().navigationBarsPadding().padding(bottom = 100.dp), contentAlignment = Alignment.BottomCenter) {
            Surface(shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.inverseSurface) {
                Text(msg, color = MaterialTheme.colorScheme.inverseOnSurface, style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp))
            }
        }
    }

    if (menuOpen) {
        ModalBottomSheet(onDismissRequest = { menuOpen = false }, sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            dragHandle = { SheetHandle() }) {
            Row(Modifier.padding(horizontal = 16.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                PlentyLogo(36.dp)
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("Plenty Maps", style = MaterialTheme.typography.titleLarge)
                    Text("Everything stays on this phone", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            val go: (String) -> Unit = { menuOpen = false; onOpen(it) }
            ListRow("Offline maps", "Download maps, check for updates", Icons.Rounded.Download, onClick = { go(Routes.OFFLINE) })
            ListRow("Record a track", "Save where you walk, ride or drive", Icons.Rounded.FiberManualRecord, onClick = { go(Routes.screen("record")) })
            ListRow("Add a place to OpenStreetMap", "Missing a shop, track or toilet? Add it", Icons.Rounded.AddLocationAlt, onClick = { go(Routes.screen("addplace")) })
            ListRow("Share my location", "Send where you are right now", Icons.Rounded.Share, onClick = { go(Routes.screen("sharelocation")) })
            ListRow("Settings", "Your data, sync, navigation, map display, help and legal", Icons.Rounded.Settings, divider = false,
                onClick = { go(Routes.SETTINGS) })
            Spacer(Modifier.navigationBarsPadding().height(12.dp))
        }
    }
}

@Composable
private fun Placeholder(text: String) {
    Box(Modifier.fillMaxSize().background(LocalPlentyColors.current.ground), contentAlignment = Alignment.Center) {
        Text(text, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(32.dp))
    }
}

/** The card that slides up when you tap a place on the map. */
@Composable
private fun PlaceCard(p: MapObject, onClose: () -> Unit, onOpen: (String) -> Unit, onSetHome: () -> Unit, onSetWork: () -> Unit,
                      modifier: Modifier = Modifier) {
    Surface(modifier.fillMaxWidth(), shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp), shadowElevation = 12.dp) {
        Column(Modifier.navigationBarsPadding().padding(bottom = 80.dp)) {
            SheetHandle()
            Row(Modifier.padding(horizontal = 16.dp), verticalAlignment = Alignment.Top) {
                Column(Modifier.weight(1f)) {
                    Text((p.title ?: "").ifBlank { "Dropped pin" }, style = MaterialTheme.typography.headlineMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    val sub = listOfNotNull(p.subtitle, p.address).filter { it.isNotBlank() }.joinToString(" · ")
                    if (sub.isNotEmpty()) Text(sub, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                IconButton(onClick = onClose) { Icon(Icons.Rounded.Close, "Close") }
            }
            Row(Modifier.horizontalScroll(rememberScrollState()).padding(16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ActionPill(Icons.Rounded.Directions, "Directions", filled = true) { onOpen(Routes.screen("directions")) }
                ActionPill(Icons.Rounded.BookmarkBorder, "Save") { onOpen(Routes.screen("save")) }
                ActionPill(Icons.Rounded.Share, "Share") { onOpen(Routes.screen("share")) }
                ActionPill(Icons.Rounded.Home, "Set as Home", onClick = onSetHome)
                ActionPill(Icons.Rounded.Work, "Set as Work", onClick = onSetWork)
            }
        }
    }
}
