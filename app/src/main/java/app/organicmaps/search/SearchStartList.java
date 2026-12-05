package app.organicmaps.search;

import android.content.Context;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import app.organicmaps.MwmApplication;
import app.organicmaps.R;
import app.organicmaps.sdk.routing.RoutingController;
import app.organicmaps.sdk.util.Config;
import app.organicmaps.widget.SearchToolbarController;

/**
 * Plenty Maps: what search shows before you type, as one list. Your recent searches first, then every category
 * under them, so a category is one tap away (they used to be behind a Categories tab).
 */
final class SearchStartList
{
  private SearchStartList() {}

  /** Fills [list] for [fragment]; returns the recent-searches adapter, or null when search history is off. */
  @Nullable
  static SearchHistoryAdapter fill(@NonNull SearchFragment fragment, @NonNull RecyclerView list,
                                   @NonNull SearchToolbarController controller)
  {
    final Context context = list.getContext();
    final boolean history = Config.isSearchHistoryEnabled();
    final boolean showMyPosition = RoutingController.get().isWaitingPoiPick()
                                && MwmApplication.from(context).getLocationHelper().getMyPosition() != null;

    final ConcatAdapter all = new ConcatAdapter(new ConcatAdapter.Config.Builder().setIsolateViewTypes(true).build());
    SearchHistoryAdapter recent = null;
    if (history || showMyPosition)
    {
      recent = new SearchHistoryAdapter(controller, showMyPosition);
      all.addAdapter(recent);
    }
    final SearchHistoryAdapter recentFinal = recent;
    // A line in place of the list when there's nothing in it yet (or history is off)
    final Line note = new Line(context.getString(history ? R.string.pm_search_no_history : R.string.pm_search_history_off),
                               false, () -> recentFinal == null || recentFinal.getItemCount() == 0);
    all.addAdapter(note);
    if (recent != null)
    {
      // Clearing your history shows the note in its place
      recent.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() {
        @Override
        public void onChanged()
        {
          note.notifyDataSetChanged();
        }
      });
    }
    all.addAdapter(new Line(context.getString(R.string.pm_search_categories), true, () -> true));
    final CategoriesAdapter categories = new CategoriesAdapter(fragment);
    categories.updateCategories(fragment);
    all.addAdapter(categories);

    final int span = context.getResources().getInteger(R.integer.search_category_span);
    final GridLayoutManager grid = new GridLayoutManager(context, span);
    grid.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
      @Override
      public int getSpanSize(int position)
      {
        // Categories sit side by side; everything above them takes the whole width
        return position >= all.getItemCount() - categories.getItemCount() ? 1 : span;
      }
    });
    list.setLayoutManager(grid);
    list.setAdapter(all);
    return recent;
  }

  interface Shown
  {
    boolean shown();
  }

  /** A heading (Categories) or a short note, shown or not. */
  private static final class Line extends RecyclerView.Adapter<RecyclerView.ViewHolder>
  {
    private final String mText;
    private final boolean mHeading;
    private final Shown mShown;

    Line(@NonNull String text, boolean heading, @NonNull Shown shown)
    {
      mText = text;
      mHeading = heading;
      mShown = shown;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType)
    {
      final Context c = parent.getContext();
      final TextView v = new TextView(c);
      final float dp = c.getResources().getDisplayMetrics().density;
      v.setLayoutParams(new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                                                      ViewGroup.LayoutParams.WRAP_CONTENT));
      if (mHeading)
      {
        v.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        v.setTypeface(v.getTypeface(), Typeface.BOLD);
        final TypedValue tv = new TypedValue();
        if (c.getTheme().resolveAttribute(com.google.android.material.R.attr.colorPrimary, tv, true))
          v.setTextColor(tv.data);
        v.setPadding((int) (12 * dp), (int) (20 * dp), (int) (12 * dp), (int) (8 * dp));
        ViewCompat.setAccessibilityHeading(v, true);
      }
      else
      {
        v.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        v.setAlpha(0.75f);
        final TypedValue tv = new TypedValue();
        if (c.getTheme().resolveAttribute(android.R.attr.textColorPrimary, tv, true) && tv.resourceId != 0)
          v.setTextColor(androidx.appcompat.content.res.AppCompatResources.getColorStateList(c, tv.resourceId));
        v.setPadding((int) (12 * dp), (int) (12 * dp), (int) (12 * dp), (int) (4 * dp));
      }
      v.setText(mText);
      return new RecyclerView.ViewHolder(v) {};
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position)
    {}

    @Override
    public int getItemCount()
    {
      return mShown.shown() ? 1 : 0;
    }
  }
}
