# Plenty Maps screen check

## Problems

- Place card (light): no Directions button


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
  - © OpenStreetMap contributors (opens com.android.chrome)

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
  - Zoom out → MwmActivity
  - My Position → MwmActivity
- A place card, opened up (MwmActivity)
  - Directions → MwmActivity
  - Flinders Street, 340 → MwmActivity
  - Today → MwmActivity
  - www.townsvillenorthqueensland.com.au → com.android.chrome
  - +61 7 4721 3660 → com.google.android.dialer
  - hello@townsvillenorthqueensland.com.au → com.google.android.gm
  - Open in another app → android
  - Edit place → EditorActivity
- A dropped pin (MwmActivity)
  - Map styles and layers → MwmActivity
  - Zoom in → MwmActivity
  - Zoom out → MwmActivity
  - My Position → MwmActivity
  - Home → MwmActivity
  - Work → MwmActivity
  - Saved → BookmarkCategoriesActivity
  - Menu → MwmActivity
- Directions (MwmActivity)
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
{cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:46:09.793   523   544 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +195ms
12-05 22:46:20.506   523  1775 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-05 22:46:36.800   523  2672 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:46:37.241   523   544 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +428ms
12-05 22:46:41.987   523   818 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:46:42.163   523   544 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +177ms
12-05 22:46:53.099   523  1970 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-05 22:47:09.262   523  1804 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:47:09.540   523   544 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +270ms
12-05 22:47:14.290   523  1970 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:47:14.461   523   544 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +169ms
12-05 22:47:25.475   523  1804 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-05 22:47:41.645   523  1970 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:47:42.054   523   544 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +452ms
12-05 22:47:46.617   523  1775 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:47:46.822   523   544 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +194ms
12-05 22:47:57.555   523  1782 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-05 22:48:13.988   523  1777 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:48:14.279   523   544 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.FeatureCategoryActivity for user 0: +317ms
12-05 22:48:18.952   523  1778 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.EditorActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:48:19.188   523   544 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.EditorActivity for user 0: +217ms
12-05 22:48:30.046   523  2711 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-05 22:48:42.562   523  1771 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:48:43.007   523   544 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +448ms
12-05 22:49:17.658   523   540 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 22:49:18.198   523   544 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +546ms
12-05 22:49:18.201   523   540 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:49:18.262   523   540 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:49:19.434   523   544 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s226ms
12-05 22:49:34.534   523   818 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 22:49:35.278   523  1771 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:49:35.343   523  1771 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:49:36.497   523   544 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s974ms
12-05 22:49:50.879   523  2711 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 22:49:51.612   523   544 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +741ms
12-05 22:49:51.621   523  1773 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:49:51.693   523  2716 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:49:52.825   523   544 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s205ms
12-05 22:50:23.679   523  1771 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:50:24.334   523   544 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +663ms
```
## App log (warnings and errors)
```
nning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@52319190 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@2ce70f7
12-05 22:47:25.996  6494  6494 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@58729ae
12-05 22:47:29.853  6494  6494 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 22:47:31.509  6494  6494 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 22:47:31.509  6494  6494 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 22:47:31.611  6494  6494 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 22:47:31.611  6494  6494 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 22:47:34.716  6494  6494 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-05 22:47:36.119  6494  6494 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@66757d9
12-05 22:47:36.197  6494  6494 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 22:47:36.197  6494  6494 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 22:47:47.071  6494  6494 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e9801ea
12-05 22:47:51.595  6494  6494 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 22:47:51.595  6494  6494 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 22:47:56.492  6494  6494 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 22:47:56.492  6494  6494 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 22:47:57.992  6494  6494 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@99eab2e
12-05 22:48:03.923  6494  6494 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 22:48:03.923  6494  6494 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 22:48:04.025  6494  6494 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 22:48:04.025  6494  6494 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 22:48:08.582  6494  6494 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9ae4ae4
12-05 22:48:08.621  6494  6494 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 22:48:08.621  6494  6494 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 22:48:19.438  6494  6494 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@96d3253
12-05 22:48:28.980  6494  6494 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@52319190 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@fc98f8f
12-05 22:48:30.568  6494  6494 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5127801
12-05 22:48:34.529  6494  6494 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 22:48:39.297  6494  6494 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-05 22:48:42.814  6494  6494 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{47d097f VFED..CL. .F....I. 0,0-0,0 #7f090431 app:id/query} is not served.
12-05 22:48:49.610  6494  6494 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@52319190 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@552d8f
12-05 22:48:50.552  6494  6494 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b2c848b
12-05 22:48:53.845  6494  6494 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 22:48:54.973  6494  6494 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 22:48:54.973  6494  6494 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 22:48:55.045  6494  6494 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 22:48:55.045  6494  6494 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 22:48:55.148  6494  6494 W RecyclerView: No adapter attached; skipping layout
12-05 22:48:55.398  6494  6494 W RecyclerView: No adapter attached; skipping layout
12-05 22:48:59.880  6494  6494 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-05 22:49:03.865  6494  6494 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@579950f
12-05 22:49:03.924  6494  6494 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 22:49:03.925  6494  6494 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 22:49:03.925  6494  6494 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 22:49:17.562  6494  6494 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a45b9d3
12-05 22:49:17.977  6494  6535 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 22:49:18.195  6494  6494 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 22:49:18.246  6494  6494 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 22:49:18.246  6494  6494 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 22:49:18.258  6494  6494 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 22:49:18.258  6494  6494 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 22:49:19.424  6494  6553 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#88) as ready
12-05 22:49:19.425  6494  6553 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#89) as ready
12-05 22:49:19.522  6494  6494 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e8b515f
12-05 22:49:34.255  6494  6494 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@41b14cd
12-05 22:49:34.817  6494  6535 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 22:49:35.273  6494  6494 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 22:49:35.317  6494  6494 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 22:49:35.317  6494  6494 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 22:49:35.337  6494  6494 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 22:49:35.337  6494  6494 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 22:49:36.495  6494  6553 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#95) as ready
12-05 22:49:36.496  6494  6553 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#96) as ready
12-05 22:49:36.821  6494  6494 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b3b180c
12-05 22:49:50.251  6494  6494 W tysoftware.maps: Weak pointer dereference blocked for 48 milliseconds.
12-05 22:49:50.613  6494  6494 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9316048
12-05 22:49:51.267  6494  6494 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 22:49:51.312  6494  6535 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 22:49:51.673  6494  6494 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 22:49:51.673  6494  6494 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 22:49:51.684  6494  6494 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 22:49:51.684  6494  6494 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 22:49:52.823  6494  6553 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#0) as ready
12-05 22:49:52.823  6494  6553 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#1) as ready
12-05 22:49:53.045  6494  6494 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9725ea5
12-05 22:49:58.880  6494  6494 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 22:49:58.880  6494  6494 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 22:49:58.880  6494  6494 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 22:50:07.288  6494  6494 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9379b58
12-05 22:50:07.340  6494  6494 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 22:50:11.368  6494  6494 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 22:50:11.368  6494  6494 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 22:50:11.368  6494  6494 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 22:50:19.670  6494  6494 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7c8bbe2
12-05 22:50:19.684  6494  6494 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 22:50:31.062  6494  6494 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@fae1e6a
12-05 22:50:34.797  6494  6494 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 22:50:34.797  6494  6494 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 22:50:34.927  6494  6494 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 22:50:34.927  6494  6494 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 22:50:43.444  6494  6494 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2251d10
12-05 22:50:43.463  6494  6494 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 22:50:43.464  6494  6494 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 22:50:43.464  6494  6494 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
