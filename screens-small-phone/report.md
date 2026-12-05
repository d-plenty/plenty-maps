# Plenty Maps screen check

## Problems

- Couldn't get back to the map (see the activity stacks)
- Search (light): no “Contact's address” before typing
- Search (dark): no “Contact's address” before typing


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.10.0
- screen: small-phone, 720x1280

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
- settings: 8 rows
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
  - Accessibility

## Inside Settings pages
- Navigation
  - Roads to avoid, None (opens com.google.android.apps.nexuslauncher)
  - Voice instructions, On (opens com.google.android.apps.nexuslauncher)
  - Android Auto, Off (opens com.google.android.apps.nexuslauncher)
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
  - Export a selection (opens com.google.android.apps.nexuslauncher)
  - Import
  - Import saved places
  - Export all saved places
- About
  - Version, 0.10.0
  - What's new
  - About What's new
  - Licence, GPL-3.0
  - Source code
  - Privacy policy
  - About CoMaps
  - © OpenStreetMap contributors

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

- Search Plenty Maps: changes the screen
- Map styles and layers: changes the screen
- Zoom in: no visible change
- Zoom out: no visible change
- My Position: no visible change
- Home: changes the screen
- Work: changes the screen
- Saved: changes the screen
- Menu: changes the screen

## Plenty Maps not responding

None.

## Couldn't get back to the map (activity stacks)
```
    topResumedActivity=ActivityRecord{3ac9c45 u0 org.plentysoftware.maps/.MapsSettingsActivity t10}

--
    topResumedActivity=ActivityRecord{6f5377 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t11}

--
    topResumedActivity=ActivityRecord{9098a92 u0 org.plentysoftware.maps/.MapsSettingsActivity t12}

--
    topResumedActivity=ActivityRecord{45b87c0 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t13}

--
    topResumedActivity=ActivityRecord{2e134e6 u0 org.plentysoftware.maps/.MapsSettingsActivity t14}

--
```
## Activity manager (Plenty Maps)
```
ISIBLE_WINDOW) result code=0
12-05 15:22:04.289   523  1727 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:22:05.454   523   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s256ms
12-05 15:22:23.682   523  1737 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 16755
12-05 15:22:23.683   523  1737 I ActivityManager: Killing 16436:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 16755
12-05 15:22:23.727   523   941 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 15:22:23.762   523   556 I ActivityManager: Start proc 16763:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 15:22:24.525   523   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +800ms
12-05 15:22:25.054   523  2174 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:22:25.134   523  2174 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:22:26.391   523   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s243ms
12-05 15:22:40.506   523  1980 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 16927
12-05 15:22:40.506   523  1980 I ActivityManager: Killing 16763:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 16927
12-05 15:22:40.564   523  1980 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 15:22:40.598   523   556 I ActivityManager: Start proc 16942:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 15:22:41.273   523   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +716ms
12-05 15:22:41.773   523  1980 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:22:41.854   523  1980 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:22:43.099   523   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s303ms
12-05 15:22:59.504   523  1980 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 15:23:00.121   523   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +621ms
12-05 15:23:00.124   523   984 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:23:00.200   523   984 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:23:01.337   523   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s209ms
12-05 15:23:04.628   523   539 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:23:05.728   523   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s103ms
12-05 15:23:17.318   523   984 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 17262
12-05 15:23:17.319   523   984 I ActivityManager: Killing 16942:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 17262
12-05 15:23:17.394   523  2325 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 15:23:17.426   523   556 I ActivityManager: Start proc 17270:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 15:23:18.053   523   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +664ms
12-05 15:23:18.435   523  2174 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:23:18.550   523   828 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:23:19.818   523   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s352ms
12-05 15:23:36.086   523   791 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 17433
12-05 15:23:36.087   523   791 I ActivityManager: Killing 17270:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 17433
12-05 15:23:36.146   523  2174 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 15:23:36.154   523   556 I ActivityManager: Start proc 17441:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 15:23:36.883   523   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +742ms
12-05 15:23:37.281   523   828 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:23:37.442   523   828 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:23:38.747   523   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s457ms
12-05 15:23:55.030   523   828 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 15:23:55.638   523  2143 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:23:55.730   523  2337 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 15:23:56.988   523   543 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s907ms
```
## App log (warnings and errors)
```
--------- beginning of main
12-05 15:23:36.160 17441 17441 W tysoftware.maps: Unexpected CPU variant for x86: x86_64.
12-05 15:23:36.160 17441 17441 W tysoftware.maps: Known variants: atom, sandybridge, silvermont, goldmont, goldmont-plus, tremont, kabylake, default
12-05 15:23:36.168 17441 17441 E tysoftware.maps: Not starting debugger since process cannot load the jdwp agent.
12-05 15:23:36.511 17441 17441 W OpenGLRenderer: Unknown dataspace 0
12-05 15:23:36.603 17441 17466 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 15:23:36.987 17441 17441 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: /storage/emulated/0/Android/data/org.plentysoftware.maps/files/notes.xml in scope f
12-05 15:23:37.117 17441 17441 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-05 15:23:37.117 17441 17441 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-05 15:23:37.135 17441 17485 W OMcore  : (Thread-10) search/geocoder.cpp:719 CacheWorldLocalities(): Can't find World map file.
12-05 15:23:37.136 17441 17485 W OMcore  : (Thread-10) search/cities_boundaries_table.cpp:52 Load(): Can't find World map file.
12-05 15:23:37.136 17441 17485 W OMcore  : (Thread-10) search/processor.cpp:330 LoadCitiesBoundaries(): Can't load cities boundaries
12-05 15:23:37.164 17441 17441 W OMcore  : (main) power_management/power_manager.cpp:70 Load(): Cannot read power manager config file. Exception: /data/user/0/org.plentysoftware.maps/files/power_manager_config; READ; No such file or directory
12-05 15:23:37.181 17441 17487 W OMcore  : (Thread-11) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 15:23:37.181 17441 17487 W OMcore  : (Thread-11) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 15:23:37.222 17441 17487 W OMcore  : (Thread-11) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 15:23:37.222 17441 17487 W OMcore  : (Thread-11) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 15:23:37.225 17441 17441 W TtsPlayer: (main) Failed to get usable languages Locale "eu" is not supported by current TTS engine
12-05 15:23:37.227 17441 17441 W TtsPlayer: (main) Failed to get usable languages Locale "lt" is not supported by current TTS engine
12-05 15:23:37.237 17441 17441 W TtsPlayer: (main) Failed to get usable languages Locale "be" is not supported by current TTS engine
12-05 15:23:37.238 17441 17441 W TtsPlayer: (main) Failed to get usable languages Locale "mk" is not supported by current TTS engine
12-05 15:23:37.239 17441 17441 W TtsPlayer: (main) Failed to get usable languages Locale "fa" is not supported by current TTS engine
12-05 15:23:37.414 17441 17441 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 15:23:37.420 17441 17441 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 15:23:37.437 17441 17441 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 15:23:37.438 17441 17441 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 15:23:37.683 17441 17441 E platform: Failed to open rendernode: No such file or directory
12-05 15:23:37.697 17441 17441 W OMcore  : (main) vulkan/vulkan_context_factory.cpp:204 VulkanContextFactory(): Widelines Vulkan feature is not supported.
12-05 15:23:38.128 17441 17528 W OMcore  : (Thread-18) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/symbols/default/arrow-texture.png"
12-05 15:23:38.131 17441 17528 W OMcore  : (Thread-18) platform/platform_android.cpp:125 GetReader(): Can't get reader for: symbols/default/arrow-texture.png in scope rw
12-05 15:23:38.720 17441 17472 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#3) as ready
12-05 15:23:38.720 17441 17472 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#4) as ready
12-05 15:23:38.959 17441 17441 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c4819fe
12-05 15:23:38.971 17441 17441 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 15:23:40.050 17441 17528 W OMcore  : (Thread-18) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-s
12-05 15:23:40.068 17441 17528 W OMcore  : (Thread-18) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-m
12-05 15:23:40.069 17441 17528 W OMcore  : (Thread-18) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-s
12-05 15:23:40.069 17441 17528 W OMcore  : (Thread-18) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-m
12-05 15:23:40.069 17441 17528 W OMcore  : (Thread-18) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-s
12-05 15:23:40.069 17441 17528 W OMcore  : (Thread-18) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-m
12-05 15:23:40.069 17441 17528 W OMcore  : (Thread-18) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-s
12-05 15:23:40.069 17441 17528 W OMcore  : (Thread-18) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-m
12-05 15:23:40.070 17441 17528 W OMcore  : (Thread-18) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-s
12-05 15:23:40.070 17441 17528 W OMcore  : (Thread-18) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-m
12-05 15:23:40.070 17441 17528 W OMcore  : (Thread-18) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-s
12-05 15:23:40.070 17441 17528 W OMcore  : (Thread-18) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-m
12-05 15:23:40.070 17441 17528 W OMcore  : (Thread-18) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-s
12-05 15:23:40.070 17441 17528 W OMcore  : (Thread-18) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-m
12-05 15:23:40.070 17441 17528 W OMcore  : (Thread-18) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-s
12-05 15:23:40.070 17441 17528 W OMcore  : (Thread-18) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-m
12-05 15:23:40.070 17441 17528 W OMcore  : (Thread-18) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-s
12-05 15:23:40.070 17441 17528 W OMcore  : (Thread-18) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-m
12-05 15:23:44.402 17441 17447 W tysoftware.maps: Cleared Reference was only reachable from finalizer (only reported once)
12-05 15:23:51.913 17441 17441 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b5e440a
12-05 15:23:55.334 17441 17466 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 15:23:55.634 17441 17441 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 15:23:55.704 17441 17441 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 15:23:55.704 17441 17441 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 15:23:55.724 17441 17441 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 15:23:55.724 17441 17441 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 15:23:56.930 17441 17472 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#10) as ready
12-05 15:23:56.931 17441 17472 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#11) as ready
12-05 15:23:57.512 17441 17441 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@94eb2e4
12-05 15:24:00.485 17441 17441 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 15:24:00.485 17441 17441 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 15:24:00.876 17441 17441 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 15:24:00.876 17441 17441 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 15:24:10.122 17441 17441 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9bb6852
12-05 15:24:10.143 17441 17441 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 15:24:10.143 17441 17441 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 15:24:10.143 17441 17441 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
