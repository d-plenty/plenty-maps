# Plenty Maps screen check

## Problems

- Search (light): no “Contact's address” before typing
- Place card (light): no Directions button
- Search (dark): no “Contact's address” before typing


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
  - Plenty Connect
  - Sharing lists
  - Recycle bin
  - Privacy and security
  - Map privacy
  - Map engine
  - Advanced
  - Help (opens com.android.chrome)
  - Send feedback (opens com.android.chrome)
  - About
- About
  - Version, 0.10.0

## More screens (light)
- search: History, Contact's address and the categories under it
- place page: opened
- directions: **button not found**
- download maps: opened
- layers: opened
- a saved list: opened

## More screens (dark)
- saved: opened
- menu: opened
- search: History, Contact's address and the categories under it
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
  - 110 m → MwmActivity
  - Today → MwmActivity
  - www.townsvillenorthqueensland.com.au → MwmActivity
  - Map styles and layers → MwmActivity
  - Zoom in → MwmActivity
  - Zoom out → MwmActivity
  - My Position → MwmActivity
- A place card, opened up (MwmActivity)
  - Save → MwmActivity
  - Flinders Street, 340 → MwmActivity
  - Share → MwmActivity
  - 110 m → MwmActivity
  - Today → MwmActivity
  - www.townsvillenorthqueensland.com.au → com.android.chrome
  - +61 7 4721 3660 → com.google.android.dialer
  - hello@townsvillenorthqueensland.com.au → com.google.android.gm
  - -19.259901, 146.817257 → MwmActivity
  - Add a Review via Mangrove → com.android.chrome
  - Edit place → EditorActivity
- A dropped pin (MwmActivity)
- Directions (MwmActivity)
  - Search → SearchActivity
  - Places → BookmarkCategoriesActivity
  - Zoom in → MwmActivity
  - Zoom out → MwmActivity
  - My Position → MwmActivity
  - 1 min • 560 m → MwmActivity
  - Manage route → MwmActivity
  - Preview → MwmActivity
  - Save → MwmActivity
- Menu (MwmActivity)
  - Download maps → DownloaderActivity
  - Add place to OpenStreetMap → MwmActivity
  - Share my location → MwmActivity
  - Settings → MapsSettingsActivity
- Download maps (DownloaderActivity)
  - Find map → DownloaderActivity
  - Australia → DownloaderActivity
  - World Overview → DownloaderActivity
  - World Overview (Coastlines) → DownloaderActivity
  - Check for updates → DownloaderActivity
- A saved list (BookmarkListActivity)
  - Search → BookmarkListActivity
  - More → BookmarkListActivity
  - Townsville Visitor Information Centre – City → MwmActivity
  - View on map → MwmActivity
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
t code=0
12-05 15:16:53.350   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +516ms
12-05 15:16:57.832   519   590 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:16:58.039   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +203ms
12-05 15:17:09.253   519   590 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-05 15:17:25.842   519   905 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:17:26.391   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +545ms
12-05 15:17:30.877   519   532 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:17:31.107   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +229ms
12-05 15:17:42.219   519  2128 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-05 15:17:58.522   519  2145 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:17:59.010   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +493ms
12-05 15:18:03.534   519  2121 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:18:03.790   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +229ms
12-05 15:18:14.707   519   814 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-05 15:18:30.890   519  1759 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:18:31.328   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +469ms
12-05 15:18:35.932   519  1744 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:18:36.170   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +236ms
12-05 15:18:47.270   519  2547 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-05 15:19:00.165   519  2608 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:19:00.761   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +611ms
12-05 15:19:38.190   519  1747 I ActivityTaskManager: Add Task{4cd1d1b #20 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{177f5dd #23 type=standard A=10192:org.plentysoftware.maps}
12-05 15:19:38.199   519  1747 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 15:19:39.052   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +986ms
12-05 15:19:39.069   519  1747 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:19:39.220   519  2669 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:19:39.772   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +629ms
12-05 15:19:56.702   519  2586 I ActivityTaskManager: Add Task{177f5dd #23 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{d1f8d30 #24 type=standard A=10192:org.plentysoftware.maps}
12-05 15:19:56.703   519  2586 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 15:19:57.611   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +910ms
12-05 15:19:57.619   519  2586 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:19:57.806   519   590 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:19:59.036   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s241ms
12-05 15:20:18.678   519  2610 I ActivityTaskManager: Add Task{d1f8d30 #24 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{4328911 #25 type=standard A=10192:org.plentysoftware.maps}
12-05 15:20:18.685   519  2610 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 15:20:19.535   519  2586 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:20:19.609   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +883ms
12-05 15:20:19.789   519  2145 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:20:20.116   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +338ms
12-05 15:20:54.560   519  2587 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:20:55.272   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +719ms
```
## App log (warnings and errors)
```
 6241  6241 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 15:17:15.590  6241  6241 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 15:17:15.762  6241  6241 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 15:17:15.762  6241  6241 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 15:17:18.537  6241  6241 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-05 15:17:20.362  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7ef8fe9
12-05 15:17:20.510  6241  6241 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 15:17:20.510  6241  6241 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 15:17:31.438  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@56f1462
12-05 15:17:41.176  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@212049063 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@44bc12f
12-05 15:17:42.702  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@de53ec6
12-05 15:17:46.462  6241  6241 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 15:17:46.462  6241  6241 W FrameTracker: Missed SF frame:JANK_SURFACEFLINGER_DEADLINE_MISSED, 461483, 0, CUJ=J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 15:17:48.455  6241  6241 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 15:17:48.455  6241  6241 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 15:17:48.642  6241  6241 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 15:17:48.642  6241  6241 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 15:17:51.481  6241  6241 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-05 15:17:52.985  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f2ac851
12-05 15:17:53.163  6241  6241 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 15:17:53.163  6241  6241 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 15:18:04.127  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7c9aefc
12-05 15:18:08.581  6241  6241 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 15:18:08.581  6241  6241 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 15:18:13.626  6241  6241 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 15:18:13.626  6241  6241 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 15:18:15.118  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3ff73e2
12-05 15:18:20.846  6241  6241 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 15:18:20.846  6241  6241 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 15:18:20.991  6241  6241 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 15:18:20.991  6241  6241 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 15:18:25.444  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5e46ccf
12-05 15:18:25.526  6241  6241 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 15:18:25.526  6241  6241 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 15:18:36.494  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f77ed17
12-05 15:18:46.191  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@212049063 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@e66e491
12-05 15:18:47.907  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@45196b0
12-05 15:18:51.624  6241  6241 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 15:18:56.524  6241  6241 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-05 15:19:00.488  6241  6241 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{498018a VFED..CL. .F....I. 0,0-0,0 #7f090431 app:id/query} is not served.
12-05 15:19:07.581  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@212049063 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@8e548da
12-05 15:19:08.743  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@736d706
12-05 15:19:12.969  6241  6241 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 15:19:12.969  6241  6241 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 15:19:13.111  6241  6241 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 15:19:13.111  6241  6241 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 15:19:13.204  6241  6241 W RecyclerView: No adapter attached; skipping layout
12-05 15:19:13.505  6241  6241 W RecyclerView: No adapter attached; skipping layout
12-05 15:19:23.499  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b220d7c
12-05 15:19:23.559  6241  6241 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 15:19:23.561  6241  6241 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 15:19:23.561  6241  6241 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 15:19:38.909  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@41c1fe
12-05 15:19:39.190  6241  6241 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 15:19:39.190  6241  6241 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 15:19:39.216  6241  6241 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 15:19:39.216  6241  6241 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 15:19:39.857  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5c6c163
12-05 15:19:57.181  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c1aa1f3
12-05 15:19:57.277  6241  6269 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 15:19:57.599  6241  6241 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 15:19:57.761  6241  6241 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 15:19:57.761  6241  6241 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 15:19:57.791  6241  6241 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 15:19:57.791  6241  6241 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 15:19:59.031  6241  6308 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#13) as ready
12-05 15:19:59.032  6241  6308 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#14) as ready
12-05 15:19:59.706  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2796116
12-05 15:20:19.008  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6b684b
12-05 15:20:19.755  6241  6241 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 15:20:19.755  6241  6241 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 15:20:19.770  6241  6241 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 15:20:19.773  6241  6241 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 15:20:20.527  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8f4dc02
12-05 15:20:27.087  6241  6241 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 15:20:27.088  6241  6241 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 15:20:27.088  6241  6241 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 15:20:36.396  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f78c87f
12-05 15:20:36.405  6241  6241 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 15:20:40.754  6241  6241 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 15:20:40.754  6241  6241 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 15:20:40.754  6241  6241 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 15:20:50.475  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b0eeed1
12-05 15:20:50.489  6241  6241 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 15:21:02.292  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@11d9d9f
12-05 15:21:05.942  6241  6241 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 15:21:05.942  6241  6241 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 15:21:06.098  6241  6241 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 15:21:06.098  6241  6241 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 15:21:15.907  6241  6241 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d2f9f33
12-05 15:21:15.921  6241  6241 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 15:21:15.923  6241  6241 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 15:21:15.923  6241  6241 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
