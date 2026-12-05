#!/usr/bin/env python3
"""
Screenshot check for Plenty Maps, run by the "screens" workflow on an Android emulator.

Since 0.4.0 Plenty Maps is CoMaps' own app with Plenty's changes, so this goes through it like a person:
starts it, gets through first start (world map download), then opens the map, Search, Saved, Menu and every
Settings page, taking a screenshot of each, and taps every button on the map screen to see what it does.
Any crash is caught with its stack trace. Everything goes in <out>/report.md.

Usage: screens.py <apk> <out dir>

PLENTY_SCREEN_VARIANT picks the screen it checks on: normal (the default), large-text (text 1.5x), small-phone
(720x1280), tablet (1600x2560) or sideways (turned). Problems found are listed at the top of the report.
"""
import os
import re
import subprocess
import sys
import time
import xml.etree.ElementTree as ET

PKG = "org.plentysoftware.maps"
ACT = PKG + "/app.organicmaps.SplashActivity"

# Never tapped by the button check: they'd wipe the test data, or are the system's own buttons.
SKIP = re.compile(r"delete|clear|erase|reset|remove|forget|sign out|log out|cancel all|unpair|stop sharing", re.I)

TOWNSVILLE = (146.8169, -19.2590)

VARIANT = os.environ.get("PLENTY_SCREEN_VARIANT", "normal").strip() or "normal"
W, H = 1080, 2400
PROBLEMS = []


def sh(*args, check=False, timeout=60):
    try:
        r = subprocess.run(args, capture_output=True, text=True, timeout=timeout)
    except subprocess.TimeoutExpired:
        return ""
    if check and r.returncode != 0:
        print("FAILED:", " ".join(args), r.stderr, file=sys.stderr)
    return r.stdout


def adb(*args, timeout=60):
    return sh("adb", *args, timeout=timeout)


def shell(cmd, timeout=60):
    return adb("shell", cmd, timeout=timeout)


def start():
    """Opens Plenty Maps from the launcher, or brings it back to the front."""
    adb("shell", "am", "start", "-n", ACT)
    time.sleep(1)
    clear_dialogs("start")


def to_map():
    """Back to the map itself: Back out of whatever is open on top of it (settings, lists, a place)."""
    for tries in range(12):
        pkg, act = top_package()
        if pkg == PKG and act.endswith("MwmActivity"):
            r = dump()
            if any(n.get("resource-id", "").endswith("btn_search_card") for n in nodes(r)):
                # a place card still open covers the bar along the bottom (Menu, Saved): Back closes it
                if any(label(n) == "Start from here" for n in nodes(r)):
                    shell("input keyevent KEYCODE_BACK")
                    time.sleep(1.2)
                    continue
                return
        if tries in (4, 8):
            # Back didn't get there (Android brings back the task that was last open, Settings say): start afresh
            STACKS.append(shell("dumpsys activity activities | grep -E 'Hist #|topResumedActivity' | head -12"))
            shell(f"am force-stop {PKG}")
            start()
            time.sleep(8)
            continue
        if pkg != PKG:
            start()
            continue
        shell("input keyevent KEYCODE_BACK")
        time.sleep(1.2)
    PROBLEMS.append("Couldn't get back to the map (see the activity stacks)")
    start()


STACKS = []


def screen_size():
    """The screen as it is now (wm size's override, turned for sideways)."""
    global W, H
    out = shell("wm size")
    m = re.findall(r"(\d+)x(\d+)", out)
    if m:
        w, h = (int(v) for v in m[-1])
        rot = shell("dumpsys input | grep -m1 -i 'SurfaceOrientation'")
        turned = bool(re.search(r"Orientation:\s*[13]", rot))
        W, H = (h, w) if turned and h > w else (w, h)
    return W, H


def swipe(x1, y1, x2, y2, ms=500):
    """A swipe in fractions of the screen (so it fits any size)."""
    shell(f"input swipe {int(W * x1)} {int(H * y1)} {int(W * x2)} {int(H * y2)} {ms}")


def set_variant():
    """The screen this run checks on (PLENTY_SCREEN_VARIANT)."""
    shell("wm size reset; wm density reset; settings put system font_scale 1.0")
    shell("settings put system accelerometer_rotation 0; cmd window user-rotation lock 0")
    if VARIANT == "large-text":
        shell("settings put system font_scale 1.5")
    elif VARIANT == "small-phone":
        shell("wm size 720x1280; wm density 320")
    elif VARIANT == "tablet":
        shell("wm size 1600x2560; wm density 320")
    elif VARIANT == "sideways":
        # turning the screen; if the emulator won't turn, a wider-than-tall screen instead
        shell("cmd window user-rotation lock 1")
        time.sleep(2)
        w, h = screen_size()
        if h > w:
            shell("cmd window user-rotation lock 0; wm size 2400x1080; wm density 420")
    time.sleep(3)
    shell("input keyevent KEYCODE_HOME")
    time.sleep(2)
    clear_dialogs("screen change")
    return screen_size()


def type_text(words):
    shell("input text " + words.replace(" ", "%s"))
    time.sleep(3)


def shot(path):
    clear_dialogs(os.path.basename(path))
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "wb") as f:
        f.write(subprocess.run(["adb", "exec-out", "screencap", "-p"], capture_output=True, timeout=60).stdout)
    sh("optipng", "-quiet", "-o1", path, timeout=120)


def dump():
    """The screen's accessibility tree, as a list of nodes."""
    for _ in range(4):
        # The old file goes first: when the dump fails (the map still moving), cat used to read the screen before
        out = shell("rm -f /sdcard/ui.xml; uiautomator dump /sdcard/ui.xml >/dev/null 2>&1; cat /sdcard/ui.xml 2>/dev/null", timeout=40)
        if out.strip().startswith("<?xml"):
            try:
                return ET.fromstring(out[out.index("<hierarchy"):])
            except (ET.ParseError, ValueError):
                pass
        time.sleep(1)
    return None


def nodes(root):
    return [] if root is None else list(root.iter("node"))


def bounds(n):
    m = re.findall(r"\d+", n.get("bounds", ""))
    return tuple(int(x) for x in m) if len(m) == 4 else None


def label(n):
    """What a person would call this button: its own text, or the text inside it."""
    own = (n.get("text") or n.get("content-desc") or "").strip()
    if own:
        return own
    for c in n.iter("node"):
        t = (c.get("text") or c.get("content-desc") or "").strip()
        if t:
            return t
    return ""


def signature(root):
    """Everything visible, so two screens can be compared."""
    parts = []
    for n in nodes(root):
        if n.get("package") not in (PKG, None):
            continue
        t = (n.get("text") or n.get("content-desc") or "").strip()
        on = n.get("checked") == "true" or n.get("selected") == "true"
        if t or on or n.get("checkable") == "true":
            parts.append(t + ("✓" if on else "○" if n.get("checkable") == "true" else ""))
    return parts


# Settings pages whose rows are opened one by one (each row's screen or dialog is photographed).
DEEP_PAGES = ["Navigation", "Map look", "Offline maps and storage", "Map privacy", "Map engine", "Your data", "About"]

# CoMaps' own screens that Plenty has replaced with its own pages: landing on one from Settings means a row still
# opens the old look.
OLD_SCREENS = ("app.organicmaps.settings.SettingsActivity",)


def old_look(where):
    _, act = top_package()
    if any(act == o or act.endswith(o.replace("app.organicmaps", "")) for o in OLD_SCREENS):
        PROBLEMS.append(f"Still CoMaps' old settings screen: {where}")
        return True
    return False


def top_package():
    out = shell("dumpsys window | grep -E 'mCurrentFocus|mFocusedApp' | head -2")
    m = re.search(r"([a-zA-Z0-9_.]+)/([a-zA-Z0-9_.$]+)", out)
    return (m.group(1), m.group(2)) if m else ("?", "?")


def tap(n):
    b = bounds(n)
    if not b:
        return False
    x, y = (b[0] + b[2]) // 2, (b[1] + b[3]) // 2
    shell(f"input tap {x} {y}")
    return True


def find(root, text):
    text = text.lower()
    best = None
    for n in nodes(root):
        t = (n.get("text") or n.get("content-desc") or "").lower()
        if t == text:
            return n
        if best is None and text in t:
            best = n
    return best


def tap_exact(text, wait=1.5):
    """Taps the button called exactly this (not one that merely has the words in it, like "About Dark map")."""
    r = dump()
    n = next((x for x in nodes(r) if x.get("clickable") == "true" and label(x).strip().lower() == text.lower()), None)
    if n is None:
        return False
    tap(n)
    time.sleep(wait)
    return True


def tap_text(text, wait=1.5):
    r = dump()
    # a button that says it (or holds words that do), before any other words that happen to match
    n = next((x for x in nodes(r) if x.get("clickable") == "true" and text.lower() in label(x).lower()), None) or find(r, text)
    if n is None:
        return False
    tap(n)
    time.sleep(wait)
    return True


ANRS = []


def clear_dialogs(where=""):
    """Close "… isn't responding" boxes from the emulator (it's slow), noting any that are Plenty Maps'."""
    for _ in range(3):
        r = dump()
        n = find(r, "isn't responding")
        if n is None:
            return
        title = (n.get("text") or "").strip()
        if "Plenty" in title:
            ANRS.append(f"{where}: {title}")
        w = find(r, "Wait") or find(r, "Close app")
        if w is None:
            shell("input keyevent KEYCODE_BACK")
        else:
            tap(w)
        time.sleep(2)


def crashes():
    return adb("logcat", "-b", "crash", "-d")


def name_of(route):
    return route.replace("/", "-")


def main():
    apk, out = sys.argv[1], sys.argv[2]
    # No animations on the test phone: Android can't read the screen while something's moving, which made buttons
    # that were plainly there (Directions on the place card) look missing
    for k in ("window_animation_scale", "transition_animation_scale", "animator_duration_scale"):
        shell(f"settings put global {k} 0")
    os.makedirs(out, exist_ok=True)
    report = []

    def say(line=""):
        print(line)
        report.append(line)

    def note_crash(where):
        c = crashes()
        if c.strip() and PKG not in c:
            # another process's (uiautomator's own, say): not Plenty Maps'
            adb("logcat", "-b", "crash", "-c")
            return False
        if c.strip():
            PROBLEMS.append(f"CRASH: {where}")
            say(f"### CRASH: {where}")
            say("```")
            say(c.strip()[-8000:])
            say("```")
            adb("logcat", "-b", "crash", "-c")
            shot(f"{out}/crash-{len(report)}.png")
            return True
        return False

    adb("wait-for-device")
    for _ in range(60):
        if shell("getprop sys.boot_completed").strip() == "1":
            break
        time.sleep(5)
    shell("settings put global hide_error_dialogs 1")
    time.sleep(60)
    clear_dialogs("boot")
    set_variant()
    adb("install", "-r", "-g", apk, timeout=300)
    for p in ["ACCESS_FINE_LOCATION", "ACCESS_COARSE_LOCATION", "POST_NOTIFICATIONS"]:
        shell(f"pm grant {PKG} android.permission.{p}")
    adb("emu", "geo", "fix", str(TOWNSVILLE[0]), str(TOWNSVILLE[1]))
    adb("logcat", "-b", "crash", "-c")
    adb("logcat", "-c")

    say("# Plenty Maps screen check")
    say()
    say(f"- device: {shell('getprop ro.product.model').strip()}, Android {shell('getprop ro.build.version.release').strip()}")
    say(f"- app: {shell(f'dumpsys package {PKG} | grep versionName').strip()}")
    say(f"- screen: {VARIANT}, {W}x{H}")
    say()

    # ---- First start ----
    say("## First start")
    start()
    time.sleep(15)
    shot(f"{out}/01-first-start.png")
    note_crash("first start")
    for k in range(8):
        r = dump()
        hit = None
        clickable = [n for n in nodes(r) if n.get("clickable") == "true" and n.get("package") == PKG or
                     n.get("clickable") == "true" and n.get("package", "").startswith("com.android.permissioncontroller")]
        for word in ["Download", "Not now", "Accept", "Agree", "Continue", "Allow", "OK", "Got it", "Next", "Done", "Start"]:
            # the button that says just that first, then one that starts with it; never a tick box
            plain = [x for x in clickable if not x.get("class", "").endswith("CheckBox") and x.get("checkable") != "true"]
            n = next((x for x in plain if label(x).lower() == word.lower()), None) or \
                next((x for x in plain if label(x).lower().startswith(word.lower())), None) or \
                next((x for x in plain if word.lower() in label(x).lower()), None)
            if n is not None:
                hit = (word, n)
                break
        if hit is None:
            break
        say(f"- tapped “{label(hit[1]) or hit[0]}”")
        tap(hit[1])
        time.sleep(4)
        shot(f"{out}/02-first-start-{k + 1}.png")
        note_crash(f"first start, after “{hit[0]}”")
    say("Waiting for the world map…")
    for _ in range(60):
        files = shell(f"ls -R /sdcard/Android/data/{PKG}/files 2>/dev/null")
        if "World.mwm" in files:
            break
        time.sleep(5)
    time.sleep(10)
    start()
    time.sleep(5)
    shot(f"{out}/03-map.png")
    note_crash("map")
    say()

    # ---- The main places ----
    say("## Screens")
    for name, text in [("search", "Search Plenty Maps"), ("saved", "Saved"), ("menu", "Menu")]:
        start()
        time.sleep(2)
        ok = tap_text(text, wait=3)
        shot(f"{out}/1-{name}.png")
        say(f"- {name}: " + ("opened" if ok else "**button not found**"))
        if not ok:
            PROBLEMS.append(f"No {name} button on the map")
        note_crash(name)
        # the keyboard, then the screen itself
        shell("input keyevent KEYCODE_BACK")
        time.sleep(1)
        shell("input keyevent KEYCODE_BACK")
        time.sleep(1)
    # Settings and each of its pages
    start()
    time.sleep(2)
    if tap_text("Menu", wait=2) and tap_text("Settings", wait=3):
        shot(f"{out}/2-settings.png")
        note_crash("settings")
        r = dump()
        pages = [label(n) for n in nodes(r) if n.get("package") == PKG and n.get("clickable") == "true" and label(n)]
        say(f"- settings: {len(pages)} rows")
        for k, page in enumerate(pages[:20]):
            if SKIP.search(page) or page.lower() in ("back", "navigate up", "search"):
                continue
            if tap_text(page, wait=2):
                shot(f"{out}/2-settings-{k + 1:02d}.png")
                say(f"  - {page}")
                if note_crash(f"settings › {page}"):
                    start()
                    tap_text("Menu", wait=2)
                    tap_text("Settings", wait=3)
                    continue
                shell("input keyevent KEYCODE_BACK")
                time.sleep(1.5)
        # the rest of Settings, further down
        done = set(pages)
        for turn in range(3):
            swipe(0.5, 0.75, 0.5, 0.3)
            time.sleep(1.5)
            shot(f"{out}/2-settings-more-{turn + 1}.png")
            r = dump()
            more = [label(n) for n in nodes(r) if n.get("package") == PKG and n.get("clickable") == "true" and label(n)]
            for page in more:
                if page in done or SKIP.search(page) or page.lower() in ("back", "navigate up", "search", "search settings"):
                    continue
                done.add(page)
                if tap_text(page, wait=2):
                    safe = re.sub(r"[^a-z0-9]+", "-", page.lower())[:30]
                    shot(f"{out}/2-settings-{safe}.png")
                    say(f"  - {page}")
                    if note_crash(f"settings › {page}"):
                        break
                    shell("input keyevent KEYCODE_BACK")
                    time.sleep(1.5)
    else:
        say("- settings: **couldn't open**")
    say()

    # ---- Inside each Settings page: every row that opens something, and whether it's still CoMaps' old look ----
    say("## Inside Settings pages")

    def open_settings_page(page):
        to_map()
        if not (tap_text("Menu", wait=2) and tap_text("Settings", wait=3)):
            return False
        for _ in range(24):
            if tap_exact(page, wait=2):
                return True
            before = signature(dump())
            swipe(0.5, 0.75, 0.5, 0.35)
            time.sleep(1)
            if signature(dump()) == before:
                return False  # the bottom of Settings
        return False

    for page in DEEP_PAGES:
        if not open_settings_page(page):
            say(f"- {page}: **not found**")
            PROBLEMS.append(f"Settings page not found: {page}")
            continue
        slug = re.sub(r"[^a-z0-9]+", "-", page.lower())[:24]
        shot(f"{out}/6-{slug}.png")
        say(f"- {page}")
        old_look(page)
        done, k = set(), 0
        for turn in range(6):
            r = dump()
            # rows that open something (not switches: flipping them would change the test phone's settings)
            rows = [label(n) for n in nodes(r) if n.get("package") == PKG and n.get("clickable") == "true" and label(n)
                    and not any(c.get("checkable") == "true" for c in n.iter())]
            fresh = [x for x in dict.fromkeys(rows) if x not in done]
            for row in fresh:
                done.add(row)
                if SKIP.search(row) or row.lower() in ("back", "navigate up", "search", "search settings") or row == page:
                    continue
                if row.startswith("About ") and page != "About":
                    continue  # a row's ⓘ: the shared info card, the same in every app
                still = signature(dump())
                if not tap_exact(row, wait=2):
                    continue
                k += 1
                opened = signature(dump()) != still
                pkg, act = top_package()
                shot(f"{out}/6-{slug}-{k:02d}.png")
                say(f"  - {row}" + ("" if pkg == PKG else f" (opens {pkg})"))
                if note_crash(f"settings › {page} › {row}"):
                    break
                old_look(f"{page} › {row}")
                if not opened and top_package()[0] == PKG:
                    continue  # only a short message: still on the page, so no Back (that would leave it)
                # a dialog closes with Back; a page or another app goes back the same way
                shell("input keyevent KEYCODE_BACK")
                time.sleep(1.5)
                if top_package()[0] != PKG:
                    shell("input keyevent KEYCODE_BACK")
                    time.sleep(1.5)
                if top_package()[1].split(".")[-1] != "MapsSettingsActivity":
                    # something closed the page: open it again where it was
                    if not open_settings_page(page):
                        break
            before = signature(dump())
            swipe(0.5, 0.7, 0.5, 0.4)
            time.sleep(1)
            if signature(dump()) == before:
                break  # the bottom of the page
    say()

    # ---- A place, directions, maps to download, layers (light, then dark) ----
    for mode in ("light", "dark"):
        say(f"## More screens ({mode})")
        shell("cmd uimode night " + ("yes" if mode == "dark" else "no"))
        time.sleep(10)  # Plenty Maps notices within a few seconds and redraws
        to_map()
        time.sleep(2)
        tag = "4" if mode == "light" else "5"
        if mode == "dark":
            shot(f"{out}/{tag}-map.png")
            for name, text in [("saved", "Saved"), ("menu", "Menu")]:
                to_map()
                ok = tap_text(text, wait=3)
                shot(f"{out}/{tag}-{name}.png")
                say(f"- {name}: " + ("opened" if ok else "**not found**"))
            to_map()
            if tap_text("Menu", wait=2) and tap_text("Settings", wait=3):
                shot(f"{out}/{tag}-settings.png")
                if tap_text("Navigation", wait=2):
                    shot(f"{out}/{tag}-settings-navigation.png")
        # a place
        to_map()
        if tap_text("Search Plenty Maps", wait=2):
            shot(f"{out}/{tag}-search-empty.png")
            r = dump()
            for want in ("Contacts", "Categories"):
                if find(r, want) is None:
                    PROBLEMS.append(f"Search ({mode}): no “{want}” before typing")
            if find(r, "History") is not None and find(r, "Categories") is not None:
                say("- search: History, Contacts and the categories under it")
            type_text("Townsville")
            shot(f"{out}/{tag}-search-results.png")
            r = dump()
            hit = next((n for n in nodes(r) if n.get("package") == PKG and n.get("clickable") == "true"
                        and "townsville" in label(n).lower() and n.get("class", "").endswith("EditText") is False), None)
            if hit is not None:
                shell("input keyevent KEYCODE_BACK")  # the keyboard
                time.sleep(1)
                tap(hit)
                time.sleep(4)
                shot(f"{out}/{tag}-place.png")
                say("- place page: opened")
                swipe(0.5, 0.8, 0.5, 0.25, 600)
                time.sleep(2)
                shot(f"{out}/{tag}-place-full.png")
                swipe(0.5, 0.25, 0.5, 0.62, 600)
                time.sleep(2)
                found_dir = False
                for attempt in range(3):
                    found_dir = tap_text("Directions", wait=5)
                    if found_dir:
                        break
                    time.sleep(3)  # the map settling, so the screen can be read
                if not found_dir:
                    swipe(0.5, 0.45, 0.5, 0.9, 600)
                    time.sleep(2)
                    found_dir = tap_text("Directions", wait=5)
                if found_dir:
                    shot(f"{out}/{tag}-directions.png")
                    say("- directions: opened")
                    note_crash("directions")
                    r = dump()
                    opts = next((n for n in nodes(r) if n.get("resource-id", "").endswith("routing_options_btn")), None)
                    if opts is not None:
                        tap(opts)
                        time.sleep(3)
                        shot(f"{out}/{tag}-route-options.png")
                        say("- route options: opened")
                else:
                    say("- directions: **button not found**")
                    PROBLEMS.append(f"Place card ({mode}): no Directions button")
            else:
                say("- place page: **no result to tap**")
        note_crash("place")
        # maps to download
        to_map()
        if tap_text("Menu", wait=2) and tap_text("Download maps", wait=4):
            shot(f"{out}/{tag}-download-maps.png")
            say("- download maps: opened")
            note_crash("download maps")
        # styles and layers
        to_map()
        if tap_text("Map styles and layers", wait=3):
            shot(f"{out}/{tag}-layers.png")
            say("- layers: opened")
        # Saved, then the first list in it
        to_map()
        if tap_text("Saved", wait=3):
            r = dump()
            lst = next((n for n in nodes(r) if n.get("package") == PKG and n.get("resource-id", "").endswith("name")), None)
            if lst is not None:
                tap(lst)
                time.sleep(3)
                shot(f"{out}/{tag}-saved-list.png")
                say("- a saved list: opened")
        say()
    shell("cmd uimode night no")
    time.sleep(3)

    # ---- Everywhere else: every button on each of these screens, one at a time, photographed ----
    # (the normal screen only: it's long, and the other sizes are checked on the main screens above)
    if VARIANT == "normal":
        say("## Everywhere else")
        say()

        def open_place():
            to_map()
            if not tap_text("Search Plenty Maps", wait=2):
                return False
            type_text("Townsville")
            time.sleep(2)
            r = dump()
            hit = next((n for n in nodes(r) if n.get("package") == PKG and n.get("clickable") == "true"
                        and "visitor information centre" in label(n).lower()
                        and not n.get("class", "").endswith("EditText")), None)
            if hit is None:
                return False
            shell("input keyevent KEYCODE_BACK")
            time.sleep(1)
            tap(hit)
            time.sleep(4)
            return True

        def open_place_full():
            if not open_place():
                return False
            swipe(0.5, 0.8, 0.5, 0.25, 600)
            time.sleep(2)
            return True

        def open_menu():
            to_map()
            return tap_text("Menu", wait=2)

        def open_saved_list():
            to_map()
            if not tap_text("Saved", wait=3):
                return False
            r = dump()
            lst = next((n for n in nodes(r) if n.get("package") == PKG and n.get("resource-id", "").endswith("name")), None)
            if lst is None:
                return False
            tap(lst)
            time.sleep(3)
            return True

        def open_saved_list_menu():
            if not open_saved_list():
                return False
            r = dump()
            more = next((n for n in nodes(r) if (n.get("content-desc") or "").lower() in ("more options", "more")), None)
            if more is None:
                return False
            tap(more)
            time.sleep(1.5)
            return True

        def open_dropped_pin():
            to_map()
            w, h = screen_size()
            shell(f"input swipe {w // 2} {h // 2} {w // 2} {h // 2} 1200")  # a long press
            time.sleep(3)
            return True

        def open_downloader():
            return open_menu() and tap_text("Download maps", wait=4)

        def open_directions():
            if not open_place():
                return False
            return tap_text("Directions", wait=5)

        def open_osm_account():
            to_map()
            if not (tap_text("Menu", wait=2) and tap_text("Settings", wait=3)):
                return False
            for _ in range(3):
                if tap_text("OpenStreetMap account", wait=2):
                    return True
                swipe(0.5, 0.75, 0.5, 0.35)
                time.sleep(1)
            return False

        # Never on these: they'd change the test phone's data or leave the app in a mode the rest can't undo
        avoid = re.compile(r"record track|delete|remove|clear|start from here|navigate|go$|^start$", re.I)

        def explore(name, opener, limit=14):
            slug = re.sub(r"[^a-z0-9]+", "-", name.lower())[:24]
            if not opener():
                shot(f"{out}/7-{slug}-could-not-open.png")
                say(f"- {name}: **couldn't open** (see 7-{slug}-could-not-open.png)")
                PROBLEMS.append(f"Couldn't open: {name}")
                return
            shot(f"{out}/7-{slug}.png")
            if note_crash(name):
                return
            pkg, act = top_package()
            say(f"- {name} ({act.split('.')[-1]})")
            r = dump()
            seen, todo = set(), []
            for n in nodes(r):
                if n.get("package") != PKG or n.get("clickable") != "true" or n.get("enabled") != "true":
                    continue
                lab = label(n)
                if not lab or lab in seen or SKIP.search(lab) or avoid.search(lab):
                    continue
                if lab.lower() in ("back", "navigate up", "search plenty maps", "close"):
                    continue
                if any(c.get("checkable") == "true" for c in n.iter()):
                    continue
                seen.add(lab)
                todo.append(lab)
            for k, lab in enumerate(todo[:limit]):
                if not opener():
                    break
                if not tap_text(lab, wait=2.5):
                    continue
                pkg, act = top_package()
                shot(f"{out}/7-{slug}-{k + 1:02d}.png")
                where = act.split(".")[-1] if pkg == PKG else pkg
                say(f"  - {lab} → {where}")
                if note_crash(f"{name} › {lab}"):
                    break
                old_look(f"{name} › {lab}")
                shell("input keyevent KEYCODE_BACK")
                time.sleep(1)
                if top_package()[0] != PKG:
                    shell("input keyevent KEYCODE_BACK")
                    time.sleep(1)

        explore("A place card", open_place)
        explore("A place card, opened up", open_place_full)
        explore("A dropped pin", open_dropped_pin)
        explore("Directions", open_directions)
        explore("Menu", open_menu)
        explore("Download maps", open_downloader)
        explore("A saved list", open_saved_list)
        explore("A saved list's menu", open_saved_list_menu)
        explore("OpenStreetMap account", open_osm_account)

        def open_add_place():
            if not (open_menu() and tap_text("Add place to OpenStreetMap", wait=3)):
                return False
            r = dump()
            ok = next((n for n in nodes(r) if n.get("package") == PKG and n.get("clickable") == "true"
                       and n.get("resource-id", "").endswith(("done", "accept", "ok", "btn_done"))), None)
            if ok is None:
                # the round ✓ button at the bottom right
                w, h = screen_size()
                shell(f"input tap {int(w * 0.92)} {int(h * 0.92)}")
            else:
                tap(ok)
            time.sleep(3)
            return True

        def open_editor():
            if not open_add_place():
                return False
            r = dump()
            first = next((n for n in nodes(r) if n.get("package") == PKG and n.get("clickable") == "true"
                          and label(n) and label(n).lower() not in ("back", "navigate up", "search")), None)
            if first is None:
                return False
            tap(first)
            time.sleep(3)
            return True

        explore("Add a place: pick its type", open_add_place, limit=4)
        explore("Add a place: the editor", open_editor, limit=10)
        say()

    # ---- Every button on the map ----
    say("## Every button on the map")
    say()
    to_map()
    time.sleep(3)
    root = dump()
    before = signature(root)
    buttons, seen = [], set()
    for n in nodes(root):
        if n.get("package") != PKG or n.get("clickable") != "true" or n.get("enabled") != "true":
            continue
        lab, b = label(n), bounds(n)
        if not b or b[3] - b[1] < 8 or (lab, b) in seen:
            continue
        seen.add((lab, b))
        buttons.append((lab, b))
    dead = []
    for k, (lab, b) in enumerate(buttons):
        shown = lab or f"(no label, at {b[0]},{b[1]})"
        if SKIP.search(lab):
            say(f"- {shown}: skipped")
            continue
        to_map()
        time.sleep(1)
        shell(f"input tap {(b[0] + b[2]) // 2} {(b[1] + b[3]) // 2}")
        time.sleep(2.5)
        if note_crash(f"map button {shown}"):
            continue
        pkg, act = top_package()
        if pkg != PKG:
            say(f"- {shown}: opens {pkg}")
        else:
            after = signature(dump())
            if after == before:
                say(f"- {shown}: no visible change")
                dead.append(shown)
            else:
                say(f"- {shown}: changes the screen")
        shot(f"{out}/3-button-{k + 1:02d}.png")
        shell("input keyevent KEYCODE_BACK")
        time.sleep(0.5)
    say()

    PROBLEMS.extend(f"Not responding: {a}" for a in ANRS)
    say("## Plenty Maps not responding")
    say()
    for a in ANRS:
        say(f"- {a}")
    if not ANRS:
        say("None.")
    say()
    say("## Couldn't get back to the map (activity stacks)")
    say("```")
    for st in STACKS[:5]:
        say(st)
        say("--")
    say("```")
    say("## Activity manager (Plenty Maps)")
    say("```")
    say("\n".join(l for l in adb("logcat", "-d", "-s", "ActivityTaskManager:I", "ActivityManager:I", "WindowManager:W", timeout=120).splitlines()
                   if PKG in l)[-8000:])
    say("```")
    say("## App log (warnings and errors)")
    say("```")
    pid = shell(f"pidof {PKG}").strip()
    log = adb("logcat", "-d", "--pid=" + pid, "*:W", timeout=120) if pid else adb("logcat", "-d", "*:E", timeout=120)
    say(log[-15000:])
    say("```")

    with open(f"{out}/report.md", "w") as f:
        f.write(report[0] + "\n\n## Problems\n\n")
        f.write(("\n".join(f"- {p}" for p in dict.fromkeys(PROBLEMS)) if PROBLEMS else "None found.") + "\n\n")
        f.write("\n".join(report[1:]) + "\n")
    shell("wm size reset; wm density reset; settings put system font_scale 1.0; cmd window user-rotation lock 0")


if __name__ == "__main__":
    main()
