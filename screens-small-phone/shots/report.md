# Plenty Maps screen check

## Problems

None found.


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.9.0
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
  - Language and region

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

12-05 08:54:13.565   524   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity for user 0: +479ms
12-05 08:54:40.825   524  2174 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:54:41.442   524   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +600ms
12-05 08:54:45.825   524  2174 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:54:45.948   524   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +119ms
12-05 08:55:15.389   524  2158 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:55:15.644   524   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +256ms
12-05 08:55:45.216   524  2486 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:55:45.691   524   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +476ms
12-05 08:55:52.297   524  2486 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:55:52.409   524   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +116ms
12-05 08:56:04.061   524   539 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:56:04.216   524   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +151ms
12-05 08:56:17.073   524  2173 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-05 08:57:05.049   524   919 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:57:05.382   524   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity for user 0: +325ms
12-05 08:57:31.770   524  1201 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:57:32.067   524   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +255ms
12-05 08:57:36.757   524  1400 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:57:36.895   524   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +140ms
12-05 08:57:58.572   524   539 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:57:58.855   524   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +283ms
12-05 08:58:31.208   524   923 I ActivityTaskManager: Add Task{e391ed3 #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{d9e800c #11 type=standard A=10192:org.plentysoftware.maps}
12-05 08:58:31.272   524   923 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 08:58:31.799   524   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +646ms
12-05 08:58:31.821   524  2202 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:58:31.972   524   920 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:58:32.113   524   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +280ms
12-05 08:58:46.517   524  2486 I ActivityTaskManager: Add Task{d9e800c #11 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{870b1ce #12 type=standard A=10192:org.plentysoftware.maps}
12-05 08:58:46.518   524  2486 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 08:58:46.828   524   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +387ms
12-05 08:58:46.868   524   905 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:58:47.097   524   905 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:58:47.343   524   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +492ms
12-05 08:59:02.166   524  2174 I ActivityTaskManager: Add Task{870b1ce #12 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{9dffb89 #13 type=standard A=10192:org.plentysoftware.maps}
12-05 08:59:02.169   524  2174 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 08:59:02.683   524   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +553ms
12-05 08:59:02.683   524   919 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:59:02.810   524  2202 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:59:03.018   524   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +198ms
12-05 08:59:32.996   524   905 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 08:59:33.208   524   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +173ms
```
## App log (warnings and errors)
```
nableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:55:45.429  6413  6413 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:55:45.429  6413  6413 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:55:52.354  6413  6413 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:55:52.354  6413  6413 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:55:56.579  6413  6413 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:55:56.579  6413  6413 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:55:56.588  6413  6413 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:55:56.588  6413  6413 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:55:56.781  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5927601
12-05 08:55:57.830  6413  6413 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:55:57.830  6413  6413 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:55:58.197  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a49ea1e
12-05 08:56:04.143  6413  6413 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{9fc8fa5 VFED..CL. .F....I. 0,0-0,0 #7f090432 app:id/query} is not served.
12-05 08:56:15.101  6413  6413 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 08:56:16.002  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@50983778 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@a22fa7a
12-05 08:56:17.089  6413  6413 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:56:17.089  6413  6413 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:56:17.608  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c5f491
12-05 08:56:51.720  6413  6413 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:56:51.720  6413  6413 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:57:00.470  6413  6413 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:57:00.470  6413  6413 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:57:00.624  6413  6413 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:57:00.624  6413  6413 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:57:04.904  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@56d9e65
12-05 08:57:05.034  6413  6413 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:57:05.034  6413  6413 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:57:11.401  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@8e59e89
12-05 08:57:17.066  6413  6413 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:57:17.066  6413  6413 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:57:17.128  6413  6413 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:57:17.128  6413  6413 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:57:17.266  6413  6413 W RecyclerView: No adapter attached; skipping layout
12-05 08:57:17.541  6413  6413 W RecyclerView: No adapter attached; skipping layout
12-05 08:57:25.731  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@33fb9a8
12-05 08:57:25.856  6413  6413 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 08:57:25.857  6413  6413 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:57:25.857  6413  6413 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:57:41.930  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@bbe662d
12-05 08:57:44.982  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@711c2f5
12-05 08:57:45.212  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@51bfb10
12-05 08:57:46.157  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c9bb4f2
12-05 08:57:46.341  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2eb7721
12-05 08:57:58.685  6413  6413 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{92c2a83 VFED..CL. .F....I. 0,0-0,0 #7f090432 app:id/query} is not served.
12-05 08:58:05.370  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@50983778 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@dc42461
12-05 08:58:06.319  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a9e8acf
12-05 08:58:10.335  6413  6413 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:58:10.335  6413  6413 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:58:10.389  6413  6413 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:58:10.389  6413  6413 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:58:10.406  6413  6413 W RecyclerView: No adapter attached; skipping layout
12-05 08:58:10.454  6413  6413 W RecyclerView: No adapter attached; skipping layout
12-05 08:58:18.358  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@842b3c7
12-05 08:58:18.373  6413  6413 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 08:58:18.374  6413  6413 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:58:18.374  6413  6413 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:58:31.719  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2957ce8
12-05 08:58:31.955  6413  6413 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 08:58:31.955  6413  6413 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 08:58:31.966  6413  6413 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 08:58:31.966  6413  6413 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 08:58:32.227  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@79cbfed
12-05 08:58:47.078  6413  6413 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 08:58:47.078  6413  6413 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 08:58:47.092  6413  6413 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 08:58:47.092  6413  6413 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 08:58:47.204  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5ecf254
12-05 08:58:47.440  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b0b871e
12-05 08:59:02.579  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1a7d5aa
12-05 08:59:02.787  6413  6413 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 08:59:02.787  6413  6413 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 08:59:02.804  6413  6413 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 08:59:02.804  6413  6413 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 08:59:03.119  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@892fa92
12-05 08:59:09.214  6413  6413 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 08:59:09.215  6413  6413 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 08:59:09.215  6413  6413 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 08:59:17.343  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@790c92e
12-05 08:59:17.399  6413  6413 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 08:59:21.420  6413  6413 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 08:59:21.421  6413  6413 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 08:59:21.422  6413  6413 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 08:59:29.132  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4a986ab
12-05 08:59:29.159  6413  6413 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 08:59:39.871  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3876ce
12-05 08:59:43.436  6413  6413 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:59:43.436  6413  6413 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:59:43.519  6413  6413 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:59:43.519  6413  6413 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 08:59:51.302  6413  6413 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@df6e8c4
12-05 08:59:51.356  6413  6413 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 08:59:51.357  6413  6413 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 08:59:51.357  6413  6413 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
