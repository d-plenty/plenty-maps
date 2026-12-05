# Plenty Maps screen check

## Problems

- Couldn't get back to the map (see the activity stacks)


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.10.0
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
  - Your data

## Inside Settings pages
- Navigation
  - Roads to avoid, None (opens com.google.android.apps.nexuslauncher)
- Map look
  - Dark map, Follow phone (opens com.google.android.apps.nexuslauncher)
- Offline maps and storage
  - Update maps by themselves, Off (opens com.google.android.apps.nexuslauncher)
- Map privacy
  - About Search history (opens com.google.android.apps.nexuslauncher)
- Map engine
  - Custom map server, CoMaps (opens com.google.android.apps.nexuslauncher)
- Your data
  - Export everything (opens com.google.android.apps.nexuslauncher)
- About
  - Got it (opens com.google.android.apps.nexuslauncher)

## More screens (light)
- search: History, Contact's address and the categories under it
- place page: opened
- directions: opened
- route options: opened
- download maps: opened
- layers: opened
- a saved list: opened

## More screens (dark)
- saved: opened
- menu: opened
- search: History, Contact's address and the categories under it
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
    topResumedActivity=ActivityRecord{1f9b8e0 u0 org.plentysoftware.maps/.MapsSettingsActivity t10}

--
    topResumedActivity=ActivityRecord{30ca974 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t11}

--
    topResumedActivity=ActivityRecord{3c84803 u0 org.plentysoftware.maps/.MapsSettingsActivity t12}

--
    topResumedActivity=ActivityRecord{3c37666 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t13}

--
    topResumedActivity=ActivityRecord{5dfd9ce u0 org.plentysoftware.maps/.MapsSettingsActivity t14}

--
```
## Activity manager (Plenty Maps)
```
ntysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 13:04:04.918   519   594 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 13:04:09.252   519   877 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:04:10.482   519   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s229ms
12-05 13:04:15.122   519   877 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 13:04:18.751   519  2777 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 13:04:22.171   519  2777 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 13:04:25.697   519  1795 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 13:04:29.239   519   536 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 29469
12-05 13:04:29.244   519   536 I ActivityManager: Killing 29091:org.plentysoftware.maps/u0a192 (adj 0): stop org.plentysoftware.maps due to from pid 29469
12-05 13:04:29.244   519   536 W ActivityTaskManager: Force removing ActivityRecord{401dc53 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t72 f}}: app died, no saved state
12-05 13:04:29.515   519   546 W WindowManager: Failed to deliver inset control state change to w=Window{9466ebc u0 org.plentysoftware.maps/app.organicmaps.MwmActivity}
12-05 13:04:29.761   519   877 I ActivityTaskManager: Add Task{bc0de04 #72 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{15db2bb #73 type=standard A=10192:org.plentysoftware.maps}
12-05 13:04:29.763   519   877 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 13:04:29.788   519   553 I ActivityManager: Start proc 29479:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 13:04:29.844   519   546 W WindowManager: Failed to deliver inset control state change to w=Window{9466ebc u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 13:04:30.017   519  1391 W WindowManager: Exception thrown during dispatchAppVisibility Window{9466ebc u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 13:04:30.019   519  1391 W WindowManager: Failed to deliver inset control state change to w=Window{9466ebc u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 13:04:30.535   519   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +955ms
12-05 13:04:30.971   519  2691 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:04:31.114   519  2777 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:04:32.300   519   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s330ms
12-05 13:04:42.111   519  1795 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 13:04:45.712   519   594 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 13:04:49.248   519  1278 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 13:04:52.959   519  2221 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 29671
12-05 13:04:52.961   519  2221 I ActivityManager: Killing 29479:org.plentysoftware.maps/u0a192 (adj 0): stop org.plentysoftware.maps due to from pid 29671
12-05 13:04:52.962   519  2221 W ActivityTaskManager: Force removing ActivityRecord{8d5302f u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t73 f}}: app died, no saved state
12-05 13:04:53.171   519   546 W WindowManager: Failed to deliver inset control state change to w=Window{23ef341 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity}
12-05 13:04:53.291   519  2221 I ActivityTaskManager: Add Task{15db2bb #73 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{9a0c97d #74 type=standard A=10192:org.plentysoftware.maps}
12-05 13:04:53.292   519  2221 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 13:04:53.304   519   553 I ActivityManager: Start proc 29681:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 13:04:53.516   519   546 W WindowManager: Failed to deliver inset control state change to w=Window{23ef341 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 13:04:53.601   519  2062 W WindowManager: Exception thrown during dispatchAppVisibility Window{23ef341 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 13:04:53.605   519  2062 W WindowManager: Failed to deliver inset control state change to w=Window{23ef341 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 13:04:54.077   519   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +804ms
12-05 13:04:54.368   519   877 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:04:54.502   519   877 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:04:55.706   519   542 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s336ms
12-05 13:05:04.706   519  1654 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 13:05:08.163   519  1387 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 13:05:11.696   519  2669 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 13:05:15.059   519  2502 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
```
## App log (warnings and errors)
```
--------- beginning of main
12-05 13:04:53.461 29681 29681 W tysoftware.maps: Unexpected CPU variant for x86: x86_64.
12-05 13:04:53.461 29681 29681 W tysoftware.maps: Known variants: atom, sandybridge, silvermont, goldmont, goldmont-plus, tremont, kabylake, default
12-05 13:04:53.464 29681 29681 E tysoftware.maps: Not starting debugger since process cannot load the jdwp agent.
12-05 13:04:53.739 29681 29681 W OpenGLRenderer: Unknown dataspace 0
12-05 13:04:53.846 29681 29703 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 13:04:54.141 29681 29681 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: /storage/emulated/0/Android/data/org.plentysoftware.maps/files/notes.xml in scope f
12-05 13:04:54.304 29681 29681 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-05 13:04:54.304 29681 29681 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-05 13:04:54.317 29681 29722 W OMcore  : (Thread-10) search/geocoder.cpp:719 CacheWorldLocalities(): Can't find World map file.
12-05 13:04:54.317 29681 29722 W OMcore  : (Thread-10) search/cities_boundaries_table.cpp:52 Load(): Can't find World map file.
12-05 13:04:54.317 29681 29722 W OMcore  : (Thread-10) search/processor.cpp:330 LoadCitiesBoundaries(): Can't load cities boundaries
12-05 13:04:54.338 29681 29681 W OMcore  : (main) power_management/power_manager.cpp:70 Load(): Cannot read power manager config file. Exception: /data/user/0/org.plentysoftware.maps/files/power_manager_config; READ; No such file or directory
12-05 13:04:54.348 29681 29724 W OMcore  : (Thread-11) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 13:04:54.348 29681 29724 W OMcore  : (Thread-11) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 13:04:54.361 29681 29724 W OMcore  : (Thread-11) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 13:04:54.361 29681 29724 W OMcore  : (Thread-11) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 13:04:54.369 29681 29724 E OMcore  : (Thread-12) core/jni_helper.cpp:113 GetEnvSafe(): Can't get JNIEnv. Is the thread attached to JVM? -2
12-05 13:04:54.372 29681 29681 W TtsPlayer: (main) Failed to get usable languages Locale "eu" is not supported by current TTS engine
12-05 13:04:54.373 29681 29681 W TtsPlayer: (main) Failed to get usable languages Locale "lt" is not supported by current TTS engine
12-05 13:04:54.376 29681 29681 W TtsPlayer: (main) Failed to get usable languages Locale "be" is not supported by current TTS engine
12-05 13:04:54.378 29681 29681 W TtsPlayer: (main) Failed to get usable languages Locale "mk" is not supported by current TTS engine
12-05 13:04:54.378 29681 29681 W TtsPlayer: (main) Failed to get usable languages Locale "fa" is not supported by current TTS engine
12-05 13:04:54.485 29681 29681 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 13:04:54.485 29681 29681 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 13:04:54.496 29681 29681 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 13:04:54.496 29681 29681 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 13:04:54.655 29681 29681 E platform: Failed to open rendernode: No such file or directory
12-05 13:04:54.682 29681 29681 W OMcore  : (main) vulkan/vulkan_context_factory.cpp:204 VulkanContextFactory(): Widelines Vulkan feature is not supported.
12-05 13:04:55.155 29681 29763 W OMcore  : (Thread-21) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/symbols/default/arrow-texture.png"
12-05 13:04:55.155 29681 29763 W OMcore  : (Thread-21) platform/platform_android.cpp:125 GetReader(): Can't get reader for: symbols/default/arrow-texture.png in scope rw
12-05 13:04:55.466 29681 29763 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-s
12-05 13:04:55.466 29681 29763 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-m
12-05 13:04:55.466 29681 29763 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-s
12-05 13:04:55.466 29681 29763 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-m
12-05 13:04:55.466 29681 29763 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-s
12-05 13:04:55.466 29681 29763 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-m
12-05 13:04:55.466 29681 29763 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-s
12-05 13:04:55.466 29681 29763 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-m
12-05 13:04:55.466 29681 29763 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-s
12-05 13:04:55.466 29681 29763 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-m
12-05 13:04:55.466 29681 29763 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-s
12-05 13:04:55.466 29681 29763 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-m
12-05 13:04:55.466 29681 29763 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-s
12-05 13:04:55.466 29681 29763 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-m
12-05 13:04:55.466 29681 29763 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-s
12-05 13:04:55.466 29681 29763 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-m
12-05 13:04:55.466 29681 29763 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-s
12-05 13:04:55.466 29681 29763 W OMcore  : (Thread-21) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-m
12-05 13:04:55.979 29681 29681 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 13:04:56.093 29681 29681 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@806291f
12-05 13:05:05.522 29681 29688 W tysoftware.maps: Cleared Reference was only reachable from finalizer (only reported once)
12-05 13:05:19.447 29681 29681 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 13:05:19.447 29681 29681 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 13:05:19.846 29681 29681 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 13:05:19.846 29681 29681 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 13:05:26.552 29681 29681 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@71aa3aa
12-05 13:05:26.562 29681 29681 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 13:05:26.564 29681 29681 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 13:05:26.564 29681 29681 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
