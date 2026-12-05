<p align="center">
  <img src="docs/plenty/plenty-maps-icon.svg" width="112" alt="Plenty Maps icon">
</p>

<h1 align="center">Plenty Maps</h1>

<p align="center">
  <strong>Plenty to explore.</strong><br>
  Free and open source, for Android. Private by design: no account, no ads, no tracking.
</p>

<p align="center">
  <a href="https://github.com/plentysoftware/plenty-maps/releases"><img alt="Testing version" src="https://img.shields.io/github/v/release/plentysoftware/plenty-maps?include_prereleases&label=testing&color=ffcd00"></a>
  <img alt="Android 8.0 or newer" src="https://img.shields.io/badge/Android-8.0%2B-0B6E4F">
  <img alt="Licence: GPL-3.0" src="https://img.shields.io/badge/licence-GPL--3.0-0F1F3A">
  <img alt="No account, no ads, no tracking" src="https://img.shields.io/badge/no%20account%20·%20no%20ads%20·%20no%20tracking-grey">
</p>

<p align="center">
  <a href="https://github.com/plentysoftware/plenty-maps/releases/latest"><img alt="Download the APK from GitHub" src="docs/badge-download-apk.svg" height="54"></a>
  <a href="https://apps.plentysoftware.org/maps/#install"><img alt="Get it on F-Droid from the Plenty Apps repo" src="docs/badge-fdroid.svg" height="54"></a>
  <a href="https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/plentysoftware/plenty-maps"><img alt="Get it on Obtainium" src="https://raw.githubusercontent.com/ImranR98/Obtainium/main/assets/graphics/badge_obtainium.png" height="62"></a>
</p>

<p align="center">
  <a href="#install">Get it</a> ·
  <a href="#features">What it does</a> ·
  <a href="#help">Help</a> ·
  <a href="#privacy">Privacy</a> ·
  <a href="SECURITY.md">Security</a> ·
  <a href="https://apps.plentysoftware.org/maps/">Website</a> ·
  <a href="#part-of-plenty-apps">All Plenty apps</a>
</p>


Plenty Maps is a modern, easy offline maps app. Download the area you need once, then search, get directions and navigate with no signal at all. Everything you save stays on your phone, and you decide exactly what to export, share or sync.

> **Testing.** Plenty Maps is at version 0.5.0. Android only for now; an iPhone and iPad version comes later. Android Auto is in beta.

## Features

- **Works offline:** search, directions and turn-by-turn voice navigation for driving, walking and cycling, plus public transport routes where the data exists. Download a country, state or region once and you need no signal at all.
- **A familiar layout:** a search card across the top, and Explore, Saved and Menu along the bottom. The menu has Offline maps, Record track, Add a place to OpenStreetMap, Share my location and Settings.
- **Easy start:** a short welcome with our privacy promise, then either restore your maps and saved places from a backup folder (no downloading again) or download the world map and pick your areas.
- **Navigation:** lane guidance, speed limits, speed camera alerts, stops along the way, things to avoid (tolls, motorways, ferries, unpaved roads), and a dark map at night.
- **Saved:** big Home and Work buttons (tap for directions, hold to change), your lists with their own colours, notes on places, recorded tracks with stats and an elevation graph.
- **Android Auto (beta):** the map, search, saved places and turn-by-turn on your car's screen.
- **Record tracks:** walks, rides and drives, saved into your lists.
- **Share like the other Plenty apps:** a place as a QR code any phone's camera opens in a maps app; a list or track as a QR code another Plenty Maps scans to fetch it over Wi-Fi (encrypted, once); or Bluetooth or another app.
- **Your data, your way:** Move your data puts all your lists in one file (password-protected if you like) or sends them to another phone; import KML, KMZ, GPX and GeoJSON. Deleted lists, places and tracks wait 30 days in the recycle bin.
- **Plenty Connect:** your saved places back up to your household's own server, and you can share lists with the household.
- **Settings like every Plenty app:** the same pages, look and accent colour as the rest of the family, with the map's own detailed settings one tap away.
- **Map layers:** hiking, contour lines, public transport, 3D buildings, and a light or dark map.

## Install

| | |
|---|---|
| **F-Droid** (recommended) | Add the Plenty Apps repo: on your phone, open [https://apps.plentysoftware.org/maps/](https://apps.plentysoftware.org/maps/) and tap **Add the Plenty Apps repo**, or in F-Droid go to Settings → Repositories → + and paste the link below. Then search for Plenty Maps. |
| **Obtainium** | [Add Plenty Maps to Obtainium](https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/plentysoftware/plenty-maps), or add `https://github.com/plentysoftware/plenty-maps`. |
| **APK** | Download it from [Releases](https://github.com/plentysoftware/plenty-maps/releases/latest). |

```
https://apps.plentysoftware.org/repo?fingerprint=DA44D65827E471D60B6237021C0DF362D208F990466E1C71A360FDCD469E2A87
```

Every Plenty app is signed with the same key, so all three give you exactly the same app. To check you have the
real thing (SHA-256):

- App signing certificate: `1A:5E:1A:45:D5:A3:11:F2:80:6E:65:D2:73:CE:D9:68:AE:A7:37:F7:D7:0C:9C:5C:8E:B4:BF:E6:2A:45:D8:3B`
- F-Droid repo key: `DA:44:D6:58:27:E4:71:D6:0B:62:37:02:1C:0D:F3:62:D2:08:F9:90:46:6E:1C:71:A3:60:FD:CD:46:9E:2A:87`

<!-- help:start (made by plenty-fdroid tools/make_readmes.py) -->
## Help

### Plenty Maps

<details>
<summary><b>How do I download a map?</b></summary>

Search for a place or open the map where you want it, and Plenty Maps offers the area's map. Downloaded maps work with no signal at all and can update by themselves on Wi-Fi. With Plenty Connect, an admin can keep map regions on the server so phones get them from home.

</details>

<details>
<summary><b>Why is there no traffic, satellite view or Street View?</b></summary>

They need paid online services that track where you go, so they aren't here. Maps come from OpenStreetMap, made into offline maps by CoMaps every week.

</details>

<details>
<summary><b>How do I set Home and Work, or save places?</b></summary>

Tap the big **Home** or **Work** button, or open any place and save it to a list (with a colour). Lists can be shared with the household through Plenty Connect.

</details>

<details>
<summary><b>Does it work in my car?</b></summary>

Yes, Android Auto shows the map, search, saved places and turn-by-turn navigation on the car's screen (beta).

</details>

<details>
<summary><b>How do I share a place?</b></summary>

Open the place and share it as a QR code any phone can open, or send whole lists to another Plenty Maps over Wi-Fi.

</details>

<details>
<summary><b>Something on the map is wrong</b></summary>

The map is OpenStreetMap, which anyone can fix: edit it at [openstreetmap.org](https://www.openstreetmap.org/), and the change reaches Plenty Maps when CoMaps next makes the maps.

</details>

<details>
<summary><b>How do I get directions to a friend's house?</b></summary>

Tap the search bar, then **Contact's address** and pick them. Plenty Maps searches their address; pick the right place and it offers to save it in one of your lists under their name, so it's there next time.

</details>

<details>
<summary><b>How do I bring in places from another app, or save them all to a file?</b></summary>

Settings › Your data › **Import saved places** takes a KML, KMZ or GPX file, or a whole folder of them. **Export all saved places** puts every list and track in one file.

</details>

<details>
<summary><b>Why does my location take a moment?</b></summary>

Plenty Maps shows where your phone last was straight away, then moves the dot once the GPS has a fresh fix (quickest outdoors). If you'd like it faster indoors and your phone has Google Play services, turn on Settings › Privacy and security › Map privacy › **Faster location with Google Play services**. It's off by default because it may send nearby Wi-Fi and mobile towers to Google.

</details>

### Every Plenty app

The same in every app, so you only learn it once. Also on [the help page](https://apps.plentysoftware.org/help/).

**Getting started**

<details>
<summary><b>Is it really free? What's the catch?</b></summary>

There isn't one. Every Plenty app is free and open source (GPL-3.0): no ads, no account, no analytics, no tracking and nothing to pay for. The code is all on GitHub for anyone to read and check.

</details>

<details>
<summary><b>Do I need a server or an account?</b></summary>

No. Every app works fully on its own phone, offline. **Plenty Connect** is an optional server you can run at home so your phones and your household stay in step and backed up. Nobody needs an account anywhere.

</details>

<details>
<summary><b>Which Android do I need?</b></summary>

Android 8 or newer, on any phone or tablet. No Google Play services needed, so they run on GrapheneOS, CalyxOS, /e/OS and LineageOS too.

</details>

<details>
<summary><b>How do I get updates?</b></summary>

If you installed from the [Plenty F-Droid repo](https://apps.plentysoftware.org/), F-Droid (or Droid-ify, Neo Store) updates them for you. With Obtainium, use the **Add to Obtainium** button on each app's page. From GitHub, download the newest APK from the app's releases and open it: it installs over the old one and keeps everything.

</details>

<details>
<summary><b>Why is it called "testing"?</b></summary>

Versions starting with 0 (like 0.9.0) are testing releases: they work, and people use them every day, but expect the odd rough edge and keep a backup of anything important. Version 1.0 means the app is finished and checked on real phones.

</details>

<details>
<summary><b>Android says the app is from an unknown source, or blocks a setting</b></summary>

That's normal for apps not from the Play Store. Allow your app store (or browser) to install apps when Android asks. On Android 13 and newer, some settings (like being the default phone app, or reading notifications) are blocked for side-loaded apps until you allow them: open **Settings › Apps ›** the app, tap the three dots at the top right, then **Allow restricted settings**, and confirm with your screen lock.

</details>

<details>
<summary><b>I had the apps before December 2026, and now there are two of each</b></summary>

The apps moved to Plenty Software, so each one has a new app ID (`org.plentysoftware.…`; it was `family.plenty.…`) and Android treats it as a new app. Install the new one, bring your things across (join Plenty Connect again, or **Move your data** in the old app and bring it in on the new one), check everything is there, then uninstall the old one. If you used the F-Droid repo, remove the old repo and add the new one: the fingerprint is the same.

</details>

**Your data**

<details>
<summary><b>Where is my data kept? Is any of it sent anywhere?</b></summary>

On your phone. It only leaves when you send it: to your own Plenty Connect server, an account you added (like Nextcloud or Jellyfin), or a person you share with. There is no analytics, crash reporting or advertising ID in any Plenty app.

</details>

<details>
<summary><b>How do I back up?</b></summary>

Open **Settings › Backups and moving**. **Export everything** saves one file with all your data, settings and look, locked with a password if you like: keep it somewhere safe, like a USB stick or a cloud folder. Some apps (Notes, To Do and others) also make automatic backups to a folder you pick. With Plenty Connect, your things are on your server too, and the server backs itself up every night.

</details>

<details>
<summary><b>How do I move to a new phone?</b></summary>

**With Plenty Connect:** install the apps on the new phone and join (scan the QR code in the Plenty Connect app and tap **Join all my apps**, or answer **Use Plenty Connect?** when an app starts for the first time). Everything of yours comes straight down.

**Without a server:** on the old phone, open **Settings › Backups and moving › Move your data › Send to a phone nearby**. On the new phone, open the same app, then **Move your data › Scan another phone's code**. Both phones need the same Wi-Fi (or one phone's hotspot). It's encrypted and goes straight from phone to phone. Or save a file on the old phone and bring it in on the new one.

</details>

<details>
<summary><b>Does bringing something in replace what I have?</b></summary>

No. Bringing things in always adds: anything with the same name is kept twice rather than written over, and nothing you have is removed. With **Export everything**, you tick exactly what comes back.

</details>

<details>
<summary><b>I deleted something by mistake</b></summary>

Look in the app's **Recycle bin** (in Settings, or the app's menu): deleted things wait there for 30 days. With Plenty Connect, an admin can also put back anything deleted in the last 30 days from **Recently deleted** on the server's web page or in the Plenty Connect app, and it comes back on every phone it was on.

</details>

<details>
<summary><b>What does the backup password do? I forgot it.</b></summary>

It locks every automatic backup, so a copied backup is no use to anyone else. It's kept sealed by your phone's secure hardware. If you forget it, backups made with it can't be opened: nobody (us included) can get it back. Set a new one and make a fresh backup straight away.

</details>

**Plenty Connect (optional)**

<details>
<summary><b>How do I join my household's server?</b></summary>

Easiest: install the **Plenty Connect** app, scan the QR code from the server's web page (**Add a device**), then tap **Join all my apps**. Every Plenty app on the phone joins as you. Apps installed later ask **Use Plenty Connect?** when they start, or say **Welcome back**: one tap and they're in. You can also join one app on its own from its **Settings › Plenty Connect › Scan the QR code**.

</details>

<details>
<summary><b>How do I share something with my family?</b></summary>

Join Plenty Connect first. Then open the list, calendar, note, card or recipe and tap **Share** (**Who sees it**), and choose **Shared with family**: **Everyone in the household** or the people you pick, each able to edit or view only. (**On your account** keeps it to yourself on all your phones; **This phone only** keeps it off the server altogether.) You stay the owner: only you can change who it's shared with, or delete it. Taking a share away takes it off their phones. Without a server, you can still send one thing to a phone nearby with a QR code.

</details>

<details>
<summary><b>Something shared with me says "View only"</b></summary>

Whoever shared it chose view only. Ask them to change you to **Can edit**.

</details>

<details>
<summary><b>How do I stop syncing, or leave the server?</b></summary>

In the app's **Settings › Plenty Connect**: **Disconnect this app** stops only that app (your data stays on the server). **Leave the server** takes you off on every phone: choose to keep your data on the server, or have it deleted in 30 days. What's on your phones stays on your phones either way.

</details>

<details>
<summary><b>Is it safe? Who can see my things on the server?</b></summary>

Only you, and the people you share with. The link between phone and server is encrypted (even at home), the data is encrypted on the server's disk, and each app signs every request with its own key. Admins run the server, but each person has their own space.

</details>

<details>
<summary><b>Where do I find the full guide?</b></summary>

The [Plenty Connect guide](https://github.com/plentysoftware/plenty-connect/blob/main/docs/guide.md) covers setting the server up, people and admins, passphrases, phones, sharing, backups, updates, Home Assistant and getting to it away from home.

</details>

**Settings and privacy**

<details>
<summary><b>How do I lock the app?</b></summary>

Open **Settings › Privacy and security › App lock** and choose fingerprint or face, a PIN or a pattern, and how long it stays unlocked after you leave it. The PIN and pattern are kept on the phone as a salted hash. Turn on **Hide from screenshots** there too: it also blanks the app's preview in your recent apps.

</details>

<details>
<summary><b>Every app's settings are in the same order</b></summary>

On purpose: **Search settings**, then the app's own settings, **Make it yours** (colours, dark mode, text size), **Notifications**, **Plenty Connect**, **Backups and moving**, **Privacy and security**, and **Help and About**.

</details>

<details>
<summary><b>Can I copy my look and settings to another app or phone?</b></summary>

Yes: **Settings › Backups and moving › Save my settings to a file**, then bring the file in on the other phone. It holds settings only (colours, layout, accessibility), never your data or anything secret. **Reset settings** puts every setting back without touching your data or app lock.

</details>

<details>
<summary><b>Reminders or notifications come late, or not at all</b></summary>

Some phones close apps in the background to save battery. In the app's settings, allow **Alarms and reminders** if it asks, turn notifications on, and set the app's battery use to **Unrestricted** (**Settings › Apps ›** the app **› Battery**). [dontkillmyapp.com](https://dontkillmyapp.com/) has steps for each phone brand.

</details>

**Problems and ideas**

<details>
<summary><b>The app closed unexpectedly</b></summary>

Sorry about that. The next time you open it, it says so and offers **Copy details**. Those details stay on your phone: nothing is sent anywhere. Paste them into a GitHub issue (or **Settings › Help and About › Send feedback**) and we'll fix it.

</details>

<details>
<summary><b>How do I report a problem or suggest something?</b></summary>

Open an issue on the app's GitHub page (**Issues › New issue**): say what you did, what you expected and what happened, with your app and Android versions. Or email [support@plentysoftware.org](mailto:support@plentysoftware.org). Security problems: please follow the app's **SECURITY.md** instead of a public issue.

</details>

<details>
<summary><b>Can I help?</b></summary>

Yes: report bugs, suggest ideas, or send a pull request. Every app builds with Android Studio from its GitHub repo (see **Build** on its page).

</details>

Still stuck? [Open an issue](https://github.com/plentysoftware/plenty-maps/issues/new) or email [support@plentysoftware.org](mailto:support@plentysoftware.org).
<!-- help:end -->

## How it's made

Since 0.4.0, Plenty Maps is **[CoMaps](https://www.comaps.app/)' own Android app** (`app/`, from CoMaps' `android/app`) with Plenty's changes on top: the layout, Home and Work, the welcome, settings, sharing, the recycle bin and Plenty Connect, using [plenty-apps](https://github.com/plentysoftware/plenty-apps), the code every Plenty app shares. The CoMaps map engine (drawing, offline search, routing, voice guidance) is included unchanged as a Git submodule (`engine/`), and `tools/plenty/upstream.sh` brings each new CoMaps release in. Maps download from **CoMaps' map servers**, which turn OpenStreetMap into offline maps every week.

## Credits

Plenty Maps is made by D Plenty and would not exist without:

- **[CoMaps](https://www.comaps.app/)**: the app Plenty Maps is built from, the map engine, and the servers your maps download from. If you like the maps, please [support CoMaps](https://www.comaps.app/donate/).
- **[Organic Maps](https://organicmaps.app/)** and **[MAPS.ME](https://github.com/mapsme/omim)**: where the engine started.
- **[OpenStreetMap contributors](https://www.openstreetmap.org/copyright)**: every road, path and place on the map. Map data © OpenStreetMap contributors, [ODbL](https://opendatacommons.org/licenses/odbl/).

Libraries and fonts are listed in [CREDITS.md](CREDITS.md).

## Privacy

Everything stays on your phone. See [PRIVACY.md](PRIVACY.md).

## Part of Plenty Apps

<img src="https://apps.plentysoftware.org/brand/plenty-apps-icon.svg" width="56" align="left" alt="Plenty Apps logo">

**[Plenty Apps](https://apps.plentysoftware.org/)** is a family of free, open-source, local-first Android apps. Private by design, open for
anyone to check, and built to keep working for years without anyone's cloud.
<br clear="left">

| | App | |
|---|---|---|
| <img src="https://apps.plentysoftware.org/brand/icons/talk.svg" width="40" alt=""> | [**Plenty Talk**](https://apps.plentysoftware.org/talk/) | Calls, texts and contacts in one app. |
| <img src="https://apps.plentysoftware.org/brand/icons/phone.svg" width="40" alt=""> | [**Plenty Phone**](https://apps.plentysoftware.org/phone/) | Your calls and contacts, simply. |
| <img src="https://apps.plentysoftware.org/brand/icons/messages.svg" width="40" alt=""> | [**Plenty Messages**](https://apps.plentysoftware.org/messages/) | Texts and picture messages, kept private. |
| <img src="https://apps.plentysoftware.org/brand/icons/contacts.svg" width="40" alt=""> | [**Plenty Contacts**](https://apps.plentysoftware.org/contacts/) | Everyone you know, in one place. |
| <img src="https://apps.plentysoftware.org/brand/icons/calendar.svg" width="40" alt=""> | [**Plenty Calendar**](https://apps.plentysoftware.org/calendar/) | All your calendars, in one place. |
| <img src="https://apps.plentysoftware.org/brand/icons/notes.svg" width="40" alt=""> | [**Plenty Notes**](https://apps.plentysoftware.org/notes/) | Notes that are just files. |
| <img src="https://apps.plentysoftware.org/brand/icons/to-do.svg" width="40" alt=""> | [**Plenty To Do**](https://apps.plentysoftware.org/to-do/) | To-do lists that stay on your phone. |
| <img src="https://apps.plentysoftware.org/brand/icons/clock.svg" width="40" alt=""> | [**Plenty Clock**](https://apps.plentysoftware.org/clock/) | Wake up on time, with no tracking. |
| <img src="https://apps.plentysoftware.org/brand/icons/calculator.svg" width="40" alt=""> | [**Plenty Calculator**](https://apps.plentysoftware.org/calculator/) | Sums, simply. |
| <img src="https://apps.plentysoftware.org/brand/icons/voice-recorder.svg" width="40" alt=""> | [**Plenty Voice Recorder**](https://apps.plentysoftware.org/voice-recorder/) | Say it once, keep it. |
| <img src="https://apps.plentysoftware.org/brand/icons/wallet.svg" width="40" alt=""> | [**Plenty Wallet**](https://apps.plentysoftware.org/wallet/) | Every card, one wallet. |
| <img src="https://apps.plentysoftware.org/brand/icons/music.svg" width="40" alt=""> | [**Plenty Music**](https://apps.plentysoftware.org/music/) | Your music, your server. |
| <img src="https://apps.plentysoftware.org/brand/icons/recipes.svg" width="40" alt=""> | [**Plenty Recipes**](https://apps.plentysoftware.org/recipes/) | What's for dinner, sorted. |
| <img src="https://apps.plentysoftware.org/brand/icons/files.svg" width="40" alt=""> | [**Plenty Files**](https://apps.plentysoftware.org/files/) | All your files, in one place. |
| <img src="https://apps.plentysoftware.org/brand/icons/weather.svg" width="40" alt=""> | [**Plenty Weather**](https://apps.plentysoftware.org/weather/) | Plenty of weather, nothing else. |
| <img src="https://apps.plentysoftware.org/brand/icons/warranty.svg" width="40" alt=""> | [**Plenty Warranty**](https://apps.plentysoftware.org/warranty/) | Keep the receipt. Plenty does. |
| <img src="https://apps.plentysoftware.org/brand/icons/gallery.svg" width="40" alt=""> | [**Plenty Gallery**](https://apps.plentysoftware.org/gallery/) | Plenty of memories, all yours. |
| <img src="https://apps.plentysoftware.org/brand/icons/mail.svg" width="40" alt=""> | [**Plenty Mail**](https://apps.plentysoftware.org/mail/) | Plenty of mail, sealed and sent. |
| <img src="https://apps.plentysoftware.org/brand/icons/plants.svg" width="40" alt=""> | [**Plenty Plants**](https://apps.plentysoftware.org/plants/) | Know your plants. Keep them happy. |
| <img src="https://apps.plentysoftware.org/brand/icons/connect.svg" width="40" alt=""> | [**Plenty Connect**](https://apps.plentysoftware.org/connect/) | The household server they can all sync with (optional). |

All built on [plenty-apps](https://github.com/plentysoftware/plenty-apps), the shared code that gives them one look, the same settings and
Plenty Connect sync.

## Licence

Plenty Maps is licensed under the [GNU General Public License v3.0 or later](LICENSE). The code that comes from CoMaps (the app in `app/` and the engine in `engine/`) is theirs under the Apache 2.0 licence, and keeps its notices (see [NOTICE](NOTICE)).


## Building

See [docs/plenty/BUILDING.md](docs/plenty/BUILDING.md).
