package family.plenty.maps.car.compat;

import androidx.annotation.StringRes;
import app.organicmaps.sdk.downloader.CountryItem;
import family.plenty.maps.R;

public final class MapManagerHelper
{
  @StringRes
  public static int getErrorCodeStrRes(final int errorCode)
  {
    return switch (errorCode)
    {
      case CountryItem.ERROR_NO_INTERNET -> R.string.common_check_internet_connection_dialog;
      case CountryItem.ERROR_OOM -> R.string.downloader_no_space_title;
      default -> throw new IllegalArgumentException("Given error can not be displayed: " + errorCode);
    };
  }

  private MapManagerHelper() {}
}
