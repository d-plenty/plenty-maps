package family.plenty.maps.engine

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import app.organicmaps.sdk.search.SearchEngine
import app.organicmaps.sdk.search.SearchListener
import app.organicmaps.sdk.search.SearchRecents
import app.organicmaps.sdk.search.SearchResult

/** One search result as the screens show it. [index] is what the engine needs to show it on the map. */
data class Hit(
    val index: Int, val title: String, val kind: String, val region: String, val distance: String, val openNow: Int,
    val lat: Double = 0.0, val lon: Double = 0.0,
    /** A suggestion to finish typing ("Coffee" → "Coffee shops"), not a place. */
    val suggestion: String? = null,
    val minutesUntilClosed: Int = -1,
    val minutesUntilOpen: Int = -1,
)

/** Offline search through the CoMaps engine. Results come back on the main thread. */
class SearchSession(private val context: Context) {
    var results by mutableStateOf<List<Hit>>(emptyList())
        private set
    var searching by mutableStateOf(false)
        private set
    private var stamp = 0L

    private val listener = object : SearchListener {
        override fun onResultsUpdate(results: Array<SearchResult>, timestamp: Long) {
            if (timestamp != stamp) return
            this@SearchSession.results = results.mapIndexed { i, r ->
                val d = r.description
                Hit(i, r.getTitle(context), d?.localizedFeatureType ?: "", d?.region ?: "",
                    d?.distance?.takeIf { it.isValid }?.toString(context) ?: "", d?.openNow ?: 0,
                    r.lat, r.lon, r.suggestion?.takeIf { r.type != SearchResult.TYPE_RESULT && it.isNotBlank() },
                    d?.minutesUntilClosed ?: -1, d?.minutesUntilOpen ?: -1)
            }
        }
        override fun onResultsEnd(timestamp: Long) {
            if (timestamp == stamp) searching = false
        }
    }

    fun attach() = SearchEngine.INSTANCE.addListener(listener)
    fun detach() {
        SearchEngine.INSTANCE.removeListener(listener)
        // Leave a search that's showing on the map alone.
        if (MapSearch.active.value == null) SearchEngine.INSTANCE.cancel()
    }

    /** [category] searches a whole kind of place (food, fuel...) rather than a name. */
    var lastQuery = ""
        private set
    var lastCategory = false
        private set

    fun search(query: String, category: Boolean = false) {
        lastQuery = query; lastCategory = category
        if (query.isBlank()) { results = emptyList(); return }
        stamp = System.nanoTime()
        searching = true
        val loc = Engine.organicMaps.locationHelper.savedLocation
        SearchEngine.INSTANCE.search(context, query, category, stamp, loc != null, loc?.latitude ?: 0.0, loc?.longitude ?: 0.0)
    }

    /**
     * Show every result as a pin on the map, for the area on screen. Moving the map and tapping
     * "Search this area" runs it again there.
     */
    fun showOnMap(query: String, category: Boolean) {
        if (query.isBlank()) return
        if (family.plenty.maps.data.Live.keepSearchHistory && !category) SearchRecents.add(query, context)
        SearchEngine.INSTANCE.cancel()
        SearchEngine.INSTANCE.searchInteractive(context, query, category, System.nanoTime(), false)
        SearchEngine.INSTANCE.setQuery(query)
        MapSearch.active.value = MapSearch.Active(query, category)
    }

    /** Puts the result on the map and opens its place card. */
    fun show(hit: Hit, query: String) {
        if (family.plenty.maps.data.Live.keepSearchHistory) SearchRecents.add(query, context)
        SearchEngine.INSTANCE.showResult(hit.index)
    }

    fun recents(): List<String> {
        SearchRecents.refresh()
        return (0 until SearchRecents.getSize()).map { SearchRecents.get(it) }
    }

    fun clearRecents() = SearchRecents.clear()
}

@Composable
fun rememberSearchSession(context: Context): SearchSession {
    val s = remember { SearchSession(context.applicationContext) }
    DisposableEffect(s) {
        s.attach()
        onDispose { s.detach() }
    }
    return s
}


/** A search shown as pins on the map ("Show all on map"), and the bar that goes with it. */
object MapSearch {
    data class Active(val query: String, val category: Boolean)
    val active = kotlinx.coroutines.flow.MutableStateFlow<Active?>(null)

    /** Search again for whatever's on screen now. */
    fun searchThisArea(context: Context) {
        val a = active.value ?: return
        SearchEngine.INSTANCE.searchInteractive(context, a.query, a.category, System.nanoTime(), false)
    }

    fun clear() {
        SearchEngine.INSTANCE.cancelInteractiveSearch()
        SearchEngine.INSTANCE.cancel()
        active.value = null
    }
}
