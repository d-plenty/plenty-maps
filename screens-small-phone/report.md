# Plenty Maps screen check

## Problems

- Couldn't get back to the map (see the activity stacks)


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
  - Import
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
      topResumedActivity=ActivityRecord{9e2f067 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
      topResumedActivity=ActivityRecord{9e2f067 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
      topResumedActivity=ActivityRecord{9e2f067 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
      topResumedActivity=ActivityRecord{9e2f067 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
      topResumedActivity=ActivityRecord{9e2f067 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
```
## Activity manager (Plenty Maps)
```
lentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:29:43.232   522   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s169ms
12-05 22:30:00.972   522  2923 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 3747
12-05 22:30:00.973   522  2923 I ActivityManager: Killing 3423:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 3747
12-05 22:30:01.027   522  2592 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 22:30:01.040   522   551 I ActivityManager: Start proc 3755:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 22:30:01.688   522   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +666ms
12-05 22:30:02.076   522   919 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:30:02.232   522  1652 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:30:03.126   522   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s42ms
12-05 22:30:18.123   522  2693 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 3904
12-05 22:30:18.125   522  2693 I ActivityManager: Killing 3755:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 3904
12-05 22:30:18.207   522  2693 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 22:30:18.223   522   551 I ActivityManager: Start proc 3912:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 22:30:18.839   522   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +645ms
12-05 22:30:19.177   522  2693 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:30:19.263   522  2693 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:30:20.189   522   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s11ms
12-05 22:30:34.601   522  2694 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 22:30:35.066   522   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +469ms
12-05 22:30:35.069   522  2167 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:30:35.162   522  2381 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:30:36.010   522   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +938ms
12-05 22:30:39.159   522  2693 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:30:39.907   522   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +752ms
12-05 22:30:51.870   522  2381 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 4222
12-05 22:30:51.871   522  2381 I ActivityManager: Killing 3912:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 4222
12-05 22:30:51.958   522  2668 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 22:30:51.985   522   551 I ActivityManager: Start proc 4231:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 22:30:52.501   522   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +574ms
12-05 22:30:52.892   522  1173 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:30:52.982   522  1173 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:30:54.272   522   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s371ms
12-05 22:31:10.796   522  2381 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 4394
12-05 22:31:10.798   522  2381 I ActivityManager: Killing 4231:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 4394
12-05 22:31:10.865   522   983 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 22:31:10.888   522   551 I ActivityManager: Start proc 4402:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 22:31:11.571   522   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +713ms
12-05 22:31:11.970   522  2381 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:31:12.089   522   909 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:31:13.122   522   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s149ms
12-05 22:31:27.753   522  2693 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 22:31:28.327   522   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +582ms
12-05 22:31:28.327   522  2668 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:31:28.425   522  2120 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 22:31:29.493   522   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s165ms
```
## App log (warnings and errors)
```
--------- beginning of main
12-05 22:31:10.921  4402  4402 W tysoftware.maps: Unexpected CPU variant for x86: x86_64.
12-05 22:31:10.921  4402  4402 W tysoftware.maps: Known variants: atom, sandybridge, silvermont, goldmont, goldmont-plus, tremont, kabylake, default
12-05 22:31:10.922  4402  4402 E tysoftware.maps: Not starting debugger since process cannot load the jdwp agent.
12-05 22:31:11.214  4402  4402 W OpenGLRenderer: Unknown dataspace 0
12-05 22:31:11.294  4402  4425 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 22:31:11.658  4402  4402 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: /storage/emulated/0/Android/data/org.plentysoftware.maps/files/notes.xml in scope f
12-05 22:31:11.785  4402  4402 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-05 22:31:11.786  4402  4402 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-05 22:31:11.804  4402  4446 W OMcore  : (Thread-10) search/geocoder.cpp:719 CacheWorldLocalities(): Can't find World map file.
12-05 22:31:11.804  4402  4446 W OMcore  : (Thread-10) search/cities_boundaries_table.cpp:52 Load(): Can't find World map file.
12-05 22:31:11.804  4402  4446 W OMcore  : (Thread-10) search/processor.cpp:330 LoadCitiesBoundaries(): Can't load cities boundaries
12-05 22:31:11.833  4402  4402 W OMcore  : (main) power_management/power_manager.cpp:70 Load(): Cannot read power manager config file. Exception: /data/user/0/org.plentysoftware.maps/files/power_manager_config; READ; No such file or directory
12-05 22:31:11.855  4402  4448 W OMcore  : (Thread-11) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 22:31:11.855  4402  4448 W OMcore  : (Thread-11) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 22:31:11.887  4402  4448 W OMcore  : (Thread-11) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 22:31:11.887  4402  4448 W OMcore  : (Thread-11) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 22:31:11.902  4402  4402 W TtsPlayer: (main) Failed to get usable languages Locale "eu" is not supported by current TTS engine
12-05 22:31:11.903  4402  4402 W TtsPlayer: (main) Failed to get usable languages Locale "lt" is not supported by current TTS engine
12-05 22:31:11.912  4402  4402 W TtsPlayer: (main) Failed to get usable languages Locale "be" is not supported by current TTS engine
12-05 22:31:11.913  4402  4402 W TtsPlayer: (main) Failed to get usable languages Locale "mk" is not supported by current TTS engine
12-05 22:31:11.916  4402  4402 W TtsPlayer: (main) Failed to get usable languages Locale "fa" is not supported by current TTS engine
12-05 22:31:12.068  4402  4402 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 22:31:12.068  4402  4402 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 22:31:12.085  4402  4402 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 22:31:12.085  4402  4402 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 22:31:12.339  4402  4402 E platform: Failed to open rendernode: No such file or directory
12-05 22:31:12.347  4402  4402 W OMcore  : (main) vulkan/vulkan_context_factory.cpp:204 VulkanContextFactory(): Widelines Vulkan feature is not supported.
12-05 22:31:12.988  4402  4490 W OMcore  : (Thread-19) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/symbols/default/arrow-texture.png"
12-05 22:31:12.988  4402  4490 W OMcore  : (Thread-19) platform/platform_android.cpp:125 GetReader(): Can't get reader for: symbols/default/arrow-texture.png in scope rw
12-05 22:31:13.260  4402  4402 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@859be19
12-05 22:31:13.287  4402  4402 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 22:31:13.773  4402  4490 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-s
12-05 22:31:13.773  4402  4490 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-m
12-05 22:31:13.774  4402  4490 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-s
12-05 22:31:13.774  4402  4490 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-m
12-05 22:31:13.774  4402  4490 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-s
12-05 22:31:13.774  4402  4490 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-m
12-05 22:31:13.774  4402  4490 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-s
12-05 22:31:13.774  4402  4490 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-m
12-05 22:31:13.774  4402  4490 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-s
12-05 22:31:13.774  4402  4490 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-m
12-05 22:31:13.774  4402  4490 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-s
12-05 22:31:13.774  4402  4490 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-m
12-05 22:31:13.774  4402  4490 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-s
12-05 22:31:13.774  4402  4490 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-m
12-05 22:31:13.775  4402  4490 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-s
12-05 22:31:13.775  4402  4490 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-m
12-05 22:31:13.775  4402  4490 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-s
12-05 22:31:13.775  4402  4490 W OMcore  : (Thread-19) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-m
12-05 22:31:15.756  4402  4408 W tysoftware.maps: Cleared Reference was only reachable from finalizer (only reported once)
12-05 22:31:25.106  4402  4402 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@d7156ea
12-05 22:31:27.981  4402  4402 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 22:31:28.101  4402  4425 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 22:31:28.403  4402  4402 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 22:31:28.403  4402  4402 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 22:31:28.422  4402  4402 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 22:31:28.422  4402  4402 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 22:31:29.659  4402  4402 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b4e3ec4
12-05 22:31:32.614  4402  4402 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 22:31:32.614  4402  4402 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 22:31:32.885  4402  4402 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 22:31:32.885  4402  4402 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 22:31:41.385  4402  4402 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1aedb71
12-05 22:31:41.395  4402  4402 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 22:31:41.395  4402  4402 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 22:31:41.395  4402  4402 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
