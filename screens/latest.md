# screens: success

- commit: be2baaf184ffe617329a09f6bb520290796cf935
- ref: round/0.10.0
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47536109695
- time: 2026-12-05T16:35:37Z

## Errors
```
```
## End of the log
```
12-05 16:33:22.435   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +400ms
12-05 16:33:58.504   520   893 I ActivityTaskManager: Add Task{b58fc50 #16 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{78819e0 #19 type=standard A=10192:org.plentysoftware.maps}
12-05 16:33:58.523   520   893 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 16:33:59.262   520  2105 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:33:59.267   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +790ms
12-05 16:33:59.401   520  2105 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:34:00.486   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s214ms
12-05 16:34:16.188   520   893 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 16:34:16.768   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +600ms
12-05 16:34:16.783   520  2286 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:34:16.887   520  1755 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:34:18.069   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s268ms
12-05 16:34:34.161   520   893 I ActivityTaskManager: Add Task{defba93 #20 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{5842b45 #21 type=standard A=10192:org.plentysoftware.maps}
12-05 16:34:34.163   520   893 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 16:34:34.818   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +663ms
12-05 16:34:34.821   520  2616 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:34:34.935   520  1755 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:34:35.947   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s132ms
12-05 16:35:08.561   520  2295 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:35:09.253   520   537 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +690ms
```
## App log (warnings and errors)
```
cLambda17@8d209b5
12-05 16:31:35.626  6167  6167 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 16:31:37.566  6167  6167 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:31:37.566  6167  6167 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:31:37.740  6167  6167 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:31:37.740  6167  6167 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:31:40.600  6167  6167 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-05 16:31:42.287  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e2e7256
12-05 16:31:42.389  6167  6167 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:31:42.389  6167  6167 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:31:53.371  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e45be6
12-05 16:32:03.058  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@193204980 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@7f0c1cf
12-05 16:32:04.858  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@23db841
12-05 16:32:10.051  6167  6167 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:32:10.051  6167  6167 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:32:10.192  6167  6167 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:32:10.192  6167  6167 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:32:13.366  6167  6167 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-05 16:32:14.730  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@abdbf1
12-05 16:32:14.790  6167  6167 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:32:14.790  6167  6167 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:32:25.698  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@66df7f9
12-05 16:32:30.228  6167  6167 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:32:30.228  6167  6167 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:32:35.266  6167  6167 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:32:35.266  6167  6167 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:32:36.782  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@79814c
12-05 16:32:42.665  6167  6167 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:32:42.665  6167  6167 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:32:42.791  6167  6167 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:32:42.791  6167  6167 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:32:47.377  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5d5e950
12-05 16:32:47.435  6167  6167 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:32:47.435  6167  6167 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:32:58.821  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6641978
12-05 16:33:08.413  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@193204980 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@c7a10b9
12-05 16:33:10.026  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@dfbd8db
12-05 16:33:13.834  6167  6167 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 16:33:18.776  6167  6167 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-05 16:33:22.135  6167  6167 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{3b37240 VFED..CL. .F....I. 0,0-0,0 #7f090431 app:id/query} is not served.
12-05 16:33:29.499  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@193204980 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@a99d4d3
12-05 16:33:30.622  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@df84e9c
12-05 16:33:34.969  6167  6167 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:33:34.969  6167  6167 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:33:35.094  6167  6167 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:33:35.094  6167  6167 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:33:35.118  6167  6167 W RecyclerView: No adapter attached; skipping layout
12-05 16:33:35.335  6167  6167 W RecyclerView: No adapter attached; skipping layout
12-05 16:33:44.402  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9c48c42
12-05 16:33:44.450  6167  6167 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 16:33:44.451  6167  6167 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:33:44.451  6167  6167 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:33:58.452  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5ad9698
12-05 16:33:58.945  6167  6167 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 16:33:59.030  6167  6213 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 16:33:59.368  6167  6167 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 16:33:59.368  6167  6167 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 16:33:59.397  6167  6167 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 16:33:59.397  6167  6167 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 16:34:00.834  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5ac76a0
12-05 16:34:15.990  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d01a433
12-05 16:34:16.510  6167  6213 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 16:34:16.759  6167  6167 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 16:34:16.860  6167  6167 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 16:34:16.860  6167  6167 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 16:34:16.882  6167  6167 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 16:34:16.882  6167  6167 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 16:34:18.261  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6af58d7
12-05 16:34:34.155  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@97ce2bd
12-05 16:34:34.514  6167  6213 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 16:34:34.801  6167  6167 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 16:34:34.911  6167  6167 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 16:34:34.911  6167  6167 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 16:34:34.931  6167  6167 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 16:34:34.931  6167  6167 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 16:34:36.060  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@dbacfa7
12-05 16:34:42.114  6167  6167 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 16:34:42.114  6167  6167 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 16:34:42.115  6167  6167 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 16:34:50.861  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@97895af
12-05 16:34:50.893  6167  6167 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 16:34:55.287  6167  6167 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 16:34:55.287  6167  6167 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 16:34:55.288  6167  6167 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 16:35:04.296  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@73c0281
12-05 16:35:04.322  6167  6167 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 16:35:16.184  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3b6d72e
12-05 16:35:19.739  6167  6167 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:35:19.739  6167  6167 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:35:19.927  6167  6167 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:35:19.927  6167  6167 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:35:29.291  6167  6167 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ed9111d
12-05 16:35:29.317  6167  6167 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 16:35:29.317  6167  6167 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:35:29.317  6167  6167 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
