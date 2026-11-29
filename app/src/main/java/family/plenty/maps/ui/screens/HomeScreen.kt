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
import androidx.compose.material.icons.outlined.Explore as OutlinedExplore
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
import androidx.compose.foundation.layout.size
import androidx.compose.material3.TextButton
import family.plenty.maps.ui.components.PrimaryButton
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.Straighten
import androidx.compose.material.icons.rounded.QrCodeScanner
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
import family.plenty.maps.data.Links
import family.plenty.maps.data.DataFiles
import kotlinx.coroutines.launch
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import app.organicmaps.sdk.bookmarks.data.MapObject
import family.plenty.maps.engine.Engine
import family.plenty.maps.engine.Routing
import family.plenty.maps.engine.Saved
import family.plenty.maps.engine.Recorder
import family.plenty.maps.engine.LocationControl
import family.plenty.maps.ui.Incoming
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
private data class SearchStart(val category: SearchCategory?, val text: String? = null)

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
    var layersOpen by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val prefs = Prefs.get(context)
    val scope = rememberCoroutineScope()
    val homeText by prefs.flow(Prefs.HomePlace).collectAsState(initial = "")
    val workText by prefs.flow(Prefs.WorkPlace).collectAsState(initial = "")
    val parkedText by prefs.flow(Prefs.ParkedCar).collectAsState(initial = "")
    var toast by remember { mutableStateOf<String?>(null) }
    val routing = route.phase != Routing.Phase.Idle
    fun goTo(p: Prefs.Place?, label: String) {
        if (p == null) { toast = "Tap a place on the map, tap Save, then $label"; return }
        tab = Tab.Explore
        // Open its card too, so you can get directions or share it straight away.
        if (!MapActions.showPin(p.lat, p.lon, p.name.ifBlank { null })) MapActions.zoomTo(p.lat, p.lon)
    }

    // Light or dark map (Settings › Map display, or the layers button).
    val look by prefs.flow(Prefs.MapLook).collectAsState(initial = "auto")
    val darkUi = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    val nightNav by prefs.flow(Prefs.NightNavigation).collectAsState(initial = true)
    LaunchedEffect(engine, look, darkUi, route.phase, nightNav) {
        if (engine != Engine.State.Ready) return@LaunchedEffect
        while (true) {
            // While navigating at night, the map goes dark so it doesn't dazzle (Settings › Navigation).
            val night = route.phase == Routing.Phase.Navigating && nightNav && look != "light" &&
                Engine.organicMaps.locationHelper.savedLocation?.let { Routing.isNight(it.latitude, it.longitude) } == true
            val dark = night || when (look) { "dark" -> true; "light" -> false; else -> darkUi }
            runCatching {
                val want = if (dark) app.organicmaps.sdk.MapAppearance.Dark else app.organicmaps.sdk.MapAppearance.Light
                if (app.organicmaps.sdk.MapAppearance.get() != want) app.organicmaps.sdk.MapAppearance.set(want)
            }
            if (route.phase != Routing.Phase.Navigating) break
            kotlinx.coroutines.delay(5 * 60 * 1000L)
        }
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

    val recStart by Recorder.startedAt.collectAsState()
    // Search by voice, if this phone has speech recognition (de-Googled phones may not).
    val speechAvailable = remember { android.speech.SpeechRecognizer.isRecognitionAvailable(context) }
    val voiceSearch = androidx.activity.compose.rememberLauncherForActivityResult(
        androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult()) { r ->
        val heard = r.data?.getStringArrayListExtra(android.speech.RecognizerIntent.EXTRA_RESULTS)?.firstOrNull()
        if (!heard.isNullOrBlank()) { tab = Tab.Explore; search = SearchStart(null, heard) }
    }
    val onCar by family.plenty.maps.car.CarDisplay.onCar.collectAsState()
    val mapSearch by family.plenty.maps.engine.MapSearch.active.collectAsState()
    val worldState by family.plenty.maps.engine.WorldMap.state.collectAsState()
    var mapsVersion by remember { mutableStateOf(0) }
    val noMaps = remember(engine, mapsVersion, worldState) {
        engine == Engine.State.Ready && runCatching { family.plenty.maps.engine.OfflineMaps.downloadedNow().isEmpty() }.getOrDefault(false)
    }
    LaunchedEffect(engine) { if (engine == Engine.State.Ready) family.plenty.maps.engine.WorldMap.check() }
    var stopRecording by remember { mutableStateOf(false) }
    fun startRecording() {
        if (Recorder.isRecording) { stopRecording = true; return }
        if (Recorder.start(context)) toast = "Recording started. Stop it from the red bar at the top."
        else { toast = "Allow location to record a track"; LocationControl.askPermission() }
    }

    // Links, files, shortcuts and widgets, once the map is ready.
    val incoming by Incoming.pending.collectAsState()
    LaunchedEffect(incoming, engine) {
        val req = incoming ?: return@LaunchedEffect
        if (req is Incoming.Request.Open && !req.route.startsWith("home")) return@LaunchedEffect // the app's own screens
        if (engine != Engine.State.Ready) return@LaunchedEffect
        Incoming.consume(req)
        Recorder.refresh()
        when (req) {
            is Incoming.Request.ShowPlace -> {
                tab = Tab.Explore
                // Let the engine drop a pin and open its card, so Save and Directions work as usual.
                if (!MapActions.showPin(req.lat, req.lon, req.name)) {
                    MapActions.zoomTo(req.lat, req.lon, 17)
                    place = Routing.mapObjectAt(req.lat, req.lon, req.name ?: "Shared place")
                }
            }
            is Incoming.Request.ImportFile -> { DataFiles.pendingImport = req.uri; onOpen(Routes.screen("import")) }
            Incoming.Request.StopRecording -> if (Recorder.isRecording) stopRecording = true
            Incoming.Request.StartRecording -> startRecording()
            Incoming.Request.Search -> { tab = Tab.Explore; search = SearchStart(null) }
            Incoming.Request.OfflineMaps -> onOpen(Routes.OFFLINE)
            Incoming.Request.Directions -> directions(null)
            is Incoming.Request.Open -> when (req.route) {
                "home/saved" -> { search = null; menuOpen = false; tab = Tab.Saved }
                "home/menu" -> { search = null; tab = Tab.Explore; menuOpen = true }
                "home/search" -> { menuOpen = false; tab = Tab.Explore; search = SearchStart(null) }
                "home/measure" -> { menuOpen = false; tab = Tab.Explore; Routing.planTo(null, Routing.Mode.Measure) }
                else -> { search = null; menuOpen = false; tab = Tab.Explore; if (route.phase != Routing.Phase.Idle) Routing.cancel(context) }
            }
            is Incoming.Request.DirectionsTo -> {
                val saved = Prefs.Place.decode(if (req.where == "home") homeText else workText)
                    ?: Prefs.Place.decode(prefs.flowOnce(if (req.where == "home") Prefs.HomePlace else Prefs.WorkPlace))
                if (saved == null) toast = "Set your ${req.where.replaceFirstChar { it.uppercase() }} first: tap a place, tap Save, then Make this ${req.where.replaceFirstChar { it.uppercase() }}"
                else directions(Routing.mapObjectAt(saved.lat, saved.lon, if (req.where == "home") "Home" else "Work"))
            }
        }
    }

    BackHandler(enabled = route.phase == Routing.Phase.Planning && pickSearch == null && search == null) {
        if (place != null) { MapActions.deselect(); place = null } else Routing.cancel(context)
    }

    Box(Modifier.fillMaxSize()) {
        when (engine) {
            Engine.State.Ready -> if (onCar) CarPlaceholder() else MapSurface(Modifier.fillMaxSize(), compassTop = if (routing) 200.dp else 150.dp,
                bottomWidgets = if (routing) 210.dp else 92.dp, onPlace = { mo ->
                val pick = pendingPick
                if (mo != null && pick != null && routing) {
                    pendingPick = null
                    applyPick(pick, mo)
                    MapActions.deselect()
                    place = null
                } else {
                    place = mo
                    if (mo != null && !mo.isMyPosition && !routing) {
                        scope.launch { prefs.addRecent(Prefs.Place(mo.lat, mo.lon, PlaceFacts.of(mo).title.replace('\n', ' '))) }
                    }
                }
            })
            Engine.State.Starting -> Placeholder("Getting the map ready…")
            Engine.State.Failed -> Placeholder("The map couldn't start. Try closing and opening Plenty Maps.")
        }

        if (!onCar) when {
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
                    recStart?.let { started -> RecordingBar(started, onStop = { stopRecording = true }) }
                    SearchPill("Search here", onClick = { search = SearchStart(null) },
                        onVoice = if (speechAvailable) ({ runCatching { voiceSearch.launch(speechIntent()) } }) else null,
                        modifier = Modifier.padding(horizontal = 12.dp))
                    Spacer(Modifier.height(10.dp))
                    ChipRow {
                        MapChip(Icons.Rounded.Home, "Home") { goTo(Prefs.Place.decode(homeText), "Make this Home") }
                        MapChip(Icons.Rounded.Work, "Work") { goTo(Prefs.Place.decode(workText), "Make this Work") }
                        if (Prefs.Place.decode(parkedText) != null) {
                            MapChip(Icons.Rounded.LocalParking, "Parked car") {
                                Prefs.Place.decode(parkedText)?.let { MapActions.zoomTo(it.lat, it.lon, 17) }
                                parkedOpen = true
                            }
                        }
                        searchCategories.forEach { c -> MapChip(c.icon, c.label) { search = SearchStart(c) } }
                    }
                    mapSearch?.let { ms ->
                        Surface(shape = RoundedCornerShape(20.dp), color = MaterialTheme.colorScheme.surface, shadowElevation = 4.dp,
                            modifier = Modifier.padding(start = 12.dp, end = 12.dp, top = 10.dp)) {
                            Row(Modifier.padding(start = 16.dp, end = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                                Text(searchCategories.firstOrNull { it.query == ms.query }?.label ?: ms.query, style = MaterialTheme.typography.titleSmall,
                                    maxLines = 1, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis, modifier = Modifier.weight(1f))
                                TextButton(onClick = { family.plenty.maps.engine.MapSearch.searchThisArea(context) }) { Text("Search this area") }
                                IconButton(onClick = { family.plenty.maps.engine.MapSearch.clear() }) { Icon(Icons.Rounded.Close, "Clear the search") }
                            }
                        }
                    }
                    Column(Modifier.fillMaxWidth().padding(top = 12.dp, end = 12.dp), horizontalAlignment = Alignment.End,
                        verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        RoundMapButton(Icons.Rounded.Layers, "Map layers", 44.dp) { layersOpen = true }
                    }
                }
                Column(Modifier.align(Alignment.BottomEnd).navigationBarsPadding().padding(end = 12.dp, bottom = 96.dp),
                    horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    RoundMapButton(Icons.Rounded.MyLocation, "My location", 52.dp, tint = LocalPlentyColors.current.info) { MapActions.myLocation() }
                    if (place == null && arrival == null && !parkedOpen) {
                        BigAction(Icons.Rounded.Directions, "Directions", onClick = { directions(null) })
                    }
                }
                // Nothing downloaded yet: say so, instead of an empty map.
                if (place == null && arrival == null && !parkedOpen && (noMaps || worldState is family.plenty.maps.engine.WorldMap.State.Needed ||
                        worldState is family.plenty.maps.engine.WorldMap.State.Downloading)) {
                    Surface(shape = RoundedCornerShape(24.dp), shadowElevation = 8.dp, color = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.align(Alignment.BottomCenter).navigationBarsPadding().padding(start = 12.dp, end = 12.dp, bottom = 180.dp)) {
                        Column(Modifier.padding(16.dp)) {
                            // Maps from setup that are waiting for Wi-Fi.
                            val waiting = remember(mapsVersion) {
                                runCatching { family.plenty.maps.engine.MapDownloads.paused(context) }.getOrDefault(emptyList())
                            }
                            val waitingNames = remember(waiting) {
                                waiting.mapNotNull { id -> runCatching { app.organicmaps.sdk.downloader.CountryItem.fill(id).name }.getOrNull() }.joinToString(", ")
                            }
                            Text(when {
                                noMaps && waiting.isNotEmpty() -> "Your map is waiting for Wi-Fi"
                                noMaps -> "Download a map to get started"
                                else -> "One more thing"
                            }, style = MaterialTheme.typography.titleMedium)
                            Text(when {
                                noMaps && waiting.isNotEmpty() -> "$waitingNames will download by itself next time you're on Wi-Fi. " +
                                    "Until then the map only shows countries and big cities."
                                noMaps -> "Plenty Maps works offline, so it needs the map for your area on this phone."
                                else -> "The world map shows every country when you zoom out."
                            }, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer(Modifier.height(10.dp))
                            WorldMapCard(compact = true)
                            if (noMaps && waiting.isNotEmpty()) {
                                Spacer(Modifier.height(10.dp))
                                PrimaryButton("Download now on mobile data", {
                                    family.plenty.maps.engine.MapDownloads.download(context, waiting); mapsVersion++
                                }, icon = Icons.Rounded.Download)
                            } else if (noMaps) {
                                Spacer(Modifier.height(10.dp))
                                PrimaryButton("Choose maps to download", { onOpen(Routes.OFFLINE); mapsVersion++ }, icon = Icons.Rounded.Download)
                            }
                        }
                    }
                }
                val parked = Prefs.Place.decode(parkedText)
                val tapped = place
                if (tapped != null) {
                    val p = tapped
                    PlaceSheet(p, onClose = { MapActions.deselect(); place = null },
                        onDirections = { directions(p) },
                        onSetHome = { scope.launch { prefs.set(Prefs.HomePlace, Prefs.Place(p.lat, p.lon, PlaceFacts.of(p).title).encode()) }; toast = "This is now Home" },
                        onSetWork = { scope.launch { prefs.set(Prefs.WorkPlace, Prefs.Place(p.lat, p.lon, PlaceFacts.of(p).title).encode()) }; toast = "This is now Work" },
                        onToast = { toast = it },
                        onFixOnOsm = { openWeb(context, Links.osmNote(p.lat, p.lon)) },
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
                onAction = { action ->
                    tab = Tab.Explore
                    when (action) {
                        is SavedAction.GoTo -> goTo(action.place, "")
                        is SavedAction.ShowPlace -> Saved.showPlace(action.id)
                        is SavedAction.ShowTrack -> Saved.showTrack(action.id)
                        is SavedAction.ShowList -> Saved.showList(action.id)
                    }
                },
                onToast = { toast = it },
            )
        }

        if (!routing && !onCar) {
            NavigationBar(Modifier.align(Alignment.BottomCenter), containerColor = MaterialTheme.colorScheme.surface) {
                NavigationBarItem(selected = tab == Tab.Explore, onClick = { tab = Tab.Explore },
                    icon = { Icon(if (tab == Tab.Explore) Icons.Rounded.Explore else Icons.Outlined.OutlinedExplore, null) }, label = { Text("Explore") })
                NavigationBarItem(selected = tab == Tab.Saved, onClick = { tab = Tab.Saved },
                    icon = { Icon(if (tab == Tab.Saved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder, null) }, label = { Text("Saved") })
                NavigationBarItem(selected = false, onClick = { menuOpen = true }, icon = { Icon(Icons.Rounded.Menu, null) }, label = { Text("Menu") })
            }
        }

        if (!routing) arrival?.let { a -> ArrivalCard(a, Modifier.align(Alignment.BottomCenter)) }
    }

    search?.let { start -> SearchOverlay(start.category, onClose = { search = null }, initialText = start.text) }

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
        SearchOverlay(null, onClose = { pickSearch = null; pendingPick = null }, hint = pick.hint, quickPicks = picks, allowMapResults = false,
            onPicked = { pickSearch = null })
    }

    if (stepsOpen) StepsSheet(onDismiss = { stepsOpen = false })
    if (layersOpen) LayersSheet(onDismiss = { layersOpen = false }, onLegend = { layersOpen = false; onOpen(Routes.screen("legend")) })
    if (stopRecording) StopRecordingDialog(
        onSave = { name ->
            stopRecording = false
            toast = if (Recorder.stopAndSave(context, name)) "Track saved. Find it in Saved." else "Nothing was recorded, so there's nothing to save."
        },
        onDiscard = { stopRecording = false; Recorder.discard(context); toast = "Recording deleted" },
        onKeepGoing = { stopRecording = false },
    )
    if (optionsOpen) RouteOptionsSheet(route.mode, onDismiss = { optionsOpen = false })

    toast?.let { msg ->
        LaunchedEffect(msg) { kotlinx.coroutines.delay(3500); toast = null }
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
            ListRow(if (recStart != null) "Stop recording" else "Record a track",
                if (recStart != null) "Save the track you're recording" else "Save where you walk, ride or drive", Icons.Rounded.FiberManualRecord, onClick = { menuOpen = false; startRecording() })
            ListRow("Measure distance", "In a straight line, between points you pick", Icons.Rounded.Straighten, onClick = {
                menuOpen = false; tab = Tab.Explore; Routing.planTo(null, Routing.Mode.Measure); pendingPick = PickFor.End; pickSearch = PickFor.End
            })
            ListRow("Scan a QR code", "A place someone shared, or a device to pair", Icons.Rounded.QrCodeScanner, onClick = { go(Routes.screen("scan")) })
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

/** The red bar at the top while a track is recording. */
@Composable
private fun RecordingBar(startedAt: Long, onStop: () -> Unit) {
    var now by remember { mutableStateOf(System.currentTimeMillis()) }
    LaunchedEffect(startedAt) { while (true) { now = System.currentTimeMillis(); kotlinx.coroutines.delay(1000) } }
    val secs = ((now - startedAt) / 1000).coerceAtLeast(0)
    val clock = if (secs >= 3600) String.format(java.util.Locale.ROOT, "%d:%02d:%02d", secs / 3600, secs / 60 % 60, secs % 60)
        else String.format(java.util.Locale.ROOT, "%d:%02d", secs / 60, secs % 60)
    Surface(onClick = onStop, shape = RoundedCornerShape(20.dp), color = LocalPlentyColors.current.danger,
        modifier = Modifier.padding(start = 12.dp, end = 12.dp, bottom = 8.dp).fillMaxWidth()) {
        Row(Modifier.padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Rounded.FiberManualRecord, null, tint = androidx.compose.ui.graphics.Color.White)
            Spacer(Modifier.width(8.dp))
            Text("Recording · $clock", color = androidx.compose.ui.graphics.Color.White, style = MaterialTheme.typography.titleSmall,
                modifier = Modifier.weight(1f))
            Text("Stop", color = androidx.compose.ui.graphics.Color.White, style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
private fun StopRecordingDialog(onSave: (String) -> Unit, onDiscard: () -> Unit, onKeepGoing: () -> Unit) {
    var name by remember { mutableStateOf(Recorder.defaultName()) }
    androidx.compose.material3.AlertDialog(
        onDismissRequest = onKeepGoing,
        title = { Text("Stop recording?") },
        text = {
            Column {
                Text("Give the track a name. It goes into your lists in Saved.", style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(8.dp))
                androidx.compose.material3.OutlinedTextField(name, { name = it }, singleLine = true, label = { Text("Name") })
                androidx.compose.material3.TextButton(onClick = onDiscard) { Text("Delete this recording") }
            }
        },
        confirmButton = { androidx.compose.material3.TextButton(onClick = { onSave(name) }) { Text("Save") } },
        dismissButton = { androidx.compose.material3.TextButton(onClick = onKeepGoing) { Text("Keep recording") } },
    )
}

/** Shown on the phone while the map is on the car's screen. */
@Composable
private fun CarPlaceholder() {
    Box(Modifier.fillMaxSize().background(LocalPlentyColors.current.ground), contentAlignment = Alignment.Center) {
        Column(Modifier.padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Rounded.DirectionsCar, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(56.dp))
            Spacer(Modifier.height(16.dp))
            Text("The map is on your car's screen", style = MaterialTheme.typography.titleLarge)
            Text("Plenty Maps can only show the map in one place at a time.", style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 8.dp))
            Spacer(Modifier.height(16.dp))
            PrimaryButton("Show it on the phone instead", { family.plenty.maps.car.CarDisplay.useDevice() })
        }
    }
}

private fun speechIntent() = android.content.Intent(android.speech.RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
    .putExtra(android.speech.RecognizerIntent.EXTRA_LANGUAGE_MODEL, android.speech.RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
    .putExtra(android.speech.RecognizerIntent.EXTRA_PROMPT, "Say a place or address")
