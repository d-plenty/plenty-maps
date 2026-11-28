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
data class Hit(val index: Int, val title: String, val kind: String, val region: String, val distance: String, val openNow: Int)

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
                    d?.distance?.takeIf { it.isValid }?.toString(context) ?: "", d?.openNow ?: 0)
            }
        }
        override fun onResultsEnd(timestamp: Long) {
            if (timestamp == stamp) searching = false
        }
    }

    fun attach() = SearchEngine.INSTANCE.addListener(listener)
    fun detach() {
        SearchEngine.INSTANCE.removeListener(listener)
        SearchEngine.INSTANCE.cancel()
    }

    /** [category] searches a whole kind of place (food, fuel...) rather than a name. */
    fun search(query: String, category: Boolean = false) {
        if (query.isBlank()) { results = emptyList(); return }
        stamp = System.nanoTime()
        searching = true
        val loc = Engine.organicMaps.locationHelper.savedLocation
        SearchEngine.INSTANCE.search(context, query, category, stamp, loc != null, loc?.latitude ?: 0.0, loc?.longitude ?: 0.0)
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
