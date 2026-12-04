# Household check: org.plentysoftware.maps

## Problems

- Fresh install: 1 things from Declan's old phone didn't come back
- Reinstall: the old phone's place isn't in Saved

## Plenty Connect app first

- the Plenty Connect app joined the test household

## Maps' first start, with the Plenty Connect app joined

- first install: tapped “Let's start”
- first install: tapped “I agree, carry on”
- first install: tapped “Yes, use Plenty Connect”
- first install: tapped “Download”

## Scenarios (checked on the server)

- first install, after the Plenty Connect app: {"devices": [["Old Pixel", "dev_gJT7JfK1.", "removed", null], ["Work phone", "dev_8p3Pl8CE.", "on", null], ["Google sdk_gphone64_x86_64", "dev_1sgb8F7r.", "on", null]], "records": {"places": {"dev_1sgb8F7r.": 1, "dev_8p3Pl8CE.": 1, "dev_gJT7JfK1.": 1}, "tracks": {}}}

## Joined: the screens

- Saved: Navigate up Saved places Search Sort… Home Home Tap to set Work Work Tap to set Lists Hide all ✓ My Places 0 saved places, 0 tracks Create a new list Import saved places Export all saved places
- Settings › Plenty Connect: opened
- Settings › Sharing lists: opened
- Settings › Your data: opened
- reinstalled: tapped “Let's start”
- reinstalled: tapped “I agree, carry on”
- reinstalled: tapped “Yes, use Plenty Connect”
- reinstalled: tapped “Download”
- uninstalled and installed again: {"devices": [["Old Pixel", "dev_gJT7JfK1.", "removed", null], ["Work phone", "dev_8p3Pl8CE.", "on", null], ["Google sdk_gphone64_x86_64", "dev_1sgb8F7r.", "removed", "dev_yEDpi-8JxL13"], ["Google sdk_gphone64_x86_64", "dev_yEDpi-8J.", "on", null]], "records": {"places": {"dev_8p3Pl8CE.": 1, "dev_gJT7JfK1.": 1, "dev_yEDpi-8J.": 1}, "tracks": {}}}
- left and joined again: {"devices": [["Old Pixel", "dev_gJT7JfK1.", "removed", null], ["Work phone", "dev_8p3Pl8CE.", "on", null], ["Google sdk_gphone64_x86_64", "dev_1sgb8F7r.", "removed", "dev_yEDpi-8JxL13"], ["Google sdk_gphone64_x86_64", "dev_yEDpi-8J.", "on", null]], "records": {"places": {"dev_8p3Pl8CE.": 1, "dev_gJT7JfK1.": 1, "dev_yEDpi-8J.": 1}, "tracks": {}}}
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
Plenty Connect 0.12.0 on port 8787, data in /tmp/household-jmoQXp
```
