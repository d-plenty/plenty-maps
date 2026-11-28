package family.plenty.maps

import android.app.Application
import android.content.Context
import app.organicmaps.sdk.OrganicMaps
import app.organicmaps.sdk.location.AndroidNativeProvider
import app.organicmaps.sdk.location.BaseLocationProvider
import app.organicmaps.sdk.location.LocationProviderFactory
import app.organicmaps.sdk.util.ConnectionState
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ProcessLifecycleOwner
import family.plenty.maps.engine.Engine
import family.plenty.maps.data.Live
import family.plenty.maps.work.Background
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import family.plenty.maps.data.Prefs
import family.plenty.maps.sync.Sync
import family.plenty.maps.engine.LocationControl

/** Starts the CoMaps engine. Plenty Maps uses the phone's own location (no Google services). */
class PlentyApp : Application() {
    lateinit var organicMaps: OrganicMaps
        private set

    override fun onCreate() {
        super.onCreate()
        instance = this
        organicMaps = OrganicMaps(
            applicationContext,
            "fdroid",
            BuildConfig.APPLICATION_ID,
            BuildConfig.VERSION_CODE,
            BuildConfig.VERSION_NAME,
            BuildConfig.FILE_PROVIDER_AUTHORITY,
            NativeLocationFactory,
        )
        ConnectionState.INSTANCE.initialize(this)
        Engine.attach(this)
        Live.start(this, appScope)
        Shortcuts.publish(this)
        Background.schedule(this)
        // Location on while the app is open; off in the background unless navigating.
        ProcessLifecycleOwner.get().lifecycle.addObserver(object : DefaultLifecycleObserver {
            override fun onStart(owner: LifecycleOwner) { foreground.value = true; LocationControl.onForeground() }
            override fun onStop(owner: LifecycleOwner) { foreground.value = false; LocationControl.onBackground() }
        })
        // Your own map server, if you set one (Settings › Offline maps › Map server).
        appScope.launch {
            Engine.state.first { it == Engine.State.Ready }
            val server = Prefs.get(this@PlentyApp).flowOnce(Prefs.MapServer)
            if (server.isNotBlank()) runCatching { app.organicmaps.sdk.Framework.applyCustomMapDownloadUrl(this@PlentyApp, server) }
            family.plenty.maps.engine.Recorder.refresh()
        }
        // Phone-to-phone sync listens only while the app is open.
        appScope.launch {
            combine(foreground, Engine.state, Prefs.get(this@PlentyApp).flow(Prefs.AutoSync)) { fg, st, auto -> Triple(fg, st, auto) }
                .collect { (fg, st, auto) ->
                    if (fg && st == Engine.State.Ready) {
                        if (auto) { Sync.listen(this@PlentyApp); Sync.discoverAndSync(this@PlentyApp) }
                    } else if (!fg) {
                        Sync.stop(this@PlentyApp)
                    }
                }
        }
    }

    private object NativeLocationFactory : LocationProviderFactory {
        override fun isGoogleLocationAvailable(context: Context): Boolean = false

        override fun getProvider(context: Context, listener: BaseLocationProvider.Listener): BaseLocationProvider =
            AndroidNativeProvider(context, listener)
    }

    /** True while any screen of the app is showing. */
    val foreground = kotlinx.coroutines.flow.MutableStateFlow(false)

    /** Lives as long as the app does. */
    val appScope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    companion object {
        lateinit var instance: PlentyApp
            private set
    }
}
