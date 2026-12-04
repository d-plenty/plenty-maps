# Plenty Maps screen check

## Problems

None found.


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.9.0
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
  - Your data

## More screens (light)
- place page: opened
- directions: opened
- route options: opened
- download maps: opened
- layers: opened
- a saved list: opened

## More screens (dark)
- saved: opened
- menu: opened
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
ISIBLE_WINDOW) result code=0
12-04 09:02:37.525   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +961ms
12-04 09:02:41.616   520  2068 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:02:41.818   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +203ms
12-04 09:03:18.055   520   923 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:03:18.575   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +528ms
12-04 09:03:54.942   520   822 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:03:55.569   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +636ms
12-04 09:04:02.730   520   923 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:04:02.995   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +269ms
12-04 09:04:15.244   520  2483 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:04:15.774   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +513ms
12-04 09:04:30.067   520  1885 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-04 09:05:26.858   520   923 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:05:27.286   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity for user 0: +402ms
12-04 09:05:47.733   520  2478 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:05:48.249   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity for user 0: +641ms
12-04 09:06:20.954   520   754 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:06:21.488   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +514ms
12-04 09:06:25.995   520  2485 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:06:26.227   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +210ms
12-04 09:06:49.587   520   533 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:06:50.125   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +550ms
12-04 09:07:34.370   520   822 I ActivityTaskManager: Add Task{cf0ff16 #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{4011fc0 #11 type=standard A=10192:org.plentysoftware.maps}
12-04 09:07:34.372   520   822 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-04 09:07:35.380   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +1s91ms
12-04 09:07:35.532   520  2489 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:07:35.876   520  2483 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:07:36.152   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +605ms
12-04 09:07:55.236   520  3037 I ActivityTaskManager: Add Task{4011fc0 #11 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{beff85b #12 type=standard A=10192:org.plentysoftware.maps}
12-04 09:07:55.237   520  3037 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-04 09:07:56.195   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +1s19ms
12-04 09:07:56.254   520  2489 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:07:56.372   520   822 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:07:56.917   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +661ms
12-04 09:08:16.926   520  1762 I ActivityTaskManager: Add Task{beff85b #12 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{7c832f4 #13 type=standard A=10192:org.plentysoftware.maps}
12-04 09:08:16.952   520  1762 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-04 09:08:17.677   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +775ms
12-04 09:08:17.795   520  1885 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:08:18.006   520  1726 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:08:18.453   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +700ms
12-04 09:08:57.349   520   909 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:08:57.758   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +411ms
```
## App log (warnings and errors)
```
ication manifest.
12-04 09:04:07.592  5976  5976 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:04:07.592  5976  5976 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:04:07.993  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5158737
12-04 09:04:08.844  5976  5976 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:04:08.844  5976  5976 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:04:09.397  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a4718ac
12-04 09:04:15.432  5976  5976 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{4a1171f VFED..CL. .F....I. 0,0-0,0 #7f090432 app:id/query} is not served.
12-04 09:04:26.857  5976  5976 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-04 09:04:29.053  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@122091457 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@2897fa5
12-04 09:04:30.127  5976  5976 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:04:30.127  5976  5976 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:04:31.256  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2c4f42b
12-04 09:05:14.545  5976  5976 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:05:14.545  5976  5976 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:05:15.130  5976  5976 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:05:15.130  5976  5976 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:05:33.154  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@701b824
12-04 09:05:36.574  5976  5976 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:05:36.574  5976  5976 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:05:43.012  5976  5976 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:05:43.012  5976  5976 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:05:43.099  5976  5976 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:05:43.099  5976  5976 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:05:47.448  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@bfc7278
12-04 09:05:47.580  5976  5976 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:05:47.580  5976  5976 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:05:55.067  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@ec9d3e
12-04 09:06:00.480  5976  5976 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:06:00.480  5976  5976 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:06:00.666  5976  5976 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:06:00.666  5976  5976 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:06:00.767  5976  5976 W RecyclerView: No adapter attached; skipping layout
12-04 09:06:01.312  5976  5976 W RecyclerView: No adapter attached; skipping layout
12-04 09:06:14.735  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e14f787
12-04 09:06:14.841  5976  5976 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-04 09:06:14.842  5976  5976 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:06:14.842  5976  5976 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:06:31.661  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4d8c70c
12-04 09:06:34.302  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ca136b1
12-04 09:06:34.808  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e7bdc63
12-04 09:06:36.223  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e878cbb
12-04 09:06:36.941  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@63099fc
12-04 09:06:49.914  5976  5976 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{68dd274 VFED..CL. .F....I. 0,0-0,0 #7f090432 app:id/query} is not served.
12-04 09:06:57.082  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@122091457 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@ae5349a
12-04 09:06:58.395  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@29e9e09
12-04 09:07:02.594  5976  5976 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:07:02.594  5976  5976 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:07:02.748  5976  5976 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:07:02.748  5976  5976 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:07:02.874  5976  5976 W RecyclerView: No adapter attached; skipping layout
12-04 09:07:03.045  5976  5976 W RecyclerView: No adapter attached; skipping layout
12-04 09:07:07.358  5976  5976 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-04 09:07:15.511  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7f9abbe
12-04 09:07:15.591  5976  5976 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-04 09:07:15.592  5976  5976 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:07:15.592  5976  5976 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:07:35.627  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f8ce38d
12-04 09:07:35.847  5976  5976 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-04 09:07:35.847  5976  5976 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-04 09:07:35.869  5976  5976 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-04 09:07:35.869  5976  5976 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-04 09:07:36.412  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8d7baa1
12-04 09:07:56.338  5976  5976 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-04 09:07:56.341  5976  5976 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-04 09:07:56.366  5976  5976 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-04 09:07:56.367  5976  5976 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-04 09:07:56.576  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b7a5b46
12-04 09:07:57.096  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@acc386
12-04 09:08:17.966  5976  5976 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-04 09:08:17.966  5976  5976 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-04 09:08:17.994  5976  5976 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-04 09:08:18.001  5976  5976 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-04 09:08:18.165  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4587648
12-04 09:08:18.512  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@56c6d72
12-04 09:08:24.742  5976  5976 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-04 09:08:24.742  5976  5976 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-04 09:08:24.749  5976  5976 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-04 09:08:36.796  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ae8da6c
12-04 09:08:36.808  5976  5976 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-04 09:08:41.351  5976  5976 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-04 09:08:41.357  5976  5976 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-04 09:08:41.358  5976  5976 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-04 09:08:53.080  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8947656
12-04 09:08:53.087  5976  5976 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-04 09:09:05.278  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@714490c
12-04 09:09:09.478  5976  5976 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:09:09.478  5976  5976 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:09:09.613  5976  5976 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:09:09.613  5976  5976 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:09:22.114  5976  5976 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@30dcf72
12-04 09:09:22.148  5976  5976 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-04 09:09:22.149  5976  5976 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:09:22.149  5976  5976 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
