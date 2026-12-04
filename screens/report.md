# Plenty Maps screen check

- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.8.1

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
- settings: 12 rows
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
  - About OpenStreetMap account
  - Make it yours
  - Privacy and security

## More screens (light)

## More screens (dark)
- saved: **not found**
- menu: **not found**

## Every button on the map

- Back: opens com.google.android.apps.nexuslauncher
- Home, Not set: opens com.google.android.apps.nexuslauncher
- Work, Not set: opens com.google.android.apps.nexuslauncher
- OpenStreetMap account: opens com.google.android.apps.nexuslauncher
- About OpenStreetMap account: opens com.google.android.apps.nexuslauncher
- Make it yours: opens com.google.android.apps.nexuslauncher
- Accessibility: opens com.google.android.apps.nexuslauncher
- Language and region: opens com.google.android.apps.nexuslauncher
- Plenty Connect: opens com.google.android.apps.nexuslauncher
- Sharing lists: opens com.google.android.apps.nexuslauncher
- Your data: opens com.google.android.apps.nexuslauncher
- Recycle bin: opens com.google.android.apps.nexuslauncher
- About Recycle bin: opens com.google.android.apps.nexuslauncher
- Privacy and security: opens com.google.android.apps.nexuslauncher
- Advanced: opens com.google.android.apps.nexuslauncher

## Plenty Maps not responding

None.

## Couldn't get back to the map (activity stacks)
```
    topResumedActivity=ActivityRecord{b22cfab u0 org.plentysoftware.maps/.MapsSettingsActivity t10}

--
    topResumedActivity=ActivityRecord{b22cfab u0 org.plentysoftware.maps/.MapsSettingsActivity t10}

--
    topResumedActivity=ActivityRecord{b22cfab u0 org.plentysoftware.maps/.MapsSettingsActivity t10}

--
    topResumedActivity=ActivityRecord{b22cfab u0 org.plentysoftware.maps/.MapsSettingsActivity t10}

--
    topResumedActivity=ActivityRecord{b22cfab u0 org.plentysoftware.maps/.MapsSettingsActivity t10}

--
```
## Activity manager (Plenty Maps)
```
: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:18:00.701   522  1914 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:18:04.076   522  2176 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:18:07.564   522  2178 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:18:10.995   522  2178 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:18:14.390   522  1568 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:18:26.659   522   596 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-04 01:18:27.325   522   596 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 01:18:27.326   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +726ms
12-04 01:18:27.373   522  2172 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 01:18:28.556   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s184ms
12-04 01:18:30.950   522  2182 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:18:34.248   522   821 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:18:37.677   522  2167 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:18:40.948   522   919 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:18:44.320   522  1551 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:18:47.834   522  1551 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:18:51.181   522  2614 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:18:54.664   522  2614 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:18:58.166   522  2084 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:19:01.660   522   919 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:19:05.150   522  2167 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:19:08.697   522  2169 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:19:13.119   522  2178 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 01:19:13.610   522   542 W ActivityTaskManager: Activity top resumed state loss timeout for ActivityRecord{6b7563d u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t12}
12-04 01:19:14.462   522   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s348ms
12-04 01:19:18.707   522  2153 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:19:22.142   522  2153 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:19:25.703   522  2153 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:19:29.012   522  2172 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:19:32.268   522  2172 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:19:35.569   522  2169 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:19:38.960   522  2149 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:19:42.370   522  2149 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:19:45.757   522  2172 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:19:49.068   522  2169 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:19:52.338   522  2149 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:19:55.715   522  2168 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 01:19:59.226   522  2154 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
```
## App log (warnings and errors)
```
okedCallback="true"' in the application manifest.
12-04 00:54:02.206  6259  6259 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@130bf37
12-04 00:54:05.541  6259  6259 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-04 00:54:10.092  6259  6259 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9506d2a
12-04 00:54:10.105  6259  6259 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-04 00:54:13.754  6259  6259 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-04 00:54:18.258  6259  6259 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c27b369
12-04 00:54:18.268  6259  6259 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-04 00:54:26.417  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 00:54:26.417  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 00:54:26.742  6259  6259 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@28bd9e
12-04 00:54:29.957  6259  6259 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-04 00:54:34.489  6259  6259 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3185f29
12-04 00:54:34.502  6259  6259 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-04 00:54:44.797  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 00:54:44.797  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 00:54:49.201  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 00:54:49.201  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 00:54:49.208  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 00:54:49.208  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 00:54:49.593  6259  6259 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@14c1869
12-04 00:55:13.674  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 00:55:13.674  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 00:55:18.086  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 00:55:18.086  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 00:55:18.091  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 00:55:18.091  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 00:55:18.582  6259  6259 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1bfd83
12-04 00:59:04.150  6259  6259 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1f7636f
12-04 00:59:04.256  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 00:59:04.256  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 00:59:07.129  6259  6259 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ca8f05b
12-04 00:59:07.134  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 00:59:07.134  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:04:49.267  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:04:49.267  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:04:52.130  6259  6259 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@60d0d30
12-04 01:04:52.136  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:04:52.136  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:06:24.434  6259  6259 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d936cc6
12-04 01:06:24.679  6259  6259 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-04 01:06:24.757  6259  6316 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-04 01:06:25.053  6259  6259 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-04 01:06:25.054  6259  6259 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-04 01:06:25.063  6259  6259 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-04 01:06:25.063  6259  6259 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-04 01:06:26.222  6259  6259 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a0f670d
12-04 01:07:09.997  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:07:09.997  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:07:27.743  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:07:27.743  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:08:13.707  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:08:13.707  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:08:31.451  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:08:31.451  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:09:17.944  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:09:17.944  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:09:35.665  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:09:35.665  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:10:22.025  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:10:22.025  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:10:33.503  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:10:33.503  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:11:20.252  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:11:20.252  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:11:30.043  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:11:30.043  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:12:15.942  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:12:15.942  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:12:28.168  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:12:28.168  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:13:14.107  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:13:14.107  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:13:24.765  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:13:24.765  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:14:10.369  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:14:10.369  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:14:27.575  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:14:27.575  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:15:13.504  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:15:13.504  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:15:32.053  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:15:32.053  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:16:18.474  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:16:18.474  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:16:36.265  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:16:36.265  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:17:22.805  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:17:22.805  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:17:32.643  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:17:32.643  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:18:26.456  6259  6259 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5ee9fc7
12-04 01:18:26.853  6259  6316 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-04 01:18:27.317  6259  6259 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-04 01:18:27.356  6259  6259 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-04 01:18:27.356  6259  6259 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-04 01:18:27.369  6259  6259 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-04 01:18:27.369  6259  6259 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-04 01:18:28.552  6259  6325 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#4) as ready
12-04 01:18:28.556  6259  6325 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#5) as ready
12-04 01:18:28.767  6259  6259 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f4ada47
12-04 01:19:18.428  6259  6259 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9005288
12-04 01:20:03.862  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:20:03.862  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 01:20:21.383  6259  6259 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 01:20:21.383  6259  6259 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
