# Plenty Maps screen check

## Problems

- Search (light): no “Contact's address” before typing
- Search (dark): no “Contact's address” before typing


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
  - Advanced
  - About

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
  - Home, Not set
  - Work, Not set
  - OpenStreetMap account
  - Make it yours
  - Accessibility
  - Language and region
  - Notification settings (opens com.android.settings)
  - Plenty Connect
  - Sharing lists
  - Recycle bin
  - Privacy and security
  - Map privacy
  - Map engine
  - Advanced
  - Help (opens com.android.chrome)
  - Send feedback (opens com.android.chrome)
  - About
- About
  - Version, 0.10.0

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
```
## Activity manager (Plenty Maps)
```
ISIBLE_WINDOW) result code=0
12-05 14:19:32.654   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +519ms
12-05 14:19:37.175   518   591 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:19:37.376   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +165ms
12-05 14:20:09.856   518   531 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:20:10.290   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +430ms
12-05 14:20:45.202   518  2497 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:20:45.733   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +498ms
12-05 14:20:53.304   518  2471 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/.MapsSettingsActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:20:53.565   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/.MapsSettingsActivity for user 0: +266ms
12-05 14:21:05.856   518  2471 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:21:06.473   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +608ms
12-05 14:21:23.584   518   532 I ActivityTaskManager: START u0 {act=android.intent.action.MAIN cat=[android.intent.category.LAUNCHER] cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=3
12-05 14:23:05.510   518  2464 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:23:05.950   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.settings.RoutingOptionsActivity for user 0: +353ms
12-05 14:23:26.230   518  2493 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:23:26.653   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.downloader.DownloaderActivity for user 0: +432ms
12-05 14:23:57.255   518   889 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:23:57.535   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +300ms
12-05 14:24:02.342   518  2128 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:24:02.519   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkListActivity for user 0: +179ms
12-05 14:24:26.117   518  2467 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.search.SearchActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:24:26.569   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.search.SearchActivity for user 0: +447ms
12-05 14:25:06.750   518  1728 I ActivityTaskManager: Add Task{948b930 #10 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{7db494e #14 type=standard A=10192:org.plentysoftware.maps}
12-05 14:25:06.760   518  1728 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 14:25:07.633   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +881ms
12-05 14:25:07.727   518  1728 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:25:07.903   518  2465 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:25:08.477   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +732ms
12-05 14:25:27.136   518  2464 I ActivityTaskManager: Add Task{7db494e #14 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{485a9a5 #15 type=standard A=10192:org.plentysoftware.maps}
12-05 14:25:27.142   518  2464 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 14:25:27.636   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +516ms
12-05 14:25:27.681   518  2468 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:25:27.893   518  2466 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:25:28.277   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +607ms
12-05 14:25:45.226   518   889 I ActivityTaskManager: Add Task{485a9a5 #15 type=standard A=10192:org.plentysoftware.maps} to hidden list because adding Task{a07b5f4 #16 type=standard A=10192:org.plentysoftware.maps}
12-05 14:25:45.227   518   889 I ActivityTaskManager: START u0 {flg=0x10000000 cmp=org.plentysoftware.maps/app.organicmaps.SplashActivity} with LAUNCH_MULTIPLE from uid 2000 (BAL_ALLOW_PERMISSION) result code=0
12-05 14:25:45.805   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.SplashActivity for user 0: +604ms
12-05 14:25:45.811   518  2474 I ActivityTaskManager: START u0 {cmp=org.plentysoftware.maps/app.organicmaps.DownloadResourcesLegacyActivity} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:25:46.494   518  2472 I ActivityTaskManager: START u0 {flg=0x4010000 cmp=org.plentysoftware.maps/app.organicmaps.MwmActivity} with LAUNCH_SINGLE_TASK from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:25:47.147   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.MwmActivity for user 0: +1s340ms
12-05 14:26:23.962   518  2474 I ActivityTaskManager: START u0 {flg=0x4000000 cmp=org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity (has extras)} with LAUNCH_MULTIPLE from uid 10192 (BAL_ALLOW_VISIBLE_WINDOW) result code=0
12-05 14:26:24.427   518   535 I ActivityTaskManager: Displayed org.plentysoftware.maps/app.organicmaps.bookmarks.BookmarkCategoriesActivity for user 0: +466ms
```
## App log (warnings and errors)
```
elIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@92e4c8a
12-05 14:20:59.709  5643  5643 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:20:59.709  5643  5643 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:21:00.516  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@3a7d4e9
12-05 14:21:06.237  5643  5643 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{b000b84 VFED..CL. .F....I. 0,0-0,0 #7f090431 app:id/query} is not served.
12-05 14:21:17.457  5643  5643 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::0@0@org.plentysoftware.maps>
12-05 14:21:22.532  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@63014745 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@fad97e8
12-05 14:21:23.660  5643  5643 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:21:23.660  5643  5643 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:21:24.454  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5cea120
12-05 14:21:32.950  5643  5643 E FrameTracker: force finish cuj, time out: J<IME_INSETS_ANIMATION::1@0@org.plentysoftware.maps>
12-05 14:22:54.235  5643  5643 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:22:54.235  5643  5643 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:22:54.246  5643  5643 W View    : requestLayout() improperly called by com.google.android.material.floatingactionbutton.FloatingActionButton{4be9924 VFED..C.. ......ID 32,1777-128,1873 #7f090361 app:id/my_position} during layout: running second layout pass
12-05 14:22:54.246  5643  5643 W View    : requestLayout() improperly called by android.widget.LinearLayout{5421db7 V.E...... ......ID 32,1567-128,1761 #7f0905e4 app:id/zoom_buttons_container} during layout: running second layout pass
12-05 14:22:54.527  5643  5643 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:22:54.527  5643  5643 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:23:12.105  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@1584d98
12-05 14:23:15.328  5643  5643 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:23:15.328  5643  5643 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:23:21.443  5643  5643 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:23:21.443  5643  5643 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:23:21.645  5643  5643 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:23:21.645  5643  5643 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:23:26.148  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@8d07167
12-05 14:23:26.197  5643  5643 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:23:26.197  5643  5643 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:23:33.756  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.app.Activity$$ExternalSyntheticLambda0@45227ba
12-05 14:23:39.243  5643  5643 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:23:39.243  5643  5643 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:23:39.347  5643  5643 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:23:39.347  5643  5643 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:23:39.358  5643  5643 W RecyclerView: No adapter attached; skipping layout
12-05 14:23:39.901  5643  5643 W RecyclerView: No adapter attached; skipping layout
12-05 14:23:51.053  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@9e849e6
12-05 14:23:51.097  5643  5643 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 14:23:51.101  5643  5643 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:23:51.101  5643  5643 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:24:08.230  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@59fe22
12-05 14:24:11.275  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@87a64bd
12-05 14:24:11.707  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b8862a
12-05 14:24:12.647  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@2cedf7d
12-05 14:24:13.028  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@571a313
12-05 14:24:26.335  5643  5643 W InputMethodManager: Ignoring showSoftInput() as view=com.google.android.material.textfield.TextInputEditText{9624fd7 VFED..CL. .F....I. 0,0-0,0 #7f090431 app:id/query} is not served.
12-05 14:24:33.992  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=ImeCallback=ImeOnBackInvokedCallback@63014745 Callback=android.window.IOnBackInvokedCallback$Stub$Proxy@ca82339
12-05 14:24:35.108  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@ca47e63
12-05 14:24:39.708  5643  5643 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:24:39.708  5643  5643 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:24:39.802  5643  5643 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:24:39.802  5643  5643 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:24:39.973  5643  5643 W RecyclerView: No adapter attached; skipping layout
12-05 14:24:40.486  5643  5643 W RecyclerView: No adapter attached; skipping layout
12-05 14:24:50.891  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f74cd75
12-05 14:24:50.959  5643  5643 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 14:24:50.969  5643  5643 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:24:50.969  5643  5643 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:25:07.874  5643  5643 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 14:25:07.874  5643  5643 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 14:25:07.898  5643  5643 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 14:25:07.898  5643  5643 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 14:25:08.821  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@f07bc63
12-05 14:25:27.800  5643  5643 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 14:25:27.800  5643  5643 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 14:25:27.875  5643  5643 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 14:25:27.879  5643  5643 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 14:25:28.107  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@6442999
12-05 14:25:28.576  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@b9758bb
12-05 14:25:46.332  5643  5643 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/World.mwm"
12-05 14:25:46.334  5643  5643 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: World.mwm in scope r
12-05 14:25:46.434  5643  5643 W OMcore  : (main) platform/platform_android.cpp:117 GetReader(): Can't get reader: LocateZipException libs/coding/zip_reader.cpp:55, "Can't locate file inside zip assets/WorldCoasts.mwm"
12-05 14:25:46.434  5643  5643 W OMcore  : (main) platform/platform_android.cpp:125 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
12-05 14:25:46.985  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@66aefca
12-05 14:25:46.989  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@c2aefe4
12-05 14:25:53.274  5643  5643 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 14:25:53.275  5643  5643 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 14:25:53.275  5643  5643 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 14:26:04.131  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@5a43a6f
12-05 14:26:04.140  5643  5643 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 14:26:08.707  5643  5643 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 14:26:08.708  5643  5643 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 14:26:08.709  5643  5643 W MaterialButton: MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled
12-05 14:26:19.647  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@aaaf427
12-05 14:26:19.675  5643  5643 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 14:26:32.278  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7bac625
12-05 14:26:36.156  5643  5643 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:26:36.156  5643  5643 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:26:36.309  5643  5643 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:26:36.309  5643  5643 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.
12-05 14:26:47.764  5643  5643 W WindowOnBackDispatcher: sendCancelIfRunning: isInProgress=falsecallback=android.view.ViewRootImpl$$ExternalSyntheticLambda17@7d06720
12-05 14:26:47.778  5643  5643 W InputEventReceiver: Attempted to finish an input event but the input event receiver has already been disposed.
12-05 14:26:47.779  5643  5643 W WindowOnBackDispatcher: OnBackInvokedCallback is not enabled for the application.
12-05 14:26:47.779  5643  5643 W WindowOnBackDispatcher: Set 'android:enableOnBackInvokedCallback="true"' in the application manifest.

```
