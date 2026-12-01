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
  <a href="#what-it-does">What it does</a> ·
  <a href="#privacy">Privacy</a> ·
  <a href="SECURITY.md">Security</a> ·
  <a href="https://d-plenty.github.io/plenty-fdroid/maps/">Website</a> ·
  <a href="#part-of-plenty-apps">All Plenty apps</a>
</p>


Plenty Maps is a modern, easy offline maps app. Download the area you need once, then search, get directions and navigate with no signal at all. Everything you save stays on your phone, and you decide exactly what to export, share or sync.

> **Testing.** Plenty Maps is at version 0.2.1. Android only for now; an iPhone and iPad version comes later. Android Auto is in beta.

## Features

- **Easy start:** a short setup that downloads the world map and the map for where you are, then a map browser for every continent, country and state, with sizes and search. Downloads keep going in the background.
- **Works offline:** search, directions and turn-by-turn voice navigation for driving, walking and cycling, plus public transport routes where the data exists.
- **A familiar layout:** a search bar with suggestions, quick categories and filters (open now, nearest), "Search this area", voice search, a slide-up place card with "Open now · closes 5 pm", phone and website, and Explore, Saved and Menu at the bottom.
- **On the map:** long-press to drop a pin (named by its address), measure distances, search by coordinates, compass and scale bar.
- **Navigation:** lane guidance, a short "Then…" hint for the next turn, speed limits, speed camera alerts, stops along the way, things to avoid (tolls, motorways, ferries, unpaved roads, plus steps on foot and by bike, and paved roads by bike), the whole route at a glance while driving, a dark map at night, a choice of voice language, and it keeps going with the screen off. "Remember where I parked" when you arrive.
- **Saved:** big Home and Work buttons, your lists with their own icon and colour, notes and colours on places, sorting, recorded tracks with stats and an elevation graph, and places you looked at recently.
- **Android Auto (beta):** the map, search, saved places and turn-by-turn on your car's screen.
- **Record tracks:** walks, rides and drives, saved into your lists.
- **Your data, your way:** see what's stored, export exactly what you pick (KML, KMZ, GPX, GeoJSON, CSV or a full backup), and import with a preview of what's inside.
- **Share and sync:** share a place by QR code or link, lists and tracks as files, and sync two phones or a phone and a tablet directly over Wi-Fi. Encrypted, no account, no cloud. Or sync through a Syncthing, Nextcloud or WebDAV folder.
- **Backups:** automatic backups to a folder you choose.
- **Fresh maps:** new map data about once a week, with a notification or automatic updates on Wi-Fi.
- **Handy extras:** layers for hiking, contour lines and public transport, a light or dark map, a home-screen widget, app shortcuts, and opening geo: links and map files from other apps.
- **Your colours:** light, dark and true black themes and six accent colours.

What it can't do without a paid online service: live traffic, satellite imagery, Street View, photos and reviews, and live public transport times.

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

Plenty Maps' app, screens and features are its own, written in Kotlin with Jetpack Compose. Underneath, it uses the open-source **[CoMaps](https://www.comaps.app/) map engine** for drawing the map, offline search, routing and voice guidance, included unchanged as a Git submodule (`engine/`). Maps download from **CoMaps' map servers**, which turn OpenStreetMap into offline maps every week.

## Credits

Plenty Maps is made by D Plenty and would not exist without:

- **[CoMaps](https://www.comaps.app/)**: the map engine, and the servers your maps download from. If you like the maps, please [support CoMaps](https://www.comaps.app/donate/).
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

Plenty Maps is licensed under the [GNU General Public License v3.0 or later](LICENSE). The CoMaps engine in `engine/` keeps its own Apache 2.0 licence (see [NOTICE](NOTICE)).

## Building

See [docs/plenty/BUILDING.md](docs/plenty/BUILDING.md).
