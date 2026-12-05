# Plenty Maps screen check

## Problems

- Settings page not found: Map privacy
- Settings page not found: Map engine


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.10.0
- screen: small-phone, 720x1280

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
- settings: 8 rows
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
  - Accessibility

## Inside Settings pages
- Navigation
  - Roads to avoid, None
  - About Automatic rerouting
  - Voice instructions, On
- Map look
  - Dark map, Follow phone
  - About Dark map
  - About 3D buildings
  - Font size for map labels, Normal
  - About Font size for map labels
  - About Show names of saved places on map
- Offline maps and storage
  - Update maps by themselves, Off
  - About Update maps by themselves
  - About Auto-download maps
  - Mobile internet, Always ask
  - About Mobile internet
  - Save maps to, Internal shared storage
- Map privacy: **not found**
- Map engine: **not found**
- Your data
  - Export everything
- About
  - Got it

## More screens (light)
- search: History, Contact's address and the categories under it
- place page: opened
- directions: opened
- route options: opened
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
outingOptionsActivity for user 0: +341ms
12-05 12:29:44.908   522   984 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:29:45.300   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity for user 0: +387ms
12-05 12:30:12.255   522  2653 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:30:12.926   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +675ms
12-05 12:30:17.263   522  2026 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:30:17.413   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +152ms
12-05 12:30:47.952   522   821 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:30:48.097   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +126ms
12-05 12:31:18.450   522   898 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:31:18.702   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +262ms
12-05 12:31:25.668   522  2589 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:31:25.795   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +133ms
12-05 12:31:37.358   522  2589 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:31:37.637   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +290ms
12-05 12:31:52.766   522  2589 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-05 12:32:45.051   522  2026 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:32:45.283   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity for user 0: +235ms
12-05 12:33:04.717   522   535 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:33:04.913   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity for user 0: +191ms
12-05 12:33:32.201   522   535 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:33:32.542   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +255ms
12-05 12:33:37.183   522   899 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:33:37.284   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +102ms
12-05 12:33:59.351   522   594 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:33:59.628   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +244ms
12-05 12:34:33.505   522  1813 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 12:34:34.306   522   594 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:34:34.308   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +791ms
12-05 12:34:34.399   522  2651 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:34:35.538   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s225ms
12-05 12:34:50.634   522  2572 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 12:34:51.058   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +428ms
12-05 12:34:51.064   522  2572 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:34:51.125   522  1205 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:34:52.291   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s227ms
12-05 12:35:07.443   522  2652 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 12:35:08.137   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +700ms
12-05 12:35:08.141   522   821 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:35:08.225   522   535 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:35:09.421   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s277ms
12-05 12:35:40.598   522  2649 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:35:41.400   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +801ms
```
## App log (warnings and errors)
```
t enabled for the application.
12-05 12:31:52.806  6234  6234 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:31:53.290  6234  6234 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4f14a08
12-05 12:32:02.025  6234  6234 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-05 12:32:33.698  6234  6234 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:32:33.698  6234  6234 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:32:34.114  6234  6234 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:32:34.114  6234  6234 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:32:50.669  6234  6234 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@118cc34
12-05 12:32:54.154  6234  6234 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:32:54.154  6234  6234 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:33:00.055  6234  6234 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:33:00.055  6234  6234 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:33:00.148  6234  6234 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:33:00.148  6234  6234 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:33:04.584  6234  6234 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9148f0f
12-05 12:33:04.713  6234  6234 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:33:04.713  6234  6234 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:33:11.269  6234  6234 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@3b8db22
12-05 12:33:16.992  6234  6234 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:33:16.992  6234  6234 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:33:17.060  6234  6234 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:33:17.060  6234  6234 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:33:17.107  6234  6234 W RecyclerView: No adapter attached; skipping layout
12-05 12:33:17.289  6234  6234 W RecyclerView: No adapter attached; skipping layout
12-05 12:33:26.414  6234  6234 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6b3f19c
12-05 12:33:26.421  6234  6234 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 12:33:26.422  6234  6234 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:33:26.422  6234  6234 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:33:42.461  6234  6234 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@445931b
12-05 12:33:45.638  6234  6234 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@398ba6b
12-05 12:33:45.851  6234  6234 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2b1fe2e
12-05 12:33:45.937  6234  6234 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a92886a
12-05 12:33:46.990  6234  6234 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a1d2bf4
12-05 12:33:59.412  6234  6234 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{500e2ab VFED..CL. .F....I. 0,0-0,0 #7f090431 app:id/query} is not served.
12-05 12:34:06.280  6234  6234 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@33155506 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@501d55c
12-05 12:34:07.153  6234  6234 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4a89777
12-05 12:34:11.437  6234  6234 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:34:11.437  6234  6234 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:34:11.515  6234  6234 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:34:11.515  6234  6234 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:34:11.582  6234  6234 W RecyclerView: No adapter attached; skipping layout
12-05 12:34:11.899  6234  6234 W RecyclerView: No adapter attached; skipping layout
12-05 12:34:20.213  6234  6234 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a5a16f3
12-05 12:34:20.223  6234  6234 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 12:34:20.230  6234  6234 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:34:20.230  6234  6234 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:34:33.444  6234  6234 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@23734ee
12-05 12:34:33.738  6234  6275 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 12:34:34.288  6234  6234 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 12:34:34.383  6234  6234 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 12:34:34.383  6234  6234 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 12:34:34.395  6234  6234 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 12:34:34.395  6234  6234 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 12:34:35.513  6234  6284 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#88) as ready
12-05 12:34:35.513  6234  6284 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#89) as ready
12-05 12:34:35.647  6234  6234 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@dc2e4ec
12-05 12:34:50.428  6234  6234 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9180f3c
12-05 12:34:50.803  6234  6275 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 12:34:51.107  6234  6234 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 12:34:51.107  6234  6234 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 12:34:51.120  6234  6234 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 12:34:51.120  6234  6234 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 12:34:52.257  6234  6284 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#93) as ready
12-05 12:34:52.258  6234  6284 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#94) as ready
12-05 12:34:52.478  6234  6234 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b5d6776
12-05 12:35:07.346  6234  6234 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@867f92b
12-05 12:35:07.650  6234  6275 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 12:35:08.134  6234  6234 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 12:35:08.208  6234  6234 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 12:35:08.208  6234  6234 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 12:35:08.221  6234  6234 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 12:35:08.221  6234  6234 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 12:35:09.395  6234  6284 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#98) as ready
12-05 12:35:09.395  6234  6284 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#99) as ready
12-05 12:35:09.860  6234  6234 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@43022e5
12-05 12:35:15.664  6234  6234 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 12:35:15.664  6234  6234 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 12:35:15.665  6234  6234 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 12:35:24.102  6234  6234 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f7c3e0a
12-05 12:35:24.108  6234  6234 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 12:35:28.199  6234  6234 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 12:35:28.200  6234  6234 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 12:35:28.201  6234  6234 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 12:35:36.551  6234  6234 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8606b04
12-05 12:35:36.582  6234  6234 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 12:35:47.729  6234  6234 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@fb03d9b
12-05 12:35:51.187  6234  6234 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:35:51.187  6234  6234 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:35:51.292  6234  6234 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:35:51.292  6234  6234 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:36:00.108  6234  6234 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f499d4e
12-05 12:36:00.304  6234  6234 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 12:36:00.304  6234  6234 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:36:00.304  6234  6234 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
