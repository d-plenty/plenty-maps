package family.plenty.maps.car.compat;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Pair;
import androidx.annotation.Nullable;
import app.organicmaps.sdk.util.StringUtils;

public class CurrentSpeedView extends BaseSignView
{
  private double mSpeedMps = -1.0;
  private String mSpeedStr = "--";
  private boolean mAlert = false;

  public CurrentSpeedView(Context ctx, @Nullable AttributeSet attrs)
  {
    super(ctx, attrs);

    setBorderWidthRatio(0.1f);
    setBorderInsetRatio(0.05f);

    // Plenty Maps: fixed colours (CoMaps reads them from its theme).
    setColors(DefaultValues.BACKGROUND_COLOR, DefaultValues.BORDER_COLOR, DefaultValues.ALERT_COLOR,
              DefaultValues.TEXT_COLOR, DefaultValues.TEXT_ALERT_COLOR);
  }

  public void setCurrentSpeed(double mps)
  {
    mSpeedMps = mps;
    if (mps < 0)
    {
      mSpeedStr = "--";
    }
    else
    {
      Pair<String, String> su = StringUtils.nativeFormatSpeedAndUnits(mps);
      mSpeedStr = su.first;
    }
    requestLayout();
    configureTextSize();
    invalidate();
  }

  public void setAlert(boolean alert)
  {
    if (mAlert == alert)
      return;
    mAlert = alert;
    invalidate();
  }

  public void setTextColor(int color)
  {
    if (mTextColor == color)
      return;
    mTextColor = color;
    invalidate();
  }

  public void setAlertTextColor(int color)
  {
    if (mTextAlertColor == color)
      return;
    mTextAlertColor = color;
    invalidate();
  }

  @Nullable
  @Override
  protected String getValueString()
  {
    return mSpeedStr;
  }

  @Override
  protected boolean isAlert()
  {
    return mAlert;
  }

  private interface DefaultValues
  {
    int BACKGROUND_COLOR = 0xFFFFFFFF;
    int BORDER_COLOR = 0xFF000000;
    int ALERT_COLOR = 0xFFFF0000;
    int TEXT_COLOR = 0xFF000000;
    int TEXT_ALERT_COLOR = 0xFFFF0000;
  }
}
