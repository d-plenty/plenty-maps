# Household check: org.plentysoftware.maps

## Problems

- CRASH: first install, the map
```
--------- beginning of crash
12-04 08:09:32.319  7631  7644 E AndroidRuntime: FATAL EXCEPTION: UiAutomation
12-04 08:09:32.319  7631  7644 E AndroidRuntime: PID: 7631
12-04 08:09:32.319  7631  7644 E AndroidRuntime: java.lang.RuntimeException: Bad file descriptor
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.os.BinderProxy.transactNative(Native Method)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.os.BinderProxy.transact(BinderProxy.java:584)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.accessibilityservice.IAccessibilityServiceConnection$Stub$Proxy.findAccessibilityNodeInfoByAccessibilityId(IAccessibilityServiceConnection.java:1161)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.view.accessibility.AccessibilityInteractionClient.findAccessibilityNodeInfoByAccessibilityId(AccessibilityInteractionClient.java:665)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.view.accessibility.AccessibilityNodeInfo.refresh(AccessibilityNodeInfo.java:1120)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.view.accessibility.AccessibilityCache$AccessibilityNodeRefresher.refreshNode(AccessibilityCache.java:888)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.view.accessibility.AccessibilityCache.onAccessibilityEvent(AccessibilityCache.java:294)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.view.accessibility.AccessibilityInteractionClient.onAccessibilityEvent(AccessibilityInteractionClient.java:1158)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.accessibilityservice.AccessibilityService$IAccessibilityServiceClientWrapper.lambda$onAccessibilityEvent$2(AccessibilityService.java:2925)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.accessibilityservice.AccessibilityService$IAccessibilityServiceClientWrapper.$r8$lambda$09cnCCQeC7txVafv5NeCrjYkmcY(Unknown Source:0)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.accessibilityservice.AccessibilityService$IAccessibilityServiceClientWrapper$$ExternalSyntheticLambda8.run(Unknown Source:6)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.os.Handler.handleCallback(Handler.java:958)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.os.Handler.dispatchMessage(Handler.java:99)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.os.Looper.loopOnce(Looper.java:205)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.os.Looper.loop(Looper.java:294)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.os.HandlerThread.run(HandlerThread.java:67)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: Error reporting crash
12-04 08:09:32.319  7631  7644 E AndroidRuntime: java.lang.RuntimeException: Bad file descriptor
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.os.BinderProxy.transactNative(Native Method)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.os.BinderProxy.transact(BinderProxy.java:584)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.os.IServiceManager$Stub$Proxy.checkService(IServiceManager.java:443)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.os.ServiceManagerProxy.getService(ServiceManagerNative.java:63)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.os.ServiceManager.rawGetService(ServiceManager.java:378)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.os.ServiceManager.getService(ServiceManager.java:147)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.app.ActivityManager$3.create(ActivityManager.java:5214)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.app.ActivityManager$3.create(ActivityManager.java:5211)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.util.Singleton.get(Singleton.java:43)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at android.app.ActivityManager.getService(ActivityManager.java:5202)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at com.android.internal.os.RuntimeInit$KillApplicationHandler.uncaughtException(RuntimeInit.java:160)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at java.lang.ThreadGroup.uncaughtException(ThreadGroup.java:1071)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at java.lang.ThreadGroup.uncaughtException(ThreadGroup.java:1066)
12-04 08:09:32.319  7631  7644 E AndroidRuntime: 	at java.lang.Thread.dispatchUncaughtException(Thread.java:2306)
```

## Plenty Connect app first

- the Plenty Connect app joined the test household

## Maps' first start, with the Plenty Connect app joined

- first install: tapped “Let's start”
- first install: tapped “I agree, carry on”
- first install: tapped “Yes, use Plenty Connect”
- first install: tapped “Download”

## Scenarios (checked on the server)

- first install, after the Plenty Connect app: {"devices": [["Old Pixel", "dev_FnjWHE8V.", "removed", null], ["Work phone", "dev_2_mGiLSo.", "on", null], ["Google sdk_gphone64_x86_64", "dev_tvzC1ERp.", "on", null]], "records": {"places": {"dev_2_mGiLSo.": 1, "dev_tvzC1ERp.": 2}, "tracks": {}}}

## Joined: the screens

- Saved: Navigate up Saved places Search Sort… Home Home Tap to set Work Work Tap to set Lists Hide all ✓ My Places 1 saved place Create a new list Import saved places Export all saved places
- Settings › Plenty Connect: opened
- Settings › Sharing lists: opened
- Settings › Your data: opened
- reinstalled: tapped “Let's start”
- reinstalled: tapped “I agree, carry on”
- reinstalled: tapped “Yes, use Plenty Connect”
- reinstalled: tapped “Download”
- uninstalled and installed again: {"devices": [["Old Pixel", "dev_FnjWHE8V.", "removed", null], ["Work phone", "dev_2_mGiLSo.", "on", null], ["Google sdk_gphone64_x86_64", "dev_tvzC1ERp.", "removed", "dev_mXYbA2_A4KZM"], ["Google sdk_gphone64_x86_64", "dev_mXYbA2_A.", "on", null]], "records": {"places": {"dev_2_mGiLSo.": 1, "dev_mXYbA2_A.": 2}, "tracks": {}}}
- left and joined again: {"devices": [["Old Pixel", "dev_FnjWHE8V.", "removed", null], ["Work phone", "dev_2_mGiLSo.", "on", null], ["Google sdk_gphone64_x86_64", "dev_tvzC1ERp.", "removed", "dev_mXYbA2_A4KZM"], ["Google sdk_gphone64_x86_64", "dev_mXYbA2_A.", "on", null]], "records": {"places": {"dev_2_mGiLSo.": 1, "dev_mXYbA2_A.": 2}, "tracks": {}}}

## Plenty's log (sync, restore, the engine)

```
--------- beginning of main
12-04 08:09:20.876  6822  7551 I PlentyMapsSync: Your own places back: 1, couldn't: 0
12-04 08:13:32.222  9124  9795 I PlentyMapsSync: Your own places back: 2, couldn't: 0

```
# The test household

- Declan (admin): the app on the emulator joins as him.
- Sam: shares a calendar (Sam's footy), a note (Holiday ideas) and a list (Camping gear) with Declan, can edit;
  keeps a diary note and a text to himself (Declan must not see them).
- The household: Family calendar (with Dinner at Nan's), School terms (a calendar link, from the server),
  Groceries list, a Wi-Fi note (view only), Aunty May (a family contact), a library card in Wallet.
- Declan's old phone (removed from the server): one of each thing for every app, "From your old phone (…)". They must come back.
- Declan's work phone (still on the server): one of each, "From your other phone (…)". They stay that phone's.
- Recordings (with their audio): one from the old phone, one from the work phone, and "Sam's voice memo" shared with Declan, view only.
- Recipes: a meal on the plan with each recipe. Files: Declan's settings with two clouds, from the old phone.
- Talk: a contact, a call and a text from each phone (and the same for Contacts, Phone and Messages on their own).

## Server log
```
plenty-connect: not set up yet. Open the web page and use this setup code: TEST-HOUS-EHLD
Plenty Connect 0.12.0 on port 8787, data in /tmp/household-xUiZgI
```
