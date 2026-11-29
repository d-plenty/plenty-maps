package family.plenty.maps.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.DirectionsBike
import androidx.compose.material.icons.automirrored.rounded.DirectionsWalk
import androidx.compose.material.icons.automirrored.rounded.List
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AddLocationAlt
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DirectionsBus
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.Navigation
import androidx.compose.material.icons.rounded.Place
import androidx.compose.material.icons.rounded.SwapVert
import androidx.compose.material.icons.rounded.TripOrigin
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.Straighten
import androidx.compose.material.icons.rounded.ZoomOutMap
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import app.organicmaps.sdk.bookmarks.data.MapObject
import app.organicmaps.sdk.routing.CarDirection
import app.organicmaps.sdk.routing.RouteStepInfo
import family.plenty.maps.engine.Routing
import family.plenty.maps.ui.components.ActionPill
import family.plenty.maps.ui.components.PrimaryButton
import family.plenty.maps.ui.components.SecondaryButton
import family.plenty.maps.ui.components.SheetHandle
import family.plenty.maps.ui.components.SwitchRow
import family.plenty.maps.ui.theme.LocalPlentyColors

/** Which route point a search or map tap is choosing. */
enum class PickFor(val hint: String) {
    Start("Choose a start"),
    End("Choose a destination"),
    Stop("Add a stop"),
}

fun Routing.Mode.icon(): ImageVector = when (this) {
    Routing.Mode.Drive -> Icons.Rounded.DirectionsCar
    Routing.Mode.Walk -> Icons.AutoMirrored.Rounded.DirectionsWalk
    Routing.Mode.Cycle -> Icons.AutoMirrored.Rounded.DirectionsBike
    Routing.Mode.Transit -> Icons.Rounded.DirectionsBus
    Routing.Mode.Measure -> Icons.Rounded.Straighten
}

fun Routing.Point?.label(empty: String): String {
    val p = this ?: return empty
    return when {
        p.myPosition -> "Your location"
        p.title.isNotBlank() -> p.title
        p.subtitle.isNotBlank() -> p.subtitle
        else -> "Dropped pin"
    }
}

/** The top of the route planner: where from, stops, where to, and how you're travelling. */
@Composable
fun RoutePlannerTop(state: Routing.State, onPick: (PickFor) -> Unit, onClose: () -> Unit, modifier: Modifier = Modifier) {
    Surface(modifier.fillMaxWidth(), shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp), shadowElevation = 8.dp) {
        Column(Modifier.statusBarsPadding().padding(bottom = 10.dp)) {
            Row(Modifier.padding(start = 4.dp, end = 4.dp, top = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onClose) { Icon(Icons.AutoMirrored.Rounded.ArrowBack, "Close directions") }
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    PointField(Icons.Rounded.TripOrigin, state.start.label("Choose a start"), state.start == null) { onPick(PickFor.Start) }
                    state.stops.forEach { stop ->
                        PointField(Icons.Rounded.Place, stop.label("Stop"), false, onRemove = { Routing.removeStop(stop) }) { }
                    }
                    PointField(Icons.Rounded.Flag, state.end.label("Choose a destination"), state.end == null) { onPick(PickFor.End) }
                }
                IconButton(onClick = { Routing.swap() }, enabled = state.start != null && state.end != null) {
                    Icon(Icons.Rounded.SwapVert, "Swap start and destination")
                }
            }
            if (state.start != null && state.end != null && state.mode != Routing.Mode.Transit) {
                TextButton(onClick = { onPick(PickFor.Stop) }, modifier = Modifier.padding(start = 44.dp)) {
                    Icon(Icons.Rounded.Add, null, Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Add a stop")
                }
            }
            Row(Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 12.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Routing.Mode.entries.forEach { m -> ModeChip(m, m == state.mode, state) { Routing.setMode(m) } }
            }
        }
    }
}

@Composable
private fun PointField(icon: ImageVector, text: String, empty: Boolean, onRemove: (() -> Unit)? = null, onClick: () -> Unit) {
    val c = MaterialTheme.colorScheme
    Row(
        Modifier.fillMaxWidth().heightIn(min = 44.dp).clip(RoundedCornerShape(12.dp))
            .border(1.dp, LocalPlentyColors.current.line, RoundedCornerShape(12.dp)).clickable(onClick = onClick)
            .padding(start = 12.dp, end = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(icon, null, tint = if (icon == Icons.Rounded.Flag) LocalPlentyColors.current.warn else c.primary, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(10.dp))
        Text(text, style = MaterialTheme.typography.bodyLarge, color = if (empty) c.onSurfaceVariant else c.onSurface,
            maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f).padding(vertical = 10.dp))
        if (onRemove != null) IconButton(onClick = onRemove) { Icon(Icons.Rounded.Close, "Remove this stop", Modifier.size(18.dp)) }
    }
}

@Composable
private fun ModeChip(mode: Routing.Mode, selected: Boolean, state: Routing.State, onClick: () -> Unit) {
    val c = MaterialTheme.colorScheme
    val time = if (selected && state.built && !state.building) state.info?.let { formatDuration(it.totalTimeInSeconds) } else null
    Surface(onClick = onClick, shape = RoundedCornerShape(18.dp),
        color = if (selected) c.primary else c.surface,
        border = if (selected) null else androidx.compose.foundation.BorderStroke(1.dp, LocalPlentyColors.current.line)) {
        Row(Modifier.height(36.dp).padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(mode.icon(), null, tint = if (selected) c.onPrimary else c.onSurfaceVariant, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(6.dp))
            Text(time ?: mode.label, style = MaterialTheme.typography.labelLarge, color = if (selected) c.onPrimary else c.onSurface)
        }
    }
}

/** The bottom of the route planner: the time and distance, and Start. */
@Composable
fun RoutePlannerBottom(
    state: Routing.State,
    onStart: () -> Unit,
    onSteps: () -> Unit,
    onOptions: () -> Unit,
    onPickEnd: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val extra = LocalPlentyColors.current
    Surface(modifier.fillMaxWidth(), shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp), shadowElevation = 12.dp) {
        Column(Modifier.navigationBarsPadding().padding(start = 16.dp, end = 16.dp, bottom = 16.dp)) {
            SheetHandle()
            when {
                state.end == null || state.start == null -> {
                    Text(if (state.end == null) "Where to?" else "Where from?", style = MaterialTheme.typography.headlineMedium)
                    Text(if (state.end == null) "Search for a place, or tap one on the map." else "Pick a start, or use your location.",
                        style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    if (state.end == null) {
                        Spacer(Modifier.height(12.dp))
                        PrimaryButton("Search for a destination", onPickEnd, icon = Icons.Rounded.Place)
                    }
                }
                state.error != null -> {
                    Text("No route yet", style = MaterialTheme.typography.headlineMedium)
                    Text(state.error, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    if (state.missingMaps.isNotEmpty()) {
                        val names = Routing.missingMapNames()
                        Spacer(Modifier.height(6.dp))
                        Text("Needed: " + names.joinToString(", "), style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(Modifier.height(12.dp))
                        PrimaryButton(if (names.size == 1) "Download this map" else "Download ${names.size} maps",
                            { Routing.downloadMissingMaps() }, icon = Icons.Rounded.Download)
                        Text("The route will be worked out again once they're in.", style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 6.dp))
                    } else if (Routing.avoidOptions(state.mode).isNotEmpty()) {
                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            ActionPill(Icons.Rounded.Tune, "What to avoid", onClick = onOptions)
                        }
                    }
                }
                state.building || !state.built -> {
                    Text("Finding the best route…", style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(12.dp))
                    if (state.progress in 1..99) LinearProgressIndicator(progress = { state.progress / 100f }, modifier = Modifier.fillMaxWidth())
                    else LinearProgressIndicator(Modifier.fillMaxWidth())
                }
                state.mode == Routing.Mode.Measure -> {
                    val info = state.info
                    Text(info?.distToTarget?.toString(context) ?: "Measuring…",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold), color = extra.good)
                    Text("In a straight line" + if (state.stops.isNotEmpty()) ", through ${state.stops.size} point${if (state.stops.size == 1) "" else "s"}" else "",
                        style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("Add more points with Add a stop. Pick a way to travel above to get directions instead.",
                        style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 8.dp))
                }
                else -> {
                    val info = state.info
                    Row(verticalAlignment = Alignment.Bottom) {
                        Text(info?.let { formatDuration(it.totalTimeInSeconds) } ?: "Route ready",
                            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold), color = extra.good)
                        if (info != null) {
                            Spacer(Modifier.width(8.dp))
                            Text("(${info.distToTarget.toString(context)})", style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(bottom = 3.dp))
                        }
                    }
                    if (info != null) {
                        Text(buildString {
                            append("Arrive around ").append(arrivalTime(context, info.totalTimeInSeconds))
                            if (state.stops.isNotEmpty()) append(" · ${state.stops.size} stop${if (state.stops.size == 1) "" else "s"}")
                        }, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    val avoiding = remember(state.version, state.mode) { Routing.avoidOptions(state.mode).filter { Routing.avoids(it, state.mode) } }
                    if (avoiding.isNotEmpty()) {
                        Text("Avoiding " + avoiding.joinToString(", ") { it.label.lowercase() },
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Spacer(Modifier.height(14.dp))
                    val fromHere = state.start?.myPosition == true
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                        PrimaryButton(if (fromHere) "Start" else "Start from here", {
                            if (fromHere || Routing.startFromHere()) onStart()
                        }, Modifier.weight(1f), icon = Icons.Rounded.Navigation)
                        SecondaryButton("Steps", onSteps, Modifier.weight(0.7f), icon = Icons.AutoMirrored.Rounded.List)
                    }
                    if (!fromHere) {
                        Text("Turn-by-turn starts from where you are. This route starts somewhere else, so you can look at it, " +
                            "or tap Start from here to go from your location instead.",
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 8.dp))
                    }
                    Row {
                        if (Routing.avoidOptions(state.mode).isNotEmpty()) TextButton(onClick = onOptions) {
                            Icon(Icons.Rounded.Tune, null, Modifier.size(18.dp)); Spacer(Modifier.width(6.dp)); Text("Route options")
                        }
                        TextButton(onClick = { Routing.overview() }) {
                            Icon(Icons.Rounded.ZoomOutMap, null, Modifier.size(18.dp)); Spacer(Modifier.width(6.dp)); Text("See whole route")
                        }
                    }
                }
            }
        }
    }
}

/** A small card for a place you tap while planning: add it to the route. */
@Composable
fun PlanningPlaceCard(p: MapObject, canAddStop: Boolean, onDone: () -> Unit, modifier: Modifier = Modifier) {
    Surface(modifier.fillMaxWidth().padding(12.dp), shape = RoundedCornerShape(20.dp), shadowElevation = 8.dp) {
        Column(Modifier.padding(start = 16.dp, end = 4.dp, top = 8.dp, bottom = 12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(remember(p) { PlaceFacts.of(p).title }, style = MaterialTheme.typography.titleLarge,
                    maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f))
                IconButton(onClick = onDone) { Icon(Icons.Rounded.Close, "Close") }
            }
            Row(Modifier.horizontalScroll(rememberScrollState()).padding(end = 12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (canAddStop) ActionPill(Icons.Rounded.AddLocationAlt, "Add as a stop", filled = true) { Routing.addStop(p); onDone() }
                ActionPill(Icons.Rounded.Flag, "Go here instead", filled = !canAddStop) { Routing.setEnd(p); onDone() }
                ActionPill(Icons.Rounded.MyLocation, "Start here") { Routing.setStart(p); onDone() }
            }
        }
    }
}

/** Every turn on the route, in order. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StepsSheet(onDismiss: () -> Unit) {
    val context = LocalContext.current
    val steps = remember { Routing.steps() }
    ModalBottomSheet(onDismissRequest = onDismiss, dragHandle = { SheetHandle() }) {
        Text("Steps", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(horizontal = 16.dp))
        if (steps.isEmpty()) {
            Text("The steps will show once the route is ready.", style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(16.dp))
        }
        LazyColumn(Modifier.navigationBarsPadding()) {
            itemsIndexed(steps) { i, s -> StepRow(s, context); if (i < steps.lastIndex) HorizontalDivider(Modifier.padding(start = 68.dp)) }
        }
    }
}

@Composable
private fun StepRow(s: RouteStepInfo, context: android.content.Context) {
    val car = CarDirection.values().getOrNull(s.turnDirection)
    val walking = car == null || car == CarDirection.NO_TURN && s.pedestrianDirection != 0
    val ped = app.organicmaps.sdk.routing.PedestrianTurnDirection.values().getOrNull(s.pedestrianDirection)
    val icon = if (walking) turnIcon(ped) else turnIcon(car)
    val name = (s.textualInstruction ?: "").ifBlank {
        val base = if (walking) turnName(ped) else turnName(car, s.exitNum)
        if (!s.toStreetName.isNullOrBlank()) "$base onto ${s.toStreetName}" else base
    }
    Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(36.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primary), contentAlignment = Alignment.Center) {
            Icon(painterResource(icon), null, tint = MaterialTheme.colorScheme.onPrimary, modifier = Modifier.size(22.dp))
        }
        Spacer(Modifier.width(16.dp))
        Column(Modifier.weight(1f)) {
            Text(name, style = MaterialTheme.typography.bodyLarge)
            val d = s.formattedDistance
            if (d != null && d.isValid) Text(d.toString(context), style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

/** Toll roads, motorways, ferries and unpaved roads, on or off. Used in the planner and in Settings. */
@Composable
fun AvoidSwitches(mode: Routing.Mode = Routing.Mode.Drive, onChanged: () -> Unit = {}) {
    var tick by remember { mutableIntStateOf(0) }
    val options = Routing.avoidOptions(mode)
    options.forEachIndexed { i, a ->
        val on = remember(tick, mode) { Routing.avoids(a, mode) }
        SwitchRow("Avoid " + a.label.lowercase(), on, { v -> Routing.setAvoid(a, v, mode); tick++; onChanged() },
            if (a == Routing.Avoid.Paved) "For off-road and 4WD trips" else null,
            divider = i < options.lastIndex)
    }
}

/** The "Route options" sheet in the planner. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RouteOptionsSheet(mode: Routing.Mode = Routing.Mode.Drive, onDismiss: () -> Unit) {
    ModalBottomSheet(onDismissRequest = onDismiss, sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        dragHandle = { SheetHandle() }) {
        Text("Route options", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(horizontal = 16.dp))
        Text("For ${mode.label.lowercase()}. These stay on until you change them here or in Settings › Navigation.",
            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp))
        AvoidSwitches(mode)
        Spacer(Modifier.navigationBarsPadding().height(16.dp))
    }
}
