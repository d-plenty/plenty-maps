package family.plenty.maps.ui.screens

import android.content.Context
import android.text.format.DateFormat
import app.organicmaps.sdk.routing.CarDirection
import app.organicmaps.sdk.routing.PedestrianTurnDirection
import app.organicmaps.sdk.settings.UnitLocale
import java.util.Date
import kotlin.math.roundToInt

/** "<1 min", "12 min", "1 hr 5 min", "3 hr". */
fun formatDuration(seconds: Int): String {
    val minutes = ((seconds + 30) / 60).coerceAtLeast(0)
    return when {
        minutes < 1 -> "<1 min"
        minutes < 60 -> "$minutes min"
        minutes % 60 == 0 -> "${minutes / 60} hr"
        else -> "${minutes / 60} hr ${minutes % 60} min"
    }
}

/** The clock time you'll get there, in the phone's 12 or 24 hour style. */
fun arrivalTime(context: Context, secondsFromNow: Int): String =
    DateFormat.getTimeFormat(context).format(Date(System.currentTimeMillis() + secondsFromNow * 1000L))

/** True when distances and speeds should be in miles. */
fun usesMiles(): Boolean = try { UnitLocale.getUnits() == UnitLocale.UNITS_FOOT } catch (e: Throwable) { false }

/** Metres per second → a whole number in km/h or mph. */
fun speedNumber(mps: Double): Int = (if (usesMiles()) mps * 2.23694 else mps * 3.6).roundToInt()

fun speedUnit(): String = if (usesMiles()) "mph" else "km/h"

/** The engine's white turn arrow for a driving direction (never 0). */
fun turnIcon(d: CarDirection?): Int {
    val res = d?.turnRes ?: 0
    return if (res != 0) res else app.organicmaps.sdk.R.drawable.ic_turn_straight
}

fun turnIcon(d: PedestrianTurnDirection?): Int {
    val res = d?.turnRes ?: 0
    return if (res != 0) res else app.organicmaps.sdk.R.drawable.ic_turn_straight
}

/** A short spoken-style name for a turn, for the steps list and screen readers. */
fun turnName(d: CarDirection?, exit: Int = 0): String = when (d) {
    CarDirection.TURN_RIGHT -> "Turn right"
    CarDirection.TURN_SHARP_RIGHT -> "Sharp right"
    CarDirection.TURN_SLIGHT_RIGHT -> "Keep right"
    CarDirection.TURN_LEFT -> "Turn left"
    CarDirection.TURN_SHARP_LEFT -> "Sharp left"
    CarDirection.TURN_SLIGHT_LEFT -> "Keep left"
    CarDirection.U_TURN_LEFT, CarDirection.U_TURN_RIGHT -> "Make a U-turn"
    CarDirection.ENTER_ROUND_ABOUT, CarDirection.STAY_ON_ROUND_ABOUT ->
        if (exit > 0) "At the roundabout, take exit $exit" else "At the roundabout"
    CarDirection.LEAVE_ROUND_ABOUT -> if (exit > 0) "Take exit $exit" else "Leave the roundabout"
    CarDirection.EXIT_HIGHWAY_TO_LEFT -> "Take the exit on the left"
    CarDirection.EXIT_HIGHWAY_TO_RIGHT -> "Take the exit on the right"
    CarDirection.REACHED_YOUR_DESTINATION -> "You've arrived"
    else -> "Continue straight"
}

fun turnName(d: PedestrianTurnDirection?): String = when (d) {
    PedestrianTurnDirection.TURN_LEFT -> "Turn left"
    PedestrianTurnDirection.TURN_RIGHT -> "Turn right"
    PedestrianTurnDirection.REACHED_YOUR_DESTINATION -> "You've arrived"
    else -> "Continue straight"
}
