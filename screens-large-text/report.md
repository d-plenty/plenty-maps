# Plenty Maps screen check

## Problems

- Search (light): no “Contact's address” before typing
- Search (dark): no “Contact's address” before typing


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.10.0
- screen: large-text, 1080x2400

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
  - Plenty Connect
  - Sharing lists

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
  - Accessibility
  - Language and region
  - Notification settings (opens com.android.settings)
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
lentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:15:48.388   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +346ms
12-05 14:15:53.116   523  2443 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:15:53.335   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +205ms
12-05 14:16:29.985   523  1106 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:16:30.463   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +475ms
12-05 14:17:07.851   523  1736 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:17:08.301   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +448ms
12-05 14:17:15.600   523  2443 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:17:15.873   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +274ms
12-05 14:17:28.450   523  2417 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:17:29.003   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +560ms
12-05 14:17:45.516   523   537 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-05 14:19:39.856   523  2049 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:19:40.258   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity for user 0: +408ms
12-05 14:20:01.640   523  2442 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:20:02.354   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity for user 0: +774ms
12-05 14:20:32.605   523  1242 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:20:33.149   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +530ms
12-05 14:20:37.631   523  1242 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:20:37.824   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +194ms
12-05 14:21:01.794   523  1242 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:21:02.402   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +662ms
12-05 14:21:48.579   523  2444 I ActivityTaskManager: Add Task{e6d940e #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{e2e0d5 #14 type=standard A=10192:org.plentysoftware.maps}
12-05 14:21:48.583   523  2444 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 14:21:49.794   523  2205 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:21:50.162   523   824 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:21:50.532   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s975ms
12-05 14:22:10.455   523  2198 I ActivityTaskManager: Add Task{e2e0d5 #14 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{d18e515 #15 type=standard A=10192:org.plentysoftware.maps}
12-05 14:22:10.467   523  2198 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 14:22:11.345   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +930ms
12-05 14:22:11.364   523  2444 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:22:11.489   523  2444 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:22:11.814   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +428ms
12-05 14:22:32.584   523  2190 I ActivityTaskManager: Add Task{d18e515 #15 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{f0802bd #16 type=standard A=10192:org.plentysoftware.maps}
12-05 14:22:32.590   523  2190 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 14:22:33.690   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +1s147ms
12-05 14:22:33.703   523   824 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:22:33.809   523  1763 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:22:34.986   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s288ms
12-05 14:23:18.990   523  2442 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:23:20.240   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s233ms
```
## App log (warnings and errors)
```
1.039  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d23ec0e
12-05 14:17:21.781  5888  5888 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:17:21.781  5888  5888 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:17:22.476  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@29dc480
12-05 14:17:28.733  5888  5888 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{c2b067d VFED..CL. .F....I. 0,0-0,0 #7f090431 app:id/query} is not served.
12-05 14:17:44.456  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@98342654 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@9f552b6
12-05 14:17:45.574  5888  5888 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:17:45.574  5888  5888 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:17:46.732  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ec8c6e9
12-05 14:19:27.540  5888  5888 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:19:27.540  5888  5888 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:19:27.980  5888  5888 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:19:27.980  5888  5888 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:19:46.190  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1a565b1
12-05 14:19:49.643  5888  5888 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:19:49.643  5888  5888 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:19:56.264  5888  5888 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:19:56.264  5888  5888 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:19:56.420  5888  5888 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:19:56.420  5888  5888 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:20:01.445  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8488e79
12-05 14:20:01.554  5888  5888 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:20:01.554  5888  5888 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:20:09.086  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@38b8b22
12-05 14:20:15.037  5888  5888 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:20:15.037  5888  5888 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:20:15.154  5888  5888 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:20:15.154  5888  5888 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:20:15.181  5888  5888 W RecyclerView: No adapter attached; skipping layout
12-05 14:20:15.789  5888  5888 W RecyclerView: No adapter attached; skipping layout
12-05 14:20:25.653  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f1a16b8
12-05 14:20:25.675  5888  5888 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 14:20:25.675  5888  5888 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:20:25.675  5888  5888 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:20:43.348  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e24831b
12-05 14:20:43.686  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@dcb0d83
12-05 14:20:46.403  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2b0045b
12-05 14:20:47.797  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@90c5cbb
12-05 14:20:48.465  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ab6741d
12-05 14:21:02.019  5888  5888 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{81a61c5 VFED..CL. .F....I. 0,0-0,0 #7f090431 app:id/query} is not served.
12-05 14:21:10.288  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@98342654 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@ffce574
12-05 14:21:11.587  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2fb6917
12-05 14:21:15.713  5888  5888 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:21:15.713  5888  5888 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:21:15.969  5888  5888 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:21:15.969  5888  5888 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:21:16.023  5888  5888 W RecyclerView: No adapter attached; skipping layout
12-05 14:21:16.534  5888  5888 W RecyclerView: No adapter attached; skipping layout
12-05 14:21:29.931  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ee1ebde
12-05 14:21:29.992  5888  5888 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 14:21:29.998  5888  5888 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:21:29.998  5888  5888 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:21:49.588  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ced60a2
12-05 14:21:50.058  5888  5888 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 14:21:50.058  5888  5888 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 14:21:50.119  5888  5888 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 14:21:50.119  5888  5888 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 14:21:50.765  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3774f22
12-05 14:22:11.036  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@134c79f
12-05 14:22:11.463  5888  5888 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 14:22:11.463  5888  5888 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 14:22:11.483  5888  5888 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 14:22:11.483  5888  5888 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 14:22:12.379  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1f7b22e
12-05 14:22:32.687  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a4c23fe
12-05 14:22:33.181  5888  5888 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 14:22:33.265  5888  5923 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 14:22:33.782  5888  5888 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 14:22:33.782  5888  5888 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 14:22:33.804  5888  5888 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 14:22:33.804  5888  5888 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 14:22:34.977  5888  5929 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#58) as ready
12-05 14:22:34.978  5888  5929 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#59) as ready
12-05 14:22:35.754  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1b01af2
12-05 14:22:44.531  5888  5888 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 14:22:44.533  5888  5888 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 14:22:44.543  5888  5888 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 14:22:57.001  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@bfd378e
12-05 14:22:57.009  5888  5888 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 14:23:02.014  5888  5888 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 14:23:02.014  5888  5888 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 14:23:02.014  5888  5888 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 14:23:14.532  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@adf5881
12-05 14:23:14.551  5888  5888 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 14:23:26.983  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@673125c
12-05 14:23:30.861  5888  5888 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:23:30.861  5888  5888 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:23:30.998  5888  5888 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:23:30.998  5888  5888 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:23:43.937  5888  5888 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ed7cd92
12-05 14:23:43.949  5888  5888 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 14:23:43.956  5888  5888 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:23:43.956  5888  5888 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
