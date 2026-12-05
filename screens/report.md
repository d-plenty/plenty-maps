# Plenty Maps screen check

## Problems

- Place card (light): no Directions button
- Couldn't open: Menu
- Couldn't open: Download maps
- Couldn't open: A saved list


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.10.0
- screen: normal, 1080x2400

## First start
- tapped “Let's start”
- tapped “I agree, carry on”
- tapped “Download the world map”
- tapped “Not now”
- tapped “Download”
Waiting for the world map…

## Screens
- search: opened
- saved: opened
- menu: opened
- settings: 12 rows
  - Search settings
  - Navigation
  - Voice instructions
  - Map look
  - Map buttons
  - Offline maps and storage
  - Battery
  - Home, Not set
  - Work, Not set
  - OpenStreetMap account
  - About OpenStreetMap account
  - Make it yours
  - Your data

## Inside Settings pages
- Navigation
  - Roads to avoid, None
  - Voice instructions, On
  - Android Auto, Off (opens com.android.chrome)
- Map look
  - Dark map, Follow phone
  - Font size for map labels, Normal
  - Map language, Auto
  - Alternative map languages, Prefer and only use where native
- Offline maps and storage
  - Update maps by themselves, Off
  - Mobile internet, Always ask
  - Save maps to, Internal shared storage
- Map privacy
- Map engine
  - Custom map server, CoMaps
  - Automatically open third-party links (opens com.android.settings)
- Your data
  - Export everything
  - Export a selection
  - Import (opens com.google.android.documentsui)
  - Move your data
  - Import saved places
  - Export all saved places
  - Restore from a backup
  - Your lists and tracks
- About
  - Version, 0.10.0
  - What's new (opens com.android.chrome)
  - About What's new
  - Licence, GPL-3.0 (opens com.android.chrome)
  - Source code (opens com.android.chrome)
  - Privacy policy (opens com.android.chrome)
  - About CoMaps
  - © OpenStreetMap contributors

## More screens (light)
- search: History, Contacts and the categories under it
- place page: opened
- directions: **button not found**
- download maps: opened
- layers: opened
- a saved list: opened

## More screens (dark)
- saved: opened
- menu: opened
- search: History, Contacts and the categories under it
- place page: opened
- directions: opened
- route options: opened
- download maps: opened
- layers: opened
- a saved list: opened

## Everywhere else

- A place card (MwmActivity)
  - Save → MwmActivity
  - Directions → MwmActivity
  - Townsville Visitor Information Centre – City → MwmActivity
  - Flinders Street, 340 → MwmActivity
  - Share → MwmActivity
- A place card, opened up (MwmActivity)
  - Save → MwmActivity
  - Townsville Visitor Information Centre – City → com.google.android.gm
  - Flinders Street, 340 → MwmActivity
  - Share → MwmActivity
  - 110 m → MwmActivity
  - Today → MwmActivity
  - www.townsvillenorthqueensland.com.au → com.android.chrome
  - +61 7 4721 3660 → com.google.android.dialer
  - hello@townsvillenorthqueensland.com.au → MwmActivity
  - -19.259901, 146.817257 → MwmActivity
  - Add a Review via Mangrove → com.android.chrome
  - Open in another app → android
  - Edit place → EditorActivity
- A dropped pin (MwmActivity)
  - Directions → MwmActivity
- Directions (MwmActivity)
  - Search → SearchActivity
  - Places → BookmarkCategoriesActivity
- Menu: **couldn't open** (see 7-menu-could-not-open.png)
- Download maps: **couldn't open** (see 7-download-maps-could-not-open.png)
- A saved list: **couldn't open** (see 7-a-saved-list-could-not-open.png)
- A saved list's menu (BookmarkListActivity)
  - Sort… → BookmarkListActivity
  - Export KMZ → BookmarkListActivity
  - Export GPX → BookmarkListActivity
  - Edit → BookmarkCategorySettingsActivity
- OpenStreetMap account (OsmLoginActivity)
  - Sign in to OpenStreetMap → com.android.chrome
  - Create an OpenStreetMap account → com.android.chrome
- Add a place: pick its type (FeatureCategoryActivity)
  - Search → FeatureCategoryActivity
  - ATM → EditorActivity
  - Address → EditorActivity
  - Agricultural Shop → EditorActivity
- Add a place: the editor (EditorActivity)
  - Name of the place → EditorActivity
  - As it is written in the local language → EditorActivity
  - Add a language → EditorActivity
  - Street → EditorActivity
  - Building number → EditorActivity
  - Postal code → EditorActivity
  - Business hours → EditorActivity
  - Website → EditorActivity

## Every button on the map

- Search Plenty Maps: changes the screen
- Map styles and layers: changes the screen
- Zoom in: no visible change
- Zoom out: no visible change
- My Position: no visible change
- Home: changes the screen
- Work: changes the screen
- Saved: changes the screen
- Menu: changes the screen

## Plenty Maps not responding

None.

## Couldn't get back to the map (activity stacks)
```
```
## Activity manager (Plenty Maps)
```
rg.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:26:44.212   519   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +629ms
12-05 20:26:48.635   519  1091 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:26:48.825   519   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +196ms
12-05 20:27:00.101   519  1091 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-05 20:27:16.905   519  1753 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:27:17.354   519   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +449ms
12-05 20:27:21.970   519   991 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:27:22.159   519   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +185ms
12-05 20:27:33.357   519   810 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-05 20:27:49.992   519  1753 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:27:50.499   519   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +500ms
12-05 20:27:55.051   519   537 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:27:55.298   519   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +250ms
12-05 20:28:06.218   519  2296 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-05 20:28:22.261   519  2296 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:28:22.732   519   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +447ms
12-05 20:28:27.331   519   956 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:28:27.550   519   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +221ms
12-05 20:28:38.712   519   537 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-05 20:28:51.573   519   537 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:28:52.209   519   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +637ms
12-05 20:29:27.988   519  2654 I ActivityTaskManager: Add Task{ce05c6 #18 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{30bcb80 #25 type=standard A=10192:org.plentysoftware.maps}
12-05 20:29:27.989   519  2654 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 20:29:28.926   519   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +979ms
12-05 20:29:28.984   519  1611 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:29:29.246   519  2299 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:29:29.642   519   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +648ms
12-05 20:29:45.809   519   956 I ActivityTaskManager: Add Task{30bcb80 #25 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{1c263e1 #26 type=standard A=10192:org.plentysoftware.maps}
12-05 20:29:45.811   519   956 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 20:29:46.716   519  2334 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:29:46.930   519  1745 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:29:48.419   519   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +2s592ms
12-05 20:30:06.542   519   991 I ActivityTaskManager: Add Task{1c263e1 #26 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{f98b052 #27 type=standard A=10192:org.plentysoftware.maps}
12-05 20:30:06.544   519   991 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 20:30:07.211   519   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +676ms
12-05 20:30:07.270   519  2654 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:30:07.395   519  2654 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:30:07.616   519   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +351ms
12-05 20:30:40.352   519  2696 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:30:41.055   519   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +731ms
```
## App log (warnings and errors)
```
entysoftware.maps>
12-05 20:27:06.582  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:27:06.582  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:27:06.721  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:27:06.721  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:27:09.264  6378  6378 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-05 20:27:11.337  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4656608
12-05 20:27:11.411  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:27:11.411  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:27:22.469  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@961ff30
12-05 20:27:32.296  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@102008274 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@4dee389
12-05 20:27:33.867  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8991d2b
12-05 20:27:37.604  6378  6378 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 20:27:39.702  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:27:39.702  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:27:39.960  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:27:39.960  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:27:42.623  6378  6378 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-05 20:27:44.539  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e466774
12-05 20:27:44.721  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:27:44.721  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:27:55.614  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1db0508
12-05 20:28:00.088  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:28:00.088  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:28:05.134  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:28:05.134  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:28:06.874  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@34d4450
12-05 20:28:12.186  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:28:12.186  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:28:12.362  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:28:12.362  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:28:16.819  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ba639bd
12-05 20:28:16.865  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:28:16.865  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:28:27.855  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ca4513e
12-05 20:28:37.676  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@102008274 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@692bf7b
12-05 20:28:39.442  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@fd5f68d
12-05 20:28:43.020  6378  6378 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 20:28:47.974  6378  6378 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-05 20:28:51.912  6378  6378 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{5ab3c6b VFED..CL. .F....I. 0,0-0,0 #7f090431 app:id/query} is not served.
12-05 20:28:58.982  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@102008274 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@af1510a
12-05 20:29:00.123  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b0c82a4
12-05 20:29:03.143  6378  6378 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 20:29:04.501  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:29:04.501  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:29:04.701  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:29:04.701  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:29:04.755  6378  6378 W RecyclerView: No adapter attached; skipping layout
12-05 20:29:05.328  6378  6378 W RecyclerView: No adapter attached; skipping layout
12-05 20:29:14.023  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@694da39
12-05 20:29:14.030  6378  6378 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 20:29:14.030  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:29:14.030  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:29:28.995  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6e94af1
12-05 20:29:29.170  6378  6378 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 20:29:29.176  6378  6378 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 20:29:29.233  6378  6378 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 20:29:29.237  6378  6378 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 20:29:29.846  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9669247
12-05 20:29:45.994  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@27b041d
12-05 20:29:46.349  6378  6416 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 20:29:46.707  6378  6378 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 20:29:46.869  6378  6378 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 20:29:46.869  6378  6378 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 20:29:46.899  6378  6378 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 20:29:46.910  6378  6378 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 20:29:48.389  6378  6440 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#43) as ready
12-05 20:29:48.389  6378  6440 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#44) as ready
12-05 20:29:48.681  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@647bc21
12-05 20:30:07.351  6378  6378 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 20:30:07.351  6378  6378 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 20:30:07.390  6378  6378 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 20:30:07.391  6378  6378 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 20:30:07.489  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3ecbd4a
12-05 20:30:07.789  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b8c1164
12-05 20:30:14.306  6378  6378 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 20:30:14.306  6378  6378 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 20:30:14.311  6378  6378 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 20:30:23.111  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7374c82
12-05 20:30:23.123  6378  6378 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 20:30:27.434  6378  6378 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 20:30:27.434  6378  6378 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 20:30:27.434  6378  6378 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 20:30:36.221  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@311bdbc
12-05 20:30:36.231  6378  6378 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 20:30:48.043  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@12d9022
12-05 20:30:51.854  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:30:51.854  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:30:51.971  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:30:51.971  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:31:01.462  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d4bc646
12-05 20:31:01.519  6378  6378 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 20:31:01.523  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:31:01.523  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
