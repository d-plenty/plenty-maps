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
TIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:05:58.866   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +290ms
12-04 09:06:30.351   518  2400 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:06:30.531   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +180ms
12-04 09:06:37.931   518  2437 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:06:38.114   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +174ms
12-04 09:06:49.968   518  2990 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:06:50.433   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +524ms
12-04 09:07:04.236   518  2168 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-04 09:07:54.594   518  2640 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:07:54.941   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity for user 0: +349ms
12-04 09:08:18.896   518  2640 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:08:19.194   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +312ms
12-04 09:08:23.899   518  2151 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:08:24.069   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +163ms
12-04 09:08:46.257   518  2168 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:08:46.517   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +243ms
12-04 09:09:08.953   518  2168 I ActivityTaskManager: Add Task{7712952 #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{ff33a17 #11 type=standard A=10192:org.plentysoftware.maps}
12-04 09:09:08.956   518  2168 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-04 09:09:09.572   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +696ms
12-04 09:09:09.581   518  2437 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:09:09.692   518  2437 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:09:10.855   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s164ms
12-04 09:09:26.183   518  2635 I ActivityTaskManager: Add Task{ff33a17 #11 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{b98a151 #12 type=standard A=10192:org.plentysoftware.maps}
12-04 09:09:26.187   518  2635 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-04 09:09:26.464   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +308ms
12-04 09:09:26.509   518  2155 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:09:26.593   518  2170 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:09:26.743   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +235ms
12-04 09:09:42.572   518  2635 I ActivityTaskManager: Add Task{b98a151 #12 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{c4665e4 #13 type=standard A=10192:org.plentysoftware.maps}
12-04 09:09:42.575   518  2635 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-04 09:09:42.863   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +313ms
12-04 09:09:42.864   518   591 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:09:43.136   518  2155 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:09:43.382   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +251ms
12-04 09:09:59.201   518  2155 I ActivityTaskManager: Add Task{c4665e4 #13 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{e60e21f #14 type=standard A=10192:org.plentysoftware.maps}
12-04 09:09:59.207   518  2155 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-04 09:09:59.488   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +293ms
12-04 09:09:59.531   518  2151 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:09:59.616   518  2168 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:09:59.822   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +287ms
12-04 09:10:32.148   518  2155 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:10:33.136   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s35ms
```
## App log (warnings and errors)
```
ion manifest.
12-04 09:06:25.712  5991  5991 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:06:25.712  5991  5991 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:06:25.882  5991  5991 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:06:25.882  5991  5991 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:06:30.294  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@33817d8
12-04 09:06:30.348  5991  5991 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:06:30.348  5991  5991 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:06:30.422  5991  5991 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:06:30.422  5991  5991 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:06:38.029  5991  5991 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:06:38.029  5991  5991 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:06:42.561  5991  5991 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:06:42.561  5991  5991 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:06:42.566  5991  5991 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:06:42.566  5991  5991 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:06:42.822  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b50a2da
12-04 09:06:43.825  5991  5991 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:06:43.825  5991  5991 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:06:44.281  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d04f9d0
12-04 09:06:50.281  5991  5991 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{31a710b VFED..CL. .F....I. 0,0-0,0 #7f090432 app:id/query} is not served.
12-04 09:07:03.197  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@144129158 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@10614d2
12-04 09:07:04.304  5991  5991 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:07:04.304  5991  5991 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:07:05.156  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@dbfd4c4
12-04 09:07:41.290  5991  5991 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:07:41.290  5991  5991 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:07:50.165  5991  5991 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:07:50.165  5991  5991 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:07:50.345  5991  5991 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:07:50.345  5991  5991 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:07:54.524  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@46c80cc
12-04 09:07:54.585  5991  5991 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:07:54.585  5991  5991 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:08:01.778  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@b067283
12-04 09:08:29.503  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f16ac7b
12-04 09:08:31.357  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@be3fa37
12-04 09:08:32.543  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@fdca0f9
12-04 09:08:33.923  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@bfb6521
12-04 09:08:34.378  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ed98a0f
12-04 09:08:46.350  5991  5991 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{2900d67 VFED..CL. .F....I. 0,0-0,0 #7f090432 app:id/query} is not served.
12-04 09:08:53.702  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@144129158 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@fcc9965
12-04 09:08:54.803  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@caf48f3
12-04 09:08:57.283  5991  5991 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-04 09:09:09.225  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ab7fa73
12-04 09:09:09.287  5991  6028 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-04 09:09:09.563  5991  5991 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-04 09:09:09.677  5991  5991 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-04 09:09:09.677  5991  5991 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-04 09:09:09.687  5991  5991 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-04 09:09:09.687  5991  5991 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-04 09:09:10.851  5991  6034 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#53) as ready
12-04 09:09:10.853  5991  6034 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#54) as ready
12-04 09:09:11.158  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@771d310
12-04 09:09:26.534  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e08ac1d
12-04 09:09:26.580  5991  5991 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-04 09:09:26.580  5991  5991 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-04 09:09:26.590  5991  5991 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-04 09:09:26.590  5991  5991 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-04 09:09:26.905  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a1a311f
12-04 09:09:43.119  5991  5991 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-04 09:09:43.119  5991  5991 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-04 09:09:43.129  5991  5991 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-04 09:09:43.130  5991  5991 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-04 09:09:43.247  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ca9eab5
12-04 09:09:43.252  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f2b6f7
12-04 09:09:59.424  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a76a14e
12-04 09:09:59.603  5991  5991 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-04 09:09:59.603  5991  5991 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-04 09:09:59.613  5991  5991 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-04 09:09:59.613  5991  5991 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-04 09:09:59.925  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@42e20d5
12-04 09:10:06.742  5991  5991 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-04 09:10:06.745  5991  5991 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-04 09:10:06.745  5991  5991 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-04 09:10:15.007  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5164b48
12-04 09:10:15.032  5991  5991 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-04 09:10:19.268  5991  5991 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-04 09:10:19.269  5991  5991 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-04 09:10:19.269  5991  5991 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-04 09:10:28.110  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6ca5c52
12-04 09:10:28.116  5991  5991 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-04 09:10:39.885  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9c5f201
12-04 09:10:43.332  5991  5991 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:10:43.332  5991  5991 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:10:43.505  5991  5991 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:10:43.505  5991  5991 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:10:52.684  5991  5991 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@832c5cf
12-04 09:10:52.697  5991  5991 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-04 09:10:52.698  5991  5991 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:10:52.698  5991  5991 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
