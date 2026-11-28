package family.plenty.maps.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Route
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import app.organicmaps.sdk.bookmarks.data.BookmarkManager
import family.plenty.maps.data.Prefs
import family.plenty.maps.engine.Engine
import family.plenty.maps.ui.components.Group
import family.plenty.maps.ui.components.GroupHeader
import family.plenty.maps.ui.components.ListRow
import family.plenty.maps.ui.components.PlentyTopBar
import family.plenty.maps.ui.theme.LocalPlentyColors

/** The Saved tab: big Home and Work buttons, then your lists and tracks. */
@Composable
fun SavedTab(onHome: (Prefs.Place?) -> Unit, onWork: (Prefs.Place?) -> Unit, onShowList: (Long) -> Unit) {
    val prefs = Prefs.get(LocalContext.current)
    val home by prefs.flow(Prefs.HomePlace).collectAsState(initial = "")
    val work by prefs.flow(Prefs.WorkPlace).collectAsState(initial = "")
    val engine by Engine.state.collectAsState()
    val lists = remember(engine) { if (engine == Engine.State.Ready) BookmarkManager.INSTANCE.categories.toList() else emptyList() }

    Column(Modifier.fillMaxSize().background(LocalPlentyColors.current.ground).statusBarsPadding()) {
        PlentyTopBar("Saved", null)
        Column(Modifier.verticalScroll(rememberScrollState()).padding(bottom = 96.dp)) {
            Row(Modifier.padding(horizontal = 16.dp, vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                val h = Prefs.Place.decode(home)
                val w = Prefs.Place.decode(work)
                QuickButton(Icons.Rounded.Home, "Home", h?.name?.ifBlank { null } ?: if (h == null) "Tap a place, then Set as Home" else "Set", Modifier.weight(1f)) { onHome(h) }
                QuickButton(Icons.Rounded.Work, "Work", w?.name?.ifBlank { null } ?: if (w == null) "Tap a place, then Set as Work" else "Set", Modifier.weight(1f)) { onWork(w) }
            }
            GroupHeader("Your lists")
            Group {
                if (lists.isEmpty()) {
                    ListRow("No lists yet", "Save a place from its card to start one", trailing = null, divider = false)
                } else {
                    lists.forEachIndexed { i, c ->
                        val places = c.size() - c.tracksCount
                        val parts = buildList {
                            add(if (places == 1) "1 place" else "$places places")
                            if (c.tracksCount > 0) add(if (c.tracksCount == 1) "1 track" else "${c.tracksCount} tracks")
                        }
                        ListRow(c.name, parts.joinToString(" · "), if (c.tracksCount > 0 && places == 0) Icons.Rounded.Route else Icons.Rounded.Star,
                            divider = i < lists.lastIndex, onClick = { onShowList(c.id) })
                    }
                }
            }
        }
    }
}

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
