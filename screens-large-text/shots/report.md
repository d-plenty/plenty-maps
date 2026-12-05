# Plenty Maps screen check

## Problems

- Couldn't get back to the map (see the activity stacks)


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.9.0
- screen: large-text, 1080x2400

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
  - Plenty Connect

## More screens (light)
- place page: opened
- directions: opened
- route options: opened
- download maps: opened
- layers: opened
- a saved list: opened

## More screens (dark)
- saved: opened
- menu: opened
- place page: opened
- directions: opened
- route options: opened
- download maps: opened
- layers: opened
- a saved list: opened

## Every button on the map

- Search Plenty Maps: opens com.google.android.apps.nexuslauncher
- Map styles and layers: opens com.google.android.apps.nexuslauncher
- Zoom in: opens com.google.android.apps.nexuslauncher
- Zoom out: opens com.google.android.apps.nexuslauncher
- My Position: opens com.google.android.apps.nexuslauncher
- Home: opens com.google.android.apps.nexuslauncher
- Work: opens com.google.android.apps.nexuslauncher
- Saved: opens com.google.android.apps.nexuslauncher
- Menu: opens com.google.android.apps.nexuslauncher

## Plenty Maps not responding

None.

## Couldn't get back to the map (activity stacks)
```
    topResumedActivity=ActivityRecord{1653336 u0 org.plentysoftware.maps/.MapsSettingsActivity t10}

--
    topResumedActivity=ActivityRecord{440dd78 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t11}

--
    topResumedActivity=ActivityRecord{6713b47 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t12}

--
    topResumedActivity=ActivityRecord{798b12a u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t13}

--
    topResumedActivity=ActivityRecord{47afa26 u0 org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity t14}

--
```
## Activity manager (Plenty Maps)
```
mActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 01:09:30.334   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s176ms
12-05 01:09:39.790   520  1706 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:09:44.244   520   536 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:09:47.636   520  2186 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:09:50.987   520  1784 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:09:55.469   520   590 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 01:09:56.814   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s355ms
12-05 01:10:01.411   520  1706 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:10:04.786   520  1706 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:10:08.266   520  3014 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:10:11.782   520  3014 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:10:15.458   520  2506 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 23199
12-05 01:10:15.460   520  2506 I ActivityManager: Killing 22818:org.plentysoftware.maps/u0a192 (adj 0): stop org.plentysoftware.maps due to from pid 23199
12-05 01:10:15.461   520  2506 W ActivityTaskManager: Force removing ActivityRecord{3ec1c7b u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t57 f}}: app died, no saved state
12-05 01:10:15.770   520  2186 W WindowManager: Exception thrown during dispatchAppVisibility Window{160557 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 01:10:15.885   520  2506 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 01:10:15.893   520   550 I ActivityManager: Start proc 23211:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 01:10:16.721   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +897ms
12-05 01:10:17.064   520   594 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 01:10:17.164   520   594 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 01:10:18.332   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s265ms
12-05 01:10:28.611   520  2514 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:10:32.194   520   594 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:10:35.752   520  1778 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:10:39.299   520  1705 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 23405
12-05 01:10:39.325   520  1705 I ActivityManager: Killing 23211:org.plentysoftware.maps/u0a192 (adj 0): stop org.plentysoftware.maps due to from pid 23405
12-05 01:10:39.325   520  1705 W ActivityTaskManager: Force removing ActivityRecord{b8b5931 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t58 f}}: app died, no saved state
12-05 01:10:39.525   520   543 W WindowManager: Failed to deliver inset control state change to w=Window{1c59fa2 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity}
12-05 01:10:39.654   520  2008 I ActivityTaskManager: Add Task{6db3891 #58 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{98486e3 #59 type=standard A=10192:org.plentysoftware.maps}
12-05 01:10:39.658   520  2008 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 01:10:39.686   520   550 I ActivityManager: Start proc 23415:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 01:10:39.950   520   543 W WindowManager: Failed to deliver inset control state change to w=Window{1c59fa2 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 01:10:40.000   520  1778 W WindowManager: Exception thrown during dispatchAppVisibility Window{1c59fa2 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 01:10:40.041   520  1778 W WindowManager: Failed to deliver inset control state change to w=Window{1c59fa2 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 01:10:40.499   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +963ms
12-05 01:10:40.884   520  1701 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 01:10:40.993   520  1701 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 01:10:41.991   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s108ms
12-05 01:10:55.750   520   590 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:10:59.289   520   590 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:11:02.895   520   893 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:11:06.326   520  2540 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
```
## App log (warnings and errors)
```
--------- beginning of main
12-05 01:10:39.818 23415 23415 W tysoftware.maps: Unexpected CPU variant for x86: x86_64.
12-05 01:10:39.818 23415 23415 W tysoftware.maps: Known variants: atom, sandybridge, silvermont, goldmont, goldmont-plus, tremont, kabylake, default
12-05 01:10:39.819 23415 23415 E tysoftware.maps: Not starting debugger since process cannot load the jdwp agent.
12-05 01:10:40.065 23415 23415 W OpenGLRenderer: Unknown dataspace 0
12-05 01:10:40.190 23415 23443 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 01:10:40.589 23415 23415 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: /storage/emulated/0/Android/data/org.plentysoftware.maps/files/notes.xml in scope f
12-05 01:10:40.704 23415 23415 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-05 01:10:40.704 23415 23415 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-05 01:10:40.719 23415 23469 W OMcore  : (Thread-10) search/geocoder.cpp:719 CacheWorldLocalities(): Can't find World map file.
12-05 01:10:40.719 23415 23469 W OMcore  : (Thread-10) search/cities_boundaries_table.cpp:52 Load(): Can't find World map file.
12-05 01:10:40.719 23415 23469 W OMcore  : (Thread-10) search/processor.cpp:330 LoadCitiesBoundaries(): Can't load cities boundaries
12-05 01:10:40.743 23415 23415 W OMcore  : (main) power_management/power_manager.cpp:70 Load(): Cannot read power manager config file. Exception: /data/user/0/org.plentysoftware.maps/files/power_manager_config; READ; No such file or directory
12-05 01:10:40.767 23415 23471 W OMcore  : (Thread-11) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 01:10:40.767 23415 23471 W OMcore  : (Thread-11) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 01:10:40.792 23415 23471 W OMcore  : (Thread-11) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 01:10:40.792 23415 23471 W OMcore  : (Thread-11) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 01:10:40.888 23415 23471 E OMcore  : (Thread-12) core/jni_helper.cpp:113 GetEnvSafe(): Can't get JNIEnv. Is the thread attached to JVM? -2
12-05 01:10:40.896 23415 23415 W TtsPlayer: (main) Failed to get usable languages Locale "eu" is not supported by current TTS engine
12-05 01:10:40.898 23415 23415 W TtsPlayer: (main) Failed to get usable languages Locale "lt" is not supported by current TTS engine
12-05 01:10:40.907 23415 23415 W TtsPlayer: (main) Failed to get usable languages Locale "be" is not supported by current TTS engine
12-05 01:10:40.908 23415 23415 W TtsPlayer: (main) Failed to get usable languages Locale "mk" is not supported by current TTS engine
12-05 01:10:40.909 23415 23415 W TtsPlayer: (main) Failed to get usable languages Locale "fa" is not supported by current TTS engine
12-05 01:10:40.976 23415 23415 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 01:10:40.976 23415 23415 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 01:10:40.989 23415 23415 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 01:10:40.989 23415 23415 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 01:10:41.089 23415 23415 E platform: Failed to open rendernode: No such file or directory
12-05 01:10:41.099 23415 23415 W OMcore  : (main) vulkan/vulkan_context_factory.cpp:204 VulkanContextFactory(): Widelines Vulkan feature is not supported.
12-05 01:10:41.759 23415 23508 W OMcore  : (Thread-21) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/symbols/default/arrow-texture.png"
12-05 01:10:41.759 23415 23508 W OMcore  : (Thread-21) platform/platform_android.cpp:125 GetReader(): Can't get reader for: symbols/default/arrow-texture.png in scope rw
12-05 01:10:42.168 23415 23415 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c970cba
12-05 01:10:42.339 23415 23415 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 01:10:42.722 23415 23508 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-s
12-05 01:10:42.722 23415 23508 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-m
12-05 01:10:42.722 23415 23508 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-s
12-05 01:10:42.722 23415 23508 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-m
12-05 01:10:42.722 23415 23508 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-s
12-05 01:10:42.722 23415 23508 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-m
12-05 01:10:42.722 23415 23508 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-s
12-05 01:10:42.722 23415 23508 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-m
12-05 01:10:42.722 23415 23508 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-s
12-05 01:10:42.722 23415 23508 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-m
12-05 01:10:42.722 23415 23508 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-s
12-05 01:10:42.722 23415 23508 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-m
12-05 01:10:42.722 23415 23508 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-s
12-05 01:10:42.722 23415 23508 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-m
12-05 01:10:42.722 23415 23508 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-s
12-05 01:10:42.722 23415 23508 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-m
12-05 01:10:42.722 23415 23508 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-s
12-05 01:10:42.722 23415 23508 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-m
12-05 01:10:44.356 23415 23424 W tysoftware.maps: Cleared Reference was only reachable from finalizer (only reported once)
12-05 01:11:10.787 23415 23415 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 01:11:10.787 23415 23415 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 01:11:11.277 23415 23415 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 01:11:11.277 23415 23415 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 01:11:17.774 23415 23415 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9bc9cfa
12-05 01:11:17.824 23415 23415 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 01:11:17.825 23415 23415 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 01:11:17.825 23415 23415 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
