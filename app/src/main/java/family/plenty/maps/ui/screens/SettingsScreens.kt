package family.plenty.maps.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Accessibility
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Sync
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.width
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import family.plenty.maps.BuildConfig
import family.plenty.maps.data.Links
import family.plenty.maps.data.Prefs
import family.plenty.maps.engine.Engine
import family.plenty.maps.engine.Routing
import app.organicmaps.sdk.Framework
import app.organicmaps.sdk.settings.UnitLocale
import family.plenty.maps.ui.Routes
import family.plenty.maps.ui.components.Group
import family.plenty.maps.ui.components.GroupHeader
import family.plenty.maps.ui.components.ListRow
import family.plenty.maps.ui.components.PlentyTopBar
import family.plenty.maps.ui.components.RadioRow
import family.plenty.maps.ui.components.SwitchRow
import family.plenty.maps.ui.theme.Accent
import family.plenty.maps.ui.theme.LocalPlentyColors
import kotlinx.coroutines.launch

private data class Category(val key: String, val title: String, val summary: String, val icon: androidx.compose.ui.graphics.vector.ImageVector,
                            val logo: Int? = null)

private val categories = listOf(
    Category("data", "Your data and privacy", "Stored on this phone, export, import, backups", Icons.Rounded.Shield),
    Category("sync", "Sync and sharing", "Paired devices, QR codes, folder sync", Icons.Rounded.Sync),
    Category("navigation", "Navigation", "Voice, units, avoid tolls, speed cameras", Icons.Rounded.DirectionsCar),
    Category("display", "Map display", "Theme, true black, accent colour, map look", Icons.Rounded.Palette),
    Category("offline", "Offline maps", "Updates, storage, map server", Icons.Rounded.Download),
    Category("notifications", "Notifications", "New maps, navigation, recording", Icons.Rounded.Notifications),
    Category("accessibility", "Accessibility", "Map text size, motion, vibration, button size", Icons.Rounded.Accessibility),
    Category("osm", "OpenStreetMap", "Your account, adding and fixing places", Icons.Rounded.Public, family.plenty.maps.R.drawable.ic_osm_logo),
    Category("advanced", "Advanced", "Logs, battery, developer options", Icons.Rounded.Build),
    Category("about", "About, help and legal", "Version, privacy, licences, credits", Icons.Rounded.Info),
    Category("support", "Support CoMaps", "The team that makes the maps", Icons.Rounded.Favorite, family.plenty.maps.R.drawable.ic_comaps_logo),
)

@Composable
private fun SettingsFrame(title: String, subtitle: String?, onBack: () -> Unit, content: @Composable () -> Unit) {
    Column(Modifier.fillMaxSize().background(LocalPlentyColors.current.ground).statusBarsPadding()) {
        PlentyTopBar(title, onBack, subtitle)
        Column(Modifier.verticalScroll(rememberScrollState()).navigationBarsPadding().padding(bottom = 24.dp)) { content() }
    }
}

/** Settings: one list of categories, each opening its own page. */
@Composable
fun SettingsScreen(onBack: () -> Unit, onOpen: (String) -> Unit) {
    SettingsFrame("Settings", null, onBack) {
        Spacer(Modifier.height(8.dp))
        Group {
            categories.forEachIndexed { i, c ->
                ListRow(c.title, c.summary, c.icon, divider = i < categories.lastIndex, logo = c.logo,
                    onClick = { onOpen(if (c.key == "osm") Routes.screen("osm") else Routes.settings(c.key)) })
            }
        }
    }
}

/** One Settings page. */
@Composable
fun SettingsPage(page: String, onBack: () -> Unit, onOpen: (String) -> Unit) {
    val context = LocalContext.current
    val prefs = Prefs.get(context)
    val scope = rememberCoroutineScope()
    val links = LocalUriHandler.current
    val cat = categories.firstOrNull { it.key == page } ?: return SettingsScreen(onBack, onOpen)

    @Composable
    fun toggle(title: String, key: Prefs.Key<Boolean>, summary: String? = null, divider: Boolean = true) {
        val v by prefs.flow(key).collectAsState(initial = key.default)
        SwitchRow(title, v, { scope.launch { prefs.set(key, it) } }, summary, divider = divider)
    }

    @Composable
    fun choice(key: Prefs.Key<String>, options: List<Triple<String, String, String?>>) {
        val v by prefs.flow(key).collectAsState(initial = key.default)
        options.forEachIndexed { i, (value, label, summary) ->
            RadioRow(label, v == value, { scope.launch { prefs.set(key, value) } }, summary, divider = i < options.lastIndex)
        }
    }

    fun screen(name: String): () -> Unit = { onOpen(Routes.screen(name)) }

    SettingsFrame(cat.title, "Settings", onBack) {
        when (page) {
            "data" -> {
                GroupHeader("On this phone")
                Group {
                    ListRow("Stored on this phone", "See exactly what's kept", onClick = screen("data"))
                    ListRow("Export", "Lists, tracks, Home and Work, settings", onClick = screen("export"))
                    ListRow("Import", "Files, links, QR codes", onClick = screen("import"))
                    ListRow("Backups", "Automatic, to a folder you choose", divider = false, onClick = screen("backups"))
                }
                GroupHeader("Privacy")
                Group {
                    toggle("Keep search history", Prefs.KeepSearchHistory, "Only on this phone")
                    toggle("Keep recent places", Prefs.KeepRecents)
                    ListRow("Permissions", "Location, notifications, camera", onClick = screen("permissions"))
                    ListRow("Clear search history", "And recently viewed places", onClick = screen("clearhistory"))
                    ListRow("Delete everything", "Choose what: places, tracks, settings, maps", divider = false, onClick = screen("deleteall"))
                }
            }
            "sync" -> {
                GroupHeader("Devices")
                Group {
                    ListRow("Paired devices", "Phones and tablets you sync with", onClick = screen("sync"))
                    ListRow("Pair a new device", "Show or scan a QR code", onClick = screen("pair"))
                    toggle("Sync automatically on the same Wi-Fi", Prefs.AutoSync, divider = false)
                }
                GroupHeader("Sharing")
                Group {
                    ListRow("Scan a code", "A shared place, or another device to pair", onClick = screen("scan"))
                    ListRow("Folder sync", "Nextcloud, WebDAV or Syncthing", divider = false, onClick = screen("foldersync"))
                }
            }
            "navigation" -> {
                val ready = Engine.state.collectAsState().value == Engine.State.Ready
                if (!ready) {
                    Text("Navigation settings are available once the map has started.", style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(16.dp))
                } else {
                    GroupHeader("Voice")
                    Group {
                        var voice by remember { mutableStateOf(Routing.voiceOn) }
                        var streets by remember { mutableStateOf(Routing.announceStreets) }
                        SwitchRow("Voice guidance", voice, { Routing.setVoice(it); voice = Routing.voiceOn },
                            "Spoken turns, in your phone's voice and language")
                        SwitchRow("Speak street names", streets, { Routing.setAnnounceStreets(it); streets = it },
                            "\u201cTurn left onto Main Street\u201d")
                        ListRow("Voice language", "The language and voice for spoken directions", divider = false, onClick = screen("voice"))
                    }
                    if (!Routing.voiceOn) {
                        Text("If voice won't turn on, check your phone has a text-to-speech voice installed for your language " +
                            "(Android Settings › System › Languages › Text-to-speech).",
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp))
                    }
                    GroupHeader("When driving, avoid")
                    Group { AvoidSwitches(Routing.Mode.Drive) }
                    GroupHeader("When walking, avoid")
                    Group { AvoidSwitches(Routing.Mode.Walk) }
                    GroupHeader("When cycling, avoid")
                    Group { AvoidSwitches(Routing.Mode.Cycle) }
                    GroupHeader("Speed cameras")
                    Group {
                        choice(Prefs.SpeedCams, listOf(
                            Triple("auto", "Where it's allowed", "Warns you, except in countries where that's against the law"),
                            Triple("always", "Always", null),
                            Triple("never", "Never", null)))
                    }
                    GroupHeader("While navigating")
                    Group {
                        toggle("Warn when over the speed limit", Prefs.SpeedWarning, "Your speed turns red")
                        toggle("Buzz before each turn", Prefs.VibrateTurns)
                        toggle("Dark map at night", Prefs.NightNavigation, "While navigating, after sunset")
                        var autoZoom by remember { mutableStateOf(Framework.nativeGetAutoZoomEnabled()) }
                        SwitchRow("Auto zoom", autoZoom, { Framework.nativeSetAutoZoomEnabled(it); autoZoom = it },
                            "Zooms out on fast roads, in before turns")
                        val mode3d = remember { Framework.Params3dMode().also { Framework.nativeGet3dMode(it) } }
                        var view3d by remember { mutableStateOf(mode3d.enabled) }
                        SwitchRow("3D view", view3d, { Framework.nativeSet3dMode(it, mode3d.buildings); view3d = it },
                            "Tilts the map while navigating", divider = false)
                    }
                    GroupHeader("Units")
                    Group {
                        var miles by remember { mutableStateOf(usesMiles()) }
                        RadioRow("Kilometres", !miles, { UnitLocale.setUnits(UnitLocale.UNITS_METRIC); miles = false })
                        RadioRow("Miles", miles, { UnitLocale.setUnits(UnitLocale.UNITS_FOOT); miles = true }, divider = false)
                    }
                }
            }
            "display" -> {
                GroupHeader("Theme")
                Group {
                    choice(Prefs.Theme, listOf(Triple("system", "Follow the phone", "Light or dark, like your other apps"),
                        Triple("light", "Light", null), Triple("dark", "Dark", null)))
                }
                Group(Modifier.padding(top = 8.dp)) {
                    toggle("True black", Prefs.TrueBlack, "Pure black backgrounds in dark mode. Easier on OLED screens and batteries", divider = false)
                }
                GroupHeader("Accent colour")
                Group { AccentPicker(prefs) }
                GroupHeader("Map look")
                Group {
                    choice(Prefs.MapLook, listOf(Triple("auto", "Follow the theme", "A dark map when the app is dark"),
                        Triple("light", "Always light", null), Triple("dark", "Always dark", "Easier on the eyes at night")))
                }
                Explain("Layers such as hiking, contour lines and public transport are in the layers button on the map.")
                GroupHeader("Map")
                Group {
                    ListRow("Map text size", null, onClick = screen("textsize"))
                    ListRow("Map language", "Which language place names use", onClick = screen("maplanguage"))
                    ListRow("What the map colours mean", null, divider = false, onClick = screen("legend"))
                }
            }
            "offline" -> {
                GroupHeader("Check for new maps")
                Group {
                    choice(Prefs.UpdateCheck, listOf(Triple("weekly", "Every week", null), Triple("daily", "Every day", null), Triple("never", "Never", null)))
                }
                GroupHeader("When new maps are ready")
                Group {
                    choice(Prefs.UpdateMode, listOf(Triple("notify", "Tell me", "A notification, you choose when to update"),
                        Triple("wifi", "Update on Wi-Fi", "Downloads by itself on Wi-Fi"),
                        Triple("wifi_charging", "Update on Wi-Fi while charging", "Best for big maps")))
                }
                GroupHeader("Storage and source")
                Group {
                    ListRow("Downloaded maps", null, onClick = { onOpen(Routes.OFFLINE) })
                    ListRow("Where maps are kept", null, onClick = screen("storage"))
                    val server by prefs.flow(Prefs.MapServer).collectAsState(initial = "")
                    ListRow("Map server", server.ifBlank { "CoMaps (default)" }, divider = false, onClick = screen("mapserver"))
                }
            }
            "notifications" -> {
                GroupHeader("Tell me about")
                Group {
                    toggle("New maps are ready", Prefs.NotifyMaps)
                    toggle("App updates", Prefs.NotifyApp, "New Plenty Maps releases on GitHub")
                    toggle("Sync finished", Prefs.NotifySync, "After a background folder sync", divider = false)
                }
                Group(Modifier.padding(top = 12.dp)) {
                    ListRow("Android notification settings", "Sounds, which ones show, and more", divider = false, onClick = {
                        runCatching {
                            val i = if (android.os.Build.VERSION.SDK_INT >= 26)
                                android.content.Intent(android.provider.Settings.ACTION_APP_NOTIFICATION_SETTINGS)
                                    .putExtra(android.provider.Settings.EXTRA_APP_PACKAGE, context.packageName)
                            else android.content.Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                                android.net.Uri.fromParts("package", context.packageName, null))
                            context.startActivity(i.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK))
                        }
                    })
                }
            }
            "accessibility" -> {
                GroupHeader("Seeing")
                Group {
                    ListRow("Bigger map text", "Names on the map. The app follows your phone's text size", onClick = screen("textsize"))
                    toggle("Reduce motion", Prefs.ReduceMotion, "No map animations", divider = false)
                }
                GroupHeader("Hearing and touch")
                Group {
                    toggle("Vibrate before turns", Prefs.VibrateTurns)
                    toggle("Bigger map buttons", Prefs.BigButtons, divider = false)
                }
            }
            "osm" -> {
                GroupHeader("Account")
                Group {
                    ListRow("Sign in to OpenStreetMap", "Needed to add or fix places", onClick = screen("osmlogin"))
                    ListRow("Your edits", null, divider = false, onClick = screen("osmedits"))
                }
                GroupHeader("About")
                Group {
                    ListRow("How editing works", "Your changes go live on OpenStreetMap for everyone", trailing = null)
                    ListRow("Create an account", "openstreetmap.org", divider = false, onClick = { links.openUri(Links.OSM_SIGNUP) })
                }
            }
            "advanced" -> {
                GroupHeader("Battery")
                Group {
                    toggle("Allow background map checks", Prefs.BackgroundChecks, "Checks for new maps while the app is closed")
                    ListRow("Battery optimisation", "If background checks or downloads stop, let Plenty Maps run in the background",
                        divider = false, onClick = {
                            runCatching {
                                context.startActivity(android.content.Intent(android.provider.Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS)
                                    .addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK))
                            }
                        })
                }
                GroupHeader("For testing")
                Group {
                    ListRow("Logs", "Save and share logs to help fix bugs", onClick = screen("logs"))
                    ListRow("Map server address", "Use your own map server", divider = false, onClick = screen("mapserver"))
                }
            }
            "about" -> {
                GroupHeader("Plenty Maps")
                Group {
                    ListRow("Version", BuildConfig.VERSION_NAME, trailing = null)
                    ListRow("Check for updates", null, onClick = { links.openUri(Links.RELEASES) })
                    ListRow("Report a problem", "On GitHub", divider = false, onClick = { links.openUri(Links.ISSUES) })
                }
                GroupHeader("Legal")
                Group {
                    ListRow("Privacy policy", null, onClick = { links.openUri(Links.PRIVACY) })
                    ListRow("Terms of use", null, onClick = { links.openUri(Links.TERMS) })
                    ListRow("Open-source licences", "GPL-3.0 and the projects we use", divider = false, onClick = { links.openUri(Links.CREDITS) })
                }
                GroupHeader("Credits")
                Group {
                    ListRow("CoMaps", "Map engine and the map servers your maps come from", logo = family.plenty.maps.R.drawable.ic_comaps_logo,
                        onClick = { links.openUri(Links.COMAPS) })
                    ListRow("Organic Maps and MAPS.ME", "Where the engine started", onClick = { links.openUri(Links.ORGANIC_MAPS) })
                    ListRow("OpenStreetMap contributors", "All the map data", divider = false, logo = family.plenty.maps.R.drawable.ic_osm_logo,
                        onClick = { links.openUri(Links.OSM_COPYRIGHT) })
                }
            }
            "support" -> {
                Spacer(Modifier.height(8.dp))
                Row(Modifier.padding(horizontal = 16.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                    androidx.compose.foundation.Image(androidx.compose.ui.res.painterResource(family.plenty.maps.R.drawable.ic_comaps_logo),
                        "CoMaps logo", Modifier.size(56.dp))
                    Spacer(Modifier.width(14.dp))
                    Text("CoMaps", style = MaterialTheme.typography.headlineMedium)
                }
                Group {
                    Text("Plenty Maps is free. The maps come from CoMaps, a non-profit team who turn OpenStreetMap into offline maps " +
                        "every week and pay for the servers. If you enjoy the maps, please help them keep going.",
                        style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(16.dp))
                    ListRow("Donate to CoMaps", "comaps.app/donate", onClick = { links.openUri(Links.COMAPS_DONATE) })
                    ListRow("Fix the map", "Add or fix places on OpenStreetMap", divider = false, onClick = { links.openUri(Links.OSM) })
                }
            }
        }
    }
}

@Composable
private fun AccentPicker(prefs: Prefs) {
    val scope = rememberCoroutineScope()
    val current by prefs.flow(Prefs.Accent).collectAsState(initial = Prefs.Accent.default)
    Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Accent.entries.forEach { a ->
            val on = a.name == current
            Box(
                Modifier.size(40.dp)
                    .then(if (on) Modifier.border(3.dp, a.light, CircleShape).padding(5.dp) else Modifier)
                    .background(a.light, CircleShape)
                    .clickable { scope.launch { prefs.set(Prefs.Accent, a.name) } }
                    .semantics { contentDescription = a.label; selected = on }
            )
        }
    }
    Text("Changes buttons, highlights and your route line.", style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 14.dp))
}
