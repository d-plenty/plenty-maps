package family.plenty.maps.ui

import android.content.Intent
import family.plenty.maps.BuildConfig
import family.plenty.maps.data.Prefs
import kotlinx.coroutines.runBlocking

/**
 * Only in builds made for the automatic screenshot check (built with -Pscreenshots, never released).
 * Lets the CI script switch theme, skip or restart setup, and open any screen without tapping through.
 *
 *   adb shell am start -n family.plenty.maps/.MainActivity --es plenty_theme dark --es plenty_open settings/display
 */
object ScreenshotHook {
    fun handle(context: android.content.Context, intent: Intent): Boolean {
        if (!BuildConfig.SCREENSHOTS) return false
        val theme = intent.getStringExtra("plenty_theme")
        val setup = intent.getStringExtra("plenty_setup")
        val open = intent.getStringExtra("plenty_open")
        if (theme == null && setup == null && open == null) return false
        val prefs = Prefs.get(context)
        runBlocking {
            when (theme) {
                "light" -> { prefs.set(Prefs.Theme, "light"); prefs.set(Prefs.TrueBlack, false) }
                "dark" -> { prefs.set(Prefs.Theme, "dark"); prefs.set(Prefs.TrueBlack, false) }
                "black" -> { prefs.set(Prefs.Theme, "dark"); prefs.set(Prefs.TrueBlack, true) }
            }
            when (setup) {
                "done" -> prefs.set(Prefs.SetupDone, true)
                "again" -> prefs.set(Prefs.SetupDone, false)
            }
        }
        if (open != null) Incoming.post(Incoming.Request.Open(open))
        return true
    }
}
