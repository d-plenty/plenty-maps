#!/usr/bin/env python3
"""Apply the Plenty Maps map palette to the CoMaps MapCSS colour files.

Only colour *values* of existing @variables and drape colour keys are changed.
No rules, zoom levels or visibility are touched, so map data stays compatible.

Usage: python3 tools/plenty/apply_palette.py .   (run from the repo root on clean CoMaps styles)
"""
import re
import sys
from pathlib import Path


def mix(c1, c2, t):
    """Blend hex colour c1 toward c2 by fraction t."""
    a = [int(c1[i:i + 2], 16) for i in (1, 3, 5)]
    b = [int(c2[i:i + 2], 16) for i in (1, 3, 5)]
    return "#" + "".join(f"{round(x + (y - x) * t):02X}" for x, y in zip(a, b))


def zoom_family(base, name, bg, levels):
    """Low-zoom variants (_13, _12 ...) fade slightly toward the background."""
    out = {name: base}
    for i, z in enumerate(levels, 1):
        out[f"{name}_{z}"] = mix(base, bg, 0.08 * i)
    return out


# ---------------------------------------------------------------- LIGHT
# Base values first, then the "v3" block further down refines them (cool neutrals,
# coral highways, CoMaps green accents). The later block wins.
L_BG = "#F5F4F1"
LIGHT = {
    "background0": "#F5F4F1", "background1": "#F3F2EF",
    "border_country": "#80868B", "border_region": "#9AA0A6",
    "glacier": "#FFFFFF", "water": "#9CD3F5", "water_bad": "#A6D6F2",
    "wetland_tidal": "#B2DCEB", "wetland_tidal_saltmarsh": "#B7E0DA",
    "wetland_saltmarsh": "#BDE3D2", "wetland_marsh": "#BEE3D0",
    "wetland_fen": "#C4E5D2", "wetland_bog": "#C6E4CE", "wetland_reedbed": "#CBE6D6",
    "wetland_swamp": "#B7DEC8", "wetland_mangrove": "#B2DCC0",
    "beach": "#FAF0C8", "sand": "#F5EDD3", "barerock": "#E4E2DC", "scree": "#DEDCD6",
    "desert": "#F3ECD8",
    "protected_nature": "#3E8E4A",
    "general_area": "#EDEDEA", "pedestrian_area": "#FFFFFF", "railway_platform": "#E6E6E6",
    "university": "#ECE8F4", "hospital": "#FCE4E4", "industrial": "#EAEBEE",
    "construction_area": "#E8E8E8", "sport0": "#D8EED6", "sport1": "#CDE8CA",
    "sport2": "#C2E3BF", "playground": "#D9EFC8", "parking": "#ECEEF2",
    "military": "#E53935", "hazard": "#E53935", "prison": "#8A8A8A",
    "farmland": "#EEF1DC", "farmyard": "#EDE9D8",
    "aerodrome0": "#E6E9EF", "aerodrome1": "#E3E6EC", "aerodrome2": "#E0E3EA",
    "aerodrome3": "#DDE0E7", "aerodrome4": "#D8DCE3", "aerodrome5": "#D2D6DE",
    "fence": "#9E9E9E", "hedge": "#8DBF84", "cliff": "#9E8670",
    "building0": "#E8E9ED", "building1": "#E3E4E8",
    "building_border0": "#D4D6DB", "building_border1": "#CFD1D6", "historic_wall": "#BDBDBD",
    # Roads: highways yellow/amber, arterials pale yellow, the rest white
    "motorway0": "#F7C653", "motorway1": "#FCD76A",
    "trunk0": "#FADB7C", "trunk1": "#FDE39A",
    "primary0": "#FFEDB5", "primary1": "#FFF2C7", "primary2": "#FFF5D1",
    "secondary0": "#FFFFFF", "secondary1": "#FFFFFF",
    "tertiary": "#FFFFFF", "residential": "#FFFFFF", "unclassified": "#FFFFFF",
    "pedestrian": "#FAFAFA", "footway": "#FFFFFF",
    "cycleway": "#2E9E5B", "construction": "#C5C9D1",
    "track": "#A1887F", "path": "#9E8C7A", "path_expert": "#6D5D50", "bridleway": "#8D6E63",
    "motorway1_border": "#E2A93A", "trunk1_border": "#E5BD5C",
    "primary1_border": "#E6CF8E", "primary2_border": "#E8D49C",
    "secondary0_border": "#D7DADF", "secondary1_border": "#DADDE2",
    "minor_road_border": "#3C4043",
    "bridge_background": "#F4F3F0", "bridge_casing": "#C9CCD1",
    "bridge_minor_road_border": "#DADCE0",
    "motorway_tunnel": "#F9D98A", "motorway_tunnel_casing": "#9AA0A6",
    "trunk_tunnel": "#FBE5A8", "trunk_tunnel_casing": "#9AA0A6",
    "primary_tunnel": "#FFF3CF", "primary_tunnel_casing": "#9AA0A6",
    "secondary_tunnel": "#FFFFFF", "secondary_tunnel_casing": "#9AA0A6",
    "tertiary_tunnel": "#FFFFFF", "tertiary_tunnel_casing": "#9AA0A6",
    "residential_tunnel": "#FFFFFF", "residential_tunnel_casing": "#9AA0A6",
    "unclassified_tunnel": "#FFFFFF", "unclassified_tunnel_casing": "#9AA0A6",
    "railway_light": "#BDC1C6", "railway": "#9AA0A6", "railway_tourism": "#A1887F",
    "railway_dash": "#FFFFFF", "railway_tunnel": "#9AA0A6", "aerialway": "#5F6368",
    "powerline": "#B0B3B8", "tram": "#8D9196", "ferry": "#4FA3D9",
    # Labels
    "label_dark": "#202124", "label_medium": "#3C4043", "label_light": "#5F6368",
    "label_halo_medium": "#F5F4F1", "label_halo_light": "#FFFFFF",
    "park_label": "#137333", "halo_park_label": "#FFFFFF",
    "city_label": "#3C4043", "country_label": "#5F6368", "state_label": "#70757A",
    "district_label": "#70757A", "housenumber": "#80868B", "building_label": "#70757A",
    "poi_label": "#5F6368", "subway_label": "#3C4043",
    "shop_label": "#1A73E8", "industry_label": "#5F6368", "food_label": "#E8710A",
    "entertainment_label": "#129EAF", "culture_label": "#129EAF", "hotel_label": "#D01884",
    "sport_label": "#188038", "nature_label": "#188038",
    "water_label": "#3B7FB8", "water_light_label": "#4A90C2",
    "neutral_label": "#5F6368", "healthcare_label": "#D93025",
    "public_transport_label": "#1967D2", "emergency_label": "#C5221F",
    "shield_text": "#3C4043", "shield": "#FFFFFF", "shield_outline": "#9AA0A6",
}
for name, base, lv in [
    ("residential_garden", "#EEF2EA", [13, 12]), ("park", "#BFE6C0", [13, 12, 11, 10]),
    ("heath", "#CFE6C5", [13, 12, 11]), ("grass", "#C9E9C4", [13, 12, 11]),
    ("flowers", "#C2E5BE", [13, 12, 11, 10]), ("golf", "#B5E0B3", [13, 12]),
    ("allotments", "#D3E8C8", [13, 12]), ("scrubs", "#BBDDB5", [13, 12, 11]),
    ("woods", "#ADD6A8", [13, 12, 11, 10]),
]:
    LIGHT.update(zoom_family(base, name, L_BG, lv))

# ---- v3 look: cool neutrals, coral highways, slate labels, CoMaps green accents
L_BG = "#F1F2F0"
LIGHT.update({
    "background0": "#F1F2F0", "background1": "#EFF0EE",
    "border_country": "#7A8290", "border_region": "#A3AAB5",
    "water": "#A9CBE0", "water_bad": "#B2D0E2",
    "wetland_tidal": "#B8D4DE", "wetland_tidal_saltmarsh": "#BDD9D4", "wetland_saltmarsh": "#C2DCCF",
    "wetland_marsh": "#C3DCCE", "wetland_fen": "#C8DED1", "wetland_bog": "#C9DDCC",
    "wetland_reedbed": "#CEE0D5", "wetland_swamp": "#BED9C9", "wetland_mangrove": "#B9D7C2",
    "beach": "#F3EBD3", "sand": "#EEE8D8", "barerock": "#E1E1DD", "scree": "#DBDBD7", "desert": "#EDE8DA",
    "protected_nature": "#3F7A55",
    "general_area": "#EAEBE8", "railway_platform": "#E3E4E6", "university": "#E9E7F3",
    "hospital": "#F6E3E6", "industrial": "#E7E8EB", "construction_area": "#E6E6E6",
    "sport0": "#D9E7D6", "sport1": "#D0E2CD", "sport2": "#C6DDC3", "playground": "#DCE8CF",
    "parking": "#E9EBEF", "farmland": "#ECEEDF", "farmyard": "#EBE8DD",
    "building0": "#E4E5E8", "building1": "#DFE0E4", "building_border0": "#CFD2D8", "building_border1": "#CACDD3",
    "motorway0": "#EFA486", "motorway1": "#F4B59A", "trunk0": "#F4C0A8", "trunk1": "#F7CDB9",
    "primary0": "#FBE3D6", "primary1": "#FDEBE1", "primary2": "#FFF1E9",
    "cycleway": "#2F855A",
    "motorway1_border": "#DA8C6C", "trunk1_border": "#E0A58A",
    "primary1_border": "#E8C3B0", "primary2_border": "#EBCBBB",
    "secondary0_border": "#D3D6DC", "secondary1_border": "#D6D9DF",
    "minor_road_border": "#2E3440",
    "motorway_tunnel": "#F6C7B3", "trunk_tunnel": "#F9D9CA", "primary_tunnel": "#FDEEE6",
    "ferry": "#5B8DB8",
    "label_dark": "#1E232B", "label_medium": "#343A45", "label_light": "#5A6270",
    "label_halo_medium": "#F1F2F0",
    "park_label": "#2F6B47", "city_label": "#343A45", "country_label": "#5A6270", "state_label": "#6B7280",
    "district_label": "#6B7280", "housenumber": "#7B8390", "building_label": "#6B7280",
    "poi_label": "#5A6270", "subway_label": "#343A45",
    "shop_label": "#6C5CE7", "industry_label": "#5A6270", "food_label": "#C9562C",
    "entertainment_label": "#0E8A7E", "culture_label": "#0E8A7E", "hotel_label": "#A8418F",
    "sport_label": "#2F855A", "nature_label": "#2F855A",
    "water_label": "#3D6E95", "water_light_label": "#4F80A6",
    "neutral_label": "#5A6270", "healthcare_label": "#C8374F",
    "public_transport_label": "#3B62A8", "emergency_label": "#B42335",
    "shield_text": "#343A45", "shield_outline": "#A3AAB5",
})
for name, base, lv in [
    ("residential_garden", "#EBEEE8", [13, 12]), ("park", "#CFE3CC", [13, 12, 11, 10]),
    ("heath", "#D6E3CE", [13, 12, 11]), ("grass", "#D2E4CC", [13, 12, 11]),
    ("flowers", "#CBE1C7", [13, 12, 11, 10]), ("golf", "#C2DCC0", [13, 12]),
    ("allotments", "#D8E4CF", [13, 12]), ("scrubs", "#C5DAC0", [13, 12, 11]),
    ("woods", "#BBD6B9", [13, 12, 11, 10]),
]:
    LIGHT.update(zoom_family(base, name, L_BG, lv))

# Navigation (vehicle) style uses its own variable names
LIGHT_VEHICLE = dict(LIGHT)
LIGHT_VEHICLE.update({
    "background": "#EEEFED",
    "trunk0": "#EFA486", "trunk1": "#F2AE92",  # vehicle style draws motorways with trunk vars
    "primary0": "#F7CDB9", "primary1": "#FBE3D6", "primary2": "#FBE3D6",
    "casing_road": "#D3D6DC", "bridge_casing": "#A3AAB5",
    "river": "#8FBAD6", "wetland": "#C8DED1",
    "forest": "#C3DAC0", "park": "#CFE3CC", "natpark": "#CFE3CC", "sport": "#D0E2CD",
    "green0": "#CBE1C7", "green1": "#CBE1C7", "green2": "#CBE1C7", "green3": "#CBE1C7",
    "green4": "#CBE1C7", "green5": "#CBE1C7", "green6": "#3F7A55",
    "unversity": "#E9E7F3", "parking_l": "#E4E7EB",
    "building_border0": "#DFE0E4",
    "city_label_light": "#5A6270", "city_halo": "#FFFFFF", "city_halo_light": "#FFFFFF",
    "shield_text_halo": "#000000",
})

# Outdoors overrides: darker road borders so roads read against terrain
LIGHT_OUTDOORS = {
    "cycleway": "#276B49", "pedestrian": "#FFFFFF", "footway": "#FFFFFF",
    "construction": "#B4B8C0", "railway": "#7A8290", "railway_dark": "#5A6270",
    "railway_dash": "#FFFFFF",
    "motorway1_border": "#B8694A", "trunk1_border": "#BF806A",
    "primary1_border": "#C29C8A", "primary2_border": "#BC9787",
    "secondary0_border": "#A3AAB5", "secondary1_border": "#A3AAB5",
}

# ---------------------------------------------------------------- DARK
D_BG = "#1D2026"
DARK = {
    "background0": "#1D2026", "background1": "#1D2026",
    "border_country": "#80868B", "border_region": "#5F6368",
    "glacier": "#2F3338", "water": "#17304A", "water_bad": "#1A3149",
    "wetland_tidal": "#1C3440", "wetland_tidal_saltmarsh": "#1E3538",
    "wetland_saltmarsh": "#1F3534", "wetland_marsh": "#1F3533", "wetland_fen": "#213533",
    "wetland_bog": "#213431", "wetland_reedbed": "#233635", "wetland_swamp": "#1E3330",
    "wetland_mangrove": "#1E332E",
    "beach": "#2E2C25", "sand": "#2B2A25", "barerock": "#2A2C30", "scree": "#282A2E",
    "desert": "#2A2822", "protected_nature": "#3E7A4E",
    "general_area": "#22252B", "pedestrian_area": "#2C3038", "railway_platform": "#2A2D33",
    "university": "#262532", "hospital": "#33252A", "industrial": "#23262C",
    "construction_area": "#24272C", "sport0": "#22302A", "sport1": "#203029",
    "sport2": "#1F3228", "playground": "#24332A", "parking": "#262A31",
    "military": "#B71C1C", "hazard": "#B71C1C", "prison": "#6E6E6E",
    "farmland": "#22271F", "farmyard": "#29271F",
    "aerodrome0": "#262B33", "aerodrome1": "#262B33", "aerodrome2": "#252A32",
    "aerodrome3": "#252A32", "aerodrome4": "#242931", "aerodrome5": "#232830",
    "fence": "#4A4F57", "hedge": "#2C4A33", "cliff": "#5E5045",
    "building0": "#2A2E35", "building1": "#2C3037",
    "building_border0": "#353A42", "building_border1": "#373C44", "historic_wall": "#3E434B",
    "motorway0": "#8A6E3A", "motorway1": "#9C7C41",
    "trunk0": "#7E6A45", "trunk1": "#8A7550",
    "primary0": "#5D5B57", "primary1": "#66635E", "primary2": "#6B6862",
    "secondary0": "#4B5058", "secondary1": "#4E535B",
    "tertiary": "#464B53", "residential": "#40454D", "unclassified": "#40454D",
    "pedestrian": "#3D424A", "footway": "#565B63",
    "cycleway": "#3E9A64", "construction": "#4A4F57",
    "track": "#6D5E4E", "path": "#8C7660", "path_expert": "#6B5A4A", "bridleway": "#5E5045",
    "motorway1_border": "#5C4A2A", "trunk1_border": "#554833",
    "primary1_border": "#4A4741", "primary2_border": "#4A4741",
    "secondary0_border": "#3A3F47", "secondary1_border": "#3A3F47",
    "minor_road_border": "#9AA0A6",
    "bridge_background": "#23272E", "bridge_casing": "#4A4F57",
    "bridge_minor_road_border": "#3A3F47",
    "motorway_tunnel": "#4A3D24", "motorway_tunnel_casing": "#000000",
    "trunk_tunnel": "#45392A", "trunk_tunnel_casing": "#000000",
    "primary_tunnel": "#3A3936", "primary_tunnel_casing": "#000000",
    "secondary_tunnel": "#33373E", "secondary_tunnel_casing": "#000000",
    "tertiary_tunnel": "#2E3238", "tertiary_tunnel_casing": "#000000",
    "residential_tunnel": "#2E3238", "residential_tunnel_casing": "#000000",
    "unclassified_tunnel": "#2E3238", "unclassified_tunnel_casing": "#000000",
    "railway_light": "#4A4F57", "railway": "#5A5F67", "railway_tourism": "#5E5045",
    "railway_dash": "#1D2026", "railway_tunnel": "#3A3F47", "aerialway": "#6B7078",
    "powerline": "#3E434B", "tram": "#5A5F67", "ferry": "#3B6E99",
    "label_dark": "#E8EAED", "label_medium": "#C4C7CC", "label_light": "#9AA0A6",
    "label_halo_medium": "#1D2026", "label_halo_light": "#15181D",
    "park_label": "#81C995", "halo_park_label": "#15181D",
    "city_label": "#C4C7CC", "country_label": "#9AA0A6", "state_label": "#8E939A",
    "district_label": "#9AA0A6", "housenumber": "#80868B", "building_label": "#80868B",
    "poi_label": "#9AA0A6", "subway_label": "#C4C7CC",
    "shop_label": "#8AB4F8", "industry_label": "#9AA0A6", "food_label": "#FCAD70",
    "entertainment_label": "#78D9EC", "culture_label": "#78D9EC", "hotel_label": "#F7A1C4",
    "sport_label": "#81C995", "nature_label": "#81C995",
    "water_label": "#7FB5E0", "water_light_label": "#7FB5E0",
    "neutral_label": "#9AA0A6", "healthcare_label": "#F28B82",
    "public_transport_label": "#8AB4F8", "emergency_label": "#F28B82",
    "shield_text": "#E8EAED", "shield_text_halo": "#000000",
    "shield": "#3C4043", "shield_outline": "#9AA0A6",
}
for name, base, lv in [
    ("residential_garden", "#1F2329", [13, 12]), ("park", "#1E3328", [13, 12, 11, 10]),
    ("heath", "#22322A", [13, 12, 11]), ("grass", "#203228", [13, 12, 11]),
    ("flowers", "#1F3127", [13, 12, 11, 10]), ("golf", "#1E3326", [13, 12]),
    ("allotments", "#23322A", [13, 12]), ("scrubs", "#1C3025", [13, 12, 11]),
    ("woods", "#1B3024", [13, 12, 11, 10]),
]:
    DARK.update(zoom_family(base, name, D_BG, lv))

# ---- v2 "Plenty" dark: graphite, muted coral highways
D_BG = "#16181D"
DARK.update({
    "background0": "#16181D", "background1": "#16181D",
    "border_country": "#7A8290", "border_region": "#4B525E",
    "glacier": "#2A2E35", "water": "#1B2B3D", "water_bad": "#1E2D3E",
    "general_area": "#1C1F25", "pedestrian_area": "#262A31", "railway_platform": "#24272D",
    "university": "#211F2D", "hospital": "#2D2026", "industrial": "#1E2126",
    "parking": "#21242A", "building0": "#252830", "building1": "#272A32",
    "building_border0": "#30343D", "building_border1": "#32363F",
    "motorway0": "#7A4E3E", "motorway1": "#8A5A47", "trunk0": "#6E4E42", "trunk1": "#7A584B",
    "primary0": "#4D4744", "primary1": "#55504C", "primary2": "#5A5450",
    "secondary0": "#41454E", "secondary1": "#444851", "tertiary": "#3D414A",
    "residential": "#383C45", "unclassified": "#383C45", "pedestrian": "#353942", "footway": "#4D525C",
    "motorway1_border": "#4F3329", "trunk1_border": "#4A372F",
    "motorway_tunnel": "#432C24", "trunk_tunnel": "#3E2E28",
    "label_dark": "#E5E8EE", "label_medium": "#C2C7D0", "label_light": "#949BA6",
    "label_halo_medium": "#16181D", "label_halo_light": "#101216",
    "park_label": "#8CC9A2", "halo_park_label": "#101216",
    "shop_label": "#B3A8FF", "food_label": "#F4A582", "entertainment_label": "#6FD3C6",
    "culture_label": "#6FD3C6", "hotel_label": "#E9A0D6", "sport_label": "#8CC9A2",
    "nature_label": "#8CC9A2", "water_label": "#86AFD3", "water_light_label": "#86AFD3",
    "healthcare_label": "#F2909F", "public_transport_label": "#9DB7E8", "emergency_label": "#F2909F",
    "shield": "#30343D",
})
for name, base, lv in [
    ("residential_garden", "#1A1D22", [13, 12]), ("park", "#1C2A22", [13, 12, 11, 10]),
    ("heath", "#1F2A23", [13, 12, 11]), ("grass", "#1D2A22", [13, 12, 11]),
    ("flowers", "#1C2921", [13, 12, 11, 10]), ("golf", "#1B2B21", [13, 12]),
    ("allotments", "#202A23", [13, 12]), ("scrubs", "#1A2820", [13, 12, 11]),
    ("woods", "#19291F", [13, 12, 11, 10]),
]:
    DARK.update(zoom_family(base, name, D_BG, lv))

DARK_VEHICLE = dict(DARK)
DARK_VEHICLE.update({
    "background": "#131519",
    "trunk0": "#7A4E3E", "trunk1": "#8A5A47",
    "primary0": "#5A5450", "primary1": "#5A5450", "primary2": "#5A5450",
    "secondary0": "#4B5058", "residential": "#40454D", "unclassified": "#3C4148",
    "pedestrian": "#4A4F57", "footway": "#3D424A",
    "casing_road": "#111317", "bridge_background": "#202329", "bridge_casing": "#111317",
    "river": "#1B3A57", "wetland": "#1C3034",
    "forest": "#1B2E23", "sport": "#1E3026",
    "green0": "#1E3127", "green1": "#1E3127", "green2": "#1E3127", "green3": "#1E3127",
    "green4": "#1E3127", "green5": "#1E3127", "green6": "#2F5A3A",
    "parking_l": "#2A2E35", "building_border0": "#30343B",
    "label_dark": "#C4C7CC", "label_medium": "#B0B4BA", "label_light": "#80868B",
    "water_label": "#5E95C4", "water_light_label": "#5E95C4",
})

DARK_OUTDOORS = {
    "railway_dark": "#4A4F57", "tertiary": "#5A5F67", "residential": "#555A62",
    "motorway1_border": "#A06A55", "trunk1_border": "#94705F",
    "primary1_border": "#857A73", "primary2_border": "#857A73",
    "secondary0_border": "#7A7F87", "secondary1_border": "#7A7F87",
    "minor_road_border": "#000000",
}

# ---------------------------------------------------------------- DRAPE (route line, selection, arrow)
DRAPE_LIGHT = {
    "Selection": "#37653F", "Route": "#2F8F4E", "RouteOutline": "#1E5B32",
    "RoutePedestrian": "#37653F", "RouteBicycle": "#3B62A8",
    "RouteFirstSegmentArrowsMaskBicycle": "#3B62A8", "RouteArrowsMaskBicycle": "#3B62A8",
    "RouteFirstSegmentArrowsMaskCar": "#123A1E", "RouteArrowsMaskCar": "#123A1E",
    "Arrow3D": "#2F8F4E", "DefaultTrackColor": "#37653F",
    "SearchmarkDefault": "#37653F", "RatingNone": "#37653F",
}
DRAPE_DARK = dict(DRAPE_LIGHT, **{
    "Selection": "#9ED39A", "Route": "#6CC27A", "RouteOutline": "#2F8F4E",
    "RoutePedestrian": "#9ED39A", "RouteBicycle": "#9DB7E8",
    "RouteFirstSegmentArrowsMaskBicycle": "#9DB7E8", "RouteArrowsMaskBicycle": "#9DB7E8",
    "Arrow3D": "#7CBC7B", "DefaultTrackColor": "#9ED39A",
    "SearchmarkDefault": "#7CBC7B", "RatingNone": "#7CBC7B",
})

VAR_RE = re.compile(r"^(\s*@([A-Za-z0-9_]+)\s*:\s*)(#[0-9A-Fa-f]{3,8})(\s*;.*)$")
DRAPE_RE = re.compile(r"^(\s*([A-Za-z0-9]+)-color\s*:\s*)(#[0-9A-Fa-f]{3,8})(\s*;.*)$")


def apply(path, palette, regex):
    lines = path.read_text().splitlines(keepends=True)
    changed, seen = 0, set()
    for i, line in enumerate(lines):
        m = regex.match(line.rstrip("\n"))
        if not m:
            continue
        name = m.group(2)
        seen.add(name)
        if name in palette and m.group(3).upper() != palette[name].upper():
            lines[i] = f"{m.group(1)}{palette[name]}{m.group(4)}\n"
            changed += 1
    path.write_text("".join(lines))
    return changed, seen


def main(repo):
    s = Path(repo) / "data" / "styles"
    jobs = [
        (s / "default/light/colors.mapcss", LIGHT, VAR_RE),
        (s / "default/dark/colors.mapcss", DARK, VAR_RE),
        (s / "vehicle/light/colors.mapcss", LIGHT_VEHICLE, VAR_RE),
        (s / "vehicle/dark/colors.mapcss", DARK_VEHICLE, VAR_RE),
        (s / "outdoors/light/colors.mapcss", LIGHT_OUTDOORS, VAR_RE),
        (s / "outdoors/dark/colors.mapcss", DARK_OUTDOORS, VAR_RE),
        (s / "default/light/drape_colors.mapcss", DRAPE_LIGHT, DRAPE_RE),
        (s / "default/dark/drape_colors.mapcss", DRAPE_DARK, DRAPE_RE),
        (s / "vehicle/light/drape_colors.mapcss", DRAPE_LIGHT, DRAPE_RE),
        (s / "vehicle/dark/drape_colors.mapcss", DRAPE_DARK, DRAPE_RE),
    ]
    for path, pal, rx in jobs:
        n, _ = apply(path, pal, rx)
        print(f"{path.relative_to(s)}: {n} values changed")


if __name__ == "__main__":
    main(sys.argv[1] if len(sys.argv) > 1 else ".")
