# Plenty Maps screen check

## Problems

- Place card (light): no Directions button
- Place card (dark): no Directions button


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
  - Plenty Connect
  - Sharing lists
  - Recycle bin
  - Privacy and security
  - Map privacy
  - Map engine
  - Advanced
  - Help (opens com.android.chrome)
  - Send feedback
  - Import (opens com.google.android.documentsui)
  - Move your data
  - Import saved places
  - Export all saved places
  - Restore from a backup
  - Your lists and tracks
- About
  - Version, 0.10.0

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
```
## Activity manager (Plenty Maps)
```
0192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:19:59.299   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity for user 0: +521ms
12-05 16:20:27.614   520   594 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:20:27.800   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +204ms
12-05 16:20:32.662   520  1979 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:20:32.799   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +141ms
12-05 16:21:03.513   520  2573 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:21:03.747   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +206ms
12-05 16:21:36.782   520   902 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:21:37.262   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +493ms
12-05 16:21:44.167   520  2121 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:21:44.335   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +177ms
12-05 16:21:56.033   520  2297 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:21:56.411   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +386ms
12-05 16:22:11.826   520  2173 W ActivityTaskManager: Duplicate finish request for r=ActivityRecord{9bab1f5 u0 org.plentysoftware.maps/.MapsSettingsActivity t10 f}}
12-05 16:22:11.827   520  2173 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-05 16:24:25.854   520  2429 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:24:26.309   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity for user 0: +443ms
12-05 16:24:55.046   520  2452 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:24:55.432   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +389ms
12-05 16:25:00.112   520  2173 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:25:00.237   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +131ms
12-05 16:25:22.943   520   594 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:25:23.357   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +429ms
12-05 16:25:59.532   520  1979 I ActivityTaskManager: Add Task{3f148e9 #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{d276bd4 #14 type=standard A=10192:org.plentysoftware.maps}
12-05 16:25:59.533   520  1979 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 16:26:00.344   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +882ms
12-05 16:26:00.348   520  1979 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:26:00.438   520   594 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:26:01.721   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s368ms
12-05 16:26:20.871   520  2164 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 16:26:21.569   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +704ms
12-05 16:26:21.571   520  2429 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:26:21.669   520  2171 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:26:22.845   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s268ms
12-05 16:26:39.548   520  2452 I ActivityTaskManager: Add Task{c17dcad #15 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{17b2bb4 #16 type=standard A=10192:org.plentysoftware.maps}
12-05 16:26:39.550   520  2452 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 16:26:40.337   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +812ms
12-05 16:26:40.340   520  2429 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:26:40.422   520  2429 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:26:41.615   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s270ms
12-05 16:27:14.077   520  2478 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 16:27:14.961   520   539 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +903ms
```
## App log (warnings and errors)
```
WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:21:49.844  6126  6126 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:21:50.232  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@fa6720
12-05 16:21:56.152  6126  6126 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{a94ad98 VFED..CL. .F....I. 0,0-0,0 #7f090431 app:id/query} is not served.
12-05 16:22:10.740  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@19681758 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@c1f4ebe
12-05 16:22:11.856  6126  6126 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:22:11.856  6126  6126 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:22:12.492  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@251cd74
12-05 16:24:05.534  6126  6126 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:24:05.534  6126  6126 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:24:20.686  6126  6126 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:24:20.686  6126  6126 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:24:20.841  6126  6126 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:24:20.841  6126  6126 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:24:25.784  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@450016f
12-05 16:24:25.847  6126  6126 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:24:25.847  6126  6126 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:24:32.888  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@de0da44
12-05 16:24:38.893  6126  6126 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:24:38.893  6126  6126 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:24:38.984  6126  6126 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:24:38.984  6126  6126 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:24:39.048  6126  6126 W RecyclerView: No adapter attached; skipping layout
12-05 16:24:39.373  6126  6126 W RecyclerView: No adapter attached; skipping layout
12-05 16:24:48.718  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@691e36b
12-05 16:24:48.740  6126  6126 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 16:24:48.741  6126  6126 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:24:48.741  6126  6126 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:25:05.462  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@64f09d2
12-05 16:25:07.299  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6d7aee8
12-05 16:25:08.520  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3c9b34c
12-05 16:25:09.866  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@34751d
12-05 16:25:10.326  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ce94d56
12-05 16:25:23.146  6126  6126 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{92ec7f9 VFED..CL. .F....I. 0,0-0,0 #7f090431 app:id/query} is not served.
12-05 16:25:29.937  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@19681758 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@ac42e3d
12-05 16:25:30.982  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@84394fa
12-05 16:25:34.327  6126  6126 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 16:25:35.611  6126  6126 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:25:35.611  6126  6126 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:25:35.713  6126  6126 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:25:35.713  6126  6126 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:25:35.833  6126  6126 W RecyclerView: No adapter attached; skipping layout
12-05 16:25:35.924  6126  6126 W RecyclerView: No adapter attached; skipping layout
12-05 16:25:45.424  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@53f0a68
12-05 16:25:45.437  6126  6126 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 16:25:45.438  6126  6126 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:25:45.438  6126  6126 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:25:59.241  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f215266
12-05 16:25:59.689  6126  6157 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 16:26:00.421  6126  6126 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 16:26:00.421  6126  6126 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 16:26:00.434  6126  6126 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 16:26:00.434  6126  6126 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 16:26:01.713  6126  6172 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#43) as ready
12-05 16:26:01.714  6126  6172 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#44) as ready
12-05 16:26:02.300  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a7f9178
12-05 16:26:20.720  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b3d47e5
12-05 16:26:21.175  6126  6157 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 16:26:21.647  6126  6126 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 16:26:21.647  6126  6126 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 16:26:21.666  6126  6126 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 16:26:21.666  6126  6126 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 16:26:22.812  6126  6172 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#48) as ready
12-05 16:26:22.812  6126  6172 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#49) as ready
12-05 16:26:23.638  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c5e8397
12-05 16:26:39.520  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6aff728
12-05 16:26:39.733  6126  6157 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 16:26:40.397  6126  6126 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 16:26:40.397  6126  6126 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 16:26:40.416  6126  6126 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 16:26:40.416  6126  6126 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 16:26:41.604  6126  6172 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#53) as ready
12-05 16:26:41.604  6126  6172 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#54) as ready
12-05 16:26:41.933  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@a09d213
12-05 16:26:47.739  6126  6126 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 16:26:47.739  6126  6126 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 16:26:47.739  6126  6126 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 16:26:56.416  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b30c720
12-05 16:26:56.429  6126  6126 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 16:27:00.951  6126  6126 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 16:27:00.952  6126  6126 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 16:27:00.955  6126  6126 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 16:27:09.852  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ef2116a
12-05 16:27:09.879  6126  6126 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 16:27:21.418  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5a480f9
12-05 16:27:25.332  6126  6126 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:27:25.332  6126  6126 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:27:25.436  6126  6126 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:27:25.436  6126  6126 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 16:27:34.392  6126  6126 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@17bd997
12-05 16:27:34.401  6126  6126 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 16:27:34.411  6126  6126 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 16:27:34.411  6126  6126 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
