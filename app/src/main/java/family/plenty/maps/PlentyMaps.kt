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
        PlentyWelcome.offerJoin = false
        PlentyWelcome.restore = PlentyWelcome.Restore(
            title = app.getString(R.string.plenty_welcome_restore_title),
            body = app.getString(R.string.plenty_welcome_restore_body),
            fresh = app.getString(R.string.plenty_welcome_restore_fresh),
            restore = app.getString(R.string.plenty_welcome_restore_yes),
        ) { activity -> activity.startActivity(Intent(activity, PlentyRestoreActivity::class.java)) }
    }
}
