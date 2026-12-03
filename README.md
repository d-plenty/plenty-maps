<p align="center">
  <img src="docs/plenty/plenty-maps-icon.svg" width="112" alt="Plenty Maps icon">
</p>

<h1 align="center">Plenty Maps</h1>

<p align="center">
  <strong>Plenty to explore.</strong><br>
  Free and open source, for Android. Private by design: no account, no ads, no tracking.
</p>

<p align="center">
  <a href="https://github.com/d-plenty/plenty-maps/releases"><img alt="Testing version" src="https://img.shields.io/github/v/release/d-plenty/plenty-maps?include_prereleases&label=testing&color=ffcd00"></a>
  <img alt="Android 8.0 or newer" src="https://img.shields.io/badge/Android-8.0%2B-0B6E4F">
  <img alt="Licence: GPL-3.0" src="https://img.shields.io/badge/licence-GPL--3.0-0F1F3A">
  <img alt="No account, no ads, no tracking" src="https://img.shields.io/badge/no%20account%20·%20no%20ads%20·%20no%20tracking-grey">
</p>

<p align="center">
  <a href="https://github.com/d-plenty/plenty-maps/releases/latest"><img alt="Download the APK from GitHub" src="docs/badge-download-apk.svg" height="54"></a>
  <a href="https://d-plenty.github.io/plenty-fdroid/maps/#install"><img alt="Get it on F-Droid from the Plenty Apps repo" src="docs/badge-fdroid.svg" height="54"></a>
  <a href="https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/d-plenty/plenty-maps"><img alt="Get it on Obtainium" src="https://raw.githubusercontent.com/ImranR98/Obtainium/main/assets/graphics/badge_obtainium.png" height="62"></a>
</p>

<p align="center">
  <a href="#install">Get it</a> ·
  <a href="#features">What it does</a> ·
  <a href="#privacy">Privacy</a> ·
  <a href="SECURITY.md">Security</a> ·
  <a href="https://d-plenty.github.io/plenty-fdroid/maps/">Website</a> ·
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
| **F-Droid** (recommended) | Add the Plenty Apps repo: on your phone, open [https://d-plenty.github.io/plenty-fdroid/maps/](https://d-plenty.github.io/plenty-fdroid/maps/) and tap **Add the Plenty Apps repo**, or in F-Droid go to Settings → Repositories → + and paste the link below. Then search for Plenty Maps. |
| **Obtainium** | [Add Plenty Maps to Obtainium](https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/d-plenty/plenty-maps), or add `https://github.com/d-plenty/plenty-maps`. |
| **APK** | Download it from [Releases](https://github.com/d-plenty/plenty-maps/releases/latest). |

```
https://d-plenty.github.io/plenty-fdroid/repo?fingerprint=DA44D65827E471D60B6237021C0DF362D208F990466E1C71A360FDCD469E2A87
```

Every Plenty app is signed with the same key, so all three give you exactly the same app. To check you have the
real thing (SHA-256):

- App signing certificate: `1A:5E:1A:45:D5:A3:11:F2:80:6E:65:D2:73:CE:D9:68:AE:A7:37:F7:D7:0C:9C:5C:8E:B4:BF:E6:2A:45:D8:3B`
- F-Droid repo key: `DA:44:D6:58:27:E4:71:D6:0B:62:37:02:1C:0D:F3:62:D2:08:F9:90:46:6E:1C:71:A3:60:FD:CD:46:9E:2A:87`

## How it's made

Since 0.4.0, Plenty Maps is **[CoMaps](https://www.comaps.app/)' own Android app** (`app/`, from CoMaps' `android/app`) with Plenty's changes on top: the layout, Home and Work, the welcome, settings, sharing, the recycle bin and Plenty Connect, using [plenty-apps](https://github.com/d-plenty/plenty-apps), the code every Plenty app shares. The CoMaps map engine (drawing, offline search, routing, voice guidance) is included unchanged as a Git submodule (`engine/`), and `tools/plenty/upstream.sh` brings each new CoMaps release in. Maps download from **CoMaps' map servers**, which turn OpenStreetMap into offline maps every week.

## Credits

Plenty Maps is made by D Plenty and would not exist without:

- **[CoMaps](https://www.comaps.app/)**: the app Plenty Maps is built from, the map engine, and the servers your maps download from. If you like the maps, please [support CoMaps](https://www.comaps.app/donate/).
- **[Organic Maps](https://organicmaps.app/)** and **[MAPS.ME](https://github.com/mapsme/omim)**: where the engine started.
- **[OpenStreetMap contributors](https://www.openstreetmap.org/copyright)**: every road, path and place on the map. Map data © OpenStreetMap contributors, [ODbL](https://opendatacommons.org/licenses/odbl/).

Libraries and fonts are listed in [CREDITS.md](CREDITS.md).

## Privacy

Everything stays on your phone. See [PRIVACY.md](PRIVACY.md).

## Part of Plenty Apps

<img src="https://d-plenty.github.io/plenty-fdroid/brand/plenty-apps-icon.svg" width="56" align="left" alt="Plenty Apps logo">

**[Plenty Apps](https://d-plenty.github.io/plenty-fdroid/)** is a family of free, open-source, local-first Android apps. Private by design, open for
anyone to check, and built to keep working for years without anyone's cloud.
<br clear="left">

| | App | |
|---|---|---|
| <img src="https://d-plenty.github.io/plenty-fdroid/brand/icons/talk.svg" width="40" alt=""> | [**Plenty Talk**](https://d-plenty.github.io/plenty-fdroid/talk/) | Calls, texts and contacts in one app. |
| <img src="https://d-plenty.github.io/plenty-fdroid/brand/icons/phone.svg" width="40" alt=""> | [**Plenty Phone**](https://d-plenty.github.io/plenty-fdroid/phone/) | Your calls and contacts, simply. |
| <img src="https://d-plenty.github.io/plenty-fdroid/brand/icons/messages.svg" width="40" alt=""> | [**Plenty Messages**](https://d-plenty.github.io/plenty-fdroid/messages/) | Texts and picture messages, kept private. |
| <img src="https://d-plenty.github.io/plenty-fdroid/brand/icons/contacts.svg" width="40" alt=""> | [**Plenty Contacts**](https://d-plenty.github.io/plenty-fdroid/contacts/) | Everyone you know, in one place. |
| <img src="https://d-plenty.github.io/plenty-fdroid/brand/icons/calendar.svg" width="40" alt=""> | [**Plenty Calendar**](https://d-plenty.github.io/plenty-fdroid/calendar/) | All your calendars, in one place. |
| <img src="https://d-plenty.github.io/plenty-fdroid/brand/icons/notes.svg" width="40" alt=""> | [**Plenty Notes**](https://d-plenty.github.io/plenty-fdroid/notes/) | Notes that are just files. |
| <img src="https://d-plenty.github.io/plenty-fdroid/brand/icons/to-do.svg" width="40" alt=""> | [**Plenty To Do**](https://d-plenty.github.io/plenty-fdroid/to-do/) | To-do lists that stay on your phone. |
| <img src="https://d-plenty.github.io/plenty-fdroid/brand/icons/connect.svg" width="40" alt=""> | [**Plenty Connect**](https://d-plenty.github.io/plenty-fdroid/connect/) | The household server they can all sync with (optional). |

All built on [plenty-apps](https://github.com/d-plenty/plenty-apps), the shared code that gives them one look, the same settings and
Plenty Connect sync.

## Licence

Plenty Maps is licensed under the [GNU General Public License v3.0 or later](LICENSE). The code that comes from CoMaps (the app in `app/` and the engine in `engine/`) is theirs under the Apache 2.0 licence, and keeps its notices (see [NOTICE](NOTICE)).

## Building

See [docs/plenty/BUILDING.md](docs/plenty/BUILDING.md).
