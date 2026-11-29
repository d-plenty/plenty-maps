package family.plenty.maps.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import family.plenty.maps.data.Prefs
import family.plenty.maps.ui.screens.HomeScreen
import family.plenty.maps.ui.screens.OfflineMapsScreen
import family.plenty.maps.ui.screens.SettingsPage
import family.plenty.maps.ui.screens.SettingsScreen
import family.plenty.maps.ui.screens.SetupScreen
import family.plenty.maps.ui.screens.*
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.launch

/** Every screen and how you get between them. */
object Routes {
    const val HOME = "home"
    const val SETTINGS = "settings"
    const val OFFLINE = "offline"
    const val SETTINGS_PAGE = "settings/{page}"
    const val SCREEN = "screen/{name}"
    fun settings(page: String) = "settings/$page"
    fun screen(name: String) = "screen/$name"
}

@Composable
fun AppRoot() {
    val context = LocalContext.current
    val prefs = Prefs.get(context)
    val scope = rememberCoroutineScope()
    val setupDone by prefs.flow(Prefs.SetupDone).collectAsState(initial = null)
    Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        when (setupDone) {
            null -> Unit // still reading settings: show nothing for a moment
            false -> SetupScreen(onDone = { scope.launch { prefs.set(Prefs.SetupDone, true) } })
            true -> {
                val nav = rememberNavController()
                // Screenshot builds only: open a screen straight away.
                val incoming by family.plenty.maps.ui.Incoming.pending.collectAsState()
                LaunchedEffect(incoming) {
                    val req = incoming as? family.plenty.maps.ui.Incoming.Request.Open ?: return@LaunchedEffect
                    runCatching { nav.popBackStack(Routes.HOME, inclusive = false) }
                    if (req.route.startsWith("home")) return@LaunchedEffect // the map screen handles these
                    family.plenty.maps.ui.Incoming.consume(req)
                    runCatching { nav.navigate(req.route) }
                }
                NavHost(nav, startDestination = Routes.HOME) {
                    composable(Routes.HOME) { HomeScreen(onOpen = { nav.navigate(it) }) }
                    composable(Routes.OFFLINE) {
                        OfflineMapsScreen(onBack = { nav.popBackStack() }, onSettings = { nav.navigate(Routes.settings("offline")) },
                            onBrowse = { nav.navigate(Routes.screen("browsemaps")) }, onStorage = { nav.navigate(Routes.screen("storage")) })
                    }
                    composable(Routes.SETTINGS) { SettingsScreen(onBack = { nav.popBackStack() }, onOpen = { nav.navigate(it) }) }
                    composable(Routes.SETTINGS_PAGE) { e ->
                        SettingsPage(e.arguments?.getString("page") ?: "", onBack = { nav.popBackStack() }, onOpen = { nav.navigate(it) })
                    }
                    composable(Routes.SCREEN) { e ->
                        val back: () -> Unit = { nav.popBackStack() }
                        val home: () -> Unit = { nav.popBackStack(Routes.HOME, inclusive = false) }
                        when (e.arguments?.getString("name") ?: "") {
                            "browsemaps" -> MapsBrowserScreen(back)
                            "voice" -> VoiceScreen(back)
                            "data" -> StoredScreen(back)
                            "export" -> ExportScreen(back)
                            "import" -> ImportScreen(back, onScan = { nav.navigate(Routes.screen("scan")) })
                            "backups" -> BackupsScreen(back)
                            "clearhistory" -> ClearHistoryScreen(back)
                            "deleteall" -> DeleteAllScreen(back)
                            "permissions" -> PermissionsScreen(back)
                            "sync" -> PairedDevicesScreen(back, onPair = { nav.navigate(Routes.screen("pair")) })
                            "pair" -> PairScreen(back)
                            "scan" -> ScanScreen(back, onHome = home)
                            "foldersync" -> FolderSyncScreen(back)
                            "legend" -> LegendScreen(back)
                            "textsize" -> TextSizeScreen(back)
                            "maplanguage" -> MapLanguageScreen(back)
                            "storage" -> StorageScreen(back)
                            "mapserver" -> MapServerScreen(back)
                            "logs" -> LogsScreen(back)
                            "sharelocation" -> ShareLocationScreen(back)
                            "addplace" -> AddPlaceScreen(back)
                            "osmlogin", "osmedits", "osm" -> OsmScreen(back, onAddPlace = { nav.navigate(Routes.screen("addplace")) })
                            else -> { LaunchedEffect(Unit) { back() } }
                        }
                    }
                }
            }
        }
    }
}
