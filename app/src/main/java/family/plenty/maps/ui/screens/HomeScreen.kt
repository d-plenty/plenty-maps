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
import androidx.compose.material.icons.rounded.Map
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
import family.plenty.maps.engine.Routing
import androidx.activity.compose.BackHandler
import androidx.compose.material.icons.automirrored.rounded.DirectionsWalk
import androidx.compose.material.icons.rounded.Delete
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
    val route by Routing.state.collectAsState()
    val arrival by Routing.arrival.collectAsState()
    var tab by remember { mutableStateOf(Tab.Explore) }
    var menuOpen by remember { mutableStateOf(false) }
    var place by remember { mutableStateOf<MapObject?>(null) }
    var search by remember { mutableStateOf<SearchStart?>(null) }
    // Choosing a route point: the search that's open for it, and the point the next map tap will fill.
    var pickSearch by remember { mutableStateOf<PickFor?>(null) }
    var pendingPick by remember { mutableStateOf<PickFor?>(null) }
    var stepsOpen by remember { mutableStateOf(false) }
    var optionsOpen by remember { mutableStateOf(false) }
    var parkedOpen by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val prefs = Prefs.get(context)
    val scope = rememberCoroutineScope()
    val homeText by prefs.flow(Prefs.HomePlace).collectAsState(initial = "")
    val workText by prefs.flow(Prefs.WorkPlace).collectAsState(initial = "")
    val parkedText by prefs.flow(Prefs.ParkedCar).collectAsState(initial = "")
    var toast by remember { mutableStateOf<String?>(null) }
    val routing = route.phase != Routing.Phase.Idle
    fun goTo(p: Prefs.Place?, label: String) {
        if (p == null) { toast = "Tap a place on the map, then $label"; return }
        tab = Tab.Explore
        Framework.nativeZoomToPoint(p.lat, p.lon, 16, true)
    }

    // Navigation settings that live in our own settings store.
    LaunchedEffect(engine) {
        if (engine != Engine.State.Ready) return@LaunchedEffect
        launch { prefs.flow(Prefs.SpeedCams).collect { Routing.applySpeedCams(it) } }
        launch { prefs.flow(Prefs.VibrateTurns).collect { Routing.vibrateOnTurns = it } }
    }
    // Starting or ending a route closes whatever was open on the map.
    LaunchedEffect(route.phase) {
        place = null
        if (route.phase == Routing.Phase.Idle) { pendingPick = null; pickSearch = null; stepsOpen = false; optionsOpen = false }
    }

    fun applyPick(pick: PickFor, mo: MapObject) {
        when (pick) {
            PickFor.Start -> Routing.setStart(mo)
            PickFor.End -> Routing.setEnd(mo)
            PickFor.Stop -> Routing.addStop(mo)
        }
    }

    fun directions(target: MapObject?) {
        MapActions.deselect()
        place = null
        tab = Tab.Explore
        Routing.planTo(target)
        if (target == null) { pendingPick = PickFor.End; pickSearch = PickFor.End }
    }

    BackHandler(enabled = route.phase == Routing.Phase.Planning && pickSearch == null && search == null) {
        if (place != null) { MapActions.deselect(); place = null } else Routing.cancel(context)
    }

    Box(Modifier.fillMaxSize()) {
        when (engine) {
            Engine.State.Ready -> MapSurface(Modifier.fillMaxSize(), onPlace = { mo ->
                val pick = pendingPick
                if (mo != null && pick != null && routing) {
                    pendingPick = null
                    applyPick(pick, mo)
                    MapActions.deselect()
                    place = null
                } else {
                    place = mo
                }
            })
            Engine.State.Starting -> Placeholder("Getting the map ready…")
            Engine.State.Failed -> Placeholder("The map couldn't start. Try closing and opening Plenty Maps.")
        }

        when {
            route.phase == Routing.Phase.Navigating -> {
                DriveScreen(route, onSteps = { stepsOpen = true }, onAlongTheWay = { search = SearchStart(null) })
                place?.let { p ->
                    PlanningPlaceCard(p, canAddStop = route.mode != Routing.Mode.Transit,
                        onDone = { MapActions.deselect(); place = null }, modifier = Modifier.align(Alignment.Center))
                }
            }
            route.phase == Routing.Phase.Planning -> {
                RoutePlannerTop(route, onPick = { pendingPick = it; pickSearch = it }, onClose = { Routing.cancel(context) },
                    modifier = Modifier.align(Alignment.TopCenter))
                val p = place
                if (p != null) {
                    PlanningPlaceCard(p, canAddStop = route.start != null && route.end != null && route.mode != Routing.Mode.Transit,
                        onDone = { MapActions.deselect(); place = null }, modifier = Modifier.align(Alignment.BottomCenter))
                } else {
                    RoutePlannerBottom(route,
                        onStart = { Routing.start(context) },
                        onSteps = { stepsOpen = true },
                        onOptions = { optionsOpen = true },
                        onPickEnd = { pendingPick = PickFor.End; pickSearch = PickFor.End },
                        modifier = Modifier.align(Alignment.BottomCenter))
                }
                if (pendingPick != null && pickSearch == null) {
                    Surface(shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.inverseSurface,
                        modifier = Modifier.align(Alignment.Center)) {
                        Row(Modifier.padding(start = 16.dp, end = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("Tap a place or press and hold the map to ${pendingPick!!.hint.replaceFirstChar { it.lowercase() }}",
                                color = MaterialTheme.colorScheme.inverseOnSurface, style = MaterialTheme.typography.bodyMedium)
                            IconButton(onClick = { pendingPick = null }) {
                                Icon(Icons.Rounded.Close, "Stop choosing", tint = MaterialTheme.colorScheme.inverseOnSurface)
                            }
                        }
                    }
                }
            }
            tab == Tab.Explore -> {
                Column(Modifier.statusBarsPadding().padding(top = 12.dp)) {
                    SearchPill("Search here", onClick = { search = SearchStart(null) }, onVoice = { search = SearchStart(null) },
                        modifier = Modifier.padding(horizontal = 12.dp))
                    Spacer(Modifier.height(10.dp))
                    ChipRow {
                        MapChip(Icons.Rounded.Home, "Home") { goTo(Prefs.Place.decode(homeText), "Set as Home") }
                        MapChip(Icons.Rounded.Work, "Work") { goTo(Prefs.Place.decode(workText), "Set as Work") }
                        if (Prefs.Place.decode(parkedText) != null) {
                            MapChip(Icons.Rounded.LocalParking, "Parked car") {
                                goTo(Prefs.Place.decode(parkedText), "")
                                parkedOpen = true
                            }
                        }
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
                    if (place == null && arrival == null && !parkedOpen) {
                        BigAction(Icons.Rounded.Directions, "Directions", onClick = { directions(null) })
                    }
                }
                val parked = Prefs.Place.decode(parkedText)
                val tapped = place
                if (tapped != null) {
                    val p = tapped
                    PlaceCard(p, onClose = { MapActions.deselect(); place = null }, onOpen = onOpen,
                        onDirections = { directions(p) },
                        onSetHome = { scope.launch { prefs.set(Prefs.HomePlace, Prefs.Place(p.lat, p.lon, p.title ?: "").encode()) }; toast = "Saved as Home" },
                        onSetWork = { scope.launch { prefs.set(Prefs.WorkPlace, Prefs.Place(p.lat, p.lon, p.title ?: "").encode()) }; toast = "Saved as Work" },
                        modifier = Modifier.align(Alignment.BottomCenter))
                } else {
                    if (parkedOpen && parked != null) {
                        ParkedCard(
                            onWalk = {
                                parkedOpen = false
                                Routing.planTo(Routing.mapObjectAt(parked.lat, parked.lon, "Parked car"), Routing.Mode.Walk)
                            },
                            onForget = { parkedOpen = false; scope.launch { prefs.set(Prefs.ParkedCar, "") }; toast = "Forgot where you parked" },
                            onClose = { parkedOpen = false },
                            modifier = Modifier.align(Alignment.BottomCenter))
                    }
                }
            }
            else -> SavedTab(
                onHome = { goTo(it, "Set as Home") },
                onWork = { goTo(it, "Set as Work") },
                onShowList = { id -> BookmarkManager.INSTANCE.showBookmarkCategoryOnMap(id); tab = Tab.Explore },
            )
        }

        if (!routing) {
            NavigationBar(Modifier.align(Alignment.BottomCenter), containerColor = MaterialTheme.colorScheme.surface) {
                NavigationBarItem(selected = tab == Tab.Explore, onClick = { tab = Tab.Explore },
                    icon = { Icon(if (tab == Tab.Explore) Icons.Rounded.Explore else Icons.Rounded.ExploreOff, null) }, label = { Text("Explore") })
                NavigationBarItem(selected = tab == Tab.Saved, onClick = { tab = Tab.Saved },
                    icon = { Icon(if (tab == Tab.Saved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder, null) }, label = { Text("Saved") })
                NavigationBarItem(selected = false, onClick = { menuOpen = true }, icon = { Icon(Icons.Rounded.Menu, null) }, label = { Text("Menu") })
            }
        }

        if (!routing) arrival?.let { a -> ArrivalCard(a, Modifier.align(Alignment.BottomCenter)) }
    }

    search?.let { start -> SearchOverlay(start.category, onClose = { search = null }) }

    pickSearch?.let { pick ->
        val home = Prefs.Place.decode(homeText)
        val work = Prefs.Place.decode(workText)
        val picks = buildList {
            if (pick != PickFor.Stop) add(QuickPick("Your location", Icons.Rounded.MyLocation, null) {
                pickSearch = null; pendingPick = null
                val ok = if (pick == PickFor.Start) Routing.startFromHere()
                    else Engine.organicMaps.locationHelper.myPosition?.let { Routing.setEnd(it); true } ?: false
                if (!ok) { toast = "Still finding where you are. Make sure location is on." }
            })
            if (home != null) add(QuickPick("Home", Icons.Rounded.Home, home.name.ifBlank { null }) {
                pickSearch = null; pendingPick = null; applyPick(pick, Routing.mapObjectAt(home.lat, home.lon, "Home"))
            })
            if (work != null) add(QuickPick("Work", Icons.Rounded.Work, work.name.ifBlank { null }) {
                pickSearch = null; pendingPick = null; applyPick(pick, Routing.mapObjectAt(work.lat, work.lon, "Work"))
            })
            add(QuickPick("Choose on the map", Icons.Rounded.Map, "Tap a place, or press and hold anywhere") { pickSearch = null })
        }
        SearchOverlay(null, onClose = { pickSearch = null; pendingPick = null }, hint = pick.hint, quickPicks = picks,
            onPicked = { pickSearch = null })
    }

    if (stepsOpen) StepsSheet(onDismiss = { stepsOpen = false })
    if (optionsOpen) RouteOptionsSheet(onDismiss = { optionsOpen = false })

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
private fun PlaceCard(p: MapObject, onClose: () -> Unit, onOpen: (String) -> Unit, onDirections: () -> Unit,
                      onSetHome: () -> Unit, onSetWork: () -> Unit, modifier: Modifier = Modifier) {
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
                ActionPill(Icons.Rounded.Directions, "Directions", filled = true, onClick = onDirections)
                ActionPill(Icons.Rounded.BookmarkBorder, "Save") { onOpen(Routes.screen("save")) }
                ActionPill(Icons.Rounded.Share, "Share") { onOpen(Routes.screen("share")) }
                ActionPill(Icons.Rounded.Home, "Set as Home", onClick = onSetHome)
                ActionPill(Icons.Rounded.Work, "Set as Work", onClick = onSetWork)
            }
        }
    }
}

/** Where you parked: walk back to it, or forget it. */
@Composable
private fun ParkedCard(onWalk: () -> Unit, onForget: () -> Unit, onClose: () -> Unit, modifier: Modifier = Modifier) {
    Surface(modifier.fillMaxWidth(), shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp), shadowElevation = 12.dp) {
        Column(Modifier.navigationBarsPadding().padding(bottom = 80.dp)) {
            SheetHandle()
            Row(Modifier.padding(horizontal = 16.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("Parked car", style = MaterialTheme.typography.headlineMedium)
                    Text("Where you said you parked", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                IconButton(onClick = onClose) { Icon(Icons.Rounded.Close, "Close") }
            }
            Row(Modifier.horizontalScroll(rememberScrollState()).padding(16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ActionPill(Icons.AutoMirrored.Rounded.DirectionsWalk, "Walk there", filled = true, onClick = onWalk)
                ActionPill(Icons.Rounded.Delete, "Forget", onClick = onForget)
            }
        }
    }
}
