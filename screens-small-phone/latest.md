# screens-small-phone: success

- commit: c58ae211b4de240f1618021884cf76c7818837f0
- ref: main
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47297852756
- time: 2026-12-04T09:06:56Z

## Errors
```
```
## End of the log
```
12-04 09:05:20.970   521   536 I ActivityTaskManager: Add Task{29addef #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{ec1e5bd #11 type=standard A=10192:org.plentysoftware.maps}
12-04 09:05:20.970   521   536 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-04 09:05:21.530   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +612ms
12-04 09:05:21.573   521  1724 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:05:21.691   521  2440 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:05:21.814   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +258ms
12-04 09:05:37.656   521  2440 I ActivityTaskManager: Add Task{ec1e5bd #11 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{add4ab1 #12 type=standard A=10192:org.plentysoftware.maps}
12-04 09:05:37.658   521  2440 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-04 09:05:38.373   521  2397 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:05:38.390   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +717ms
12-04 09:05:38.444   521  2283 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:05:39.602   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s229ms
12-04 09:05:55.127   521  1104 I ActivityTaskManager: Add Task{add4ab1 #12 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{d888165 #13 type=standard A=10192:org.plentysoftware.maps}
12-04 09:05:55.156   521  1104 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-04 09:05:55.847   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +781ms
12-04 09:05:55.855   521  2398 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:05:55.928   521  2398 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:05:57.133   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s276ms
12-04 09:06:27.727   521  2392 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 09:06:28.601   521   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +877ms
```
## App log (warnings and errors)
```
Callback@61413650 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@2b25cde
12-04 09:02:41.075  6030  6030 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:02:41.075  6030  6030 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:02:41.565  6030  6030 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8e002c0
12-04 09:02:50.271  6030  6030 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-04 09:03:21.421  6030  6030 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:03:21.421  6030  6030 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:03:21.835  6030  6030 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:03:21.835  6030  6030 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:03:38.000  6030  6030 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@31185b9
12-04 09:03:41.313  6030  6030 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:03:41.313  6030  6030 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:03:47.463  6030  6030 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:03:47.463  6030  6030 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:03:47.549  6030  6030 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:03:47.549  6030  6030 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:03:52.048  6030  6030 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5fafeb2
12-04 09:03:52.068  6030  6030 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:03:52.068  6030  6030 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:03:58.709  6030  6030 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@aa7c36f
12-04 09:04:04.359  6030  6030 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:04:04.359  6030  6030 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:04:04.409  6030  6030 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:04:04.409  6030  6030 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:04:04.424  6030  6030 W RecyclerView: No adapter attached; skipping layout
12-04 09:04:04.630  6030  6030 W RecyclerView: No adapter attached; skipping layout
12-04 09:04:13.560  6030  6030 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ea016bd
12-04 09:04:13.568  6030  6030 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-04 09:04:13.568  6030  6030 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:04:13.568  6030  6030 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:04:29.597  6030  6030 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f95459d
12-04 09:04:32.668  6030  6030 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@dbcdc0
12-04 09:04:32.897  6030  6030 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@aea1479
12-04 09:04:33.408  6030  6030 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@95932ab
12-04 09:04:33.985  6030  6030 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d36373b
12-04 09:04:46.509  6030  6030 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{f516cfe VFED..CL. .F....I. 0,0-0,0 #7f090432 app:id/query} is not served.
12-04 09:04:53.338  6030  6030 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@61413650 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@75c9a1d
12-04 09:04:54.183  6030  6030 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6809aba
12-04 09:04:57.350  6030  6030 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-04 09:04:58.514  6030  6030 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:04:58.514  6030  6030 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:04:58.575  6030  6030 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:04:58.575  6030  6030 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:04:58.600  6030  6030 W RecyclerView: No adapter attached; skipping layout
12-04 09:04:58.655  6030  6030 W RecyclerView: No adapter attached; skipping layout
12-04 09:05:03.589  6030  6030 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-04 09:05:07.185  6030  6030 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@258a53f
12-04 09:05:07.194  6030  6030 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-04 09:05:07.197  6030  6030 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:05:07.197  6030  6030 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:05:21.587  6030  6030 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c827a9
12-04 09:05:21.671  6030  6030 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-04 09:05:21.671  6030  6030 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-04 09:05:21.688  6030  6030 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-04 09:05:21.688  6030  6030 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-04 09:05:21.870  6030  6030 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f61b1fd
12-04 09:05:37.717  6030  6030 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@85bb5c3
12-04 09:05:38.026  6030  6068 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-04 09:05:38.357  6030  6030 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-04 09:05:38.426  6030  6030 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-04 09:05:38.426  6030  6030 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-04 09:05:38.439  6030  6030 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-04 09:05:38.439  6030  6030 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-04 09:05:39.583  6030  6081 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#88) as ready
12-04 09:05:39.583  6030  6081 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#89) as ready
12-04 09:05:39.820  6030  6030 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2279068
12-04 09:05:55.372  6030  6030 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4b334f6
12-04 09:05:55.568  6030  6030 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-04 09:05:55.588  6030  6068 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-04 09:05:55.912  6030  6030 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-04 09:05:55.912  6030  6030 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-04 09:05:55.924  6030  6030 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-04 09:05:55.924  6030  6030 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-04 09:05:57.127  6030  6081 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#93) as ready
12-04 09:05:57.127  6030  6081 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#94) as ready
12-04 09:05:57.320  6030  6030 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4c6cd5b
12-04 09:06:02.989  6030  6030 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-04 09:06:02.990  6030  6030 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-04 09:06:02.990  6030  6030 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-04 09:06:10.963  6030  6030 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e144286
12-04 09:06:10.971  6030  6030 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-04 09:06:15.176  6030  6030 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-04 09:06:15.202  6030  6030 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-04 09:06:15.202  6030  6030 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-04 09:06:23.641  6030  6030 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@733571e
12-04 09:06:23.657  6030  6030 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-04 09:06:34.859  6030  6030 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1014867
12-04 09:06:38.600  6030  6030 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:06:38.600  6030  6030 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:06:38.703  6030  6030 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:06:38.703  6030  6030 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 09:06:47.537  6030  6030 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e64aba
12-04 09:06:47.543  6030  6030 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-04 09:06:47.544  6030  6030 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 09:06:47.544  6030  6030 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
