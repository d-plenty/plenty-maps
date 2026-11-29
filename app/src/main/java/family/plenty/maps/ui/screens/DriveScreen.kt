package family.plenty.maps.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.List
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.LocalParking
import androidx.compose.material.icons.rounded.Navigation
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material.icons.rounded.ZoomOutMap
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.organicmaps.sdk.location.LocationState
import app.organicmaps.sdk.routing.CarDirection
import app.organicmaps.sdk.routing.LaneWay
import app.organicmaps.sdk.routing.RoutingInfo
import family.plenty.maps.data.Prefs
import family.plenty.maps.engine.LocationControl
import family.plenty.maps.engine.Routing
import family.plenty.maps.ui.components.ActionPill
import family.plenty.maps.ui.components.PrimaryButton
import family.plenty.maps.ui.components.RoundMapButton
import family.plenty.maps.ui.components.SecondaryButton
import family.plenty.maps.ui.components.SheetHandle
import family.plenty.maps.ui.theme.LocalPlentyColors
import kotlinx.coroutines.launch

/** Turn-by-turn: the turn card on top, your speed, and the time left at the bottom. Drawn over the map. */
@Composable
fun BoxScope.DriveScreen(state: Routing.State, onSteps: () -> Unit, onAlongTheWay: () -> Unit) {
    val context = LocalContext.current
    val view = LocalView.current
    val prefs = Prefs.get(context)
    val speedWarning by prefs.flow(Prefs.SpeedWarning).collectAsState(initial = Prefs.SpeedWarning.default)
    val locMode by LocationControl.mode.collectAsState()
    var confirmEnd by remember { mutableStateOf(false) }
    val info = state.info
    val walking = state.mode == Routing.Mode.Walk || state.mode == Routing.Mode.Transit

    // Keep the screen on while navigating.
    DisposableEffect(Unit) {
        view.keepScreenOn = true
        onDispose { view.keepScreenOn = false }
    }
    BackHandler { confirmEnd = true }

    Column(Modifier.align(Alignment.TopCenter).statusBarsPadding().padding(12.dp).fillMaxWidth()) {
        TurnCard(info, walking, rerouting = state.building)
        if (!walking && info != null && info.nextCarDirection != null && info.nextCarDirection.containsNextTurn() &&
            info.nextCarDirection != CarDirection.NO_TURN) {
            ThenChip(info.nextCarDirection)
        }
        if (info != null && info.isSpeedCamLimitExceeded) {
            Spacer(Modifier.height(8.dp))
            Surface(shape = RoundedCornerShape(16.dp), color = LocalPlentyColors.current.danger) {
                Row(Modifier.padding(horizontal = 14.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Warning, null, tint = Color.White)
                    Spacer(Modifier.width(8.dp))
                    Text("Speed camera ahead · slow down", color = Color.White, style = MaterialTheme.typography.titleSmall)
                }
            }
        }
    }

    // Speed and limit, bottom left above the panel.
    if (info != null && !walking) {
        SpeedBubble(info, state.speedMps, speedWarning,
            Modifier.align(Alignment.BottomStart).navigationBarsPadding().padding(start = 12.dp, bottom = 196.dp))
    }

    Column(Modifier.align(Alignment.BottomEnd).navigationBarsPadding().padding(end = 12.dp, bottom = 196.dp),
        horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        val voice = remember(state.version) { Routing.voiceOn }
        RoundMapButton(if (voice) Icons.AutoMirrored.Rounded.VolumeUp else Icons.AutoMirrored.Rounded.VolumeOff,
            if (voice) "Mute voice" else "Unmute voice", 48.dp) { Routing.setVoice(!voice) }
        RoundMapButton(Icons.Rounded.ZoomOutMap, "See the whole route", 48.dp) { Routing.overview() }
        if (locMode != LocationState.FOLLOW_AND_ROTATE) {
            Surface(onClick = { LocationState.nativeSwitchToNextMode() }, shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surface, shadowElevation = 4.dp) {
                Row(Modifier.height(48.dp).padding(horizontal = 16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Navigation, null, tint = LocalPlentyColors.current.info)
                    Spacer(Modifier.width(8.dp))
                    Text("Re-centre", style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }

    BottomPanel(state, info, onEnd = { Routing.cancel(context) }, onSteps = onSteps, onAlongTheWay = onAlongTheWay,
        modifier = Modifier.align(Alignment.BottomCenter))

    if (confirmEnd) {
        AlertDialog(
            onDismissRequest = { confirmEnd = false },
            title = { Text("End navigation?") },
            confirmButton = { TextButton(onClick = { confirmEnd = false; Routing.cancel(context) }) { Text("End") } },
            dismissButton = { TextButton(onClick = { confirmEnd = false }) { Text("Keep going") } },
        )
    }
}

@Composable
private fun TurnCard(info: RoutingInfo?, walking: Boolean, rerouting: Boolean) {
    val context = LocalContext.current
    val c = MaterialTheme.colorScheme
    Surface(shape = RoundedCornerShape(20.dp), color = c.primary, shadowElevation = 8.dp, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            if (info == null || rerouting) {
                Text(if (rerouting) "Finding a new route…" else "Starting…", color = c.onPrimary,
                    style = MaterialTheme.typography.titleLarge)
                return@Column
            }
            val car = info.carDirection
            val roundabout = !walking && car != null && CarDirection.isRoundAbout(car)
            val name = if (walking) turnName(info.pedestrianTurnDirection) else turnName(car, info.exitNum)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(painterResource(if (walking) turnIcon(info.pedestrianTurnDirection) else turnIcon(car)), name,
                        tint = c.onPrimary, modifier = Modifier.size(64.dp))
                    if (roundabout && info.exitNum > 0) {
                        Text("${info.exitNum}", color = c.onPrimary, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    }
                }
                Spacer(Modifier.width(14.dp))
                Column(Modifier.weight(1f)) {
                    Text(info.distToTurn.toString(context), color = c.onPrimary,
                        style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold))
                    val street = info.nextStreet?.ifBlank { null }
                    Text(
                        when {
                            street != null -> street
                            roundabout && info.exitNum > 0 -> "Take exit ${info.exitNum}"
                            else -> name
                        },
                        color = c.onPrimary, style = MaterialTheme.typography.titleLarge, maxLines = 2, overflow = TextOverflow.Ellipsis,
                    )
                    val dest = info.nextDestination?.ifBlank { null }
                    if (dest != null && street == null) {
                        Text("Towards $dest", color = c.onPrimary.copy(alpha = 0.85f), style = MaterialTheme.typography.bodyMedium, maxLines = 1)
                    }
                }
            }
            val lanes = info.lanes
            if (!walking && lanes != null && lanes.isNotEmpty()) {
                Spacer(Modifier.height(10.dp))
                Row(Modifier.clip(RoundedCornerShape(12.dp)).background(Color.Black.copy(alpha = 0.18f)).padding(horizontal = 8.dp, vertical = 6.dp)
                    .semantics { contentDescription = "Lanes" },
                    horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    lanes.forEach { lane ->
                        val active = lane.mActiveLaneWay != null && lane.mActiveLaneWay != LaneWay.None
                        val way = if (active) lane.mActiveLaneWay else lane.mLaneWays.firstOrNull() ?: LaneWay.Through
                        Icon(painterResource(way.mTurnRes), null, tint = c.onPrimary.copy(alpha = if (active) 1f else 0.35f),
                            modifier = Modifier.size(28.dp))
                    }
                }
            }
        }
    }
}

/** The short "Then ↰" chip under the turn card, for a turn that comes straight after this one. */
@Composable
private fun ThenChip(next: CarDirection) {
    val c = MaterialTheme.colorScheme
    Surface(shape = RoundedCornerShape(bottomStart = 14.dp, bottomEnd = 14.dp), color = c.primaryContainer,
        modifier = Modifier.padding(start = 16.dp)) {
        Row(Modifier.padding(horizontal = 12.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("Then", color = c.onPrimaryContainer, style = MaterialTheme.typography.titleSmall)
            Spacer(Modifier.width(6.dp))
            Icon(painterResource(turnIcon(next)), turnName(next), tint = c.onPrimaryContainer, modifier = Modifier.size(22.dp))
        }
    }
}

@Composable
private fun SpeedBubble(info: RoutingInfo, speedMps: Float?, warn: Boolean, modifier: Modifier) {
    val extra = LocalPlentyColors.current
    val limit = if (info.speedLimitMps > 0) speedNumber(info.speedLimitMps) else null
    val speed = speedMps?.let { speedNumber(it.toDouble()) }
    val over = warn && limit != null && speed != null && speed > limit
    Column(modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        if (limit != null) {
            Box(Modifier.size(56.dp).clip(CircleShape).background(Color.White).border(5.dp, Color(0xFFD32F2F), CircleShape)
                .semantics { contentDescription = "Speed limit $limit ${speedUnit()}" }, contentAlignment = Alignment.Center) {
                Text("$limit", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            }
        }
        if (speed != null) {
            Surface(shape = RoundedCornerShape(16.dp), color = if (over) extra.danger else MaterialTheme.colorScheme.surface, shadowElevation = 4.dp) {
                Column(Modifier.size(56.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                    Text("$speed", fontWeight = FontWeight.Bold, fontSize = 20.sp,
                        color = if (over) Color.White else MaterialTheme.colorScheme.onSurface)
                    Text(speedUnit(), style = MaterialTheme.typography.labelSmall,
                        color = if (over) Color.White else MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
private fun BottomPanel(state: Routing.State, info: RoutingInfo?, onEnd: () -> Unit, onSteps: () -> Unit, onAlongTheWay: () -> Unit,
                        modifier: Modifier) {
    val context = LocalContext.current
    val extra = LocalPlentyColors.current
    Surface(modifier.fillMaxWidth(), shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp), shadowElevation = 12.dp) {
        Column(Modifier.navigationBarsPadding().padding(start = 16.dp, end = 16.dp, bottom = 12.dp)) {
            SheetHandle()
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(info?.let { formatDuration(it.totalTimeInSeconds) } ?: "…",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold), color = extra.good)
                    if (info != null) {
                        Text("${info.distToTarget.toString(context)} · ${arrivalTime(context, info.totalTimeInSeconds)}",
                            style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                Surface(onClick = onEnd, shape = RoundedCornerShape(24.dp), color = extra.danger) {
                    Row(Modifier.height(48.dp).padding(horizontal = 20.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Close, null, tint = Color.White)
                        Spacer(Modifier.width(6.dp))
                        Text("End", color = Color.White, style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
            if (info != null && state.stops.isNotEmpty() && info.distToNextStop != null && info.distToNextStop.isValid) {
                Text("Next stop in ${info.distToNextStop.toString(context)} · ${formatDuration(info.timeToNextStop)}",
                    style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 2.dp))
            }
            if (info != null) {
                Spacer(Modifier.height(10.dp))
                LinearProgressIndicator(progress = { (info.completionPercent / 100.0).toFloat().coerceIn(0f, 1f) },
                    modifier = Modifier.fillMaxWidth().height(4.dp).clip(RoundedCornerShape(2.dp)))
            }
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ActionPill(Icons.AutoMirrored.Rounded.List, "Steps", onClick = onSteps)
                ActionPill(Icons.Rounded.Search, "Along the way", onClick = onAlongTheWay)
            }
        }
    }
}

/** "You've arrived": shown over the map when the route finishes. */
@Composable
fun ArrivalCard(arrival: Routing.Arrival, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val prefs = Prefs.get(context)
    val scope = rememberCoroutineScope()
    var parked by remember { mutableStateOf(false) }
    Surface(modifier.fillMaxWidth(), shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp), shadowElevation = 12.dp) {
        Column(Modifier.navigationBarsPadding().padding(start = 16.dp, end = 16.dp, bottom = 16.dp)) {
            SheetHandle()
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.CheckCircle, null, tint = LocalPlentyColors.current.good, modifier = Modifier.size(36.dp))
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("You've arrived", style = MaterialTheme.typography.headlineMedium)
                    Text(arrival.title, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2, overflow = TextOverflow.Ellipsis)
                }
            }
            Spacer(Modifier.height(16.dp))
            if (arrival.mode == Routing.Mode.Drive) {
                if (parked) {
                    Text("Saved. Find it again with the Parked car chip on the map, or in Saved.",
                        style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Start,
                        modifier = Modifier.padding(bottom = 12.dp))
                } else {
                    PrimaryButton("Remember where I parked", {
                        scope.launch { prefs.set(Prefs.ParkedCar, Prefs.Place(arrival.lat, arrival.lon, "Parked car").encode()) }
                        parked = true
                    }, icon = Icons.Rounded.LocalParking)
                    Spacer(Modifier.height(10.dp))
                }
            }
            SecondaryButton("Done", { Routing.dismissArrival() })
        }
    }
}
