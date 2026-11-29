<p align="center">
  <img src="docs/plenty/plenty-maps-icon.svg" width="128" height="128" alt="Plenty Maps icon">
</p>

<h1 align="center">Plenty Maps</h1>
<p align="center"><b>Plenty to explore.</b></p>
<p align="center">Free offline maps and navigation for Android. No account, no ads, no tracking.</p>

---

Plenty Maps is a modern, easy offline maps app. Download the area you need once, then search, get directions and navigate with no signal at all. Everything you save stays on your phone, and you decide exactly what to export, share or sync.

> **Status:** 0.2.0. Android only for now; an iPhone and iPad version comes later. Android Auto is in beta.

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
