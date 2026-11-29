package family.plenty.maps.car.compat;

import family.plenty.maps.BuildConfig;

/** The link names the Android Auto code uses to open its own screens. */
public final class Const
{
  public static final String API_SCHEME = "plentymaps";
  public static final String AUTHORITY = BuildConfig.APPLICATION_ID + ".api";
  public static final String ACTION_PREFIX = AUTHORITY + ".action";

  private Const() {}
}
