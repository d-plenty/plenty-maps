package family.plenty.maps.engine

import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Handler
import android.os.Looper
import android.os.VibrationEffect
import android.os.Vibrator
import android.util.Log
import androidx.core.content.ContextCompat
import app.organicmaps.sdk.Framework
import app.organicmaps.sdk.Router
import app.organicmaps.sdk.bookmarks.data.FeatureId
import app.organicmaps.sdk.bookmarks.data.MapObject
import app.organicmaps.sdk.downloader.MapManager
import app.organicmaps.sdk.location.LocationListener
import app.organicmaps.sdk.routing.RouteMarkType
import app.organicmaps.sdk.routing.RouteStepInfo
import app.organicmaps.sdk.routing.RoutingController
import app.organicmaps.sdk.routing.RoutingInfo
import app.organicmaps.sdk.routing.ResultCodes
import app.organicmaps.sdk.settings.RoadType
import app.organicmaps.sdk.settings.SpeedCameraMode
import app.organicmaps.sdk.routing.RoutingOptions
import app.organicmaps.sdk.sound.TtsPlayer
import app.organicmaps.sdk.util.Config
import app.organicmaps.sdk.util.Utils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import family.plenty.maps.nav.NavigationService

/**
 * Directions and turn-by-turn navigation, as the screens see it.
 * Wraps the CoMaps RoutingController; every screen reads [state] and calls the functions below.
 */
object Routing : RoutingController.Container, LocationListener {
    private const val TAG = "PlentyRouting"

    enum class Mode(val router: Router, val label: String) {
        Drive(Router.Vehicle, "Drive"),
        Walk(Router.Pedestrian, "Walk"),
        Cycle(Router.Bicycle, "Cycle"),
        Transit(Router.Transit, "Transit"),
        /** Straight-line distance between points you pick: no roads, no turn-by-turn. */
        Measure(Router.Ruler, "Measure");

        companion object {
            fun of(router: Router?) = entries.firstOrNull { it.router == router } ?: Drive
        }
    }

    enum class Phase { Idle, Planning, Navigating }

    /** One point on the route: the start, a stop on the way, or the destination. */
    data class Point(
        val title: String,
        val subtitle: String,
        val lat: Double,
        val lon: Double,
        val myPosition: Boolean,
        val type: RouteMarkType,
        val index: Int,
    )

    data class State(
        val phase: Phase = Phase.Idle,
        val mode: Mode = Mode.Drive,
        val start: Point? = null,
        val end: Point? = null,
        val stops: List<Point> = emptyList(),
        val building: Boolean = false,
        val progress: Int = 0,
        val built: Boolean = false,
        val error: String? = null,
        val missingMaps: List<String> = emptyList(),
        val info: RoutingInfo? = null,
        /** Metres per second from the phone's GPS, or null if it doesn't know. */
        val speedMps: Float? = null,
        val version: Int = 0,
    )

    /** What's left after you get there, for the "You've arrived" card. */
    data class Arrival(val title: String, val mode: Mode, val lat: Double, val lon: Double)

    private val _state = MutableStateFlow(State())
    val state: StateFlow<State> = _state.asStateFlow()

    private val _arrival = MutableStateFlow<Arrival?>(null)
    val arrival: StateFlow<Arrival?> = _arrival.asStateFlow()

    private val main = Handler(Looper.getMainLooper())
    private val rc get() = RoutingController.get()
    private var lastError: Pair<Int, Array<String>>? = null
    private var tones: ToneGenerator? = null

    /** Settings that change how navigation behaves, kept up to date by the screens. */
    @Volatile var vibrateOnTurns = true

    /**
     * Hook the engine's routing up to us. Call once the map is on screen.
     * Called again when the phone map comes back after Android Auto, which takes routing over while it's in use.
     */
    fun attach() {
        rc.attach(this)
        refresh()
        if (rc.isNavigating) listenToLocation(true)
    }

    // ---- What the screens call ----

    /** Start planning a route from where you are to [target] (or to nothing yet, so you can pick). */
    fun planTo(target: MapObject?) {
        _arrival.value = null
        lastError = null
        LocationControl.findMe()
        val me = Engine.organicMaps.locationHelper.myPosition
        rc.prepare(me, target)
        refresh()
    }

    /** Start planning with an exact travel mode. */
    fun planTo(target: MapObject?, mode: Mode) {
        _arrival.value = null
        lastError = null
        LocationControl.findMe()
        rc.prepare(Engine.organicMaps.locationHelper.myPosition, target, mode.router)
        refresh()
    }

    fun setMode(mode: Mode) {
        lastError = null
        rc.setRouterType(mode.router)
        refresh()
    }

    fun setStart(point: MapObject) { lastError = null; rc.setStartPoint(point); refresh() }
    fun setEnd(point: MapObject) { lastError = null; rc.setEndPoint(point); refresh() }

    /** Start from wherever you are right now. Returns false if we don't know where that is yet. */
    fun startFromHere(): Boolean {
        LocationControl.findMe()
        val me = Engine.organicMaps.locationHelper.myPosition ?: return false
        setStart(me)
        return true
    }

    fun addStop(point: MapObject) {
        lastError = null
        if (rc.startPoint == null || rc.endPoint == null) {
            // Without both ends there's nothing to put a stop between: fill the gap instead.
            if (rc.endPoint == null) setEnd(point) else setStart(point)
            return
        }
        rc.addStop(point)
        refresh()
    }

    fun removeStop(stop: Point) {
        if (stop.type != RouteMarkType.Intermediate) return
        lastError = null
        Framework.nativeRemoveRoutePoint(RouteMarkType.Intermediate, stop.index)
        rc.checkAndBuildRoute()
        refresh()
    }

    fun swap() { lastError = null; rc.swapPoints(); refresh() }

    /** Build the route again, e.g. after changing what to avoid. */
    fun rebuild() {
        lastError = null
        if (rc.isPlanning) rc.checkAndBuildRoute()
        refresh()
    }

    /** Go! Starts turn-by-turn navigation and the background service that keeps it running. */
    fun start(context: Context) {
        if (!rc.isBuilt) return
        TtsPlayer.INSTANCE.refreshLanguages()
        rc.start()
        listenToLocation(true)
        NavigationService.start(context)
        refresh()
    }

    /** Android Auto started navigating on the car screen: speak the turns and keep it going in the background. */
    fun carNavigationStarted(context: Context) {
        TtsPlayer.INSTANCE.refreshLanguages()
        listenToLocation(true)
        NavigationService.start(context)
        refresh()
    }

    /** Android Auto stopped navigating. */
    fun carNavigationStopped(context: Context) {
        listenToLocation(false)
        NavigationService.stop(context)
        refresh()
    }

    /** End planning or navigation and clear the route off the map. */
    fun cancel(context: Context) {
        listenToLocation(false)
        rc.cancel()
        NavigationService.stop(context)
        lastError = null
        refresh()
    }

    fun dismissArrival() { _arrival.value = null }

    /** Every turn, in order, for the steps list. */
    fun steps(): List<RouteStepInfo> =
        try { Framework.nativeGetRouteSteps(Utils.getLanguageCode())?.toList() ?: emptyList() } catch (e: Exception) {
            Log.w(TAG, "No steps", e); emptyList()
        }

    /** Download the maps the route needs, then try again once they're in. */
    fun downloadMissingMaps() {
        MapDownloads.download(Engine.context, _state.value.missingMaps)
    }

    fun missingMapNames(): List<String> = _state.value.missingMaps.map { id ->
        try { MapManager.nativeGetName(id) } catch (e: Exception) { id }
    }

    // Voice
    val voiceOn: Boolean get() = TtsPlayer.isEnabled()
    fun setVoice(on: Boolean) {
        TtsPlayer.setEnabled(on)
        if (!on) TtsPlayer.INSTANCE.stop()
        bump()
    }

    // ---- Route options and speed cameras ----

    enum class Avoid(val road: RoadType, val label: String) {
        Tolls(RoadType.Toll, "Toll roads"),
        Motorways(RoadType.Motorway, "Motorways"),
        Ferries(RoadType.Ferry, "Ferries"),
        Unpaved(RoadType.Dirty, "Unpaved roads"),
        Paved(RoadType.Paved, "Paved roads"),
        Steps(RoadType.Steps, "Steps"),
    }

    /** What makes sense to avoid for each way of travelling. */
    fun avoidOptions(mode: Mode): List<Avoid> = when (mode) {
        Mode.Drive -> listOf(Avoid.Tolls, Avoid.Motorways, Avoid.Ferries, Avoid.Unpaved, Avoid.Paved)
        Mode.Walk -> listOf(Avoid.Steps, Avoid.Ferries, Avoid.Unpaved)
        Mode.Cycle -> listOf(Avoid.Steps, Avoid.Ferries, Avoid.Unpaved, Avoid.Paved)
        else -> emptyList()
    }

    // ---- Route overview, night mode and voice language ----

    /** Zoom out to show the whole route (during navigation the map stops following until Re-centre). */
    fun overview() {
        val pts = try { rc.routeGeometry.mJunctions } catch (e: Exception) { null }
        val lats = pts?.map { it.mLat }.orEmpty() + listOfNotNull(_state.value.start?.lat, _state.value.end?.lat)
        val lons = pts?.map { it.mLon }.orEmpty() + listOfNotNull(_state.value.start?.lon, _state.value.end?.lon)
        if (lats.isEmpty()) return
        val span = maxOf(lats.max() - lats.min(), (lons.max() - lons.min()) * 0.6).coerceAtLeast(0.002)
        val zoom = (Math.log(360.0 / span) / Math.log(2.0)).toInt().coerceIn(3, 17)
        Framework.nativeZoomToPoint((lats.max() + lats.min()) / 2, (lons.max() + lons.min()) / 2, zoom, true)
    }

    /** True when it's dark where you are, for a dark map at night while navigating. */
    fun isNight(lat: Double, lon: Double): Boolean =
        try { !Framework.nativeIsDayTime(System.currentTimeMillis() / 1000, lat, lon) } catch (e: Throwable) { false }

    data class Voice(val code: String, val name: String, val installed: Boolean)

    /** The languages turn-by-turn can speak with this phone's text-to-speech, and which is in use. */
    fun voices(): Pair<List<Voice>, String?> = try {
        val list = TtsPlayer.INSTANCE.refreshLanguages()
        val sel = TtsPlayer.getSelectedLanguage(list)?.internalCode
        list.map { Voice(it.internalCode, it.name, it.downloaded) } to sel
    } catch (e: Throwable) { emptyList<Voice>() to null }

    fun setVoiceLanguage(code: String): Boolean = try {
        val lang = TtsPlayer.INSTANCE.refreshLanguages().firstOrNull { it.internalCode == code }
        val ok = TtsPlayer.INSTANCE.setLanguage(lang)
        if (ok) TtsPlayer.setEnabled(true)
        bump(); ok
    } catch (e: Throwable) { false }

    fun testVoice() = try { TtsPlayer.INSTANCE.playTurnNotifications(arrayOf("In 200 metres, turn left.")) } catch (e: Throwable) { Unit }

    fun avoids(avoid: Avoid, mode: Mode = Mode.Drive): Boolean =
        RoutingOptions.hasOption(avoid.road, mode.router)

    fun setAvoid(avoid: Avoid, on: Boolean, mode: Mode = Mode.Drive) {
        if (on) RoutingOptions.addOption(avoid.road, mode.router) else RoutingOptions.removeOption(avoid.road, mode.router)
        rebuild()
    }

    /** "auto" warns where cameras are legal to warn about, "always" always, "never" never. */
    fun applySpeedCams(value: String) {
        val mode = when (value) { "always" -> SpeedCameraMode.ALWAYS; "never" -> SpeedCameraMode.NEVER; else -> SpeedCameraMode.AUTO }
        try { Framework.setSpeedCamerasMode(mode) } catch (e: Throwable) { Log.w(TAG, "Speed cameras", e) }
    }

    val announceStreets: Boolean get() = Config.TTS.getAnnounceStreets()
    fun setAnnounceStreets(on: Boolean) { Config.TTS.setAnnounceStreets(on); bump() }

    // ---- Following the route ----

    private var listening = false

    @SuppressLint("MissingPermission")
    private fun listenToLocation(on: Boolean) {
        val helper = Engine.organicMaps.locationHelper
        if (on && !listening) {
            helper.addListener(this)
            listening = true
            // Faster location updates while navigating.
            try { helper.restartWithNewMode() } catch (e: SecurityException) { Log.w(TAG, "No location permission", e) }
        } else if (!on && listening) {
            helper.removeListener(this)
            listening = false
            try { helper.restartWithNewMode() } catch (e: SecurityException) { Log.w(TAG, "No location permission", e) }
        }
    }

    override fun onLocationUpdated(location: Location) {
        if (!rc.isNavigating) return

        // Speak the next instruction first, so the last one ("You have arrived") still plays.
        val notes = Framework.nativeGenerateNotifications(Config.TTS.getAnnounceStreets())
        if (notes != null && notes.isNotEmpty()) {
            TtsPlayer.INSTANCE.playTurnNotifications(notes)
            if (vibrateOnTurns) buzz()
        }

        if (Framework.nativeIsRouteFinished()) {
            arrived(location)
            return
        }

        val info = Framework.nativeGetRouteFollowingInfo() ?: return
        if (info.shouldPlayWarningSignal()) beep()
        rc.updateCachedRoutingInfo(info)
        _state.value = _state.value.copy(info = info, speedMps = if (location.hasSpeed()) location.speed else null)
    }

    private fun arrived(location: Location) {
        val end = _state.value.end
        val mode = _state.value.mode
        _arrival.value = Arrival(end?.title?.ifBlank { null } ?: "your destination", mode,
            location.latitude, location.longitude)
        listenToLocation(false)
        rc.cancel()
        NavigationService.stop(Engine.context)
        refresh()
    }

    private fun beep() {
        try {
            val t = tones ?: ToneGenerator(AudioManager.STREAM_NOTIFICATION, 80).also { tones = it }
            t.startTone(ToneGenerator.TONE_PROP_BEEP2, 300)
        } catch (e: RuntimeException) {
            Log.w(TAG, "Couldn't beep", e)
        }
    }

    private fun buzz() {
        val v = ContextCompat.getSystemService(Engine.context, Vibrator::class.java) ?: return
        if (!v.hasVibrator()) return
        try {
            if (android.os.Build.VERSION.SDK_INT >= 26) v.vibrate(VibrationEffect.createOneShot(120, VibrationEffect.DEFAULT_AMPLITUDE))
            else @Suppress("DEPRECATION") v.vibrate(120)
        } catch (e: SecurityException) {
            Log.w(TAG, "No vibrate permission", e)
        }
    }

    // ---- Keeping [state] in step with the engine ----

    private fun bump() { _state.value = _state.value.copy(version = _state.value.version + 1) }

    /** Read everything back from the engine. Cheap; call after any change. */
    fun refresh() {
        if (Engine.state.value != Engine.State.Ready) return
        val phase = when {
            rc.isNavigating -> Phase.Navigating
            rc.isPlanning -> Phase.Planning
            else -> Phase.Idle
        }
        val points = try { Framework.nativeGetRoutePoints()?.toList() ?: emptyList() } catch (e: Exception) { emptyList() }
        fun conv(d: app.organicmaps.sdk.routing.RouteMarkData) = Point(
            d.mTitle ?: "", d.mSubtitle ?: "", d.mLat, d.mLon, d.mIsMyPosition, d.mPointType, d.mIntermediateIndex)
        val start = points.firstOrNull { it.mPointType == RouteMarkType.Start }?.let(::conv)
            ?: rc.startPoint?.let { pointOf(it, RouteMarkType.Start) }
        val end = points.firstOrNull { it.mPointType == RouteMarkType.Finish }?.let(::conv)
            ?: rc.endPoint?.let { pointOf(it, RouteMarkType.Finish) }
        val stops = points.filter { it.mPointType == RouteMarkType.Intermediate }.sortedBy { it.mIntermediateIndex }.map(::conv)
        val err = lastError
        val error = if (rc.isErrorEncountered || (err != null && err.first == ResultCodes.NEED_MORE_MAPS)) err?.let { messageFor(it.first) }
            ?: "Couldn't find a route." else null
        val missing = if (error != null) err?.second?.toList() ?: emptyList() else emptyList()
        val info = if (phase == Phase.Idle) null else (rc.cachedRoutingInfo ?: _state.value.info)
        _state.value = _state.value.copy(
            phase = phase,
            mode = Mode.of(rc.lastRouterType),
            start = start, end = end, stops = stops,
            building = rc.isBuilding,
            built = rc.isBuilt,
            error = error,
            missingMaps = missing,
            info = info,
            speedMps = if (phase == Phase.Navigating) _state.value.speedMps else null,
            version = _state.value.version + 1,
        )
    }

    private fun pointOf(o: MapObject, type: RouteMarkType) =
        Point(o.title ?: "", o.subtitle ?: "", o.lat, o.lon, o.isMyPosition, type, 0)

    private fun messageFor(code: Int): String = when (code) {
        ResultCodes.NO_POSITION -> "Plenty Maps doesn't know where you are yet. Wait for the blue dot, or choose a start."
        ResultCodes.NEED_MORE_MAPS, ResultCodes.ROUTING_FILE_NOT_EXIST, ResultCodes.INCONSISTENT_MWM_ROUTE ->
            "This route needs more offline maps."
        ResultCodes.FILE_TOO_OLD -> "Your offline maps are too old for this route. Update them in Offline maps."
        ResultCodes.START_POINT_NOT_FOUND -> "Couldn't reach a road from the start. Try moving the start a little."
        ResultCodes.END_POINT_NOT_FOUND -> "Couldn't reach a road at the destination. Try a point nearby."
        ResultCodes.INTERMEDIATE_POINT_NOT_FOUND -> "One of the stops can't be reached. Try moving it."
        ResultCodes.TRANSIT_ROUTE_NOT_FOUND_NO_NETWORK -> "There's no public transport information for this area yet."
        ResultCodes.TRANSIT_ROUTE_NOT_FOUND_TOO_LONG_PEDESTRIAN -> "The walk to public transport is too long for this trip."
        ResultCodes.DIFFERENT_MWM, ResultCodes.ROUTE_NOT_FOUND, ResultCodes.ROUTE_NOT_FOUND_REDRESS_ROUTE_ERROR ->
            "Couldn't find a route between these places. Try another way to travel, or turn off something you're avoiding."
        else -> "Couldn't find a route. Try again in a moment."
    }

    /** A point you can route to, made from a saved place like Home or Work. */
    fun mapObjectAt(lat: Double, lon: Double, title: String): MapObject =
        MapObject.createMapObject(FeatureId.EMPTY, MapObject.API_POINT, title, "", lat, lon)

    // ---- RoutingController.Container ----

    override fun showRoutePlan(show: Boolean, completionListener: Runnable?) {
        // CoMaps waits for its panel to finish animating; ours is drawn by Compose, so carry on straight away.
        if (show && completionListener != null) main.post { completionListener.run(); refresh() } else refresh()
    }

    override fun showNavigation(show: Boolean) = refresh()
    override fun updateMenu() = refresh()
    override fun onNavigationCancelled() = refresh()
    override fun onNavigationStarted() = refresh()
    override fun onPlanningCancelled() = refresh()
    override fun onPlanningStarted() = refresh()
    override fun onAddedStop() = refresh()
    override fun onRemovedStop() = refresh()
    override fun onResetToPlanningState() = refresh()
    override fun onStartRouteBuilding() { lastError = null; refresh() }

    override fun onBuiltRoute() {
        if (lastError?.first != ResultCodes.NEED_MORE_MAPS) lastError = null
        refresh()
    }

    override fun onCommonBuildError(lastResultCode: Int, lastMissingMaps: Array<String>) {
        lastError = lastResultCode to lastMissingMaps
        refresh()
    }

    override fun onDrivingOptionsBuildError() {
        lastError = ResultCodes.ROUTE_NOT_FOUND to emptyArray()
        refresh()
    }

    override fun updateBuildProgress(progress: Int, router: Router) {
        _state.value = _state.value.copy(progress = progress, building = progress in 0..99 && rc.isBuilding)
    }

    override fun refreshNavigationController() = refresh()
}
