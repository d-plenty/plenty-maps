# Plenty Maps screen check

## Problems

- Place card (light): no Directions button
- Couldn't open: Directions


- device: sdk_gphone64_x86_64, Android 14
- app: versionName=0.10.0
- screen: normal, 1080x2400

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
  - About Automatic rerouting
  - Voice instructions, On
  - About Perspective view
  - About Auto zoom
  - About Show speed limits
  - About Keep the screen on
- Map look
  - Dark map, Follow phone
  - About Dark map
  - About 3D buildings
  - Font size for map labels, Normal
  - About Font size for map labels
  - About Show names of saved places on map
  - Map language, Auto
  - About Map language
  - Alternative map languages, Prefer and only use where native
  - About Transliterate into the Latin alphabet
- Offline maps and storage
  - Update maps by themselves, Off
  - About Update maps by themselves
  - About Auto-download maps
  - Mobile internet, Always ask
  - About Mobile internet
  - Save maps to, Internal shared storage
- Map privacy
  - About Search history
  - About Faster location with Google Play services
- Map engine
  - Custom map server, CoMaps
  - About Custom map server
  - About Enable logging
  - Automatically open third-party links (opens com.android.settings)
  - About Automatically open third-party links
- Your data
  - Export everything
- About
  - Got it

## More screens (light)
- search: History, Contact's address and the categories under it
- place page: opened
- directions: **button not found**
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

## Everywhere else

- A place card (SearchActivity)
  - Townsville Visitor Information → SearchActivity
  - Townsville Visitor Information Centre – City → MwmActivity
  - National Parks Office → MwmActivity
  - Townsville Street → MwmActivity
  - Townsville Bulletin Square → MwmActivity
  - Townsville Dirt Jump Park → MwmActivity
  - Townsville Road → SearchActivity
  - History → MwmActivity
  - Contact's address → MwmActivity
  - Townsville → MwmActivity
  - Where to eat → MwmActivity
  - Hotel → MwmActivity
  - Groceries → MwmActivity
  - Sights → MwmActivity
- A place card, opened up (SearchActivity)
  - Townsville Visitor by Information → SearchActivity
  - Townsville → MwmActivity
  - Townsville Street → MwmActivity
  - Townsville Bulletin Square → MwmActivity
  - Townsville Dirt Jump Park → MwmActivity
  - Townsville Road → MwmActivity
  - Day Visitor Track → SearchActivity
  - History → MwmActivity
  - Contact's address → MwmActivity
  - Townsville Visitor Information → MwmActivity
  - Where to eat → MwmActivity
  - Hotel → MwmActivity
  - Groceries → MwmActivity
  - Sights → MwmActivity
- A dropped pin (MwmActivity)
  - Map styles and layers → MwmActivity
  - Zoom in → MwmActivity
  - Zoom out → MwmActivity
  - My Position → MwmActivity
  - Home → MwmActivity
  - Work → MwmActivity
  - Saved → BookmarkCategoriesActivity
  - Menu → MwmActivity
- Directions: **couldn't open**
- Menu (MwmActivity)
  - Download maps → DownloaderActivity
  - Add place to OpenStreetMap → MwmActivity
  - Share my location → com.android.intentresolver
  - Settings → MapsSettingsActivity
- Download maps (DownloaderActivity)
  - Find map → DownloaderActivity
  - Australia → DownloaderActivity
  - World Overview → DownloaderActivity
  - World Overview (Coastlines) → DownloaderActivity
  - Check for updates → DownloaderActivity
- A saved list (BookmarkListActivity)
  - Search → BookmarkListActivity
  - More → BookmarkListActivity
  - Edit the list to add a description → BookmarkListActivity
  - View on map → MwmActivity
- A saved list's menu (BookmarkListActivity)
  - Sort… → BookmarkListActivity
  - Export KMZ → BookmarkListActivity
  - Export GPX → BookmarkListActivity
  - Edit → BookmarkCategorySettingsActivity
- OpenStreetMap account (OsmLoginActivity)
  - Sign in to OpenStreetMap → com.android.chrome
  - Create an OpenStreetMap account → com.android.chrome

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
marks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:07:36.091   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +153ms
12-05 13:07:58.471   519  2435 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:07:58.981   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +509ms
12-05 13:08:03.451   519   887 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:08:03.596   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +148ms
12-05 13:08:12.040   519  2062 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategorySettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:08:12.304   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategorySettingsActivity for user 0: +264ms
12-05 13:08:32.370   519   892 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:08:32.988   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +572ms
12-05 13:08:37.385   519  2159 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.ProfileActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:08:37.639   519  2437 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.OsmLoginActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:08:37.865   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.OsmLoginActivity for user 0: +467ms
12-05 13:08:56.789   519  2062 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:08:57.207   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +429ms
12-05 13:09:01.668   519  2211 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.ProfileActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:09:01.763   519   895 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.OsmLoginActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:09:01.983   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.OsmLoginActivity for user 0: +320ms
12-05 13:09:25.042   519   594 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:09:25.637   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +713ms
12-05 13:09:29.874   519  2440 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.ProfileActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:09:29.966   519  1754 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.editor.OsmLoginActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:09:30.133   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.editor.OsmLoginActivity for user 0: +260ms
12-05 13:09:54.666   519  2159 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:09:55.385   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +719ms
12-05 13:10:32.154   519   887 I ActivityTaskManager: Add Task{3cd7f4e #14 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{9c28f01 #17 type=standard A=10192:org.plentysoftware.maps}
12-05 13:10:32.155   519   887 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 13:10:32.681   519   887 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:10:33.407   519   590 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:10:33.793   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s628ms
12-05 13:10:50.199   519  2440 I ActivityTaskManager: Add Task{9c28f01 #17 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{d6fdcda #18 type=standard A=10192:org.plentysoftware.maps}
12-05 13:10:50.203   519  2440 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 13:10:51.134   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +976ms
12-05 13:10:51.139   519  2114 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:10:51.245   519   887 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:10:52.468   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s326ms
12-05 13:11:07.851   519  2440 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 13:11:08.721   519  2440 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:11:08.749   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +874ms
12-05 13:11:08.807   519  1754 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:11:09.997   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s273ms
12-05 13:11:43.423   519  2436 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 13:11:44.420   519   536 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +948ms
```
## App log (warnings and errors)
```
 13:08:44.955  5895  5895 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f28c335
12-05 13:08:45.828  5895  5895 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 13:08:45.828  5895  5895 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 13:08:46.385  5895  5895 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@11e1487
12-05 13:08:52.021  5895  5895 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 13:08:52.021  5895  5895 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 13:08:52.220  5895  5895 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 13:08:52.220  5895  5895 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 13:08:56.664  5895  5895 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@81a2504
12-05 13:08:56.772  5895  5895 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 13:08:56.772  5895  5895 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 13:08:56.878  5895  5895 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 13:08:56.878  5895  5895 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 13:09:11.445  5895  5895 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 13:09:12.421  5895  5895 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 13:09:12.421  5895  5895 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 13:09:12.739  5895  5895 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@771b1cd
12-05 13:09:13.666  5895  5895 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 13:09:13.666  5895  5895 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 13:09:14.358  5895  5895 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@4ea0fb2
12-05 13:09:20.077  5895  5895 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 13:09:20.077  5895  5895 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 13:09:20.226  5895  5895 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 13:09:20.226  5895  5895 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 13:09:24.782  5895  5895 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@25702eb
12-05 13:09:24.901  5895  5895 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 13:09:24.901  5895  5895 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 13:09:25.412  5895  5895 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 13:09:25.412  5895  5895 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 13:09:39.679  5895  5895 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 13:09:40.696  5895  5895 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 13:09:40.696  5895  5895 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 13:09:41.074  5895  5895 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@18ba7df
12-05 13:09:41.942  5895  5895 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 13:09:41.942  5895  5895 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 13:09:42.603  5895  5895 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@159622f
12-05 13:09:55.131  5895  5895 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{6746c10 VFED..CL. .F....I. 0,0-0,0 #7f090431 app:id/query} is not served.
12-05 13:10:02.254  5895  5895 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@49726382 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@a60cc4f
12-05 13:10:03.281  5895  5895 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@27e696c
12-05 13:10:07.719  5895  5895 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 13:10:07.719  5895  5895 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 13:10:07.992  5895  5895 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 13:10:07.992  5895  5895 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 13:10:08.155  5895  5895 W RecyclerView: No adapter attached; skipping layout
12-05 13:10:08.757  5895  5895 W RecyclerView: No adapter attached; skipping layout
12-05 13:10:12.513  5895  5895 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-05 13:10:17.464  5895  5895 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8fa23e2
12-05 13:10:17.473  5895  5895 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 13:10:17.474  5895  5895 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 13:10:17.474  5895  5895 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 13:10:33.367  5895  5895 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 13:10:33.367  5895  5895 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 13:10:33.399  5895  5895 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 13:10:33.399  5895  5895 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 13:10:33.614  5895  5895 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@e3013a3
12-05 13:10:33.620  5895  5895 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1453b0c
12-05 13:10:50.424  5895  5895 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1dda866
12-05 13:10:50.641  5895  5895 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 13:10:50.790  5895  5931 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 13:10:51.222  5895  5895 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 13:10:51.222  5895  5895 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 13:10:51.241  5895  5895 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 13:10:51.241  5895  5895 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 13:10:52.460  5895  5947 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#12) as ready
12-05 13:10:52.460  5895  5947 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#13) as ready
12-05 13:10:53.085  5895  5895 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f24dafb
12-05 13:11:07.505  5895  5895 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ca9f5a
12-05 13:11:08.184  5895  5895 W onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
12-05 13:11:08.307  5895  5931 W OpenGLRenderer: Failed to initialize 101010-2 format, error = EGL_SUCCESS
12-05 13:11:08.776  5895  5895 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 13:11:08.777  5895  5895 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 13:11:08.803  5895  5895 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 13:11:08.803  5895  5895 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 13:11:09.992  5895  5947 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(wmsSync-VRI[MwmActivity]#17) as ready
12-05 13:11:09.993  5895  5947 E SurfaceSyncGroup: Failed to receive transaction ready in 1000ms. Marking SurfaceSyncGroup(VRI[MwmActivity]#18) as ready
12-05 13:11:10.716  5895  5895 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b21e8bc
12-05 13:11:15.653  5895  5895 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 13:11:15.654  5895  5895 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 13:11:15.654  5895  5895 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 13:11:24.943  5895  5895 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@476adb
12-05 13:11:25.061  5895  5895 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 13:11:29.568  5895  5895 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 13:11:29.570  5895  5895 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 13:11:29.572  5895  5895 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 13:11:39.131  5895  5895 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6b81213
12-05 13:11:39.160  5895  5895 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 13:11:51.405  5895  5895 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@fbb1218
12-05 13:11:54.962  5895  5895 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 13:11:54.962  5895  5895 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 13:11:55.141  5895  5895 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 13:11:55.141  5895  5895 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 13:12:04.573  5895  5895 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@86aa12e
12-05 13:12:04.589  5895  5895 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 13:12:04.603  5895  5895 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 13:12:04.603  5895  5895 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
