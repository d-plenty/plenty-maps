package family.plenty.maps.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Hotel
import androidx.compose.material.icons.rounded.LocalAtm
import androidx.compose.material.icons.rounded.LocalCafe
import androidx.compose.material.icons.rounded.LocalGasStation
import androidx.compose.material.icons.rounded.LocalParking
import androidx.compose.material.icons.rounded.LocalPharmacy
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Place
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.ShoppingBasket
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import app.organicmaps.sdk.search.SearchResult
import family.plenty.maps.engine.Hit
import family.plenty.maps.engine.rememberSearchSession
import family.plenty.maps.ui.components.PrivacyNote
import family.plenty.maps.ui.theme.LocalPlentyColors
import kotlinx.coroutines.delay

/** A kind of place to search for. [query] is what the engine understands; [category] means "all places of this kind". */
data class SearchCategory(val label: String, val icon: ImageVector, val query: String, val category: Boolean = true)

val searchCategories = listOf(
    SearchCategory("Food", Icons.Rounded.Restaurant, "Where to eat "),
    SearchCategory("Coffee", Icons.Rounded.LocalCafe, "cafe", category = false),
    SearchCategory("Fuel", Icons.Rounded.LocalGasStation, "Fuel "),
    SearchCategory("Groceries", Icons.Rounded.ShoppingBasket, "Groceries "),
    SearchCategory("Parking", Icons.Rounded.LocalParking, "Parking "),
    SearchCategory("Hotels", Icons.Rounded.Hotel, "Accommodation "),
    SearchCategory("Pharmacy", Icons.Rounded.LocalPharmacy, "Pharmacy "),
    SearchCategory("ATMs", Icons.Rounded.LocalAtm, "ATM "),
)

/** A shortcut shown above the search results, like "Your location" when choosing a start. */
data class QuickPick(val label: String, val icon: ImageVector, val summary: String?, val onPick: () -> Unit)

/**
 * Full-screen search over the map. [start] pre-fills a category from a map chip.
 * When choosing a route point, [hint] replaces the placeholder and [quickPicks] go at the top.
 */
@Composable
fun SearchOverlay(
    start: SearchCategory?,
    onClose: () -> Unit,
    hint: String? = null,
    quickPicks: List<QuickPick> = emptyList(),
    /** Called instead of [onClose] after a result is tapped (the map then shows it). */
    onPicked: (() -> Unit)? = null,
) {
    val context = LocalContext.current
    val session = rememberSearchSession(context)
    var text by remember { mutableStateOf(start?.label ?: "") }
    var active by remember { mutableStateOf(start) }
    var recents by remember { mutableStateOf(session.recents()) }
    val focus = remember { FocusRequester() }
    BackHandler(onBack = onClose)

    LaunchedEffect(Unit) {
        if (start != null) session.search(start.query, start.category) else focus.requestFocus()
    }
    // Search as you type, after a short pause.
    LaunchedEffect(text) {
        if (active != null && text == active?.label) return@LaunchedEffect
        active = null
        delay(250)
        session.search(text)
    }

    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.surface).statusBarsPadding().imePadding()) {
        Row(
            Modifier.padding(12.dp).fillMaxWidth().height(56.dp).clip(RoundedCornerShape(28.dp))
                .border(2.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(28.dp)),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = onClose) { Icon(Icons.AutoMirrored.Rounded.ArrowBack, "Back") }
            TextField(
                value = text, onValueChange = { text = it }, singleLine = true,
                placeholder = { Text(hint ?: "Search for a place or address", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                colors = TextFieldDefaults.colors(focusedContainerColor = Color.Transparent, unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent, unfocusedIndicatorColor = Color.Transparent),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { session.search(text) }),
                modifier = Modifier.weight(1f).focusRequester(focus),
            )
            if (text.isNotEmpty()) IconButton(onClick = { text = "" }) { Icon(Icons.Rounded.Close, "Clear") }
        }

        if (text.isBlank()) {
            LazyColumn {
                items(quickPicks) { q ->
                    ResultRow(q.icon, q.label, q.summary, null) { q.onPick() }
                }
                item {
                    CategoryGrid { c -> active = c; text = c.label; session.search(c.query, c.category) }
                }
                if (recents.isNotEmpty()) {
                    item {
                        Row(Modifier.fillMaxWidth().padding(start = 16.dp, end = 8.dp, top = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("Recent", style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                            TextButton(onClick = { session.clearRecents(); recents = emptyList() }) { Text("Clear") }
                        }
                    }
                    items(recents) { r ->
                        ResultRow(Icons.Rounded.History, r, null, null) { text = r }
                    }
                }
                item {
                    PrivacyNote(Icons.Rounded.Lock, "Searches work offline and never leave this phone.", Modifier.padding(16.dp))
                }
            }
        } else {
            if (session.searching && session.results.isEmpty()) {
                Box(Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
            } else if (session.results.isEmpty()) {
                Text("Nothing found here. Try another word, or download the map for this area in Menu › Offline maps.",
                    style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(24.dp))
            } else {
                LazyColumn {
                    items(session.results, key = { it.index }) { h ->
                        ResultRow(Icons.Rounded.Place, h.title, listOf(h.kind, h.distance, h.region).filter { it.isNotBlank() }.joinToString(" · "),
                            openText(h)) { session.show(h, text); (onPicked ?: onClose)() }
                    }
                }
            }
        }
    }
}

private fun openText(h: Hit): Pair<String, Boolean>? = when (h.openNow) {
    SearchResult.OPEN_NOW_YES -> "Open now" to true
    SearchResult.OPEN_NOW_NO -> "Closed" to false
    else -> null
}

@Composable
private fun CategoryGrid(onPick: (SearchCategory) -> Unit) {
    Column(Modifier.padding(horizontal = 8.dp, vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        searchCategories.chunked(4).forEach { row ->
            Row(Modifier.fillMaxWidth()) {
                row.forEach { c ->
                    Column(Modifier.weight(1f).clickable { onPick(c) }.padding(vertical = 4.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(Modifier.size(52.dp).clip(CircleShape).background(LocalPlentyColors.current.tint), contentAlignment = Alignment.Center) {
                            Icon(c.icon, null, tint = MaterialTheme.colorScheme.primary)
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(c.label, style = MaterialTheme.typography.labelMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                }
            }
        }
    }
}

@Composable
private fun ResultRow(icon: ImageVector, title: String, sub: String?, open: Pair<String, Boolean>?, onClick: () -> Unit) {
    val extra = LocalPlentyColors.current
    Row(Modifier.fillMaxWidth().clickable(onClick = onClick).padding(horizontal = 16.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(40.dp).clip(CircleShape).background(extra.tint), contentAlignment = Alignment.Center) {
            Icon(icon, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
        }
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
            if (!sub.isNullOrBlank()) Text(sub, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2)
            if (open != null) Text(open.first, style = MaterialTheme.typography.labelMedium, color = if (open.second) extra.good else extra.warn)
        }
    }
}
