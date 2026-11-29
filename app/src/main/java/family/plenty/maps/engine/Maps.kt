package family.plenty.maps.engine

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import app.organicmaps.sdk.downloader.CountryItem
import app.organicmaps.sdk.downloader.MapManager

/** Offline map files: what's downloaded, what can be updated, and downloads in progress. */
class OfflineMaps {
    /** Bumped whenever the engine reports a change, so screens re-read the lists. */
    var version by mutableIntStateOf(0)
        private set
    var progress by mutableStateOf<Map<String, Float>>(emptyMap())
        private set
    private var slot = 0

    private val callback = object : MapManager.StorageCallback {
        override fun onStatusChanged(data: MutableList<MapManager.StorageCallbackData>) { version++ }
        override fun onProgress(countryId: String, localSize: Long, remoteSize: Long) {
            progress = progress + (countryId to if (remoteSize > 0) localSize.toFloat() / remoteSize else 0f)
        }
    }

    fun attach() { slot = MapManager.nativeSubscribe(callback) }
    fun detach() { MapManager.nativeUnsubscribe(slot) }

    fun downloaded(): List<CountryItem> {
        val out = ArrayList<CountryItem>()
        MapManager.nativeListItems(null, 0.0, 0.0, false, true, out)
        return out.filter { it.id != MapManager.nativeGetRoot() && it.id !in WORLD }
    }

    /** The map that covers where you are, if it isn't downloaded yet. */
    fun aroundMe(): CountryItem? {
        val loc = Engine.organicMaps.locationHelper.savedLocation ?: return null
        val id = MapManager.nativeFindCountry(loc.latitude, loc.longitude) ?: return null
        val item = CountryItem(id)
        MapManager.nativeGetAttributes(item)
        return item.takeIf { it.status == CountryItem.STATUS_DOWNLOADABLE || it.status == CountryItem.STATUS_PARTLY }
    }

    fun updateSize(): Pair<Int, Long>? = MapManager.nativeGetUpdateInfo(null)?.let { it.filesCount to it.totalSize }

    fun updateAll() = MapManager.startUpdate(MapManager.nativeGetRoot())
    fun download(id: String) = MapManager.startDownload(id)
    fun update(id: String) = MapManager.startUpdate(id)
    fun cancel(id: String) = MapManager.nativeCancel(id)
    fun delete(id: String) = MapManager.nativeDelete(id)

    companion object {
        /** The countries in the world (pass the root), or the states and regions inside one. Sorted by name. */
        fun children(parentId: String): List<CountryItem> {
            val out = ArrayList<CountryItem>()
            val loc = runCatching { Engine.organicMaps.locationHelper.savedLocation }.getOrNull()
            MapManager.nativeListItems(parentId, loc?.latitude ?: 0.0, loc?.longitude ?: 0.0, false, false, out)
            return out.filter { it.id != parentId && it.id !in WORLD }.sortedBy { (it.name ?: it.id).lowercase() }
        }

        /** CoMaps lists countries straight under the world, so Plenty Maps groups them by continent itself. */
        val CONTINENTS: Map<String, List<String>> = linkedMapOf(
        "Africa" to listOf("Algeria", "Angola", "Benin", "Botswana", "Burkina Faso", "Burundi", "Cameroon", "Cape Verde", "Central African Republic", "Chad", "Comoros", "Congo-Brazzaville", "Congo-Kinshasa", "Cote dIvoire", "Djibouti", "Egypt", "Equatorial Guinea", "Eritrea", "Ethiopia", "Gabon", "Ghana", "Guinea", "Guinea-Bissau", "Kenya", "Kingdom of Lesotho", "Liberia", "Libya", "Madagascar", "Malawi", "Mali", "Mauritania", "Mauritius", "Morocco", "Mozambique", "Namibia", "Niger", "Nigeria", "Rwanda", "Sahrawi Arab Democratic Republic", "Saint Helena Ascension and Tristan da Cunha", "Sao Tome and Principe", "Senegal", "Seychelles", "Sierra Leone", "Somalia", "South Africa", "South Sudan", "Sudan", "Swaziland", "Tanzania", "The Gambia", "Togo", "Tunisia", "Uganda", "Zambia", "Zimbabwe"),
        "Asia" to listOf("Abkhazia", "Afghanistan", "Armenia", "Azerbaijan Region", "Bahrain", "Bangladesh", "Bhutan", "Brunei", "Cambodia", "East Timor", "Georgia Region", "India", "Indonesia", "Iran", "Iraq", "Israel Region", "Japan", "Jordan", "Kazakhstan", "Kuwait", "Kyrgyzstan", "Laos", "Lebanon", "Malaysia", "Maldives", "Mongolia", "Myanmar", "Nepal", "North Korea", "Oman", "Pakistan", "Palestine Region", "People's Republic of China", "Philippines", "Qatar", "Saudi Arabia", "Singapore", "South Korea", "South Ossetia", "Sri Lanka", "Syria", "Taiwan", "Tajikistan", "Thailand", "Turkmenistan", "United Arab Emirates", "Uzbekistan", "Vietnam", "Yemen"),
        "Europe" to listOf("Albania", "Andorra", "Austria", "Belarus", "Belgium", "Bosnia and Herzegovina", "Bulgaria", "Croatia", "Cyprus", "Czech Republic", "Denmark", "Estonia", "Faroe Islands", "Finland", "France", "Germany", "Gibraltar", "Greece", "Guernsey", "Hungary", "Iceland", "Ireland", "Isle of Man", "Italy", "Jersey", "Latvia", "Liechtenstein", "Lithuania", "Luxembourg", "Macedonia", "Malta", "Moldova", "Monaco", "Montenegro", "Netherlands", "Norway", "Poland", "Portugal", "Republic of Kosovo", "Romania", "Russian Federation", "San Marino", "Serbia", "Slovakia", "Slovenia", "Spain", "Sweden", "Switzerland", "Turkey", "Ukraine", "United Kingdom"),
        "North and Central America" to listOf("Anguilla", "Antigua and Barbuda", "Barbados", "Belize", "Bermuda", "British Virgin Islands", "Canada", "Caribisch Nederland", "Cayman Islands", "Costa Rica", "Cuba", "Dominica", "Dominican Republic", "El Salvador", "Greenland", "Grenada", "Guadeloupe", "Guatemala", "Haiti", "Honduras", "Jamaica", "Martinique", "Mexico", "Montserrat", "Nicaragua", "Panama", "Saint Barthelemy", "Saint Kitts and Nevis", "Saint Lucia", "Saint Martin", "Saint Vincent and the Grenadines", "The Bahamas", "Trinidad and Tobago", "Turks and Caicos Islands", "United States Virgin Islands", "United States of America"),
        "South America" to listOf("Argentina", "Bolivia", "Brazil", "Chile", "Colombia", "Ecuador", "Falkland Islands", "Guyana", "Paraguay", "Peru", "South Georgia and the South Sandwich Islands", "Suriname", "Uruguay", "Venezuela"),
        "Oceania" to listOf("Australia", "Cook Islands", "Federated States of Micronesia", "Fiji", "Kiribati", "Marshall Islands", "Nauru", "New Zealand", "Niue", "Palau", "Papua New Guinea", "Pitcairn Islands", "Samoa", "Solomon Islands", "Tonga", "Tuvalu", "Vanuatu"),
        "Antarctica" to listOf("Antarctica"),
        )

        fun continentOf(id: String): String? = CONTINENTS.entries.firstOrNull { id in it.value }?.key

        /** The world map's two files. They have their own card, so they're left out of the map lists. */
        val WORLD = setOf("World", "WorldCoasts")

        /** Every downloaded map, for the storage page and Delete everything. */
        fun downloadedNow(): List<CountryItem> {
            val out = ArrayList<CountryItem>()
            MapManager.nativeListItems(null, 0.0, 0.0, false, true, out)
            return out.filter { it.id != MapManager.nativeGetRoot() && it.id !in WORLD }
        }

        fun updateAllNow() = MapManager.startUpdate(MapManager.nativeGetRoot())
        fun isDownloading(): Boolean = try { MapManager.nativeIsDownloading() } catch (e: Throwable) { false }

        fun deleteAll() = downloadedNow().forEach { MapManager.nativeDelete(it.id) }

        /** Maps that have an update waiting: (how many, total bytes). */
        fun updateInfo(): Pair<Int, Long>? = MapManager.nativeGetUpdateInfo(null)?.let { it.filesCount to it.totalSize }
    }
}

@Composable
fun rememberOfflineMaps(): OfflineMaps {
    val m = remember { OfflineMaps() }
    DisposableEffect(m) { m.attach(); onDispose { m.detach() } }
    return m
}
