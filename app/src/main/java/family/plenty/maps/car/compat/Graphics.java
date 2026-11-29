package family.plenty.maps.car.compat;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import java.util.Objects;

/** The two drawing helpers the Android Auto code needs, from CoMaps' Graphics. */
public final class Graphics
{
  @NonNull
  public static Drawable drawCircleAndImage(int color, @DimenRes int sizeResId, @DrawableRes int imageResId,
                                            @DimenRes int sizeImgResId, @NonNull Context context)
  {
    final Resources res = context.getResources();
    final int size = res.getDimensionPixelSize(sizeResId);
    final Bitmap bmp = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888);

    final Paint paint = new Paint();
    paint.setColor(color);
    paint.setAntiAlias(true);

    final Canvas c = new Canvas(bmp);
    final float radius = size / 2.0f;
    c.drawCircle(radius, radius, radius, paint);

    final Drawable imgD = Objects.requireNonNull(ContextCompat.getDrawable(context, imageResId)).mutate();
    final int sizeImg = res.getDimensionPixelSize(sizeImgResId);
    final int offset = (size - sizeImg) / 2;
    imgD.setBounds(offset, offset, size - offset, size - offset);
    imgD.draw(c);

    return new BitmapDrawable(res, bmp);
  }

  @NonNull
  public static Bitmap drawableToBitmap(@NonNull Drawable drawable)
  {
    if (drawable instanceof BitmapDrawable bitmapDrawable && bitmapDrawable.getBitmap() != null)
      return bitmapDrawable.getBitmap();

    final int w = Math.max(drawable.getIntrinsicWidth(), 1);
    final int h = Math.max(drawable.getIntrinsicHeight(), 1);
    final Bitmap bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
    final Canvas canvas = new Canvas(bitmap);
    drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
    drawable.draw(canvas);
    return bitmap;
  }

  private Graphics() {}
}
