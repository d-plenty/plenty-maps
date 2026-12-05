package app.organicmaps.location;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import android.location.Location;
import org.junit.Test;

public class QuickStartLocationProviderTest
{
  private static final long NOW = 3_600_000_000_000L; // an hour after boot, in nanoseconds
  private static final long MIN = 60_000_000_000L;

  private static Location at(long ageNanos, float accuracy)
  {
    final Location l = mock(Location.class);
    when(l.getElapsedRealtimeNanos()).thenReturn(NOW - ageNanos);
    when(l.hasAccuracy()).thenReturn(accuracy > 0);
    when(l.getAccuracy()).thenReturn(accuracy);
    return l;
  }

  @Test
  public void recentWithAccuracyIsUsable()
  {
    assertTrue(QuickStartLocationProvider.usable(at(MIN, 20f), NOW));
  }

  @Test
  public void tooOldIsNotUsable()
  {
    assertFalse(QuickStartLocationProvider.usable(at(11 * MIN, 20f), NOW));
  }

  @Test
  public void noAccuracyIsNotUsable()
  {
    assertFalse(QuickStartLocationProvider.usable(at(MIN, 0f), NOW));
  }

  @Test
  public void fromTheFutureIsNotUsable()
  {
    assertFalse(QuickStartLocationProvider.usable(at(-MIN, 20f), NOW));
  }

  @Test
  public void nothingIsNotUsable()
  {
    assertFalse(QuickStartLocationProvider.usable(null, NOW));
  }

  @Test
  public void picksTheNewerOfTwo()
  {
    final Location older = at(5 * MIN, 5f);
    final Location newer = at(MIN, 30f);
    assertSame(newer, QuickStartLocationProvider.pick(older, newer, NOW));
    assertSame(newer, QuickStartLocationProvider.pick(newer, older, NOW));
  }

  @Test
  public void skipsOnesThatArentUsable()
  {
    final Location ok = at(2 * MIN, 10f);
    final Location stale = at(60 * MIN, 5f);
    assertSame(ok, QuickStartLocationProvider.pick(stale, ok, NOW));
    assertSame(ok, QuickStartLocationProvider.pick(ok, stale, NOW));
    assertNull(QuickStartLocationProvider.pick(stale, null, NOW));
    assertNull(QuickStartLocationProvider.pick(null, null, NOW));
  }
}
