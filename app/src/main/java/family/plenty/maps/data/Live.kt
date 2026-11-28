package family.plenty.maps.data

import android.content.Context
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

/**
 * The few settings that engine code needs to read straight away (not as a Flow).
 * Kept in step with the settings store for as long as the app runs.
 */
object Live {
    @Volatile var keepSearchHistory = true
    @Volatile var reduceMotion = false
    @Volatile var bigButtons = false

    fun start(context: Context, scope: CoroutineScope) {
        val prefs = Prefs.get(context)
        scope.launch { prefs.flow(Prefs.KeepSearchHistory).collect { keepSearchHistory = it } }
        scope.launch { prefs.flow(Prefs.ReduceMotion).collect { reduceMotion = it } }
        scope.launch { prefs.flow(Prefs.BigButtons).collect { bigButtons = it } }
    }
}
