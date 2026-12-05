# Plenty Maps screen check

## Problems

- Couldn't get back to the map (see the activity stacks)
- Place card (light): no Directions button
- Place card (dark): no Directions button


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
  - Roads to avoid, None
  - Voice instructions, On
  - Android Auto, Off (opens com.android.chrome)
- Map look
  - Dark map, Follow phone
  - Font size for map labels, Normal
  - Map language, Auto
  - Alternative map languages, Prefer and only use where native
- Offline maps and storage
  - Update maps by themselves, Off
  - Mobile internet, Always ask
  - Save maps to, Internal shared storage
- Map privacy
- Map engine
  - Custom map server, CoMaps
  - Automatically open third-party links (opens com.android.settings)
- Your data
  - Export everything
  - Export a selection
  - Import (opens com.google.android.documentsui)
  - Move your data
  - Import saved places
  - Export all saved places
  - Restore from a backup
  - Your lists and tracks
- About
  - Version, 0.10.0
  - What's new
  - About What's new
  - Licence, GPL-3.0
  - Source code
  - Privacy policy
  - About CoMaps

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

- Search Plenty Maps: changes the screen
- Map styles and layers: changes the screen
- Zoom in: changes the screen
- Zoom out: changes the screen
- My Position: changes the screen
- Home: changes the screen
- Work: changes the screen
- Saved: changes the screen
- Menu: changes the screen

## Plenty Maps not responding

None.

## Couldn't get back to the map (activity stacks)
```
      topResumedActivity=ActivityRecord{f7a564c u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
      topResumedActivity=ActivityRecord{f7a564c u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
      topResumedActivity=ActivityRecord{f7a564c u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
      topResumedActivity=ActivityRecord{f7a564c u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
      topResumedActivity=ActivityRecord{f7a564c u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
```
## Activity manager (Plenty Maps)
```
I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:14:36.674   519   908 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:14:37.828   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s252ms
12-05 22:14:58.359   519  2178 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 958
12-05 22:14:58.359   519  2178 I ActivityManager: Killing 32762:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 958
12-05 22:14:58.421   519  2445 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 22:14:58.453   519   547 I ActivityManager: Start proc 974:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 22:14:59.282   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +871ms
12-05 22:14:59.772   519  1718 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:14:59.843   519  1718 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:15:01.009   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s237ms
12-05 22:15:15.317   519   533 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 1248
12-05 22:15:15.319   519   533 I ActivityManager: Killing 974:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 1248
12-05 22:15:15.380   519   533 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 22:15:15.417   519   547 I ActivityManager: Start proc 1257:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 22:15:16.190   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +823ms
12-05 22:15:16.567   519   533 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:15:16.675   519  2202 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:15:18.070   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s482ms
12-05 22:15:35.395   519  2202 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 22:15:36.039   519  1618 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:15:36.146   519  2475 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:15:37.358   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s968ms
12-05 22:15:40.791   519  2443 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:15:42.007   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +1s208ms
12-05 22:15:53.933   519  2203 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 1771
12-05 22:15:53.935   519  2203 I ActivityManager: Killing 1257:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 1771
12-05 22:15:53.992   519  2203 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 22:15:54.045   519   547 I ActivityManager: Start proc 1782:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 22:15:54.893   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +906ms
12-05 22:15:55.398   519   893 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:15:55.485   519   893 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:15:56.701   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s300ms
12-05 22:16:11.327   519   899 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 1952
12-05 22:16:11.328   519   899 I ActivityManager: Killing 1782:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 1952
12-05 22:16:11.381   519   893 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 22:16:11.417   519   547 I ActivityManager: Start proc 1960:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 22:16:12.263   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +887ms
12-05 22:16:12.711   519  2445 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:16:12.835   519   899 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:16:14.064   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s344ms
12-05 22:16:28.827   519  2396 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 22:16:29.152   519   899 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:16:29.652   519  1833 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:16:30.842   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +2s23ms
```
## App log (warnings and errors)
```
--------- beginning of main
12-05 22:16:11.426  1960  1960 W tysoftware.maps: Unexpected CPU variant for x86: x86_64.
12-05 22:16:11.426  1960  1960 W tysoftware.maps: Known variants: atom, sandybridge, silvermont, goldmont, goldmont-plus, tremont, kabylake, default
12-05 22:16:11.433  1960  1960 E tysoftware.maps: Not starting debugger since process cannot load the jdwp agent.
12-05 22:16:11.913  1960  1960 W OpenGLRenderer: Unknown dataspace 0
12-05 22:16:11.986  1960  1985 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 22:16:12.314  1960  1960 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: countries.txt in scope w
12-05 22:16:12.316  1960  1960 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: /storage/emulated/0/Android/data/org.plentysoftware.maps/files/notes.xml in scope f
12-05 22:16:12.481  1960  1960 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-05 22:16:12.482  1960  1960 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-05 22:16:12.505  1960  2010 W OMcore  : (Thread-10) search/geocoder.cpp:719 CacheWorldLocalities(): Can't find World map file.
12-05 22:16:12.515  1960  2010 W OMcore  : (Thread-10) search/cities_boundaries_table.cpp:52 Load(): Can't find World map file.
12-05 22:16:12.515  1960  2010 W OMcore  : (Thread-10) search/processor.cpp:330 LoadCitiesBoundaries(): Can't load cities boundaries
12-05 22:16:12.522  1960  1960 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: countries.txt in scope w
12-05 22:16:12.531  1960  1960 W OMcore  : (main) power_management/power_manager.cpp:70 Load(): Cannot read power manager config file. Exception: /data/user/0/org.plentysoftware.maps/files/power_manager_config; READ; No such file or directory
12-05 22:16:12.532  1960  2010 W OMcore  : (Thread-10) platform/platform_android.cpp:125 GetReader(): Can't get reader for: countries.txt in scope w
12-05 22:16:12.579  1960  2012 W OMcore  : (Thread-11) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 22:16:12.580  1960  2012 W OMcore  : (Thread-11) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 22:16:12.580  1960  1960 W TtsPlayer: (main) Failed to get usable languages Locale "eu" is not supported by current TTS engine
12-05 22:16:12.582  1960  1960 W TtsPlayer: (main) Failed to get usable languages Locale "lt" is not supported by current TTS engine
12-05 22:16:12.592  1960  1960 W TtsPlayer: (main) Failed to get usable languages Locale "be" is not supported by current TTS engine
12-05 22:16:12.593  1960  1960 W TtsPlayer: (main) Failed to get usable languages Locale "mk" is not supported by current TTS engine
12-05 22:16:12.597  1960  1960 W TtsPlayer: (main) Failed to get usable languages Locale "fa" is not supported by current TTS engine
12-05 22:16:12.628  1960  2012 W OMcore  : (Thread-11) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 22:16:12.628  1960  2012 W OMcore  : (Thread-11) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 22:16:12.808  1960  1960 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 22:16:12.809  1960  1960 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 22:16:12.831  1960  1960 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 22:16:12.831  1960  1960 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 22:16:13.002  1960  1960 E platform: Failed to open rendernode: No such file or directory
12-05 22:16:13.016  1960  1960 W OMcore  : (main) vulkan/vulkan_context_factory.cpp:204 VulkanContextFactory(): Widelines Vulkan feature is not supported.
12-05 22:16:13.992  1960  2079 W OMcore  : (Thread-20) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/symbols/default/arrow-texture.png"
12-05 22:16:13.995  1960  2079 W OMcore  : (Thread-20) platform/platform_android.cpp:125 GetReader(): Can't get reader for: symbols/default/arrow-texture.png in scope rw
12-05 22:16:14.050  1960  1991 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#3) as ready
12-05 22:16:14.050  1960  1991 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#4) as ready
12-05 22:16:14.598  1960  1960 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c47edd3
12-05 22:16:14.737  1960  1960 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 22:16:15.433  1960  2079 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-s
12-05 22:16:15.433  1960  2079 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-m
12-05 22:16:15.433  1960  2079 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-s
12-05 22:16:15.433  1960  2079 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-m
12-05 22:16:15.433  1960  2079 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-s
12-05 22:16:15.433  1960  2079 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-m
12-05 22:16:15.433  1960  2079 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-s
12-05 22:16:15.433  1960  2079 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-m
12-05 22:16:15.433  1960  2079 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-s
12-05 22:16:15.433  1960  2079 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-m
12-05 22:16:15.433  1960  2079 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-s
12-05 22:16:15.433  1960  2079 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-m
12-05 22:16:15.433  1960  2079 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-s
12-05 22:16:15.433  1960  2079 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-m
12-05 22:16:15.433  1960  2079 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-s
12-05 22:16:15.433  1960  2079 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-m
12-05 22:16:15.433  1960  2079 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-s
12-05 22:16:15.433  1960  2079 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-m
12-05 22:16:22.880  1960  1966 W tysoftware.maps: Cleared Reference was only reachable from finalizer (only reported once)
12-05 22:16:26.399  1960  1960 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d8a6a28
12-05 22:16:29.141  1960  1960 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 22:16:29.263  1960  1985 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 22:16:29.635  1960  1960 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 22:16:29.635  1960  1960 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 22:16:29.648  1960  1960 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 22:16:29.648  1960  1960 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 22:16:30.837  1960  1991 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#8) as ready
12-05 22:16:30.838  1960  1991 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#9) as ready
12-05 22:16:31.348  1960  1960 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ef7e9a4
12-05 22:16:34.278  1960  1960 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 22:16:34.278  1960  1960 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 22:16:34.627  1960  1960 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 22:16:34.627  1960  1960 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 22:16:44.576  1960  1960 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4b386d1
12-05 22:16:44.609  1960  1960 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 22:16:44.610  1960  1960 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 22:16:44.610  1960  1960 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
