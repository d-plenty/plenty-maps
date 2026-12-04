# Plenty Maps screen check

## Problems

- Couldn't get back to the map (see the activity stacks)


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.8.1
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
  - Sharing lists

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
    topResumedActivity=ActivityRecord{372635e u0 org.plentysoftware.maps/.MapsSettingsActivity t10}

--
    topResumedActivity=ActivityRecord{2b34a6a u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t11}

--
    topResumedActivity=ActivityRecord{2e67e65 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t12}

--
    topResumedActivity=ActivityRecord{268cc97 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t13}

--
    topResumedActivity=ActivityRecord{a4e678b u0 org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity t14}

--
```
## Activity manager (Plenty Maps)
```
lg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 08:47:10.940   519  2282 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 08:47:11.460   519   541 W ActivityTaskManager: Activity top resumed state loss timeout for ActivityRecord{cdaa493 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t57}
12-04 08:47:11.460   519   541 W ActivityTaskManager: Activity pause timeout for ActivityRecord{cdaa493 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t57}
12-04 08:47:12.548   519   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s607ms
12-04 08:47:16.934   519   533 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 08:47:20.480   519  1712 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 08:47:24.015   519  2283 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 08:47:27.614   519  2169 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 08:47:31.183   519  1093 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 23403
12-04 08:47:31.184   519  1093 I ActivityManager: Killing 23019:org.plentysoftware.maps/u0a192 (adj 0): stop org.plentysoftware.maps due to from pid 23403
12-04 08:47:31.187   519  1093 W ActivityTaskManager: Force removing ActivityRecord{cdaa493 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t57 f}}: app died, no saved state
12-04 08:47:31.554   519   532 I ActivityTaskManager: Add Task{5fd78f3 #57 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{a9037c4 #58 type=standard A=10192:org.plentysoftware.maps}
12-04 08:47:31.561   519   532 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-04 08:47:31.594   519   549 I ActivityManager: Start proc 23413:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-04 08:47:31.697   519   542 W WindowManager: Failed to deliver inset control state change to w=Window{e00f6ef u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-04 08:47:32.002   519   593 W WindowManager: Exception thrown during dispatchAppVisibility Window{e00f6ef u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-04 08:47:32.010   519   593 W WindowManager: Failed to deliver inset control state change to w=Window{e00f6ef u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-04 08:47:32.604   519   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +1s148ms
12-04 08:47:33.249   519  2280 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 08:47:33.366   519  1790 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 08:47:34.624   519   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s375ms
12-04 08:47:48.725   519  2281 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 08:47:54.602   519  2285 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 08:47:59.299   519  2280 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 08:48:03.018   519  2281 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 23607
12-04 08:48:03.020   519  2281 I ActivityManager: Killing 23413:org.plentysoftware.maps/u0a192 (adj 0): stop org.plentysoftware.maps due to from pid 23607
12-04 08:48:03.021   519  2281 W ActivityTaskManager: Force removing ActivityRecord{8ba0e4e u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t58 f}}: app died, no saved state
12-04 08:48:03.214   519   532 W WindowManager: Failed to deliver inset control state change to w=Window{1acc15a u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-04 08:48:03.367   519  1712 I ActivityTaskManager: Add Task{a9037c4 #58 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{5f34373 #59 type=standard A=10192:org.plentysoftware.maps}
12-04 08:48:03.368   519  1712 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-04 08:48:03.490   519   542 W WindowManager: Failed to deliver inset control state change to w=Window{1acc15a u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-04 08:48:03.498   519   549 I ActivityManager: Start proc 23617:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-04 08:48:03.685   519  1712 W WindowManager: Exception thrown during dispatchAppVisibility Window{1acc15a u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-04 08:48:03.689   519  1712 W WindowManager: Failed to deliver inset control state change to w=Window{1acc15a u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-04 08:48:04.252   519   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +915ms
12-04 08:48:04.668   519  1712 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 08:48:04.812   519  1712 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-04 08:48:06.050   519   538 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s383ms
12-04 08:48:20.520   519  2281 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 08:48:24.341   519  2060 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 08:48:28.037   519   958 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-04 08:48:31.550   519   532 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
```
## App log (warnings and errors)
```
--------- beginning of main
12-04 08:48:03.544 23617 23617 W tysoftware.maps: Unexpected CPU variant for x86: x86_64.
12-04 08:48:03.544 23617 23617 W tysoftware.maps: Known variants: atom, sandybridge, silvermont, goldmont, goldmont-plus, tremont, kabylake, default
12-04 08:48:03.548 23617 23617 E tysoftware.maps: Not starting debugger since process cannot load the jdwp agent.
12-04 08:48:03.813 23617 23617 W OpenGLRenderer: Unknown dataspace 0
12-04 08:48:03.911 23617 23640 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-04 08:48:04.342 23617 23617 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: /data/data/org.plentysoftware.maps/files/notes.xml in scope f
12-04 08:48:04.489 23617 23617 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-04 08:48:04.489 23617 23617 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-04 08:48:04.516 23617 23662 W OMcore  : (Thread-10) search/geocoder.cpp:719 CacheWorldLocalities(): Can't find World map file.
12-04 08:48:04.525 23617 23662 W OMcore  : (Thread-10) search/cities_boundaries_table.cpp:52 Load(): Can't find World map file.
12-04 08:48:04.525 23617 23662 W OMcore  : (Thread-10) search/processor.cpp:330 LoadCitiesBoundaries(): Can't load cities boundaries
12-04 08:48:04.553 23617 23617 W OMcore  : (main) power_management/power_manager.cpp:70 Load(): Cannot read power manager config file. Exception: /data/user/0/org.plentysoftware.maps/files/power_manager_config; READ; No such file or directory
12-04 08:48:04.565 23617 23673 W OMcore  : (Thread-11) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-04 08:48:04.566 23617 23673 W OMcore  : (Thread-11) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-04 08:48:04.582 23617 23673 W OMcore  : (Thread-11) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-04 08:48:04.582 23617 23673 W OMcore  : (Thread-11) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-04 08:48:04.673 23617 23617 W TtsPlayer: (main) Failed to get usable languages Locale "eu" is not supported by current TTS engine
12-04 08:48:04.674 23617 23617 W TtsPlayer: (main) Failed to get usable languages Locale "lt" is not supported by current TTS engine
12-04 08:48:04.690 23617 23617 W TtsPlayer: (main) Failed to get usable languages Locale "be" is not supported by current TTS engine
12-04 08:48:04.691 23617 23617 W TtsPlayer: (main) Failed to get usable languages Locale "mk" is not supported by current TTS engine
12-04 08:48:04.694 23617 23617 W TtsPlayer: (main) Failed to get usable languages Locale "fa" is not supported by current TTS engine
12-04 08:48:04.797 23617 23617 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-04 08:48:04.798 23617 23617 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-04 08:48:04.807 23617 23617 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-04 08:48:04.807 23617 23617 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-04 08:48:04.978 23617 23617 E platform: Failed to open rendernode: No such file or directory
12-04 08:48:05.014 23617 23617 W OMcore  : (main) vulkan/vulkan_context_factory.cpp:204 VulkanContextFactory(): Widelines Vulkan feature is not supported.
12-04 08:48:05.744 23617 23699 W OMcore  : (Thread-20) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/symbols/default/arrow-texture.png"
12-04 08:48:05.745 23617 23699 W OMcore  : (Thread-20) platform/platform_android.cpp:125 GetReader(): Can't get reader for: symbols/default/arrow-texture.png in scope rw
12-04 08:48:06.047 23617 23647 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#3) as ready
12-04 08:48:06.047 23617 23647 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#4) as ready
12-04 08:48:06.775 23617 23617 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@151b7ca
12-04 08:48:06.942 23617 23617 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-04 08:48:07.099 23617 23624 W tysoftware.maps: Cleared Reference was only reachable from finalizer (only reported once)
12-04 08:48:07.516 23617 23699 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-s
12-04 08:48:07.516 23617 23699 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-m
12-04 08:48:07.516 23617 23699 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-s
12-04 08:48:07.516 23617 23699 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-m
12-04 08:48:07.516 23617 23699 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-s
12-04 08:48:07.516 23617 23699 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-m
12-04 08:48:07.516 23617 23699 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-s
12-04 08:48:07.516 23617 23699 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-m
12-04 08:48:07.516 23617 23699 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-s
12-04 08:48:07.516 23617 23699 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-m
12-04 08:48:07.516 23617 23699 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-s
12-04 08:48:07.516 23617 23699 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-m
12-04 08:48:07.516 23617 23699 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-s
12-04 08:48:07.516 23617 23699 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-m
12-04 08:48:07.516 23617 23699 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-s
12-04 08:48:07.516 23617 23699 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-m
12-04 08:48:07.516 23617 23699 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-s
12-04 08:48:07.516 23617 23699 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-m
12-04 08:48:09.388 23617 23624 W tysoftware.maps: Suspending all threads took: 6.137ms
12-04 08:48:36.324 23617 23617 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 08:48:36.324 23617 23617 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 08:48:37.157 23617 23617 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 08:48:37.157 23617 23617 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-04 08:48:44.364 23617 23617 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ec7455f
12-04 08:48:44.393 23617 23617 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-04 08:48:44.394 23617 23617 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-04 08:48:44.394 23617 23617 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
