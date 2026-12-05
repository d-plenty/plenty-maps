# screens: success

- commit: b2e09b54ce7eb268ebfda811744e69f8f5ef055a
- ref: round/0.10.0
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47555334493
- time: 2026-12-05T20:31:08Z

## Errors
```
```
## End of the log
```
12-05 20:28:51.573   519   537 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:28:52.209   519   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +637ms
12-05 20:29:27.988   519  2654 I ActivityTaskManager: Add Task{ce05c6 #18 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{30bcb80 #25 type=standard A=10192:org.plentysoftware.maps}
12-05 20:29:27.989   519  2654 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 20:29:28.926   519   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +979ms
12-05 20:29:28.984   519  1611 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:29:29.246   519  2299 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:29:29.642   519   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +648ms
12-05 20:29:45.809   519   956 I ActivityTaskManager: Add Task{30bcb80 #25 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{1c263e1 #26 type=standard A=10192:org.plentysoftware.maps}
12-05 20:29:45.811   519   956 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 20:29:46.716   519  2334 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:29:46.930   519  1745 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:29:48.419   519   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +2s592ms
12-05 20:30:06.542   519   991 I ActivityTaskManager: Add Task{1c263e1 #26 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{f98b052 #27 type=standard A=10192:org.plentysoftware.maps}
12-05 20:30:06.544   519   991 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 20:30:07.211   519   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +676ms
12-05 20:30:07.270   519  2654 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:30:07.395   519  2654 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:30:07.616   519   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +351ms
12-05 20:30:40.352   519  2696 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:30:41.055   519   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +731ms
```
## App log (warnings and errors)
```
entysoftware.maps>
12-05 20:27:06.582  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:27:06.582  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:27:06.721  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:27:06.721  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:27:09.264  6378  6378 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-05 20:27:11.337  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4656608
12-05 20:27:11.411  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:27:11.411  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:27:22.469  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@961ff30
12-05 20:27:32.296  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@102008274 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@4dee389
12-05 20:27:33.867  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8991d2b
12-05 20:27:37.604  6378  6378 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 20:27:39.702  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:27:39.702  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:27:39.960  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:27:39.960  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:27:42.623  6378  6378 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-05 20:27:44.539  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e466774
12-05 20:27:44.721  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:27:44.721  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:27:55.614  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1db0508
12-05 20:28:00.088  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:28:00.088  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:28:05.134  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:28:05.134  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:28:06.874  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@34d4450
12-05 20:28:12.186  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:28:12.186  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:28:12.362  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:28:12.362  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:28:16.819  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ba639bd
12-05 20:28:16.865  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:28:16.865  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:28:27.855  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ca4513e
12-05 20:28:37.676  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@102008274 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@692bf7b
12-05 20:28:39.442  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@fd5f68d
12-05 20:28:43.020  6378  6378 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 20:28:47.974  6378  6378 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-05 20:28:51.912  6378  6378 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{5ab3c6b VFED..CL. .F....I. 0,0-0,0 #7f090431 app:id/query} is not served.
12-05 20:28:58.982  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@102008274 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@af1510a
12-05 20:29:00.123  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b0c82a4
12-05 20:29:03.143  6378  6378 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 20:29:04.501  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:29:04.501  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:29:04.701  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:29:04.701  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:29:04.755  6378  6378 W RecyclerView: No adapter attached; skipping layout
12-05 20:29:05.328  6378  6378 W RecyclerView: No adapter attached; skipping layout
12-05 20:29:14.023  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@694da39
12-05 20:29:14.030  6378  6378 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 20:29:14.030  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:29:14.030  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:29:28.995  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6e94af1
12-05 20:29:29.170  6378  6378 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 20:29:29.176  6378  6378 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 20:29:29.233  6378  6378 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 20:29:29.237  6378  6378 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 20:29:29.846  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9669247
12-05 20:29:45.994  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@27b041d
12-05 20:29:46.349  6378  6416 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 20:29:46.707  6378  6378 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 20:29:46.869  6378  6378 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 20:29:46.869  6378  6378 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 20:29:46.899  6378  6378 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 20:29:46.910  6378  6378 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 20:29:48.389  6378  6440 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#43) as ready
12-05 20:29:48.389  6378  6440 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#44) as ready
12-05 20:29:48.681  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@647bc21
12-05 20:30:07.351  6378  6378 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 20:30:07.351  6378  6378 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 20:30:07.390  6378  6378 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 20:30:07.391  6378  6378 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 20:30:07.489  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3ecbd4a
12-05 20:30:07.789  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b8c1164
12-05 20:30:14.306  6378  6378 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 20:30:14.306  6378  6378 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 20:30:14.311  6378  6378 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 20:30:23.111  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7374c82
12-05 20:30:23.123  6378  6378 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 20:30:27.434  6378  6378 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 20:30:27.434  6378  6378 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 20:30:27.434  6378  6378 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 20:30:36.221  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@311bdbc
12-05 20:30:36.231  6378  6378 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 20:30:48.043  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@12d9022
12-05 20:30:51.854  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:30:51.854  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:30:51.971  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:30:51.971  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:31:01.462  6378  6378 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d4bc646
12-05 20:31:01.519  6378  6378 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 20:31:01.523  6378  6378 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:31:01.523  6378  6378 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
