# screens-large-text: success

- commit: 988f1882435ba1646f86103ce375a969da56182c
- ref: round/0.10.0
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47569100199
- time: 2026-12-05T22:00:42Z

## Errors
```
```
## End of the log
```
12-05 21:58:03.807   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +639ms
12-05 21:58:47.218   518  1916 I ActivityTaskManager: Add Task{bc4ea21 #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{e8b5107 #17 type=standard A=10192:org.plentysoftware.maps}
12-05 21:58:47.233   518  1916 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 21:58:48.414   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +1s272ms
12-05 21:58:48.424   518  1916 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 21:58:48.725   518  1916 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 21:58:48.963   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +540ms
12-05 21:59:08.576   518  1821 I ActivityTaskManager: Add Task{e8b5107 #17 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{2d5d5db #18 type=standard A=10192:org.plentysoftware.maps}
12-05 21:59:08.646   518  1821 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 21:59:09.229   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +716ms
12-05 21:59:09.249   518  1821 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 21:59:09.580   518  2395 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 21:59:10.016   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +438ms
12-05 21:59:30.583   518  2399 I ActivityTaskManager: Add Task{2d5d5db #18 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{35534a1 #19 type=standard A=10192:org.plentysoftware.maps}
12-05 21:59:30.605   518  2399 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 21:59:31.462   518   910 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 21:59:31.463   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +939ms
12-05 21:59:31.609   518  1906 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 21:59:32.824   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s369ms
12-05 22:00:15.125   518  1913 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:00:15.984   518   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +888ms
```
## App log (warnings and errors)
```
lSyntheticLambda17@e6732f
12-05 21:54:08.896  5722  5722 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:54:08.896  5722  5722 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:54:09.761  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e9e5929
12-05 21:54:16.219  5722  5722 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{bd38a72 VFED..CL. .F....I. 0,0-0,0 #7f090431 app:id/query} is not served.
12-05 21:54:32.037  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@247735846 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@4e99824
12-05 21:54:33.139  5722  5722 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:54:33.139  5722  5722 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:54:34.185  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d84b06e
12-05 21:56:27.521  5722  5722 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:56:27.521  5722  5722 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:56:28.026  5722  5722 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:56:28.026  5722  5722 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:56:46.050  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f33d534
12-05 21:56:49.580  5722  5722 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:56:49.580  5722  5722 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:56:56.343  5722  5722 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:56:56.343  5722  5722 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:56:56.563  5722  5722 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:56:56.563  5722  5722 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:57:01.173  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@74d53a3
12-05 21:57:01.206  5722  5722 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:57:01.206  5722  5722 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:57:08.487  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@2a4f90b
12-05 21:57:14.764  5722  5722 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:57:14.764  5722  5722 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:57:14.937  5722  5722 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:57:14.937  5722  5722 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:57:15.036  5722  5722 W RecyclerView: No adapter attached; skipping layout
12-05 21:57:15.233  5722  5722 W RecyclerView: No adapter attached; skipping layout
12-05 21:57:28.529  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@24f72c
12-05 21:57:28.545  5722  5722 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 21:57:28.547  5722  5722 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:57:28.547  5722  5722 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:57:45.511  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@17ffaf9
12-05 21:57:48.027  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@16bea1
12-05 21:57:48.598  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b5d2db1
12-05 21:57:49.959  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b717123
12-05 21:57:50.674  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d40daa
12-05 21:58:03.499  5722  5722 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{773722c VFED..CL. .F....I. 0,0-0,0 #7f090431 app:id/query} is not served.
12-05 21:58:10.813  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@247735846 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@9aa9d64
12-05 21:58:12.212  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e96d2e1
12-05 21:58:14.989  5722  5722 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 21:58:16.476  5722  5722 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:58:16.476  5722  5722 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:58:16.597  5722  5722 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:58:16.597  5722  5722 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:58:16.742  5722  5722 W RecyclerView: No adapter attached; skipping layout
12-05 21:58:17.233  5722  5722 W RecyclerView: No adapter attached; skipping layout
12-05 21:58:29.538  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@97e8f13
12-05 21:58:29.548  5722  5722 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 21:58:29.549  5722  5722 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:58:29.549  5722  5722 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:58:47.891  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@39179ba
12-05 21:58:48.666  5722  5722 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 21:58:48.666  5722  5722 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 21:58:48.716  5722  5722 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 21:58:48.716  5722  5722 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 21:58:49.047  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4114cc7
12-05 21:59:09.031  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cc2bbe5
12-05 21:59:09.545  5722  5722 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 21:59:09.545  5722  5722 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 21:59:09.576  5722  5722 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 21:59:09.576  5722  5722 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 21:59:10.424  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@963e14c
12-05 21:59:30.886  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c8f770f
12-05 21:59:31.117  5722  5722 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 21:59:31.183  5722  5755 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 21:59:31.566  5722  5722 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 21:59:31.566  5722  5722 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 21:59:31.604  5722  5722 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 21:59:31.604  5722  5722 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 21:59:32.818  5722  5773 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#63) as ready
12-05 21:59:32.818  5722  5773 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#64) as ready
12-05 21:59:33.481  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@157e9f3
12-05 21:59:42.126  5722  5722 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 21:59:42.127  5722  5722 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 21:59:42.127  5722  5722 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 21:59:53.628  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@154f603
12-05 21:59:53.647  5722  5722 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 21:59:58.258  5722  5722 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 21:59:58.261  5722  5722 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 21:59:58.261  5722  5722 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 22:00:10.907  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f4f423b
12-05 22:00:10.916  5722  5722 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 22:00:23.210  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4ee547f
12-05 22:00:27.140  5722  5722 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 22:00:27.140  5722  5722 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 22:00:27.312  5722  5722 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 22:00:27.312  5722  5722 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 22:00:38.840  5722  5722 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7bc2013
12-05 22:00:38.869  5722  5722 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 22:00:38.873  5722  5722 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 22:00:38.873  5722  5722 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
