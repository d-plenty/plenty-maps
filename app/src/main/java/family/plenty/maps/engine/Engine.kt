package family.plenty.maps.engine

import android.util.Log
import family.plenty.maps.PlentyApp
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** The CoMaps engine's state, as the screens see it. Everything engine-related goes through this package. */
object Engine {
    enum class State { Starting, Ready, Failed }

    private val _state = MutableStateFlow(State.Starting)
    val state: StateFlow<State> = _state.asStateFlow()

    private lateinit var app: PlentyApp

    /** The app itself, for things that run outside a screen. */
    val appContext: android.content.Context get() = app

    fun attach(app: PlentyApp) {
        this.app = app
    }

    val organicMaps get() = app.organicMaps

    /** The app itself, for things that need a Context but no screen. */
    val context: android.content.Context get() = app

    private val waiting = mutableListOf<Runnable>()

    /** Call on the main thread. Safe to call more than once. */
    fun start() {
        if (_state.value == State.Ready) return
        try {
            val started = app.organicMaps.init { ready() }
            if (!started && app.organicMaps.arePlatformAndCoreInitialized()) ready()
        } catch (e: Exception) {
            Log.e("PlentyEngine", "Engine failed to start", e)
            _state.value = State.Failed
        }
    }

    /**
     * Start the engine if it isn't already, then run [then] once it's ready (straight away if it is).
     * Used by Android Auto, which can start before the phone app has been opened.
     * Throws if the engine can't start, like CoMaps' own start-up does.
     */
    @Throws(java.io.IOException::class)
    fun startThen(then: Runnable) {
        if (_state.value == State.Ready) { then.run(); return }
        waiting += then
        start()
        if (_state.value == State.Failed) {
            waiting.remove(then)
            throw java.io.IOException("The map engine couldn't start")
        }
    }

    private fun ready() {
        _state.value = State.Ready
        val run = waiting.toList()
        waiting.clear()
        run.forEach { it.run() }
    }
}
