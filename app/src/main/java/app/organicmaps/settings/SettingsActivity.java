package app.organicmaps.settings;

import android.os.Bundle;
import androidx.annotation.Nullable;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.PreferenceScreen;
import app.organicmaps.R;
import app.organicmaps.base.BaseToolbarActivity;

public class SettingsActivity
    extends BaseToolbarActivity implements PreferenceFragmentCompat.OnPreferenceStartFragmentCallback,
                                           PreferenceFragmentCompat.OnPreferenceStartScreenCallback
{
  /** Plenty: open straight at one page (from Plenty's own settings screen): its fragment's class, and title. */
  public static final String EXTRA_FRAGMENT = "plenty_fragment";
  public static final String EXTRA_TITLE = "plenty_title";

  @Override
  protected void onSafeCreate(@Nullable Bundle savedInstanceState)
  {
    final String title = getIntent().getStringExtra(EXTRA_TITLE);
    if (title != null)
      setTitle(title);
    super.onSafeCreate(savedInstanceState);
  }

  @Override
  protected int getToolbarTitle()
  {
    return getIntent().getStringExtra(EXTRA_TITLE) != null ? 0 : R.string.settings;
  }

  @Override
  protected int getContentLayoutResId()
  {
    return R.layout.activity_settings;
  }

  @Override
  @SuppressWarnings("unchecked")
  protected Class<? extends Fragment> getFragmentClass()
  {
    final String page = getIntent().getStringExtra(EXTRA_FRAGMENT);
    if (page != null && page.startsWith("app.organicmaps.settings."))
    {
      try
      {
        return (Class<? extends Fragment>) Class.forName(page);
      }
      catch (ClassNotFoundException ignored)
      {
      }
    }
    return SettingsPrefsFragment.class;
  }

  @Override
  @SuppressWarnings("unchecked")
  public boolean onPreferenceStartFragment(PreferenceFragmentCompat caller, Preference pref)
  {
    String title = TextUtils.isEmpty(pref.getTitle()) ? null : pref.getTitle().toString();
    try
    {
      Class<? extends Fragment> fragment = (Class<? extends Fragment>) Class.forName(pref.getFragment());
      stackFragment(fragment, title, pref.getExtras());
    }
    catch (ClassNotFoundException e)
    {
      e.printStackTrace();
    }
    return true;
  }

  @Override
  public boolean onPreferenceStartScreen(PreferenceFragmentCompat preferenceFragmentCompat,
                                         PreferenceScreen preferenceScreen)
  {
    Bundle args = new Bundle();
    args.putString(PreferenceFragmentCompat.ARG_PREFERENCE_ROOT, preferenceScreen.getKey());
    stackFragment(SettingsPrefsFragment.class, preferenceScreen.getTitle().toString(), args);
    return true;
  }
}
