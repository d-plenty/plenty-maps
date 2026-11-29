package family.plenty.maps.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Notes
import androidx.compose.material.icons.rounded.Accessible
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Directions
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.Place
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Wifi
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import app.organicmaps.sdk.bookmarks.data.MapObject
import app.organicmaps.sdk.bookmarks.data.Metadata.MetadataType
import family.plenty.maps.data.Share
import family.plenty.maps.engine.Saved
import app.organicmaps.sdk.Framework
import androidx.compose.foundation.border
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import family.plenty.maps.ui.components.GroupHeader
import family.plenty.maps.ui.components.ActionPill
import family.plenty.maps.ui.components.ListRow
import family.plenty.maps.ui.components.PrimaryButton
import family.plenty.maps.ui.components.SecondaryButton
import family.plenty.maps.ui.components.SheetHandle
import family.plenty.maps.ui.theme.LocalPlentyColors

/** Everything worth knowing about a place, pulled from its OpenStreetMap details. */
data class PlaceFacts(
    val title: String,
    val kind: String,
    val address: String,
    val hours: String,
    val phone: String,
    val website: String,
    val email: String,
    val cuisine: String,
    val wheelchair: String,
    val wifi: String,
    val description: String,
    val lat: Double,
    val lon: Double,
) {
    companion object {
        fun of(p: MapObject): PlaceFacts {
            fun m(t: MetadataType) = try { p.getMetadata(t) } catch (e: Exception) { "" }
            val web = try { p.getWebsiteUrl(false, MetadataType.FMD_WEBSITE) } catch (e: Exception) { "" }
            val rawTitle = (p.title ?: "").trim()
            // The engine calls an unnamed point "Map Point": call it what people expect.
            val unnamed = rawTitle.isBlank() || rawTitle.equals("Map Point", true) || rawTitle.equals("Map point", true)
            val address = (p.address ?: "").ifBlank {
                if (unnamed) runCatching { Framework.nativeGetAddress(p.lat, p.lon) }.getOrNull().orEmpty() else ""
            }
            return PlaceFacts(
                title = if (unnamed) "Dropped pin" else rawTitle,
                kind = (p.subtitle ?: "").let { if (it.equals("Map Point", true)) "" else it },
                address = address,
                hours = m(MetadataType.FMD_OPEN_HOURS),
                phone = m(MetadataType.FMD_PHONE_NUMBER).split(';').firstOrNull()?.trim() ?: "",
                website = web,
                email = m(MetadataType.FMD_EMAIL),
                cuisine = m(MetadataType.FMD_CUISINE).replace(';', ',').replace('_', ' '),
                wheelchair = m(MetadataType.FMD_WHEELCHAIR),
                wifi = m(MetadataType.FMD_INTERNET),
                description = (try { p.osmDescription } catch (e: Exception) { null })?.ifBlank { null }
                    ?: m(MetadataType.FMD_DESCRIPTION),
                lat = p.lat, lon = p.lon,
            )
        }
    }
}

/** "Open now · closes 5:00 pm" or "Closed · opens 9:00 am", worked out from the opening hours. */
fun openNow(context: android.content.Context, raw: String): Pair<String, Boolean>? {
    if (raw.isBlank()) return null
    return try {
        if (raw.trim() == "24/7") return "Open 24 hours" to true
        val tt = app.organicmaps.sdk.editor.OpeningHours.nativeTimetablesFromString(raw) ?: return null
        val st = app.organicmaps.sdk.editor.OpeningHours.nativeCurrentState(tt)
        val fmt = android.text.format.DateFormat.getTimeFormat(context)
        fun at(sec: Long) = fmt.format(java.util.Date(sec * 1000))
        when (st.state) {
            app.organicmaps.sdk.editor.OhState.State.Open ->
                (if (st.nextTimeClosed > 0) "Open now · closes ${at(st.nextTimeClosed)}" else "Open now") to true
            app.organicmaps.sdk.editor.OhState.State.Closed ->
                (if (st.nextTimeOpen > 0) "Closed · opens ${at(st.nextTimeOpen)}" else "Closed now") to false
            else -> null
        }
    } catch (e: Throwable) { null }
}

/** Opening hours as OpenStreetMap writes them, one rule per line and a little friendlier. */
fun friendlyHours(raw: String): String = raw.split(';').joinToString("\n") { rule ->
    rule.trim()
        .replace("Mo", "Mon").replace("Tu", "Tue").replace("We", "Wed").replace("Th", "Thu")
        .replace("Fr", "Fri").replace("Sa", "Sat").replace("Su", "Sun").replace("PH", "Public holidays")
        .replace("24/7", "Open 24 hours").replace(" off", " closed")
}

/** The card that slides up when you tap a place on the map. Tap "More" for the details. */
@Composable
fun PlaceSheet(
    p: MapObject,
    onClose: () -> Unit,
    onDirections: () -> Unit,
    onSetHome: () -> Unit,
    onSetWork: () -> Unit,
    onToast: (String) -> Unit,
    onFixOnOsm: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val facts = remember(p) { PlaceFacts.of(p) }
    var expanded by remember(p) { mutableStateOf(false) }
    var saving by remember { mutableStateOf(false) }
    var sharing by remember { mutableStateOf(false) }
    var editing by remember { mutableStateOf(false) }
    val savedVersion by Saved.version.collectAsState()
    val savedId = remember(p, savedVersion) { Saved.savedIdOf(p) }
    val links = androidx.compose.ui.platform.LocalUriHandler.current

    Surface(modifier.fillMaxWidth(), shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp), shadowElevation = 12.dp) {
        Column(Modifier.navigationBarsPadding().padding(bottom = 80.dp).heightIn(max = if (expanded) 560.dp else 320.dp)) {
            Box(Modifier.clickable { expanded = !expanded }) { SheetHandle() }
            Row(Modifier.padding(horizontal = 16.dp), verticalAlignment = Alignment.Top) {
                Column(Modifier.weight(1f)) {
                    Text(facts.title, style = MaterialTheme.typography.headlineMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    val sub = listOf(facts.kind, facts.address).filter { it.isNotBlank() }.joinToString(" · ")
                    if (sub.isNotEmpty()) Text(sub, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = if (expanded) 3 else 1, overflow = TextOverflow.Ellipsis)
                    val now = remember(facts.hours) { openNow(context, facts.hours) }
                    if (now != null) {
                        Text(now.first, style = MaterialTheme.typography.labelMedium,
                            color = if (now.second) LocalPlentyColors.current.good else LocalPlentyColors.current.danger,
                            maxLines = 1, overflow = TextOverflow.Ellipsis)
                    } else if (facts.hours.isNotBlank() && !expanded) {
                        Text(friendlyHours(facts.hours).lineSequence().first(), style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                    if (savedId != null) {
                        val note = remember(savedId, savedVersion) { Saved.noteOf(savedId) }
                        if (note.isNotBlank()) Text(note, style = MaterialTheme.typography.bodySmall, maxLines = if (expanded) 6 else 2,
                            overflow = TextOverflow.Ellipsis, modifier = Modifier.padding(top = 4.dp))
                    }
                }
                IconButton(onClick = { expanded = !expanded }) {
                    Icon(if (expanded) Icons.Rounded.ExpandMore else Icons.Rounded.ExpandLess, if (expanded) "Less" else "More")
                }
                IconButton(onClick = onClose) { Icon(Icons.Rounded.Close, "Close") }
            }
            Row(Modifier.horizontalScroll(rememberScrollState()).padding(16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ActionPill(Icons.Rounded.Directions, "Directions", filled = true, onClick = onDirections)
                if (savedId != null) {
                    ActionPill(Icons.Rounded.Bookmark, "Saved") { saving = true }
                } else {
                    ActionPill(Icons.Rounded.BookmarkBorder, "Save") { saving = true }
                }
                ActionPill(Icons.Rounded.Share, "Share") { sharing = true }
                if (facts.phone.isNotBlank()) ActionPill(Icons.Rounded.Call, "Call") {
                    context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + facts.phone)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
                }
                if (facts.website.isNotBlank()) ActionPill(Icons.Rounded.Language, "Website") { openWeb(context, facts.website) }
            }
            if (expanded) {
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    if (facts.address.isNotBlank()) Fact(Icons.Rounded.Place, facts.address)
                    if (facts.hours.isNotBlank()) Fact(Icons.Rounded.Schedule, friendlyHours(facts.hours))
                    if (facts.phone.isNotBlank()) Fact(Icons.Rounded.Call, facts.phone) {
                        context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + facts.phone)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
                    }
                    if (facts.website.isNotBlank()) Fact(Icons.Rounded.Link, facts.website) { openWeb(context, facts.website) }
                    if (facts.email.isNotBlank()) Fact(Icons.Rounded.Email, facts.email) {
                        context.startActivity(Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + facts.email)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
                    }
                    if (facts.cuisine.isNotBlank()) Fact(Icons.Rounded.Restaurant, facts.cuisine.replaceFirstChar { it.uppercase() })
                    if (facts.wheelchair.isNotBlank()) Fact(Icons.Rounded.Accessible, when (facts.wheelchair) {
                        "yes" -> "Wheelchair accessible"; "limited" -> "Partly wheelchair accessible"; "no" -> "Not wheelchair accessible"
                        else -> "Wheelchair: ${facts.wheelchair}" })
                    if (facts.wifi.isNotBlank() && facts.wifi != "no") Fact(Icons.Rounded.Wifi, "Wi-Fi")
                    if (facts.description.isNotBlank()) Fact(Icons.AutoMirrored.Rounded.Notes, facts.description)
                    Fact(Icons.Rounded.ContentCopy, Share.coordinates(facts.lat, facts.lon)) {
                        Share.copy(context, "Coordinates", Share.coordinates(facts.lat, facts.lon)); onToast("Coordinates copied")
                    }
                    ListRow("Something wrong or missing?", "Fix it on OpenStreetMap", Icons.Rounded.Edit, divider = false, onClick = onFixOnOsm)
                    Text("Details come from OpenStreetMap, as of your last map download.", style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp))
                }
            }
        }
    }

    if (saving) SaveToListSheet(
        savedId = savedId,
        onPick = { listId ->
            saving = false
            if (savedId != null) {
                val place = Saved.allPlaces().firstOrNull { it.id == savedId }
                if (place != null) Saved.movePlace(place, listId)
                onToast("Moved to ${Saved.list(listId)?.name ?: "your list"}")
            } else {
                val id = Saved.savePlace(p, listId)
                onToast(if (id != null) "Saved to ${Saved.list(listId)?.name ?: "your list"}" else "Couldn't save this place")
            }
        },
        onRemove = if (savedId != null) ({ saving = false; Saved.deletePlace(savedId); onToast("Removed from Saved") }) else null,
        onDismiss = { saving = false },
        onHome = { saving = false; onSetHome() },
        onWork = { saving = false; onSetWork() },
        onEdit = if (savedId != null) ({ saving = false; editing = true }) else null,
    )
    if (editing && savedId != null) EditPlaceDialog(savedId, facts.title, onDismiss = { editing = false }, onToast = onToast)
    if (sharing) ShareSheet(facts.title, facts.lat, facts.lon, onDismiss = { sharing = false }, onToast = onToast)
}

@Composable
private fun Fact(icon: ImageVector, text: String, onClick: (() -> Unit)? = null) {
    Row(Modifier.fillMaxWidth().let { if (onClick != null) it.clickable(onClick = onClick) else it }
        .padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.Top) {
        Icon(icon, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(16.dp))
        Text(text, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
    }
}

fun openWeb(context: android.content.Context, url: String) {
    val u = if (url.startsWith("http://") || url.startsWith("https://")) url else "https://$url"
    try {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(u)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    } catch (e: android.content.ActivityNotFoundException) {
        // No browser: nothing to do.
    }
}

/** Pick which list to save a place into, or make a new one. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SaveToListSheet(savedId: Long?, onPick: (Long) -> Unit, onRemove: (() -> Unit)?, onDismiss: () -> Unit,
                    onHome: (() -> Unit)? = null, onWork: (() -> Unit)? = null, onEdit: (() -> Unit)? = null) {
    val version by Saved.version.collectAsState()
    val lists = remember(version) { Saved.lists() }
    var naming by remember { mutableStateOf(false) }
    ModalBottomSheet(onDismissRequest = onDismiss, sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        dragHandle = { SheetHandle() }) {
        Text(if (savedId != null) "Move to a list" else "Save to a list", style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(horizontal = 16.dp))
        Spacer(Modifier.height(8.dp))
        if (onHome != null) ListRow("Make this Home", "Your Home button and \"Directions home\"", Icons.Rounded.Home, onClick = onHome, trailing = null)
        if (onWork != null) ListRow("Make this Work", "Your Work button and \"Directions to work\"", Icons.Rounded.Work, onClick = onWork, trailing = null)
        if (onEdit != null) ListRow("Name, note and colour", null, Icons.Rounded.Edit, onClick = onEdit, trailing = null)
        if (onHome != null || onWork != null || onEdit != null) GroupHeader(if (savedId != null) "Move to" else "Lists")
        lists.forEach { l ->
            ListRow(l.name, countLine(l.places, l.tracks), Icons.Rounded.Star, onClick = { onPick(l.id) }, trailing = null)
        }
        ListRow("New list", null, Icons.Rounded.Add, divider = onRemove != null, onClick = { naming = true }, trailing = null)
        if (onRemove != null) ListRow("Remove from Saved", null, Icons.Rounded.Close, divider = false, onClick = onRemove, trailing = null)
        Spacer(Modifier.navigationBarsPadding().height(12.dp))
    }
    if (naming) NameDialog("New list", "", "Create", onDone = { name -> naming = false; onPick(Saved.createList(name)) },
        onDismiss = { naming = false })
}

/** A small "type a name" dialog, used for lists, places and tracks. */
@Composable
fun NameDialog(title: String, initial: String, confirm: String, onDone: (String) -> Unit, onDismiss: () -> Unit) {
    var text by remember { mutableStateOf(initial) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = { OutlinedTextField(text, { text = it }, singleLine = true, label = { Text("Name") }) },
        confirmButton = { TextButton(onClick = { onDone(text.trim()) }, enabled = text.isNotBlank()) { Text(confirm) } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } },
    )
}

/** Share a place: a QR code to scan, a link to send, or the coordinates. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShareSheet(title: String, lat: Double, lon: Double, onDismiss: () -> Unit, onToast: (String) -> Unit) {
    val context = LocalContext.current
    val code = remember(lat, lon, title) { Share.qr(Share.geoUri(lat, lon, title)) }
    ModalBottomSheet(onDismissRequest = onDismiss, dragHandle = { SheetHandle() }) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Share $title", style = MaterialTheme.typography.titleLarge, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Spacer(Modifier.height(12.dp))
            Box(Modifier.background(Color.White, RoundedCornerShape(16.dp)).padding(12.dp)) {
                Image(code, "QR code for this place", Modifier.size(220.dp))
            }
            Text("Scan with another phone's camera, or with Plenty Maps (Settings › Sync and sharing › Scan a code).",
                style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 10.dp))
            PrimaryButton("Send a link", { Share.text(context, Share.placeText(lat, lon, title), title) }, icon = Icons.Rounded.Share)
            Spacer(Modifier.height(8.dp))
            SecondaryButton("Copy coordinates", { Share.copy(context, "Coordinates", Share.coordinates(lat, lon)); onToast("Coordinates copied") },
                icon = Icons.Rounded.ContentCopy)
            Spacer(Modifier.navigationBarsPadding().height(16.dp))
        }
    }
}

/** Rename a saved place, give it a note, and pick its colour on the map. */
@Composable
fun EditPlaceDialog(id: Long, fallbackName: String, onDismiss: () -> Unit, onToast: (String) -> Unit) {
    val current = remember(id) { Saved.allPlaces().firstOrNull { it.id == id } }
    var name by remember { mutableStateOf(current?.name?.ifBlank { fallbackName } ?: fallbackName) }
    var note by remember { mutableStateOf(Saved.noteOf(id)) }
    var colour by remember { mutableStateOf(Saved.colourOf(id)) }
    val colours = remember { Saved.colours() }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit saved place") },
        text = {
            Column {
                OutlinedTextField(name, { name = it }, singleLine = true, label = { Text("Name") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(note, { note = it }, label = { Text("Note") }, minLines = 2, maxLines = 5, modifier = Modifier.fillMaxWidth())
                if (colours.isNotEmpty()) {
                    Text("Colour on the map", style = MaterialTheme.typography.labelLarge, modifier = Modifier.padding(top = 12.dp, bottom = 6.dp))
                    ColourChoices(colours, colour) { colour = it }
                }
            }
        },
        confirmButton = { TextButton(onClick = { Saved.editPlace(id, name, note, colour); onToast("Saved"); onDismiss() }) { Text("Save") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } },
    )
}

/** A row of colour dots; the chosen one has a ring. [colours] are (engine index, ARGB). */
@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun ColourChoices(colours: List<Pair<Int, Int>>, chosen: Int, onPick: (Int) -> Unit) {
    androidx.compose.foundation.layout.FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        colours.forEach { (index, argb) ->
            val picked = index == chosen
            Box(Modifier.size(34.dp).clip(androidx.compose.foundation.shape.CircleShape).background(Color(argb))
                .then(if (picked) Modifier.border(3.dp, MaterialTheme.colorScheme.onSurface, androidx.compose.foundation.shape.CircleShape) else Modifier)
                .clickable { onPick(index) }
                .semantics { contentDescription = if (picked) "Colour ${index}, chosen" else "Colour $index" })
        }
    }
}
