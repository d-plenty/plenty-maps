package org.plentysoftware.maps

import app.organicmaps.R

/** Plenty: a line under each menu item saying what it does. */
object PlentyMenu {
    fun about(title: Int): Int = when (title) {
        R.string.download_maps -> R.string.plenty_menu_about_maps
        R.string.start_track_recording, R.string.stop_track_recording -> R.string.plenty_menu_about_track
        R.string.placepage_add_place_button -> R.string.plenty_menu_about_osm
        R.string.share_my_location -> R.string.plenty_menu_about_share
        R.string.settings -> R.string.plenty_menu_about_settings
        else -> 0
    }
}
