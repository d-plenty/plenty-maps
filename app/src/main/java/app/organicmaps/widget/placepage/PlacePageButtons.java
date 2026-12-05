package app.organicmaps.widget.placepage;

import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import app.organicmaps.R;
import app.organicmaps.util.Graphics;
import app.organicmaps.util.WindowInsetUtils.PaddingInsetsListener;
import app.organicmaps.util.bottomsheet.MenuBottomSheetFragment;
import app.organicmaps.sdk.routing.RoutingController;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.textview.MaterialTextView;
import java.util.ArrayList;
import java.util.List;

public final class PlacePageButtons extends Fragment implements Observer<List<PlacePageButtons.ButtonType>>
{
  public static final String PLACEPAGE_MORE_MENU_ID = "PLACEPAGE_MORE_MENU_BOTTOM_SHEET";
  private int mMaxButtons;

  private PlacePageButtonClickListener mItemListener;
  private ViewGroup mButtonsContainer;
  private PlacePageViewModel mViewModel;

  @Nullable
  @Override
  public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                           @Nullable Bundle savedInstanceState)
  {
    mViewModel = new ViewModelProvider(requireActivity()).get(PlacePageViewModel.class);
    return inflater.inflate(R.layout.pp_buttons_fragment, container, false);
  }

  @Override
  public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState)
  {
    super.onViewCreated(view, savedInstanceState);
    mButtonsContainer = view.findViewById(R.id.container);
    final PaddingInsetsListener insetsListener =
        new PaddingInsetsListener.Builder()
            .setInsetsTypeMask(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout())
            .setExcludeTop()
            .build();
    ViewCompat.setOnApplyWindowInsetsListener(view, insetsListener);
    mMaxButtons = getResources().getInteger(R.integer.pp_buttons_max);

    Fragment parentFragment = getParentFragment();
    mItemListener = (PlacePageButtonClickListener) parentFragment;

    createButtons(mViewModel.getCurrentButtons().getValue());

    // Plenty: on a wide screen (sideways, a tablet) the place card is narrower than the screen and sits in the
    // middle. Keep its buttons under it, the same width, instead of across the whole screen.
    mSheet = requireActivity().findViewById(R.id.placepage);
    if (mSheet != null)
    {
      mSheetLayout = (v, l, t, r, b, ol, ot, or, ob) -> matchWidth(view, r - l);
      mSheet.addOnLayoutChangeListener(mSheetLayout);
      matchWidth(view, mSheet.getWidth());
    }
  }

  @Nullable
  private View mSheet;
  @Nullable
  private View.OnLayoutChangeListener mSheetLayout;

  private static void matchWidth(@NonNull View buttons, int width)
  {
    if (width <= 0 || !(buttons.getLayoutParams() instanceof FrameLayout.LayoutParams lp))
      return;
    if (lp.width == width)
      return;
    lp.width = width;
    lp.gravity = Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL;
    buttons.post(() -> buttons.setLayoutParams(lp));
  }

  @Override
  public void onDestroyView()
  {
    if (mSheet != null && mSheetLayout != null)
      mSheet.removeOnLayoutChangeListener(mSheetLayout);
    mSheet = null;
    mSheetLayout = null;
    super.onDestroyView();
  }

  @Override
  public void onStart()
  {
    super.onStart();
    mViewModel.getCurrentButtons().observe(requireActivity(), this);
  }

  @Override
  public void onStop()
  {
    super.onStop();
    mViewModel.getCurrentButtons().removeObserver(this);
  }

  private @NonNull List<PlacePageButton> collectButtons(List<PlacePageButtons.ButtonType> items)
  {
    List<PlacePageButton> res = new ArrayList<>();
    int count = items.size();
    if (items.size() > mMaxButtons)
      count = mMaxButtons - 1;

    for (int i = 0; i < count; i++)
      res.add(PlacePageButtonFactory.createButton(items.get(i), requireContext()));

    if (items.size() > mMaxButtons)
      res.add(PlacePageButtonFactory.createButton(ButtonType.MORE, requireContext()));
    return res;
  }

  private void showMoreBottomSheet()
  {
    MenuBottomSheetFragment.newInstance(PLACEPAGE_MORE_MENU_ID)
        .show(getParentFragmentManager(), PLACEPAGE_MORE_MENU_ID);
  }

  private void createButtons(@Nullable List<ButtonType> buttons)
  {
    if (buttons == null)
      return;
    List<PlacePageButton> shownButtons = collectButtons(buttons);
    mButtonsContainer.removeAllViews();
    for (PlacePageButton button : shownButtons)
      mButtonsContainer.addView(createButton(button));
  }

  private View createButton(@NonNull final PlacePageButton current)
  {
    LayoutInflater inflater = LayoutInflater.from(requireContext());
    View parent = inflater.inflate(R.layout.place_page_button, mButtonsContainer, false);

    android.widget.ImageView icon = parent.findViewById(R.id.icon);
    MaterialTextView title = parent.findViewById(R.id.title);

    title.setText(current.getTitle());
    parent.setContentDescription(getString(current.getTitle()));
    @AttrRes
    final int tint;
    if (current.getType() == ButtonType.BOOKMARK_DELETE)
      tint = R.attr.iconTintActive;
    else if (current.getType() == ButtonType.ROUTE_TO && RoutingController.get().getEndPoint() == null)
      tint = com.google.android.material.R.attr.colorSecondary;
    else
      // Plenty: every button's icon in the accent colour, on its soft round tile
      tint = androidx.appcompat.R.attr.colorAccent;
    // Plenty: Directions stands out (a filled accent tile, like the main button everywhere else); clear icons
    // for where a route starts and ends
    if (current.getType() == ButtonType.ROUTE_TO)
    {
      parent.findViewById(R.id.icon_tile).setBackgroundResource(R.drawable.plenty_round_tile_accent);
      icon.setImageResource(R.drawable.plenty_ic_directions);
      icon.setImageTintList(android.content.res.ColorStateList.valueOf(androidx.core.content.ContextCompat.getColor(requireContext(), R.color.plenty_on_accent)));
    }
    else if (current.getType() == ButtonType.ROUTE_FROM)
      icon.setImageDrawable(Graphics.tint(getContext(), R.drawable.plenty_ic_start_here, tint));
    else
      icon.setImageDrawable(Graphics.tint(getContext(), current.getIcon(), tint));
    parent.setOnClickListener((view) -> {
      if (current.getType() == ButtonType.MORE)
        showMoreBottomSheet();
      else
        mItemListener.onPlacePageButtonClick(current.getType());
    });
    return parent;
  }

  @Override
  public void onChanged(List<ButtonType> buttonTypes)
  {
    createButtons(buttonTypes);
  }

  public enum ButtonType
  {
    BACK,
    BOOKMARK_SAVE,
    BOOKMARK_DELETE,
    TRACK_DELETE,
    ROUTE_FROM,
    ROUTE_TO,
    ROUTE_ADD,
    ROUTE_REMOVE,
    ROUTE_AVOID_TOLL,
    ROUTE_AVOID_FERRY,
    ROUTE_AVOID_UNPAVED,
    MORE
  }

  public interface PlacePageButtonClickListener
  {
    void onPlacePageButtonClick(ButtonType item);
  }
}
