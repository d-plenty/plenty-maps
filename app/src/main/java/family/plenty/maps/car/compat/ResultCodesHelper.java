package family.plenty.maps.car.compat;

import app.organicmaps.sdk.routing.ResultCodes;

public final class ResultCodesHelper
{
  /** Whether a route failed only because maps along it are missing, so downloading them would fix it. */
  public static boolean isDownloadable(int resultCode, int missingCount)
  {
    if (missingCount <= 0)
      return false;

    return switch (resultCode)
    {
      case ResultCodes.INCONSISTENT_MWM_ROUTE, ResultCodes.ROUTE_NOT_FOUND_REDRESS_ROUTE_ERROR,
          ResultCodes.ROUTING_FILE_NOT_EXIST, ResultCodes.NEED_MORE_MAPS, ResultCodes.ROUTE_NOT_FOUND,
          ResultCodes.FILE_TOO_OLD ->
        true;
      default -> false;
    };
  }

  private ResultCodesHelper() {}
}
