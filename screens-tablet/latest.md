# screens-tablet: success

- commit: 7aa59986de7e38dd9ebe9d51863136e8b6436fef
- ref: round/0.10.0
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47544442825
- time: 2026-12-05T17:48:11Z

## Errors
```
```
## End of the log
```
12-05 17:45:28.343   523  2095 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 17:45:28.837   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +501ms
12-05 17:46:09.716   523  2234 I ActivityTaskManager: Add Task{dceb5eb #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{a7e0f57 #15 type=standard A=10192:org.plentysoftware.maps}
12-05 17:46:09.732   523  2234 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 17:46:10.573   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +874ms
12-05 17:46:10.601   523   909 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 17:46:10.872   523  1884 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 17:46:11.303   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +696ms
12-05 17:46:30.085   523  1797 I ActivityTaskManager: Add Task{a7e0f57 #15 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{f9284fb #16 type=standard A=10192:org.plentysoftware.maps}
12-05 17:46:30.086   523  1797 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 17:46:31.266   523  2345 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 17:46:31.286   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +1s196ms
12-05 17:46:31.374   523   538 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 17:46:32.606   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s338ms
12-05 17:46:54.010   523   599 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 17:46:55.091   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +1s99ms
12-05 17:46:55.101   523  2345 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 17:46:55.210   523  2300 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 17:46:56.366   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s265ms
12-05 17:47:37.392   523  2345 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 17:47:38.608   523   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s158ms
```
## App log (warnings and errors)
```
43:02.390  6011  6011 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 17:43:07.302  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@116050701 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@e8c34e1
12-05 17:43:08.399  6011  6011 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 17:43:08.399  6011  6011 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 17:43:09.363  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8789380
12-05 17:43:53.880  6011  6011 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 17:43:53.880  6011  6011 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 17:43:54.165  6011  6011 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 17:43:54.165  6011  6011 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 17:44:12.264  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@170cb05
12-05 17:44:15.772  6011  6011 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 17:44:15.772  6011  6011 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 17:44:22.562  6011  6011 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 17:44:22.562  6011  6011 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 17:44:22.799  6011  6011 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 17:44:22.799  6011  6011 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 17:44:27.248  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f8add38
12-05 17:44:27.263  6011  6011 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 17:44:27.263  6011  6011 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 17:44:34.945  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@9f8954e
12-05 17:44:40.322  6011  6011 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 17:44:40.322  6011  6011 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 17:44:40.533  6011  6011 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 17:44:40.533  6011  6011 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 17:44:40.691  6011  6011 W RecyclerView: No adapter attached; skipping layout
12-05 17:44:41.175  6011  6011 W RecyclerView: No adapter attached; skipping layout
12-05 17:44:53.032  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7036e81
12-05 17:44:53.047  6011  6011 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 17:44:53.048  6011  6011 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 17:44:53.048  6011  6011 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 17:45:10.383  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c1a0d49
12-05 17:45:13.410  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@173889
12-05 17:45:13.805  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4145b29
12-05 17:45:14.263  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1fdf1e1
12-05 17:45:14.819  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3052a85
12-05 17:45:28.514  6011  6011 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{690d33b VFED..CL. .F....I. 0,0-0,0 #7f090431 app:id/query} is not served.
12-05 17:45:36.252  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@116050701 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@db4227d
12-05 17:45:37.412  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cbef634
12-05 17:45:39.948  6011  6011 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 17:45:41.685  6011  6011 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 17:45:41.685  6011  6011 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 17:45:41.840  6011  6011 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 17:45:41.840  6011  6011 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 17:45:41.896  6011  6011 W RecyclerView: No adapter attached; skipping layout
12-05 17:45:42.500  6011  6011 W RecyclerView: No adapter attached; skipping layout
12-05 17:45:53.470  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@21847ec
12-05 17:45:53.567  6011  6011 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 17:45:53.569  6011  6011 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 17:45:53.569  6011  6011 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 17:46:10.452  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@66d051f
12-05 17:46:10.798  6011  6011 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 17:46:10.800  6011  6011 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 17:46:10.856  6011  6011 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 17:46:10.856  6011  6011 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 17:46:11.616  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f6311fc
12-05 17:46:30.703  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@20446b4
12-05 17:46:30.920  6011  6049 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 17:46:31.259  6011  6011 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 17:46:31.344  6011  6011 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 17:46:31.344  6011  6011 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 17:46:31.371  6011  6011 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 17:46:31.371  6011  6011 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 17:46:32.601  6011  6066 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#61) as ready
12-05 17:46:32.602  6011  6066 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#62) as ready
12-05 17:46:32.780  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8753048
12-05 17:46:53.899  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@13fa97b
12-05 17:46:54.594  6011  6011 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 17:46:54.716  6011  6049 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 17:46:55.175  6011  6011 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 17:46:55.176  6011  6011 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 17:46:55.207  6011  6011 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 17:46:55.207  6011  6011 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 17:46:56.360  6011  6066 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#66) as ready
12-05 17:46:56.361  6011  6066 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#67) as ready
12-05 17:46:57.259  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e39c2ec
12-05 17:47:05.898  6011  6011 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 17:47:05.898  6011  6011 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 17:47:05.898  6011  6011 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 17:47:17.110  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cb512cb
12-05 17:47:17.127  6011  6011 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 17:47:21.459  6011  6011 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 17:47:21.459  6011  6011 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 17:47:21.459  6011  6011 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 17:47:33.150  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b12d2bd
12-05 17:47:33.170  6011  6011 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 17:47:45.563  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7eea13a
12-05 17:47:49.329  6011  6011 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 17:47:49.329  6011  6011 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 17:47:49.545  6011  6011 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 17:47:49.545  6011  6011 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 17:48:01.310  6011  6011 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1f9ebde
12-05 17:48:01.365  6011  6011 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 17:48:01.369  6011  6011 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 17:48:01.369  6011  6011 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
