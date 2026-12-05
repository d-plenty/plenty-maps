# Household check: org.plentysoftware.maps

## Problems

- Couldn't get back to the map: Couldn't get back to the map (see the activity stacks)
- Couldn't get back to the map: Couldn't get back to the map (see the activity stacks)
- Couldn't get back to the map: Couldn't get back to the map (see the activity stacks)
- Couldn't get back to the map: Couldn't get back to the map (see the activity stacks)
- Couldn't get back to the map: Couldn't get back to the map (see the activity stacks)
- Couldn't get back to the map: Couldn't get back to the map (see the activity stacks)
- Couldn't get back to the map: Couldn't get back to the map (see the activity stacks)
- Couldn't get back to the map: Couldn't get back to the map (see the activity stacks)

## Plenty Connect app first

- the Plenty Connect app joined the test household

## Maps' first start, with the Plenty Connect app joined

- first install: tapped “Let's start”
- first install: tapped “I agree, carry on”
- first install: tapped “Yes, use Plenty Connect”
- first install: tapped “Download”
- first install: tapped “Download”
- first install: tapped “OK”

## Scenarios (checked on the server)

- first install, after the Plenty Connect app: {"devices": [["Old Pixel", "dev_BQKiixpu.", "removed", null], ["Work phone", "dev_SaLbh0rt.", "on", null], ["Google sdk_gphone64_x86_64", "dev_IZh0vQDy.", "on", null]], "records": {"places": {"dev_IZh0vQDy.": 2, "dev_SaLbh0rt.": 1}, "tracks": {}}}

## Joined: the screens

- Saved: Navigate up Saved places Search Sort… Home Home Tap to set Work Work Tap to set Lists Hide all ✓ My Places 1 saved place Create a new list
- Settings › Plenty Connect: opened
- Settings › Sharing lists: opened
- Settings › Your data: opened
- reinstalled: tapped “Let's start”
- reinstalled: tapped “I agree, carry on”
- reinstalled: tapped “Yes, use Plenty Connect”
- reinstalled: tapped “Download”
- reinstalled: tapped “Download”
- reinstalled: tapped “OK”
- uninstalled and installed again: {"devices": [["Old Pixel", "dev_BQKiixpu.", "removed", null], ["Work phone", "dev_SaLbh0rt.", "on", null], ["Google sdk_gphone64_x86_64", "dev_IZh0vQDy.", "removed", "dev_aN_GXXRrf6P9"], ["Google sdk_gphone64_x86_64", "dev_aN_GXXRr.", "on", null]], "records": {"places": {"dev_SaLbh0rt.": 1, "dev_aN_GXXRr.": 2}, "tracks": {}}}
- left and joined again: {"devices": [["Old Pixel", "dev_BQKiixpu.", "removed", null], ["Work phone", "dev_SaLbh0rt.", "on", null], ["Google sdk_gphone64_x86_64", "dev_IZh0vQDy.", "removed", "dev_aN_GXXRrf6P9"], ["Google sdk_gphone64_x86_64", "dev_aN_GXXRr.", "on", null]], "records": {"places": {"dev_SaLbh0rt.": 1, "dev_aN_GXXRr.": 2}, "tracks": {}}}

## Plenty's log (sync, restore, the engine)

```
--------- beginning of main
12-05 12:23:51.482  6718  7444 I PlentyMapsSync: Your own places back: 1, couldn't: 0
12-05 12:32:44.051 11399 12065 I PlentyMapsSync: Your own places back: 2, couldn't: 0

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
- Recipes: a meal on the plan with each recipe. Warranty: a warranty. Plants: a home with a plant in it. Files: Declan's settings with two clouds, from the old phone.
- Talk: a contact, a call and a text from each phone (and the same for Contacts, Phone and Messages on their own).

## Server log
```
plenty-connect: not set up yet. Open the web page and use this setup code: TEST-HOUS-EHLD
Plenty Connect 0.16.0 on port 8787, data in /tmp/household-s66JzS
```
