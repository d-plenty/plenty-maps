package app.organicmaps.location;

import static android.Manifest.permission.ACCESS_COARSE_LOCATION;
import static android.Manifest.permission.ACCESS_FINE_LOCATION;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.annotation.VisibleForTesting;
import app.organicmaps.sdk.location.AndroidNativeProvider;
import app.organicmaps.sdk.location.BaseLocationProvider;
import app.organicmaps.sdk.util.LocationUtils;
import app.organicmaps.sdk.util.concurrency.UiThread;
import app.organicmaps.sdk.util.log.Logger;

/**
 * Plenty Maps: shows where you are straight away when the map opens.
 *
 * The map's own location code waits for a brand new fix before it shows anything, so the location button spins
 * until the GPS has locked on, which can take a minute indoors. Android already knows where the phone was a moment
 * ago, so this hands that to the map first (if it's recent) and lets the live fix replace it as soon as it comes.
 * Nothing leaves the phone: it's the same location Android keeps for every app.
 */
public class QuickStartLocationProvider extends BaseLocationProvider
{
  private static final String TAG = QuickStartLocationProvider.class.getSimpleName();

  /** A last known location older than this isn't shown: you may have moved too far since. */
  @VisibleForTesting
  static final long MAX_AGE_MS = 10 * 60 * 1000L;

  @Nullable
  private BaseLocationProvider mLive;
  @NonNull
  private final LiveFactory mFactory;
  @NonNull
  private final Context mContext;
  private boolean mGotLive;
  @NonNull
  private final BaseLocationProvider.Listener mRelay;

  /**
   * @param live makes the provider that delivers live fixes. It's asked again at every start, so changing "Use
   *             Google Play services" takes effect the next time location starts.
   */
  public QuickStartLocationProvider(@NonNull Context context, @NonNull BaseLocationProvider.Listener listener,
                                    @NonNull LiveFactory live)
  {
    super(listener);
    mContext = context.getApplicationContext();
    mFactory = live;
    mRelay = new BaseLocationProvider.Listener() {
      @Override
      public void onLocationChanged(@NonNull Location location)
      {
        mGotLive = true;
        mListener.onLocationChanged(location);
      }

      @Override
      public void onLocationDisabled()
      {
        mListener.onLocationDisabled();
      }

      @Override
      public void onLocationResolutionRequired(@NonNull PendingIntent pendingIntent)
      {
        mListener.onLocationResolutionRequired(pendingIntent);
      }

      @Override
      public void onFusedLocationUnsupported()
      {
        mListener.onFusedLocationUnsupported();
      }
    };
  }

  public interface LiveFactory
  {
    @NonNull
    BaseLocationProvider make(@NonNull BaseLocationProvider.Listener listener);
  }

  @Override
  @RequiresPermission(anyOf = {ACCESS_COARSE_LOCATION, ACCESS_FINE_LOCATION})
  public void start(long interval)
  {
    mGotLive = false;
    if (mLive != null)
      stopLive(mLive);
    mLive = mFactory.make(mRelay);
    startLive(mLive, interval);
    final Location last = lastKnown();
    if (last == null)
      return;
    // Next turn of the loop, so the map's location code has finished starting first (as the providers do).
    UiThread.runLater(() -> {
      if (mGotLive)
        return;
      Logger.d(TAG, "Showing the last known location while the live one comes: " + last);
      mListener.onLocationChanged(last);
    });
  }

  @Override
  public void stop()
  {
    if (mLive != null)
      stopLive(mLive);
    mLive = null;
  }

  // BaseLocationProvider's start and stop can only be called from its own package; both live providers make them
  // public, so they're called through those types.
  @SuppressLint("MissingPermission")
  private static void startLive(@NonNull BaseLocationProvider p, long interval)
  {
    if (p instanceof AndroidNativeProvider)
      ((AndroidNativeProvider) p).start(interval);
    else if (p instanceof GoogleFusedLocationProvider)
      ((GoogleFusedLocationProvider) p).start(interval);
  }

  private static void stopLive(@NonNull BaseLocationProvider p)
  {
    if (p instanceof AndroidNativeProvider)
      ((AndroidNativeProvider) p).stop();
    else if (p instanceof GoogleFusedLocationProvider)
      ((GoogleFusedLocationProvider) p).stop();
  }

  /** The newest location Android has for this phone, if it's recent and has an accuracy, labelled as live. */
  @SuppressLint("MissingPermission") // checked by whoever starts location
  @Nullable
  private Location lastKnown()
  {
    final LocationManager lm = (LocationManager) mContext.getSystemService(Context.LOCATION_SERVICE);
    if (lm == null)
      return null;
    Location best = null;
    for (String p : new String[] {LocationUtils.FUSED_PROVIDER, LocationManager.GPS_PROVIDER,
                                  LocationManager.NETWORK_PROVIDER, LocationManager.PASSIVE_PROVIDER})
    {
      try
      {
        if (!lm.getAllProviders().contains(p))
          continue;
        best = pick(best, lm.getLastKnownLocation(p), SystemClock.elapsedRealtimeNanos());
      }
      catch (Exception e)
      {
        Logger.w(TAG, "No last known location from " + p + ": " + e);
      }
    }
    if (best == null)
      return null;
    // The map picks one source of fixes after a few seconds and ignores the others. Label this one as the source
    // the live fixes come from, so it never wins that choice and makes the map ignore the real ones.
    final Location copy = new Location(best);
    copy.setProvider(liveSource(lm, best.getProvider()));
    return copy;
  }

  @NonNull
  private static String liveSource(@NonNull LocationManager lm, @Nullable String fallback)
  {
    try
    {
      if (lm.isProviderEnabled(LocationUtils.FUSED_PROVIDER))
        return LocationUtils.FUSED_PROVIDER;
    }
    catch (Exception ignored)
    {
    }
    if (fallback == null || LocationManager.PASSIVE_PROVIDER.equals(fallback))
      return LocationManager.NETWORK_PROVIDER;
    return fallback;
  }

  /** The better of two last known locations: recent enough, with an accuracy, then the newer one. */
  @VisibleForTesting
  @Nullable
  static Location pick(@Nullable Location a, @Nullable Location b, long nowNanos)
  {
    final boolean aOk = usable(a, nowNanos);
    final boolean bOk = usable(b, nowNanos);
    if (!aOk)
      return bOk ? b : null;
    if (!bOk)
      return a;
    return b.getElapsedRealtimeNanos() > a.getElapsedRealtimeNanos() ? b : a;
  }

  @VisibleForTesting
  static boolean usable(@Nullable Location l, long nowNanos)
  {
    if (l == null || !l.hasAccuracy() || l.getAccuracy() <= 0f)
      return false;
    final long ageMs = (nowNanos - l.getElapsedRealtimeNanos()) / 1_000_000L;
    return ageMs >= 0 && ageMs <= MAX_AGE_MS;
  }
}
