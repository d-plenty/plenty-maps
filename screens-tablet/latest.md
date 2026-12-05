# screens-tablet: success

- commit: b2e09b54ce7eb268ebfda811744e69f8f5ef055a
- ref: round/0.10.0
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47555334493
- time: 2026-12-05T19:33:40Z

## Errors
```
```
## End of the log
```
12-05 19:31:10.673   520  1729 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 19:31:11.291   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +546ms
12-05 19:31:50.653   520  2583 I ActivityTaskManager: Add Task{c977406 #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{d0063f1 #18 type=standard A=10192:org.plentysoftware.maps}
12-05 19:31:50.659   520  2583 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 19:31:51.727   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +1s81ms
12-05 19:31:51.781   520  2193 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 19:31:52.254   520  2193 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 19:31:52.533   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +757ms
12-05 19:32:10.751   520  2295 I ActivityTaskManager: Add Task{d0063f1 #18 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{8c22f81 #19 type=standard A=10192:org.plentysoftware.maps}
12-05 19:32:10.792   520  2295 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 19:32:11.695   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +956ms
12-05 19:32:11.916   520  1947 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 19:32:12.128   520   533 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 19:32:12.664   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +760ms
12-05 19:32:30.369   520  2121 I ActivityTaskManager: Add Task{8c22f81 #19 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{9def6f3 #20 type=standard A=10192:org.plentysoftware.maps}
12-05 19:32:30.375   520  2121 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 19:32:30.862   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +509ms
12-05 19:32:30.863   520  2545 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 19:32:31.554   520  2535 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 19:32:31.951   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +391ms
12-05 19:33:08.173   520   820 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 19:33:08.763   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +520ms
```
## App log (warnings and errors)
```
.351  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@fb6dad6
12-05 19:27:24.199  5737  5737 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 19:27:24.199  5737  5737 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 19:27:25.121  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1d07025
12-05 19:27:30.489  5737  5737 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{7feb00d VFED..CL. .F....I. 0,0-0,0 #7f090431 app:id/query} is not served.
12-05 19:27:46.687  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@139587272 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@c3c61dd
12-05 19:27:47.808  5737  5737 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 19:27:47.808  5737  5737 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 19:27:48.471  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@16f3d79
12-05 19:27:57.069  5737  5737 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-05 19:29:39.837  5737  5737 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 19:29:39.837  5737  5737 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 19:29:40.188  5737  5737 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 19:29:40.188  5737  5737 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 19:29:58.551  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@737f12e
12-05 19:30:01.747  5737  5737 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 19:30:01.747  5737  5737 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 19:30:07.688  5737  5737 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 19:30:07.688  5737  5737 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 19:30:07.849  5737  5737 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 19:30:07.849  5737  5737 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 19:30:12.149  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@454282c
12-05 19:30:12.237  5737  5737 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 19:30:12.237  5737  5737 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 19:30:19.845  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@a56e56
12-05 19:30:25.047  5737  5737 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 19:30:25.047  5737  5737 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 19:30:25.225  5737  5737 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 19:30:25.225  5737  5737 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 19:30:25.249  5737  5737 W RecyclerView: No adapter attached; skipping layout
12-05 19:30:25.538  5737  5737 W RecyclerView: No adapter attached; skipping layout
12-05 19:30:36.519  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d749b30
12-05 19:30:36.532  5737  5737 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 19:30:36.536  5737  5737 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 19:30:36.536  5737  5737 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 19:30:53.362  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@77ab88c
12-05 19:30:54.115  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@47cfec
12-05 19:30:56.410  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@76a1c0f
12-05 19:30:57.783  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@68afc16
12-05 19:30:58.116  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@fa172c6
12-05 19:31:10.904  5737  5737 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{37457f3 VFED..CL. .F....I. 0,0-0,0 #7f090431 app:id/query} is not served.
12-05 19:31:18.563  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@139587272 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@c91905f
12-05 19:31:20.086  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@724fc0c
12-05 19:31:22.466  5737  5737 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 19:31:22.466  5737  5737 W FrameTracker: Missed SF frame:JANK_SURFACEFLINGER_DEADLINE_MISSED, 121757, 0, CUJ=J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 19:31:23.885  5737  5737 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 19:31:23.885  5737  5737 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 19:31:24.004  5737  5737 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 19:31:24.004  5737  5737 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 19:31:24.021  5737  5737 W RecyclerView: No adapter attached; skipping layout
12-05 19:31:24.434  5737  5737 W RecyclerView: No adapter attached; skipping layout
12-05 19:31:34.984  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d04cc2c
12-05 19:31:34.996  5737  5737 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 19:31:34.996  5737  5737 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 19:31:34.996  5737  5737 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 19:31:51.801  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c3a3f1
12-05 19:31:52.209  5737  5737 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 19:31:52.209  5737  5737 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 19:31:52.243  5737  5737 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 19:31:52.248  5737  5737 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 19:31:52.280  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@37d115e
12-05 19:32:12.093  5737  5737 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 19:32:12.093  5737  5737 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 19:32:12.117  5737  5737 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 19:32:12.117  5737  5737 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 19:32:12.356  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@91b43ea
12-05 19:32:12.885  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@89dc26c
12-05 19:32:31.508  5737  5737 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 19:32:31.509  5737  5737 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 19:32:31.549  5737  5737 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 19:32:31.549  5737  5737 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 19:32:31.591  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@436abb
12-05 19:32:31.636  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5ea4f64
12-05 19:32:31.941  5737  5737 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 19:32:37.906  5737  5737 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 19:32:37.906  5737  5737 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 19:32:37.906  5737  5737 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 19:32:48.979  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e3117da
12-05 19:32:48.990  5737  5737 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 19:32:53.260  5737  5737 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 19:32:53.261  5737  5737 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 19:32:53.261  5737  5737 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 19:33:04.196  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@931c654
12-05 19:33:04.204  5737  5737 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 19:33:16.098  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@adbf388
12-05 19:33:19.732  5737  5737 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 19:33:19.732  5737  5737 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 19:33:19.927  5737  5737 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 19:33:19.927  5737  5737 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 19:33:31.576  5737  5737 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6558eff
12-05 19:33:31.601  5737  5737 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 19:33:31.608  5737  5737 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 19:33:31.608  5737  5737 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
