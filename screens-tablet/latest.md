# screens-tablet: success

- commit: 988f1882435ba1646f86103ce375a969da56182c
- ref: main
- run: https://github.com/plentysoftware/plenty-maps/actions/runs/47569096151
- time: 2026-12-05T21:49:09Z

## Errors
```
```
## End of the log
```
12-05 21:46:30.801   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +129ms
12-05 21:46:53.287   522  2835 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 21:46:53.843   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +571ms
12-05 21:47:30.752   522  3014 I ActivityTaskManager: Add Task{e48b70a #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{23adcc5 #17 type=standard A=10192:org.plentysoftware.maps}
12-05 21:47:30.757   522  3014 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 21:47:31.377   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +707ms
12-05 21:47:31.508   522  2823 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 21:47:31.754   522  2466 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 21:47:32.105   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +563ms
12-05 21:47:49.491   522  3014 I ActivityTaskManager: Add Task{23adcc5 #17 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{568b009 #18 type=standard A=10192:org.plentysoftware.maps}
12-05 21:47:49.496   522  3014 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 21:47:50.124   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +693ms
12-05 21:47:50.138   522   901 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 21:47:50.271   522  3014 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 21:47:50.863   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +728ms
12-05 21:48:06.999   522  2466 I ActivityTaskManager: Add Task{568b009 #18 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{929ec1a #19 type=standard A=10192:org.plentysoftware.maps}
12-05 21:48:07.020   522  2466 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 21:48:07.553   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +581ms
12-05 21:48:07.639   522  1815 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 21:48:07.800   522  2335 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 21:48:08.060   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +418ms
12-05 21:48:42.074   522  2352 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 21:48:42.461   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +381ms
```
## App log (warnings and errors)
```
InvokedCallback="true"' in the application manifest.
12-05 21:44:04.610  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@859e81a
12-05 21:44:10.179  6235  6235 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{e8333c2 VFED..CL. .F....I. 0,0-0,0 #7f090431 app:id/query} is not served.
12-05 21:44:21.683  6235  6235 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 21:44:25.940  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@104651296 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@ec2e687
12-05 21:44:27.089  6235  6235 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:44:27.089  6235  6235 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:44:28.280  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f8dd2be
12-05 21:44:36.297  6235  6235 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-05 21:45:22.963  6235  6235 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:45:22.963  6235  6235 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:45:22.967  6235  6235 W View    : requestLayout() improperly called by android.widget.LinearLayout{2a53630 V.E...... ......ID 32,1567-128,1761 #7f0905e4 app:id/zoom_buttons_container} during layout: running second layout pass
12-05 21:45:22.967  6235  6235 W View    : requestLayout() improperly called by com.google.android.material.floatingactionbutton.FloatingActionButton{ffae2a9 VFED..C.. ......ID 32,1777-128,1873 #7f090361 app:id/my_position} during layout: running second layout pass
12-05 21:45:23.299  6235  6235 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:45:23.299  6235  6235 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:45:41.990  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a050a70
12-05 21:45:44.978  6235  6235 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:45:44.978  6235  6235 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:45:50.927  6235  6235 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:45:50.927  6235  6235 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:45:51.130  6235  6235 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:45:51.130  6235  6235 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:45:55.183  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@82f3740
12-05 21:45:55.221  6235  6235 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:45:55.221  6235  6235 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:46:02.457  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@239d396
12-05 21:46:07.741  6235  6235 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:46:07.741  6235  6235 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:46:07.854  6235  6235 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:46:07.854  6235  6235 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:46:07.893  6235  6235 W RecyclerView: No adapter attached; skipping layout
12-05 21:46:08.103  6235  6235 W RecyclerView: No adapter attached; skipping layout
12-05 21:46:19.674  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3eac3d2
12-05 21:46:19.679  6235  6235 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 21:46:19.679  6235  6235 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:46:19.679  6235  6235 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:46:36.365  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ceb5cd1
12-05 21:46:36.957  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7839a23
12-05 21:46:39.395  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7401274
12-05 21:46:40.747  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c40a827
12-05 21:46:41.381  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1c92e20
12-05 21:46:53.481  6235  6235 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{2f453a0 VFED..CL. .F....I. 0,0-0,0 #7f090431 app:id/query} is not served.
12-05 21:47:00.711  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@104651296 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@dd9f27a
12-05 21:47:01.990  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d929c85
12-05 21:47:05.753  6235  6235 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:47:05.753  6235  6235 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:47:05.940  6235  6235 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:47:05.940  6235  6235 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:47:05.958  6235  6235 W RecyclerView: No adapter attached; skipping layout
12-05 21:47:06.234  6235  6235 W RecyclerView: No adapter attached; skipping layout
12-05 21:47:10.975  6235  6235 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-05 21:47:15.844  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5f2c225
12-05 21:47:15.860  6235  6235 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 21:47:15.861  6235  6235 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:47:15.861  6235  6235 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:47:31.685  6235  6235 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 21:47:31.687  6235  6235 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 21:47:31.744  6235  6235 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 21:47:31.747  6235  6235 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 21:47:31.904  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@12c097c
12-05 21:47:32.213  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e5c9a93
12-05 21:47:50.228  6235  6235 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 21:47:50.231  6235  6235 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 21:47:50.262  6235  6235 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 21:47:50.264  6235  6235 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 21:47:50.343  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b6cc202
12-05 21:47:51.158  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7ad7c5c
12-05 21:48:07.662  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@df57f4f
12-05 21:48:07.778  6235  6235 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 21:48:07.778  6235  6235 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 21:48:07.796  6235  6235 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 21:48:07.796  6235  6235 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 21:48:08.286  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@dedf7c1
12-05 21:48:14.267  6235  6235 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 21:48:14.269  6235  6235 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 21:48:14.269  6235  6235 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 21:48:23.827  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b07b9f9
12-05 21:48:23.832  6235  6235 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 21:48:27.827  6235  6235 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 21:48:27.827  6235  6235 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 21:48:27.827  6235  6235 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 21:48:38.046  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e920498
12-05 21:48:38.063  6235  6235 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 21:48:49.847  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@144f219
12-05 21:48:53.194  6235  6235 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:48:53.194  6235  6235 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:48:53.472  6235  6235 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:48:53.472  6235  6235 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 21:49:03.563  6235  6235 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@697a724
12-05 21:49:03.570  6235  6235 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 21:49:03.571  6235  6235 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 21:49:03.571  6235  6235 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
```
