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

    fun attach(app: PlentyApp) {
        this.app = app
    }

    val organicMaps get() = app.organicMaps

    /** The app itself, for things that need a Context but no screen. */
    val context: android.content.Context get() = app

    /** Call on the main thread. Safe to call more than once. */
    fun start() {
        if (_state.value == State.Ready) return
        try {
            val started = app.organicMaps.init { _state.value = State.Ready }
            if (!started && app.organicMaps.arePlatformAndCoreInitialized()) _state.value = State.Ready
        } catch (e: Exception) {
            Log.e("PlentyEngine", "Engine failed to start", e)
            _state.value = State.Failed
        }
    }
}
