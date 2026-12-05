# Plenty Maps screen check

## Problems

- Couldn't get back to the map (see the activity stacks)


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.10.0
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
  - About

## Inside Settings pages
- Navigation
  - Roads to avoid, None (opens com.google.android.apps.nexuslauncher)
  - Voice instructions, On (opens com.google.android.apps.nexuslauncher)
  - Android Auto, Off (opens com.google.android.apps.nexuslauncher)
- Map look
  - Dark map, Follow phone (opens com.google.android.apps.nexuslauncher)
  - Font size for map labels, Normal (opens com.google.android.apps.nexuslauncher)
  - Map language, Auto (opens com.google.android.apps.nexuslauncher)
  - Alternative map languages, Prefer and only use where native (opens com.google.android.apps.nexuslauncher)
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
  - Import (opens com.google.android.apps.nexuslauncher)
  - Move your data (opens com.google.android.apps.nexuslauncher)
  - Import saved places (opens com.google.android.apps.nexuslauncher)
  - Export all saved places (opens com.google.android.apps.nexuslauncher)
  - Restore from a backup (opens com.google.android.apps.nexuslauncher)
  - Your lists and tracks (opens com.google.android.apps.nexuslauncher)
- About
  - Version, 0.10.0 (opens com.google.android.apps.nexuslauncher)
  - What's new (opens com.google.android.apps.nexuslauncher)
  - About What's new (opens com.google.android.apps.nexuslauncher)
  - Licence, GPL-3.0 (opens com.google.android.apps.nexuslauncher)
  - Source code (opens com.google.android.apps.nexuslauncher)
  - Privacy policy (opens com.google.android.apps.nexuslauncher)
  - About CoMaps (opens com.google.android.apps.nexuslauncher)
  - © OpenStreetMap contributors (opens com.google.android.apps.nexuslauncher)

## More screens (light)
- search: History, Contacts and the categories under it
- place page: opened
- directions: opened
- route options: opened
- download maps: opened
- layers: opened
- a saved list: opened

## More screens (dark)
- saved: opened
- menu: opened
- search: History, Contacts and the categories under it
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
    topResumedActivity=ActivityRecord{c02344b u0 org.plentysoftware.maps/.MapsSettingsActivity t10}

--
    topResumedActivity=ActivityRecord{9f0bf4a u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t11}

--
    topResumedActivity=ActivityRecord{ef1500e u0 org.plentysoftware.maps/.MapsSettingsActivity t12}

--
    topResumedActivity=ActivityRecord{3af072c u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t13}

--
    topResumedActivity=ActivityRecord{8c639ae u0 org.plentysoftware.maps/.MapsSettingsActivity t14}

--
```
## Activity manager (Plenty Maps)
```
 918 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:11:02.221   522  2271 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 23:11:02.721   522   544 W ActivityTaskManager: Activity top resumed state loss timeout for ActivityRecord{7654f7a u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t133}
12-05 23:11:02.722   522   544 W ActivityTaskManager: Activity pause timeout for ActivityRecord{7654f7a u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t133}
12-05 23:11:03.923   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s664ms
12-05 23:11:08.576   522   918 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:11:12.150   522  2271 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:11:15.548   522  2272 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:11:19.350   522  1371 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:11:22.891   522  1371 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 24352
12-05 23:11:22.903   522  1371 I ActivityManager: Killing 23958:org.plentysoftware.maps/u0a192 (adj 0): stop org.plentysoftware.maps due to from pid 24352
12-05 23:11:22.904   522  1371 W ActivityTaskManager: Force removing ActivityRecord{7654f7a u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t133 f}}: app died, no saved state
12-05 23:11:23.129   522   545 W WindowManager: Failed to deliver inset control state change to w=Window{8e2d707 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity}
12-05 23:11:23.180   522   825 I ActivityTaskManager: Add Task{19e904c #133 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{b742ff8 #134 type=standard A=10192:org.plentysoftware.maps}
12-05 23:11:23.183   522   825 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 23:11:23.184   522   544 W ActivityManager: ProcessRecord{34ad877 0:org.plentysoftware.maps/u0a192} is attached to a previous process 23958
12-05 23:11:23.301   522   552 I ActivityManager: Start proc 24363:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 23:11:23.527   522  2270 W WindowManager: Failed to deliver inset control state change to w=Window{8e2d707 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 23:11:23.566   522  2270 W WindowManager: Failed to deliver inset control state change to w=Window{8e2d707 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 23:11:23.691   522  2260 W WindowManager: Exception thrown during dispatchAppVisibility Window{8e2d707 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 23:11:24.298   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +1s149ms
12-05 23:11:24.749   522   904 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 23:11:24.836   522   904 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 23:11:26.078   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s327ms
12-05 23:11:37.863   522  2048 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:11:41.627   522  2045 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:11:45.341   522   825 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:11:48.905   522  2270 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 24568
12-05 23:11:48.911   522  2270 I ActivityManager: Killing 24363:org.plentysoftware.maps/u0a192 (adj 0): stop org.plentysoftware.maps due to from pid 24568
12-05 23:11:48.912   522  2270 W ActivityTaskManager: Force removing ActivityRecord{b44afad u0 org.plentysoftware.maps/app.organicmaps.MwmActivity t134 f}}: app died, no saved state
12-05 23:11:49.169   522   545 W WindowManager: Failed to deliver inset control state change to w=Window{d2999a9 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity}
12-05 23:11:49.305   522  1799 I ActivityTaskManager: Add Task{b742ff8 #134 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{260dc2a #135 type=standard A=10192:org.plentysoftware.maps}
12-05 23:11:49.314   522  1799 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 23:11:49.350   522   552 I ActivityManager: Start proc 24578:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 23:11:49.399   522  2048 W WindowManager: Exception thrown during dispatchAppVisibility Window{d2999a9 u0 org.plentysoftware.maps/app.organicmaps.MwmActivity EXITING}
12-05 23:11:50.219   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +956ms
12-05 23:11:50.631   522  2271 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 23:11:50.773   522  2271 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 23:11:51.975   522   541 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s343ms
12-05 23:12:03.732   522  2048 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:12:07.518   522  2031 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:12:11.480   522  2217 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
12-05 23:12:15.253   522  2271 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=3
```
## App log (warnings and errors)
```
--------- beginning of main
12-05 23:11:49.385 24578 24578 W tysoftware.maps: Unexpected CPU variant for x86: x86_64.
12-05 23:11:49.385 24578 24578 W tysoftware.maps: Known variants: atom, sandybridge, silvermont, goldmont, goldmont-plus, tremont, kabylake, default
12-05 23:11:49.531 24578 24578 E tysoftware.maps: Not starting debugger since process cannot load the jdwp agent.
12-05 23:11:49.876 24578 24578 W OpenGLRenderer: Unknown dataspace 0
12-05 23:11:49.943 24578 24605 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 23:11:50.294 24578 24578 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: /storage/emulated/0/Android/data/org.plentysoftware.maps/files/notes.xml in scope f
12-05 23:11:50.437 24578 24578 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-05 23:11:50.437 24578 24578 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-05 23:11:50.464 24578 24628 W OMcore  : (Thread-10) search/geocoder.cpp:719 CacheWorldLocalities(): Can't find World map file.
12-05 23:11:50.464 24578 24628 W OMcore  : (Thread-10) search/cities_boundaries_table.cpp:52 Load(): Can't find World map file.
12-05 23:11:50.464 24578 24628 W OMcore  : (Thread-10) search/processor.cpp:330 LoadCitiesBoundaries(): Can't load cities boundaries
12-05 23:11:50.505 24578 24578 W OMcore  : (main) power_management/power_manager.cpp:70 Load(): Cannot read power manager config file. Exception: /data/user/0/org.plentysoftware.maps/files/power_manager_config; READ; No such file or directory
12-05 23:11:50.560 24578 24630 W OMcore  : (Thread-11) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 23:11:50.560 24578 24630 W OMcore  : (Thread-11) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 23:11:50.576 24578 24630 W OMcore  : (Thread-11) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 23:11:50.576 24578 24630 W OMcore  : (Thread-11) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 23:11:50.665 24578 24578 W TtsPlayer: (main) Failed to get usable languages Locale "eu" is not supported by current TTS engine
12-05 23:11:50.672 24578 24578 W TtsPlayer: (main) Failed to get usable languages Locale "lt" is not supported by current TTS engine
12-05 23:11:50.679 24578 24578 W TtsPlayer: (main) Failed to get usable languages Locale "be" is not supported by current TTS engine
12-05 23:11:50.679 24578 24578 W TtsPlayer: (main) Failed to get usable languages Locale "mk" is not supported by current TTS engine
12-05 23:11:50.681 24578 24578 W TtsPlayer: (main) Failed to get usable languages Locale "fa" is not supported by current TTS engine
12-05 23:11:50.761 24578 24578 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 23:11:50.761 24578 24578 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 23:11:50.770 24578 24578 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 23:11:50.770 24578 24578 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 23:11:50.899 24578 24578 E platform: Failed to open rendernode: No such file or directory
12-05 23:11:50.937 24578 24578 W OMcore  : (main) vulkan/vulkan_context_factory.cpp:204 VulkanContextFactory(): Widelines Vulkan feature is not supported.
12-05 23:11:51.752 24578 24666 W OMcore  : (Thread-19) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/symbols/default/arrow-texture.png"
12-05 23:11:51.752 24578 24666 W OMcore  : (Thread-19) platform/platform_android.cpp:125 GetReader(): Can't get reader for: symbols/default/arrow-texture.png in scope rw
12-05 23:11:51.969 24578 24610 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#3) as ready
12-05 23:11:51.969 24578 24610 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#4) as ready
12-05 23:11:52.140 24578 24666 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-s
12-05 23:11:52.146 24578 24666 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-m
12-05 23:11:52.146 24578 24666 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-s
12-05 23:11:52.146 24578 24666 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-m
12-05 23:11:52.147 24578 24666 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-s
12-05 23:11:52.147 24578 24666 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-m
12-05 23:11:52.147 24578 24666 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-s
12-05 23:11:52.147 24578 24666 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-m
12-05 23:11:52.147 24578 24666 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-s
12-05 23:11:52.147 24578 24666 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-m
12-05 23:11:52.147 24578 24666 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-s
12-05 23:11:52.147 24578 24666 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-m
12-05 23:11:52.147 24578 24666 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-s
12-05 23:11:52.147 24578 24666 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-m
12-05 23:11:52.147 24578 24666 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-s
12-05 23:11:52.147 24578 24666 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-m
12-05 23:11:52.147 24578 24666 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-s
12-05 23:11:52.148 24578 24666 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-m
12-05 23:11:52.601 24578 24578 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@78cc72d
12-05 23:11:52.608 24578 24578 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 23:11:53.736 24578 24585 W tysoftware.maps: Cleared Reference was only reachable from finalizer (only reported once)
12-05 23:12:20.013 24578 24578 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 23:12:20.013 24578 24578 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 23:12:20.669 24578 24578 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 23:12:20.669 24578 24578 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 23:12:28.659 24578 24578 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ee38884
12-05 23:12:28.669 24578 24578 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 23:12:28.670 24578 24578 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 23:12:28.670 24578 24578 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
