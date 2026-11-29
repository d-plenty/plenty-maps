package family.plenty.maps.data

/** Every web address the app opens, in one place. */
object Links {
    const val REPO = "https://github.com/d-plenty/plenty-maps"
    const val PRIVACY = "$REPO/blob/main/PRIVACY.md"
    const val TERMS = "$REPO/blob/main/TERMS.md"
    const val CREDITS = "$REPO/blob/main/CREDITS.md"
    const val ISSUES = "$REPO/issues"
    const val RELEASES = "$REPO/releases"
    const val UPSTREAM_POLICIES = "$REPO/blob/main/PRIVACY.md#other-policies"
    const val COMAPS = "https://www.comaps.app/"
    const val COMAPS_DONATE = "https://www.comaps.app/donate/"
    const val ORGANIC_MAPS = "https://organicmaps.app/"
    const val OSM = "https://www.openstreetmap.org/"
    const val OSM_COPYRIGHT = "https://www.openstreetmap.org/copyright"
    const val OSM_SIGNUP = "https://www.openstreetmap.org/user/new"
    const val OSM_LOGIN = "https://www.openstreetmap.org/login"
    const val OSM_DONATE = "https://supporting.openstreetmap.org/"
    const val OSM_HISTORY = "https://www.openstreetmap.org/history"
    const val OSM_EDITING_GUIDE = "https://wiki.openstreetmap.org/wiki/Beginners%27_guide"
    const val GITHUB_LATEST = "https://api.github.com/repos/d-plenty/plenty-maps/releases/latest"

    /** Leave a note for OpenStreetMap mappers at this spot: no account needed. */
    fun osmNote(lat: Double, lon: Double) =
        String.format(java.util.Locale.ROOT, "https://www.openstreetmap.org/note/new?lat=%.6f&lon=%.6f#map=19/%.6f/%.6f", lat, lon, lat, lon)

    /** Open OpenStreetMap's editor here (needs an OpenStreetMap account). */
    fun osmEdit(lat: Double, lon: Double) =
        String.format(java.util.Locale.ROOT, "https://www.openstreetmap.org/edit#map=19/%.6f/%.6f", lat, lon)
}
