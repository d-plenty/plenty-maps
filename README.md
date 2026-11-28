<p align="center">
  <img src="docs/plenty/plenty-maps-icon.svg" width="128" height="128" alt="Plenty Maps icon">
</p>

<h1 align="center">Plenty Maps</h1>
<p align="center"><b>Plenty to explore.</b></p>
<p align="center">Free offline maps and navigation for Android. No account, no ads, no tracking.</p>

---

Plenty Maps is a modern, easy offline maps app. Download the area you need once, then search, get directions and navigate with no signal at all. Everything you save stays on your phone, and you decide exactly what to export, share or sync.

> **Status:** Plenty Maps 0.1.0 is being built. Releases will appear on the [Releases page](https://github.com/d-plenty/plenty-maps/releases).

## Features

- **Works offline:** search, directions and turn-by-turn voice navigation for driving, walking and cycling.
- **A familiar layout:** a search bar with quick categories, a slide-up place card, and Explore, Saved and Menu at the bottom.
- **Navigation:** lane guidance, a short "then" hint for the next turn, speed limits, speed camera alerts, multiple stops, and "find fuel along the route". Android Auto too.
- **Saved:** big Home and Work buttons, colourful lists, and recorded tracks with stats.
- **Your data, your way:** see what's stored, export exactly what you pick (KML, KMZ, GPX, GeoJSON, CSV or a full backup), and import with a preview.
- **Share and sync:** share a place, list or track by QR code, and sync your phones and tablets over Wi-Fi. Encrypted, no account, no cloud.
- **Backups:** automatic backups to a folder you choose, including Nextcloud or WebDAV.
- **Fresh maps:** new map data about once a week, with updates on Wi-Fi if you like.
- **Your colours:** light and dark themes and accent colours.

What it can't do without a paid online service: live traffic, Street View, photos and reviews, and live public transport times.

## Install

Plenty Maps will be available from:

| | How |
|---|---|
| **F-Droid** | Add the [Plenty Maps repository](https://d-plenty.github.io/plenty-maps/), then search for Plenty Maps. |
| **Obtainium** | [Add Plenty Maps to Obtainium](https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/d-plenty/plenty-maps). |
| **APK** | Download it from [Releases](https://github.com/d-plenty/plenty-maps/releases/latest). |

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

## Licence

Plenty Maps is licensed under the [GNU General Public License v3.0 or later](LICENSE). The CoMaps engine in `engine/` keeps its own Apache 2.0 licence (see [NOTICE](NOTICE)).

## Building

See [docs/plenty/BUILDING.md](docs/plenty/BUILDING.md).
