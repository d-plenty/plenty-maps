package org.plentysoftware.maps

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.Log
import app.organicmaps.MwmApplication
import app.organicmaps.R
import app.organicmaps.sdk.bookmarks.data.BookmarkManager
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

/**
 * The map engine (CoMaps' native core), from Plenty's side. Saved places, lists and tracks live inside it, so
 * nothing of Plenty's may touch them until it's up. It's started by the map's first screen (SplashActivity), not
 * when the app starts, so these can run before it is:
 *
 * - Plenty Connect's background sync (Android starts the app without the map for it);
 * - the first-start welcome (it comes before the map), and joining Plenty Connect from it;
 * - Plenty screens Android brings back on their own after closing the app in the background (Settings, the
 *   recycle bin, Move your data, Export everything);
 * - another Plenty app saying this phone left Plenty Connect.
 *
 * Once it's up, your saved places still take a moment to load (in the background, [placesReady]). Until they have,
 * the engine's lists are empty or half there, and a sync would take that as you having deleted them.
 *
 * Background work skips until the map is open ([ready], [placesReady]); Plenty's own screens start the engine
 * themselves ([start]); [run] does both and waits for your places.
 */
object PlentyEngine {
    private const val TAG = "PlentyEngine"
    private val main = Handler(Looper.getMainLooper())

    /** True once the map engine is up. Safe from any thread, at any time (even while the app is starting). */
    @JvmStatic
    fun ready(): Boolean = try {
        MwmApplication.isEngineReady()
    } catch (_: Throwable) {
        false
    }

    /** True once the engine is up and your saved places have finished loading. Main thread. */
    @JvmStatic
    fun placesReady(): Boolean = ready() && try {
        !BookmarkManager.INSTANCE.isAsyncBookmarksLoadingInProgress
    } catch (_: Throwable) {
        false
    }

    /**
     * Starts the map engine if it isn't up yet, the way the map's first screen does. Main thread only.
     * True if it's up afterwards (your places may still be loading: [placesReady]).
     */
    @JvmStatic
    fun start(context: Context): Boolean {
        if (ready()) return true
        if (Looper.myLooper() != Looper.getMainLooper()) return false
        return try {
            MwmApplication.from(context).initOrganicMaps {}
            ready()
        } catch (e: Throwable) {
            Log.w(TAG, "Couldn't start the map engine", e)
            false
        }
    }

    /**
     * Runs [block] on the main thread (where the engine expects its calls) with the engine up and your places
     * loaded, and waits for it. Throws, with a message people can read, if the engine can't start or your places
     * don't load within a minute.
     *
     * From the main thread it can't wait for your places: it's only used there by screens the map has opened.
     */
    fun <T> run(context: Context, block: () -> T): T {
        val app = context.applicationContext
        val notReady = { IllegalStateException(app.getString(R.string.pm_engine_not_ready)) }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (!start(app)) throw notReady()
            return block()
        }
        if (onMain { start(app) } != true) throw notReady()
        if (!waitForPlaces()) throw notReady()
        return onMain(block) ?: throw notReady()
    }

    /**
     * From a background thread, with the engine up: waits until your saved places have loaded (up to [seconds]).
     * False if the engine isn't up or they didn't load in time.
     */
    fun waitForPlaces(seconds: Int = 60): Boolean {
        if (!ready()) return false
        val until = System.currentTimeMillis() + seconds * 1000L
        while (onMain { placesReady() } != true) {
            if (System.currentTimeMillis() > until) return false
            Thread.sleep(200)
        }
        return true
    }

    /** Runs [block] on the main thread and waits (up to a minute). Null if it didn't get a turn in time. */
    private fun <T> onMain(block: () -> T): T? {
        val latch = CountDownLatch(1)
        var out: Result<T>? = null
        main.post {
            out = try {
                Result.success(block())
            } catch (e: Throwable) {
                Result.failure(e)
            }
            latch.countDown()
        }
        if (!latch.await(60, TimeUnit.SECONDS)) return null
        return out?.getOrThrow()
    }
}
