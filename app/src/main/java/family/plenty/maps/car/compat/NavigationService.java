package family.plenty.maps.car.compat;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import family.plenty.maps.engine.Routing;

/** The Android Auto code's way into Plenty Maps' own navigation service (voice, background running). */
public final class NavigationService
{
  public static void startForegroundService(@NonNull Context context, @NonNull NotificationCompat.Extender extender)
  {
    Routing.INSTANCE.carNavigationStarted(context.getApplicationContext());
  }

  public static void stopService(@NonNull Context context)
  {
    Routing.INSTANCE.carNavigationStopped(context.getApplicationContext());
  }

  private NavigationService() {}
}
