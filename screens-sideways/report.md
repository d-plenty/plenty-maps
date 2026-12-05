# Plenty Maps screen check

## Problems

- Couldn't get back to the map (see the activity stacks)
- Place card (light): no Directions button
- Place card (dark): no Directions button


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.10.0
- screen: sideways, 2400x1080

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
- settings: 5 rows
  - Search settings
  - Navigation
  - Voice instructions
  - Map look
  - Map buttons
  - Home, Not set
  - Work, Not set
  - OpenStreetMap account

## Inside Settings pages
- Navigation
  - Roads to avoid, None (opens com.google.android.apps.nexuslauncher)
  - Voice instructions, On (opens com.google.android.apps.nexuslauncher)
- Map look
  - Dark map, Follow phone (opens com.google.android.apps.nexuslauncher)
  - Font size for map labels, Normal (opens com.google.android.apps.nexuslauncher)
  - Map language, Auto (opens com.google.android.apps.nexuslauncher)
- Offline maps and storage
  - Update maps by themselves, Off (opens com.google.android.apps.nexuslauncher)
  - Mobile internet, Always ask (opens com.google.android.apps.nexuslauncher)
  - Save maps to, Internal shared storage (opens com.google.android.apps.nexuslauncher)
- Map privacy
- Map engine
  - Custom map server, CoMaps (opens com.google.android.apps.nexuslauncher)
  - Automatically open third-party links (opens com.google.android.apps.nexuslauncher)
- Your data
  - Export everything (opens com.google.android.apps.nexuslauncher)
  - Import (opens com.google.android.apps.nexuslauncher)
- About
  - Version, 0.10.0 (opens com.google.android.apps.nexuslauncher)
  - What's new (opens com.google.android.apps.nexuslauncher)
  - Privacy policy (opens com.google.android.apps.nexuslauncher)

## More screens (light)
- search: History, Contacts and the categories under it
- place page: opened
- directions: **button not found**
- download maps: opened
- layers: opened
- a saved list: opened

## More screens (dark)
- saved: opened
- menu: opened
- search: History, Contacts and the categories under it
- place page: opened
- directions: **button not found**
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
    topResumedActivity=ActivityRecord{9df9e4c u0 org.plentysoftware.maps/.MapsSettingsActivity t10}

--
    topResumedActivity=ActivityRecord{92d56af u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t11}

--
    topResumedActivity=ActivityRecord{78cd846 u0 org.plentysoftware.maps/.MapsSettingsActivity t12}

--
    topResumedActivity=ActivityRecord{c85034c u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t13}

--
    topResumedActivity=ActivityRecord{ad9f0e7 u0 org.plentysoftware.maps/.MapsSettingsActivity t14}

--
```
## Activity manager (Plenty Maps)
```
maps/app.organicmaps.MwmActivity for user 0: +1s321ms
12-05 23:02:12.944   517  2190 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:02:16.779   517  2181 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:02:20.381   517  1585 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:02:24.018   517   531 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:02:28.736   517  2167 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 23:02:30.128   517   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s464ms
12-05 23:02:34.787   517  2194 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:02:38.414   517   817 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:02:42.253   517  2183 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:02:45.905   517  1808 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:02:49.583   517  2171 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 20869
12-05 23:02:49.588   517  2171 I ActivityManager: Killing 20469:org.plentysoftware.maps/u0a192 (adj 0): stop org.plentysoftware.maps due to from pid 20869
12-05 23:02:49.593   517  2171 W ActivityTaskManager: Force removing ActivityRecord{da74913 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t104 f}}: app died, no saved state
12-05 23:02:49.691   517   540 W WindowManager: Failed to deliver inset control state change to w=Window{c33636f u0 org.plentysoftware.maps/app.organicmaps.MwmActivity}
12-05 23:02:49.858   517  2167 W WindowManager: Exception thrown during dispatchAppVisibility Window{c33636f u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 23:02:49.950   517  2188 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 23:02:49.961   517   549 I ActivityManager: Start proc 20881:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 23:02:50.549   517   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +602ms
12-05 23:02:50.971   517   930 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 23:02:51.168   517  2174 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 23:02:52.513   517   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s534ms
12-05 23:03:04.995   517   996 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:03:08.598   517  1622 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:03:12.198   517   996 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:03:15.876   517  2174 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 21097
12-05 23:03:15.881   517  2174 I ActivityManager: Killing 20881:org.plentysoftware.maps/u0a192 (adj 0): stop org.plentysoftware.maps due to from pid 21097
12-05 23:03:15.882   517  2174 W ActivityTaskManager: Force removing ActivityRecord{f9bb929 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t105 f}}: app died, no saved state
12-05 23:03:16.088   517   996 I ActivityTaskManager: Add Task{9d52354 #105 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{dac41cc #106 type=standard A=10192:org.plentysoftware.maps}
12-05 23:03:16.103   517   996 W WindowManager: Failed to deliver inset control state change to w=Window{6bf246b u0 org.plentysoftware.maps/app.organicmaps.MwmActivity}
12-05 23:03:16.111   517   996 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 23:03:16.169   517   549 I ActivityManager: Start proc 21108:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 23:03:16.215   517   540 W WindowManager: Failed to deliver inset control state change to w=Window{6bf246b u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 23:03:16.276   517  2174 W WindowManager: Exception thrown during dispatchAppVisibility Window{6bf246b u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 23:03:16.281   517  2174 W WindowManager: Failed to deliver inset control state change to w=Window{6bf246b u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 23:03:16.783   517   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +778ms
12-05 23:03:17.257   517   996 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 23:03:17.356   517   996 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 23:03:18.633   517   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s367ms
12-05 23:03:31.037   517  1918 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:03:34.741   517  1622 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:03:38.323   517  2174 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:03:41.947   517   530 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
```
## App log (warnings and errors)
```
--------- beginning of main
12-05 23:03:16.159 21108 21108 W tysoftware.maps: Unexpected CPU variant for x86: x86_64.
12-05 23:03:16.159 21108 21108 W tysoftware.maps: Known variants: atom, sandybridge, silvermont, goldmont, goldmont-plus, tremont, kabylake, default
12-05 23:03:16.164 21108 21108 E tysoftware.maps: Not starting debugger since process cannot load the jdwp agent.
12-05 23:03:16.403 21108 21108 W OpenGLRenderer: Unknown dataspace 0
12-05 23:03:16.463 21108 21133 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 23:03:16.875 21108 21108 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: /storage/emulated/0/Android/data/org.plentysoftware.maps/files/notes.xml in scope f
12-05 23:03:17.013 21108 21108 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-05 23:03:17.013 21108 21108 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-05 23:03:17.034 21108 21153 W OMcore  : (Thread-10) search/geocoder.cpp:719 CacheWorldLocalities(): Can't find World map file.
12-05 23:03:17.035 21108 21153 W OMcore  : (Thread-10) search/cities_boundaries_table.cpp:52 Load(): Can't find World map file.
12-05 23:03:17.035 21108 21153 W OMcore  : (Thread-10) search/processor.cpp:330 LoadCitiesBoundaries(): Can't load cities boundaries
12-05 23:03:17.065 21108 21108 W OMcore  : (main) power_management/power_manager.cpp:70 Load(): Cannot read power manager config file. Exception: /data/user/0/org.plentysoftware.maps/files/power_manager_config; READ; No such file or directory
12-05 23:03:17.114 21108 21108 W TtsPlayer: (main) Failed to get usable languages Locale "eu" is not supported by current TTS engine
12-05 23:03:17.117 21108 21108 W TtsPlayer: (main) Failed to get usable languages Locale "lt" is not supported by current TTS engine
12-05 23:03:17.121 21108 21108 W TtsPlayer: (main) Failed to get usable languages Locale "be" is not supported by current TTS engine
12-05 23:03:17.122 21108 21108 W TtsPlayer: (main) Failed to get usable languages Locale "mk" is not supported by current TTS engine
12-05 23:03:17.125 21108 21108 W TtsPlayer: (main) Failed to get usable languages Locale "fa" is not supported by current TTS engine
12-05 23:03:17.152 21108 21155 W OMcore  : (Thread-11) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 23:03:17.153 21108 21155 W OMcore  : (Thread-11) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 23:03:17.195 21108 21155 W OMcore  : (Thread-11) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 23:03:17.195 21108 21155 W OMcore  : (Thread-11) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 23:03:17.329 21108 21108 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 23:03:17.329 21108 21108 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 23:03:17.349 21108 21108 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 23:03:17.349 21108 21108 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 23:03:17.582 21108 21108 E platform: Failed to open rendernode: No such file or directory
12-05 23:03:17.592 21108 21108 W OMcore  : (main) vulkan/vulkan_context_factory.cpp:204 VulkanContextFactory(): Widelines Vulkan feature is not supported.
12-05 23:03:18.154 21108 21196 W OMcore  : (Thread-15) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/symbols/default/arrow-texture.png"
12-05 23:03:18.154 21108 21196 W OMcore  : (Thread-15) platform/platform_android.cpp:125 GetReader(): Can't get reader for: symbols/default/arrow-texture.png in scope rw
12-05 23:03:18.614 21108 21196 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-s
12-05 23:03:18.614 21108 21196 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-m
12-05 23:03:18.614 21108 21196 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-s
12-05 23:03:18.614 21108 21196 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-m
12-05 23:03:18.614 21108 21196 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-s
12-05 23:03:18.614 21108 21196 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-m
12-05 23:03:18.614 21108 21196 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-s
12-05 23:03:18.614 21108 21196 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-m
12-05 23:03:18.614 21108 21196 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-s
12-05 23:03:18.614 21108 21196 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-m
12-05 23:03:18.614 21108 21196 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-s
12-05 23:03:18.614 21108 21196 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-m
12-05 23:03:18.614 21108 21196 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-s
12-05 23:03:18.615 21108 21196 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-m
12-05 23:03:18.615 21108 21196 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-s
12-05 23:03:18.615 21108 21196 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-m
12-05 23:03:18.615 21108 21196 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-s
12-05 23:03:18.615 21108 21196 W OMcore  : (Thread-15) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-m
12-05 23:03:18.616 21108 21139 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#3) as ready
12-05 23:03:18.616 21108 21139 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#4) as ready
12-05 23:03:19.017 21108 21108 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@76c9599
12-05 23:03:19.052 21108 21108 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 23:03:22.050 21108 21114 W tysoftware.maps: Cleared Reference was only reachable from finalizer (only reported once)
12-05 23:03:46.405 21108 21108 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 23:03:46.405 21108 21108 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 23:03:46.986 21108 21108 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 23:03:46.986 21108 21108 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 23:03:53.626 21108 21108 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d48d120
12-05 23:03:53.634 21108 21108 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 23:03:53.634 21108 21108 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 23:03:53.634 21108 21108 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
