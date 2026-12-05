# Plenty Maps screen check

## Problems

None found.


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.10.0
- screen: tablet, 1600x2560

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
- settings: 17 rows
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
  - Accessibility
  - Language and region
  - Notification settings
  - About Notification settings
  - Plenty Connect
  - Map engine
  - About

## Inside Settings pages
- Navigation
  - Roads to avoid, None
  - About Automatic rerouting
  - Voice instructions, On
  - About Perspective view
  - About Auto zoom
  - About Show speed limits
  - About Keep the screen on
  - About Show on the lock screen
  - Android Auto, Off (opens com.android.chrome)
  - About Android Auto
- Map look
  - Dark map, Follow phone
  - About Dark map
  - About 3D buildings
  - Font size for map labels, Normal
  - About Font size for map labels
  - About Show names of saved places on map
  - Map language, Auto
  - About Map language
  - Alternative map languages, Prefer and only use where native
  - About Transliterate into the Latin alphabet
- Offline maps and storage
  - Update maps by themselves, Off
  - About Update maps by themselves
  - About Auto-download maps
  - Mobile internet, Always ask
  - About Mobile internet
  - Save maps to, Internal shared storage
- Map privacy
  - About Search history
  - About Faster location with Google Play services
- Map engine
  - Custom map server, CoMaps
  - About Custom map server
  - About Enable logging
  - Automatically open third-party links (opens com.android.settings)
  - About Automatically open third-party links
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
20   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity for user 0: +337ms
12-05 12:34:20.085   520   535 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:34:20.933   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +847ms
12-05 12:34:25.066   520  2001 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:34:25.205   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +147ms
12-05 12:34:57.650   520  2643 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:34:58.242   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +568ms
12-05 12:35:30.190   520  1281 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:35:30.713   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +493ms
12-05 12:35:38.030   520  2155 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:35:38.274   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +251ms
12-05 12:35:49.897   520   810 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:35:50.479   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +589ms
12-05 12:36:06.605   520  1843 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-05 12:37:11.640   520   987 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:37:11.996   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity for user 0: +349ms
12-05 12:37:31.134   520   810 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:37:31.478   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity for user 0: +332ms
12-05 12:38:00.843   520   987 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:38:01.317   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +457ms
12-05 12:38:05.822   520  1281 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:38:06.006   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +172ms
12-05 12:38:28.335   520   535 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:38:28.781   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +444ms
12-05 12:39:06.025   520   535 I ActivityTaskManager: Add Task{e452510 #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{66a5507 #12 type=standard A=10192:org.plentysoftware.maps}
12-05 12:39:06.030   520   535 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 12:39:06.800   520  1281 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:39:06.808   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +871ms
12-05 12:39:06.868   520  1740 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:39:07.993   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s191ms
12-05 12:39:24.857   520  2153 I ActivityTaskManager: Add Task{66a5507 #12 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{58d7c2a #13 type=standard A=10192:org.plentysoftware.maps}
12-05 12:39:24.859   520  2153 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 12:39:25.726   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +889ms
12-05 12:39:25.731   520  1794 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:39:25.822   520  1794 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:39:27.115   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s377ms
12-05 12:39:43.128   520   535 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 12:39:43.793   520  2001 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:39:43.928   520   951 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:39:45.089   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +2s4ms
12-05 12:40:19.511   520  2154 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 12:40:20.589   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +943ms
```
## App log (warnings and errors)
```
kedCallback="true"' in the application manifest.
12-05 12:36:07.582  6423  6423 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@49c38ee
12-05 12:36:58.620  6423  6423 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:36:58.620  6423  6423 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:36:59.064  6423  6423 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:36:59.064  6423  6423 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:37:18.145  6423  6423 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@fc8fd08
12-05 12:37:20.973  6423  6423 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:37:20.973  6423  6423 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:37:26.611  6423  6423 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:37:26.611  6423  6423 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:37:26.751  6423  6423 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:37:26.751  6423  6423 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:37:31.053  6423  6423 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6a150ab
12-05 12:37:31.130  6423  6423 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:37:31.130  6423  6423 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:37:38.277  6423  6423 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@353d47f
12-05 12:37:43.656  6423  6423 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:37:43.656  6423  6423 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:37:43.781  6423  6423 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:37:43.781  6423  6423 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:37:43.820  6423  6423 W RecyclerView: No adapter attached; skipping layout
12-05 12:37:43.993  6423  6423 W RecyclerView: No adapter attached; skipping layout
12-05 12:37:55.029  6423  6423 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@729a013
12-05 12:37:55.062  6423  6423 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 12:37:55.063  6423  6423 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:37:55.063  6423  6423 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:38:11.460  6423  6423 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4e75c62
12-05 12:38:12.770  6423  6423 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e65f810
12-05 12:38:14.508  6423  6423 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@73438ea
12-05 12:38:15.828  6423  6423 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8acd03b
12-05 12:38:16.440  6423  6423 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@aea3e88
12-05 12:38:28.607  6423  6423 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{69b6e25 VFED..CL. .F....I. 0,0-0,0 #7f090431 app:id/query} is not served.
12-05 12:38:35.862  6423  6423 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@184598958 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@3d78397
12-05 12:38:36.918  6423  6423 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2eca476
12-05 12:38:41.175  6423  6423 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:38:41.175  6423  6423 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:38:41.367  6423  6423 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:38:41.367  6423  6423 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:38:41.381  6423  6423 W RecyclerView: No adapter attached; skipping layout
12-05 12:38:41.712  6423  6423 W RecyclerView: No adapter attached; skipping layout
12-05 12:38:46.122  6423  6423 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-05 12:38:51.331  6423  6423 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b7c6835
12-05 12:38:51.347  6423  6423 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 12:38:51.347  6423  6423 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:38:51.347  6423  6423 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:39:06.058  6423  6423 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8031006
12-05 12:39:06.445  6423  6455 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 12:39:06.792  6423  6423 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 12:39:06.850  6423  6423 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 12:39:06.850  6423  6423 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 12:39:06.863  6423  6423 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 12:39:06.864  6423  6423 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 12:39:07.987  6423  6464 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#52) as ready
12-05 12:39:07.988  6423  6464 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#53) as ready
12-05 12:39:08.216  6423  6423 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@722155a
12-05 12:39:25.050  6423  6423 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@71cc115
12-05 12:39:25.323  6423  6423 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 12:39:25.428  6423  6455 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 12:39:25.794  6423  6423 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 12:39:25.794  6423  6423 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 12:39:25.815  6423  6423 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 12:39:25.815  6423  6423 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 12:39:27.104  6423  6464 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#59) as ready
12-05 12:39:27.107  6423  6464 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#60) as ready
12-05 12:39:27.295  6423  6423 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@fcfc199
12-05 12:39:43.066  6423  6423 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@95001cf
12-05 12:39:43.358  6423  6423 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 12:39:43.475  6423  6455 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 12:39:43.911  6423  6423 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 12:39:43.911  6423  6423 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 12:39:43.924  6423  6423 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 12:39:43.924  6423  6423 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 12:39:45.084  6423  6464 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#64) as ready
12-05 12:39:45.086  6423  6464 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#65) as ready
12-05 12:39:45.558  6423  6423 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7c4d5e9
12-05 12:39:51.609  6423  6423 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 12:39:51.609  6423  6423 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 12:39:51.609  6423  6423 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 12:40:01.373  6423  6423 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@127716c
12-05 12:40:01.398  6423  6423 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 12:40:05.516  6423  6423 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 12:40:05.516  6423  6423 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 12:40:05.516  6423  6423 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 12:40:15.584  6423  6423 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@93d5556
12-05 12:40:15.591  6423  6423 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 12:40:27.138  6423  6423 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3a78f3f
12-05 12:40:30.566  6423  6423 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:40:30.566  6423  6423 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:40:30.753  6423  6423 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:40:30.753  6423  6423 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 12:40:40.878  6423  6423 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@685c90d
12-05 12:40:40.886  6423  6423 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 12:40:40.886  6423  6423 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 12:40:40.886  6423  6423 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
