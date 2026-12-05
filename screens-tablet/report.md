# Plenty Maps screen check

## Problems

- Couldn't get back to the map (see the activity stacks)


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.9.0
- screen: tablet, 1600x2560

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
- settings: 17 rows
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
  - Accessibility
  - Language and region
  - Notification settings
  - About Notification settings
  - Plenty Connect
  - Advanced
  - About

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
    topResumedActivity=ActivityRecord{5e3d99a u0 org.plentysoftware.maps/.MapsSettingsActivity t10}

--
    topResumedActivity=ActivityRecord{5dadf6a u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t11}

--
    topResumedActivity=ActivityRecord{d36016b u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t12}

--
    topResumedActivity=ActivityRecord{bbeb4ed u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t13}

--
    topResumedActivity=ActivityRecord{de030c4 u0 org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity t14}

--
```
## Activity manager (Plenty Maps)
```
maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:17:48.581   520  1776 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:17:52.943   520   942 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 01:17:54.240   520   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s291ms
12-05 01:17:58.969   520  2661 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:18:02.434   520  1788 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:18:05.790   520  2503 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:18:09.274   520  2503 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:18:12.653   520  1788 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 23831
12-05 01:18:12.653   520  1788 I ActivityManager: Killing 23446:org.plentysoftware.maps/u0a192 (adj 0): stop org.plentysoftware.maps due to from pid 23831
12-05 01:18:12.654   520  1788 W ActivityTaskManager: Force removing ActivityRecord{1feae63 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t57 f}}: app died, no saved state
12-05 01:18:12.857   520   544 W WindowManager: Failed to deliver inset control state change to w=Window{5a8fc8c u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 01:18:12.932   520   593 I ActivityTaskManager: Add Task{ade0ac3 #57 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{91f73a9 #58 type=standard A=10192:org.plentysoftware.maps}
12-05 01:18:12.934   520   593 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 01:18:12.960   520   551 I ActivityManager: Start proc 23840:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 01:18:13.119   520  2485 W WindowManager: Failed to deliver inset control state change to w=Window{5a8fc8c u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 01:18:13.263   520   544 W WindowManager: Failed to deliver inset control state change to w=Window{5a8fc8c u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 01:18:13.269   520   593 W WindowManager: Exception thrown during dispatchAppVisibility Window{5a8fc8c u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 01:18:13.766   520   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +841ms
12-05 01:18:14.101   520   593 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 01:18:14.199   520   593 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 01:18:15.488   520   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s376ms
12-05 01:18:25.697   520  1181 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:18:29.297   520   963 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:18:32.692   520   907 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:18:36.232   520  1181 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 24034
12-05 01:18:36.234   520  1181 I ActivityManager: Killing 23840:org.plentysoftware.maps/u0a192 (adj 0): stop org.plentysoftware.maps due to from pid 24034
12-05 01:18:36.234   520  1181 W ActivityTaskManager: Force removing ActivityRecord{7694781 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t58 f}}: app died, no saved state
12-05 01:18:36.475   520  1181 I ActivityTaskManager: Add Task{91f73a9 #58 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{54f5e95 #59 type=standard A=10192:org.plentysoftware.maps}
12-05 01:18:36.482   520  1181 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 01:18:36.496   520  1729 W WindowManager: Failed to deliver inset control state change to w=Window{fde8b2 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 01:18:36.560   520   551 I ActivityManager: Start proc 24044:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 01:18:36.756   520   942 W WindowManager: Failed to deliver inset control state change to w=Window{fde8b2 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 01:18:36.776   520   544 W WindowManager: Failed to deliver inset control state change to w=Window{fde8b2 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 01:18:36.791   520   907 W WindowManager: Exception thrown during dispatchAppVisibility Window{fde8b2 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 01:18:37.320   520   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +984ms
12-05 01:18:37.591   520   593 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 01:18:37.669   520   593 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 01:18:38.977   520   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s379ms
12-05 01:18:48.211   520  2026 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:18:53.339   520  2026 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:18:58.058   520  1782 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 01:19:01.587   520  1775 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
```
## App log (warnings and errors)
```
--------- beginning of main
12-05 01:18:36.564 24044 24044 W tysoftware.maps: Unexpected CPU variant for x86: x86_64.
12-05 01:18:36.564 24044 24044 W tysoftware.maps: Known variants: atom, sandybridge, silvermont, goldmont, goldmont-plus, tremont, kabylake, default
12-05 01:18:36.565 24044 24044 E tysoftware.maps: Not starting debugger since process cannot load the jdwp agent.
12-05 01:18:37.047 24044 24044 W OpenGLRenderer: Unknown dataspace 0
12-05 01:18:37.075 24044 24069 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 01:18:37.357 24044 24044 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: countries.txt in scope w
12-05 01:18:37.379 24044 24044 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: /storage/emulated/0/Android/data/org.plentysoftware.maps/files/notes.xml in scope f
12-05 01:18:37.484 24044 24044 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-05 01:18:37.485 24044 24044 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-05 01:18:37.498 24044 24091 W OMcore  : (Thread-10) search/geocoder.cpp:719 CacheWorldLocalities(): Can't find World map file.
12-05 01:18:37.498 24044 24091 W OMcore  : (Thread-10) search/cities_boundaries_table.cpp:52 Load(): Can't find World map file.
12-05 01:18:37.498 24044 24091 W OMcore  : (Thread-10) search/processor.cpp:330 LoadCitiesBoundaries(): Can't load cities boundaries
12-05 01:18:37.506 24044 24091 W OMcore  : (Thread-10) platform/platform_android.cpp:125 GetReader(): Can't get reader for: countries.txt in scope w
12-05 01:18:37.507 24044 24044 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: countries.txt in scope w
12-05 01:18:37.509 24044 24044 W OMcore  : (main) power_management/power_manager.cpp:70 Load(): Cannot read power manager config file. Exception: /data/user/0/org.plentysoftware.maps/files/power_manager_config; READ; No such file or directory
12-05 01:18:37.518 24044 24093 W OMcore  : (Thread-11) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 01:18:37.518 24044 24093 W OMcore  : (Thread-11) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 01:18:37.528 24044 24093 W OMcore  : (Thread-11) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 01:18:37.528 24044 24093 W OMcore  : (Thread-11) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 01:18:37.646 24044 24044 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 01:18:37.646 24044 24044 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 01:18:37.666 24044 24044 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 01:18:37.666 24044 24044 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 01:18:37.702 24044 24044 W TtsPlayer: (main) Failed to get usable languages Locale "eu" is not supported by current TTS engine
12-05 01:18:37.704 24044 24044 W TtsPlayer: (main) Failed to get usable languages Locale "lt" is not supported by current TTS engine
12-05 01:18:37.708 24044 24044 W TtsPlayer: (main) Failed to get usable languages Locale "be" is not supported by current TTS engine
12-05 01:18:37.708 24044 24044 W TtsPlayer: (main) Failed to get usable languages Locale "mk" is not supported by current TTS engine
12-05 01:18:37.709 24044 24044 W TtsPlayer: (main) Failed to get usable languages Locale "fa" is not supported by current TTS engine
12-05 01:18:37.888 24044 24044 E platform: Failed to open rendernode: No such file or directory
12-05 01:18:37.902 24044 24044 W OMcore  : (main) vulkan/vulkan_context_factory.cpp:204 VulkanContextFactory(): Widelines Vulkan feature is not supported.
12-05 01:18:38.318 24044 24131 W OMcore  : (Thread-13) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/symbols/default/arrow-texture.png"
12-05 01:18:38.328 24044 24131 W OMcore  : (Thread-13) platform/platform_android.cpp:125 GetReader(): Can't get reader for: symbols/default/arrow-texture.png in scope rw
12-05 01:18:38.968 24044 24077 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#3) as ready
12-05 01:18:38.986 24044 24131 W OMcore  : (Thread-13) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-s
12-05 01:18:38.987 24044 24131 W OMcore  : (Thread-13) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-m
12-05 01:18:38.987 24044 24131 W OMcore  : (Thread-13) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-s
12-05 01:18:38.987 24044 24131 W OMcore  : (Thread-13) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-m
12-05 01:18:38.987 24044 24131 W OMcore  : (Thread-13) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-s
12-05 01:18:38.987 24044 24131 W OMcore  : (Thread-13) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-m
12-05 01:18:38.987 24044 24131 W OMcore  : (Thread-13) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-s
12-05 01:18:38.987 24044 24131 W OMcore  : (Thread-13) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-m
12-05 01:18:38.987 24044 24131 W OMcore  : (Thread-13) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-s
12-05 01:18:38.987 24044 24131 W OMcore  : (Thread-13) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-m
12-05 01:18:38.987 24044 24131 W OMcore  : (Thread-13) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-s
12-05 01:18:38.987 24044 24131 W OMcore  : (Thread-13) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-m
12-05 01:18:38.987 24044 24131 W OMcore  : (Thread-13) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-s
12-05 01:18:38.987 24044 24131 W OMcore  : (Thread-13) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-m
12-05 01:18:38.987 24044 24131 W OMcore  : (Thread-13) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-s
12-05 01:18:38.987 24044 24131 W OMcore  : (Thread-13) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-m
12-05 01:18:38.987 24044 24131 W OMcore  : (Thread-13) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-s
12-05 01:18:38.987 24044 24131 W OMcore  : (Thread-13) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-m
12-05 01:18:39.182 24044 24044 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@cc51610
12-05 01:18:39.238 24044 24044 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 01:18:47.770 24044 24050 W tysoftware.maps: Cleared Reference was only reachable from finalizer (only reported once)
12-05 01:19:05.929 24044 24044 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 01:19:05.929 24044 24044 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 01:19:06.370 24044 24044 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 01:19:06.370 24044 24044 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 01:19:13.903 24044 24044 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4a8d86f
12-05 01:19:13.910 24044 24044 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 01:19:13.911 24044 24044 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 01:19:13.911 24044 24044 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
