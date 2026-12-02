package family.plenty.maps

import android.app.Application
import android.content.Intent
import app.organicmaps.R
import family.plenty.welcome.PlentyWelcome

/** Plenty's side of Plenty Maps, set up as the app starts (from MwmApplication). */
object PlentyMaps {
    const val PRIVACY_URL = "https://github.com/d-plenty/plenty-maps/blob/main/PRIVACY.md"

    fun setUp(app: Application) {
        // Move your data (all your lists, password-protected if you like) and the recycle bin
        family.plenty.share.PlentyData.app = PlentyMapsShare.Data
        PlentyMapsShare.setUpBin()
        PlentyWelcome.privacyNote = app.getString(R.string.plenty_welcome_maps_title) to app.getString(R.string.plenty_welcome_maps)
        PlentyWelcome.privacyUrl = PRIVACY_URL
        // the welcome's last step joins Plenty Connect (or says Welcome back, if another Plenty app is joined)
        PlentyWelcome.offerJoin = true
        PlentyWelcome.connectKinds = listOf(PlentyMapsSync.PLACES to app.getString(R.string.pm_sync_places))
        // background sync at the phone's interval (the same for every Plenty app), soon after changes
        family.plenty.connect.ConnectSync.register(app) { c, force, done -> PlentyMapsSync.maybeSync(c, force, done) }
        family.plenty.connect.Connect.onLeft = { c -> PlentyMapsSync.forget(c) }
        PlentyWelcome.restore = PlentyWelcome.Restore(
            title = app.getString(R.string.plenty_welcome_restore_title),
            body = app.getString(R.string.plenty_welcome_restore_body),
            fresh = app.getString(R.string.plenty_welcome_restore_fresh),
            restore = app.getString(R.string.plenty_welcome_restore_yes),
        ) { activity -> activity.startActivity(Intent(activity, PlentyRestoreActivity::class.java)) }
    }
}
