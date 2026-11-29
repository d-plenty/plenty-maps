package family.plenty.maps.car.compat;

import android.content.Context;
import androidx.annotation.NonNull;
import app.organicmaps.sdk.display.DisplayManager;
import app.organicmaps.sdk.location.LocationHelper;
import app.organicmaps.sdk.location.SensorHelper;
import family.plenty.maps.car.CarDisplay;
import family.plenty.maps.engine.Engine;
import java.io.IOException;

/**
 * Stands in for CoMaps' MwmApplication in the Android Auto code, so that code can stay close to CoMaps'.
 * Everything comes from Plenty Maps' own engine wrapper.
 */
public final class CarApp
{
  private static final CarApp INSTANCE = new CarApp();

  @NonNull
  public static CarApp from(@NonNull Context context)
  {
    return INSTANCE;
  }

  @NonNull
  public DisplayManager getDisplayManager()
  {
    return CarDisplay.INSTANCE.getManager();
  }

  @NonNull
  public LocationHelper getLocationHelper()
  {
    return Engine.INSTANCE.getOrganicMaps().getLocationHelper();
  }

  @NonNull
  public SensorHelper getSensorHelper()
  {
    return Engine.INSTANCE.getOrganicMaps().getSensorHelper();
  }

  /** Starts the map engine if the phone app hasn't already, then runs [onComplete]. */
  public void initOrganicMaps(@NonNull Runnable onComplete) throws IOException
  {
    Engine.INSTANCE.startThen(onComplete);
  }

  private CarApp() {}
}
