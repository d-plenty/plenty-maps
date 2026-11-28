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
        // Location on while the app is open; off in the background unless navigating.
        ProcessLifecycleOwner.get().lifecycle.addObserver(object : DefaultLifecycleObserver {
            override fun onStart(owner: LifecycleOwner) = LocationControl.onForeground()
            override fun onStop(owner: LifecycleOwner) = LocationControl.onBackground()
        })
    }

    private object NativeLocationFactory : LocationProviderFactory {
        override fun isGoogleLocationAvailable(context: Context): Boolean = false

        override fun getProvider(context: Context, listener: BaseLocationProvider.Listener): BaseLocationProvider =
            AndroidNativeProvider(context, listener)
    }

    companion object {
        lateinit var instance: PlentyApp
            private set
    }
}
