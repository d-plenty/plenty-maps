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
  - Import saved places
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
      topResumedActivity=ActivityRecord{c41cde7 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
      topResumedActivity=ActivityRecord{c41cde7 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
      topResumedActivity=ActivityRecord{c41cde7 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
      topResumedActivity=ActivityRecord{c41cde7 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
      topResumedActivity=ActivityRecord{c41cde7 u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t7}

--
```
## Activity manager (Plenty Maps)
```
10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:02:39.803   523   906 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:02:40.956   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s205ms
12-05 20:02:58.325   523  2538 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 3914
12-05 20:02:58.326   523  2538 I ActivityManager: Killing 3593:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 3914
12-05 20:02:58.377   523   536 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 20:02:58.398   523   552 I ActivityManager: Start proc 3922:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 20:02:59.122   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +755ms
12-05 20:02:59.460   523  1707 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:02:59.606   523  2806 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:03:00.753   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s287ms
12-05 20:03:17.559   523  1772 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 4086
12-05 20:03:17.560   523  1772 I ActivityManager: Killing 3922:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 4086
12-05 20:03:17.619   523  2981 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 20:03:17.648   523   552 I ActivityManager: Start proc 4094:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 20:03:18.348   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +745ms
12-05 20:03:18.684   523  2981 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:03:18.786   523  2598 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:03:20.094   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s395ms
12-05 20:03:36.295   523  2714 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 20:03:36.824   523  2808 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:03:36.825   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +543ms
12-05 20:03:36.901   523  2983 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:03:38.174   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s271ms
12-05 20:03:41.481   523  2696 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:03:42.450   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +957ms
12-05 20:03:54.439   523  2980 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 4414
12-05 20:03:54.441   523  2980 I ActivityManager: Killing 4094:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 4414
12-05 20:03:54.526   523  1106 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 20:03:54.555   523   552 I ActivityManager: Start proc 4422:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 20:03:55.058   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +537ms
12-05 20:03:55.395   523  2718 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:03:55.512   523  2718 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:03:56.704   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s309ms
12-05 20:04:13.304   523  1707 I ActivityManager: Force stopping org.plentysoftware.maps appid=10192 user=0: from pid 4652
12-05 20:04:13.305   523  1707 I ActivityManager: Killing 4422:org.plentysoftware.maps/u0a192 (adj 900): stop org.plentysoftware.maps due to from pid 4652
12-05 20:04:13.356   523  2981 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 20:04:13.384   523   552 I ActivityManager: Start proc 4660:org.plentysoftware.maps/u0a192 for next-top-activity {org.plentysoftware.maps/app.organicmaps.SplashActivity}
12-05 20:04:14.058   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +714ms
12-05 20:04:14.446   523   749 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:04:14.564   523  2718 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:04:15.554   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s104ms
12-05 20:04:32.322   523  2808 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 20:04:32.958   523  2616 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:04:33.032   523  1772 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 20:04:34.184   523   540 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s853ms
```
## App log (warnings and errors)
```
--------- beginning of main
12-05 20:04:13.394  4660  4660 W tysoftware.maps: Unexpected CPU variant for x86: x86_64.
12-05 20:04:13.394  4660  4660 W tysoftware.maps: Known variants: atom, sandybridge, silvermont, goldmont, goldmont-plus, tremont, kabylake, default
12-05 20:04:13.395  4660  4660 E tysoftware.maps: Not starting debugger since process cannot load the jdwp agent.
12-05 20:04:13.672  4660  4660 W OpenGLRenderer: Unknown dataspace 0
12-05 20:04:13.743  4660  4692 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 20:04:14.124  4660  4660 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: /storage/emulated/0/Android/data/org.plentysoftware.maps/files/notes.xml in scope f
12-05 20:04:14.272  4660  4660 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-05 20:04:14.272  4660  4660 W OMcore  : (main) indexer/categories_holder.cpp:48 ParseEmoji(): Bad emoji code: U+2139
12-05 20:04:14.288  4660  4727 W OMcore  : (Thread-10) search/geocoder.cpp:719 CacheWorldLocalities(): Can't find World map file.
12-05 20:04:14.289  4660  4727 W OMcore  : (Thread-10) search/cities_boundaries_table.cpp:52 Load(): Can't find World map file.
12-05 20:04:14.289  4660  4727 W OMcore  : (Thread-10) search/processor.cpp:330 LoadCitiesBoundaries(): Can't load cities boundaries
12-05 20:04:14.321  4660  4660 W OMcore  : (main) power_management/power_manager.cpp:70 Load(): Cannot read power manager config file. Exception: /data/user/0/org.plentysoftware.maps/files/power_manager_config; READ; No such file or directory
12-05 20:04:14.351  4660  4660 W TtsPlayer: (main) Failed to get usable languages Locale "eu" is not supported by current TTS engine
12-05 20:04:14.354  4660  4660 W TtsPlayer: (main) Failed to get usable languages Locale "lt" is not supported by current TTS engine
12-05 20:04:14.358  4660  4660 W TtsPlayer: (main) Failed to get usable languages Locale "be" is not supported by current TTS engine
12-05 20:04:14.362  4660  4660 W TtsPlayer: (main) Failed to get usable languages Locale "mk" is not supported by current TTS engine
12-05 20:04:14.364  4660  4660 W TtsPlayer: (main) Failed to get usable languages Locale "fa" is not supported by current TTS engine
12-05 20:04:14.403  4660  4730 W OMcore  : (Thread-11) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 20:04:14.403  4660  4730 W OMcore  : (Thread-11) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 20:04:14.416  4660  4730 W OMcore  : (Thread-11) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 20:04:14.416  4660  4730 W OMcore  : (Thread-11) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 20:04:14.530  4660  4660 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 20:04:14.541  4660  4660 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 20:04:14.559  4660  4660 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 20:04:14.559  4660  4660 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 20:04:14.752  4660  4660 E platform: Failed to open rendernode: No such file or directory
12-05 20:04:14.777  4660  4660 W OMcore  : (main) vulkan/vulkan_context_factory.cpp:204 VulkanContextFactory(): Widelines Vulkan feature is not supported.
12-05 20:04:15.104  4660  4778 W OMcore  : (Thread-20) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/symbols/default/arrow-texture.png"
12-05 20:04:15.105  4660  4778 W OMcore  : (Thread-20) platform/platform_android.cpp:125 GetReader(): Can't get reader for: symbols/default/arrow-texture.png in scope rw
12-05 20:04:15.914  4660  4660 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ca970d7
12-05 20:04:16.027  4660  4660 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 20:04:16.299  4660  4778 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-s
12-05 20:04:16.300  4660  4778 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_tram-m
12-05 20:04:16.300  4660  4778 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-s
12-05 20:04:16.300  4660  4778 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_bus-m
12-05 20:04:16.300  4660  4778 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-s
12-05 20:04:16.300  4660  4778 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_ferry-m
12-05 20:04:16.300  4660  4778 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-s
12-05 20:04:16.300  4660  4778 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_cable_tram-m
12-05 20:04:16.301  4660  4778 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-s
12-05 20:04:16.301  4660  4778 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_aerial_lift-m
12-05 20:04:16.301  4660  4778 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-s
12-05 20:04:16.301  4660  4778 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_funicular-m
12-05 20:04:16.301  4660  4778 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-s
12-05 20:04:16.301  4660  4778 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_trolleybus-m
12-05 20:04:16.301  4660  4778 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-s
12-05 20:04:16.301  4660  4778 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_air_service-m
12-05 20:04:16.301  4660  4778 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-s
12-05 20:04:16.301  4660  4778 W OMcore  : (Thread-20) drape/texture_manager.cpp:492 GetSymbolRegion(): Detected using of unknown symbol  transit_water_service-m
12-05 20:04:29.694  4660  4660 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6ebc9c4
12-05 20:04:32.494  4660  4660 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 20:04:32.571  4660  4692 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 20:04:33.015  4660  4660 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 20:04:33.015  4660  4660 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 20:04:33.028  4660  4660 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 20:04:33.028  4660  4660 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 20:04:34.438  4660  4660 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c620188
12-05 20:04:37.270  4660  4660 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:04:37.270  4660  4660 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:04:37.514  4660  4660 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:04:37.514  4660  4660 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 20:04:46.454  4660  4660 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@fd8170f
12-05 20:04:46.495  4660  4660 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 20:04:46.496  4660  4660 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 20:04:46.496  4660  4660 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
