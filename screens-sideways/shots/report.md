# Plenty Maps screen check

## Problems

None found.


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.9.0
- screen: sideways, 2400x1080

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
- settings: 5 rows
  - Search settings
  - Navigation
  - Voice instructions
  - Map look
  - Map buttons
  - Home, Not set
  - Work, Not set
  - OpenStreetMap account

## More screens (light)
- place page: opened
- directions: **button not found**
- download maps: opened
- layers: opened
- a saved list: opened

## More screens (dark)
- saved: opened
- menu: opened
- place page: opened
- directions: **button not found**
- download maps: opened
- layers: opened
- a saved list: opened

## Every button on the map

- Search Plenty Maps: changes the screen
- Map styles and layers: no visible change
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
MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:42:50.402   516   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +187ms
12-05 08:43:21.236   516   891 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:43:21.530   516   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +280ms
12-05 08:43:28.600   516   891 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:43:28.743   516   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +146ms
12-05 08:43:40.250   516   891 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:43:40.535   516   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +289ms
12-05 08:43:54.053   516  1091 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-05 08:44:43.086   516  1390 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:44:43.316   516   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity for user 0: +237ms
12-05 08:45:06.423   516  2458 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:45:06.617   516   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +189ms
12-05 08:45:11.416   516  1091 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:45:11.579   516   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +164ms
12-05 08:45:33.476   516  2074 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:45:33.746   516   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +290ms
12-05 08:45:54.804   516   813 I ActivityTaskManager: Add Task{8fc5d38 #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{2e3b3ce #11 type=standard A=10192:org.plentysoftware.maps}
12-05 08:45:54.854   516   813 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 08:45:55.117   516   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +321ms
12-05 08:45:55.154   516   813 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:45:55.222   516   886 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:45:55.394   516   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +239ms
12-05 08:46:10.161   516  2090 I ActivityTaskManager: Add Task{2e3b3ce #11 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{a8b1f15 #12 type=standard A=10192:org.plentysoftware.maps}
12-05 08:46:10.163   516  2090 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 08:46:10.446   516   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +307ms
12-05 08:46:10.449   516  2090 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:46:10.500   516  2103 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:46:10.661   516   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +210ms
12-05 08:46:25.985   516  2529 I ActivityTaskManager: Add Task{a8b1f15 #12 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{5adf71b #13 type=standard A=10192:org.plentysoftware.maps}
12-05 08:46:25.986   516  2529 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 08:46:26.350   516   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +366ms
12-05 08:46:26.367   516   587 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:46:26.427   516  2529 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:46:26.580   516   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +222ms
12-05 08:46:41.752   516  2089 I ActivityTaskManager: Add Task{5adf71b #13 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{5ac4bcb #14 type=standard A=10192:org.plentysoftware.maps}
12-05 08:46:41.754   516  2089 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 08:46:42.119   516   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +381ms
12-05 08:46:42.152   516  1387 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:46:42.226   516   531 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:46:42.384   516   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +228ms
12-05 08:47:13.034   516  1387 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:47:13.337   516   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +306ms
```
## App log (warnings and errors)
```
as already been disposed.
12-05 08:43:11.015  6320  6320 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:43:11.015  6320  6320 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:43:16.876  6320  6320 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:43:16.876  6320  6320 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:43:17.017  6320  6320 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:43:17.017  6320  6320 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:43:21.131  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@428dd21
12-05 08:43:21.226  6320  6320 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:43:21.226  6320  6320 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:43:21.400  6320  6320 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:43:21.400  6320  6320 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:43:28.665  6320  6320 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:43:28.665  6320  6320 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:43:33.093  6320  6320 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:43:33.093  6320  6320 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:43:33.098  6320  6320 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:43:33.098  6320  6320 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:43:33.308  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cb948c2
12-05 08:43:34.347  6320  6320 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:43:34.347  6320  6320 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:43:34.858  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@60dd899
12-05 08:43:40.393  6320  6320 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{21982c5 VFED..CL. .F....I. 0,0-0,0 #7f090432 app:id/query} is not served.
12-05 08:43:53.012  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@254921592 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@4690a74
12-05 08:43:54.102  6320  6320 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:43:54.102  6320  6320 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:43:54.902  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7c35696
12-05 08:44:30.087  6320  6320 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:44:30.087  6320  6320 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:44:38.635  6320  6320 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:44:38.635  6320  6320 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:44:38.747  6320  6320 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:44:38.747  6320  6320 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:44:42.991  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@747bfe0
12-05 08:44:43.073  6320  6320 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:44:43.073  6320  6320 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:44:49.941  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@37fdbd4
12-05 08:45:16.849  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@bc66ea1
12-05 08:45:19.568  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@370cd67
12-05 08:45:19.893  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@fd7e1a6
12-05 08:45:21.219  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a2b680
12-05 08:45:21.573  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ed07f6a
12-05 08:45:33.628  6320  6320 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{f89b81b VFED..CL. .F....I. 0,0-0,0 #7f090432 app:id/query} is not served.
12-05 08:45:40.560  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@254921592 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@9e2b280
12-05 08:45:41.530  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2e14fe7
12-05 08:45:44.402  6320  6320 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 08:45:44.403  6320  6320 W FrameTracker: Missed SF frame:PREDICTION_ERROR, 57656, 0, CUJ=J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 08:45:50.843  6320  6320 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-05 08:45:55.211  6320  6320 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 08:45:55.211  6320  6320 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 08:45:55.219  6320  6320 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 08:45:55.219  6320  6320 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 08:45:55.291  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a3b97a0
12-05 08:45:55.492  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a79ee2
12-05 08:46:10.369  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1e6bef3
12-05 08:46:10.486  6320  6320 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 08:46:10.486  6320  6320 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 08:46:10.497  6320  6320 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 08:46:10.497  6320  6320 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 08:46:10.746  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@920fabb
12-05 08:46:26.416  6320  6320 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 08:46:26.416  6320  6320 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 08:46:26.423  6320  6320 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 08:46:26.423  6320  6320 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 08:46:26.492  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1d7b61a
12-05 08:46:26.674  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8f3cbb4
12-05 08:46:42.154  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d0761a0
12-05 08:46:42.214  6320  6320 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 08:46:42.214  6320  6320 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 08:46:42.221  6320  6320 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 08:46:42.221  6320  6320 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 08:46:42.456  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6fb1a0a
12-05 08:46:48.668  6320  6320 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 08:46:48.668  6320  6320 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 08:46:48.669  6320  6320 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 08:46:56.973  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@324cc62
12-05 08:46:56.984  6320  6320 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 08:47:01.022  6320  6320 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 08:47:01.022  6320  6320 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 08:47:01.026  6320  6320 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 08:47:09.091  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@48e7c7a
12-05 08:47:09.109  6320  6320 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 08:47:20.279  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cb76b50
12-05 08:47:23.829  6320  6320 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:47:23.829  6320  6320 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:47:23.940  6320  6320 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:47:23.940  6320  6320 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:47:32.450  6320  6320 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4aa8ed6
12-05 08:47:32.490  6320  6320 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 08:47:32.492  6320  6320 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:47:32.492  6320  6320 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
