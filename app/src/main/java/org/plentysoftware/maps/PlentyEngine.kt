package org.plentysoftware.maps

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.Log
import app.organicmaps.MwmApplication
import app.organicmaps.R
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
 * Background work skips until the map is open ([ready]); Plenty's own screens start the engine themselves ([start]).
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

    /**
     * Starts the map engine if it isn't up yet, the way the map's first screen does. Main thread only.
     * True if it's up afterwards.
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
     * Runs [block] on the main thread (where the engine expects its calls) with the engine up, and waits for it.
     * From a background thread. Throws, with a message people can read, if the engine can't start.
     */
    fun <T> run(context: Context, block: () -> T): T {
        val app = context.applicationContext
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (!start(app)) throw IllegalStateException(app.getString(R.string.pm_engine_not_ready))
            return block()
        }
        val latch = CountDownLatch(1)
        var out: Result<T>? = null
        main.post {
            val r: Result<T> = try {
                if (!start(app)) Result.failure(IllegalStateException(app.getString(R.string.pm_engine_not_ready)))
                else Result.success(block())
            } catch (e: Throwable) {
                Result.failure(e)
            }
            out = r
            latch.countDown()
        }
        if (!latch.await(60, TimeUnit.SECONDS)) throw IllegalStateException(app.getString(R.string.pm_engine_not_ready))
        return out!!.getOrThrow()
    }
}
