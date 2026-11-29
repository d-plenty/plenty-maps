#!/usr/bin/env python3
"""
Screenshot check for Plenty Maps, run by the "screens" workflow on an Android emulator.

It walks through setup, opens every screen in light, dark and true black, and then taps every
button on every screen (in light) to see what it does: opens something, changes something,
opens another app, does nothing, or crashes. Everything goes in <out>/report.md.

Usage: screens.py <apk> <out dir>
Needs an app built with -Pscreenshots (see app/src/main/java/family/plenty/maps/ui/ScreenshotHook.kt).
"""
import os
import re
import subprocess
import sys
import time
import xml.etree.ElementTree as ET

PKG = "family.plenty.maps"
ACT = PKG + "/.MainActivity"

SETTINGS = ["data", "sync", "navigation", "display", "offline", "notifications", "accessibility",
            "advanced", "about", "support"]
SCREENS = ["browsemaps", "voice", "data", "export", "import", "backups", "clearhistory", "deleteall",
           "permissions", "sync", "pair", "foldersync", "legend", "textsize", "maplanguage", "storage",
           "mapserver", "logs", "sharelocation", "addplace", "osm"]
HOME = ["home", "home/saved", "home/menu", "home/search", "home/measure"]
ROUTES = HOME + ["settings"] + ["settings/" + p for p in SETTINGS] + ["offline"] + ["screen/" + s for s in SCREENS]

# Never tapped by the button check: they'd wipe the test data, or are the system's own buttons.
SKIP = re.compile(r"delete|clear|erase|reset|remove|forget|sign out|log out|cancel all|unpair|stop sharing", re.I)

TOWNSVILLE = (146.8169, -19.2590)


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


def start(**extras):
    args = ["shell", "am", "start", "-n", ACT]
    for k, v in extras.items():
        args += ["--es", "plenty_" + k, v]
    adb(*args)
    time.sleep(0.5)
    clear_dialogs(extras.get("open", "start"))


def shot(path):
    clear_dialogs(os.path.basename(path))
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "wb") as f:
        f.write(subprocess.run(["adb", "exec-out", "screencap", "-p"], capture_output=True, timeout=60).stdout)
    sh("optipng", "-quiet", "-o1", path, timeout=120)


def dump():
    """The screen's accessibility tree, as a list of nodes."""
    for _ in range(3):
        out = shell("uiautomator dump /sdcard/ui.xml >/dev/null 2>&1; cat /sdcard/ui.xml", timeout=40)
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


def tap_text(text, wait=1.5):
    n = find(dump(), text)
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
    os.makedirs(out, exist_ok=True)
    report = []

    def say(line=""):
        print(line)
        report.append(line)

    adb("wait-for-device")
    for _ in range(60):
        if shell("getprop sys.boot_completed").strip() == "1":
            break
        time.sleep(5)
    # The emulator is slow to settle after booting: hide system "not responding" boxes and give it a minute.
    shell("settings put global hide_error_dialogs 1")
    time.sleep(60)
    clear_dialogs("boot")
    adb("install", "-r", "-g", apk, timeout=300)
    for p in ["ACCESS_FINE_LOCATION", "ACCESS_COARSE_LOCATION", "POST_NOTIFICATIONS", "CAMERA"]:
        shell(f"pm grant {PKG} android.permission.{p}")
    adb("emu", "geo", "fix", str(TOWNSVILLE[0]), str(TOWNSVILLE[1]))
    adb("logcat", "-b", "crash", "-c")

    say("# Plenty Maps screenshot check")
    say()
    say(f"- device: {shell('getprop ro.product.model').strip()}, Android {shell('getprop ro.build.version.release').strip()}")
    say(f"- app: {shell(f'dumpsys package {PKG} | grep versionName').strip()}")
    say()

    # ---- Setup, page by page ----
    say("## Setup")
    adb("shell", "am", "start", "-n", ACT)
    time.sleep(8)
    start(setup="again", theme="light")
    time.sleep(3)
    steps = [("welcome", "Get started"), ("privacy", "I agree"), ("location", "Allow location"),
             ("maps", "Download and continue"), ("updates", "Yes, update on Wi-Fi")]
    for i, (page, button) in enumerate(steps):
        if page == "maps":
            # Give it a moment to find where the emulator "is" (Townsville).
            for _ in range(20):
                r = dump()
                if find(r, "(where you are)") is not None or find(r, "couldn't find") is not None:
                    break
                time.sleep(1)
        time.sleep(1)
        shot(f"{out}/setup/{i + 1}-{page}.png")
        ok = tap_text(button, wait=3)
        say(f"- {i + 1}. {page}: tapped “{button}”" + ("" if ok else " — **button not found**"))
    time.sleep(3)
    shot(f"{out}/setup/6-after.png")

    # Wait for the maps from setup, so the map has something to show.
    say()
    say("Waiting for the maps from setup to download…")
    for _ in range(90):
        files = shell(f"ls -R /sdcard/Android/data/{PKG}/files 2>/dev/null")
        if "World.mwm" in files and not re.search(r"\.(downloading|resume)", files):
            break
        time.sleep(10)
    files = shell(f"ls -R /sdcard/Android/data/{PKG}/files 2>/dev/null")
    have = sorted(set(re.findall(r"([\w ]+)\.mwm\b", files)))
    say("- maps on the phone: " + (", ".join(have) if have else "none"))
    say()

    # ---- Every screen, in every theme ----
    for theme in ["light", "dark", "black"]:
        say(f"## Screens ({theme})")
        start(theme=theme, open="home")
        time.sleep(3)
        for i, route in enumerate(ROUTES):
            start(open=route)
            time.sleep(3 if route.startswith("home") else 2)
            shot(f"{out}/{theme}/{i + 1:02d}-{name_of(route)}.png")
        # A place card (Townsville), a dropped pin and the route planner.
        start(open="home")
        time.sleep(2)
        adb("shell", "am", "start", "-a", "android.intent.action.VIEW", "-d",
            f"geo:{TOWNSVILLE[1]},{TOWNSVILLE[0]}?z=16", "-n", ACT)
        time.sleep(5)
        shot(f"{out}/{theme}/90-place-card.png")
        start(open="home")
        time.sleep(2)
        size = re.findall(r"(\d+)x(\d+)", shell("wm size"))
        w, h = (int(size[-1][0]), int(size[-1][1])) if size else (1080, 2400)
        shell(f"input swipe {w // 2} {h // 2} {w // 2} {h // 2} 1200")
        time.sleep(4)
        shot(f"{out}/{theme}/91-dropped-pin.png")
        start(open="home")
        time.sleep(2)
        adb("shell", "am", "start", "-a", "family.plenty.maps.action.DIRECTIONS", "-n", ACT)
        time.sleep(4)
        shot(f"{out}/{theme}/92-directions.png")
        # The maps browser with a search.
        start(open="screen/browsemaps")
        time.sleep(2)
        r = dump()
        field = next((n for n in nodes(r) if n.get("class", "").endswith("EditText")), None)
        if field is not None:
            tap(field)
            time.sleep(1)
            shell("input text Queensland")
            time.sleep(3)
            shot(f"{out}/{theme}/93-browse-search.png")
            shell("input keyevent KEYCODE_BACK")
        # Continent, then country.
        start(open="screen/browsemaps")
        time.sleep(2)
        if tap_text("Oceania", wait=2):
            shot(f"{out}/{theme}/94-browse-oceania.png")
            if tap_text("Australia", wait=2):
                shot(f"{out}/{theme}/95-browse-australia.png")
        say(f"- {len(ROUTES) + 6} screenshots in `{theme}/`")
        say()
    start(theme="light", open="home")
    time.sleep(2)

    c = crashes()
    if c.strip():
        say("## Crashes while opening screens")
        say("```")
        say(c[-6000:])
        say("```")
        adb("logcat", "-b", "crash", "-c")

    # ---- Every button on every screen ----
    say("## Every button")
    say()
    say("Each screen is opened fresh, then each button on the first screenful is tapped once. "
        "“No visible change” is worth a look: the button may do nothing (or it's a switch the check can't read).")
    say()
    dead = []
    for route in ROUTES:
        start(open=route)
        time.sleep(3)
        root = dump()
        if root is None:
            say(f"### {route}\n\n- couldn't read the screen\n")
            continue
        before = signature(root)
        seen, buttons = set(), []
        for n in nodes(root):
            if n.get("package") != PKG or n.get("clickable") != "true" or n.get("enabled") != "true":
                continue
            lab = label(n)
            b = bounds(n)
            if not b or b[3] - b[1] < 8:
                continue
            key = (lab, b)
            if key in seen:
                continue
            seen.add(key)
            buttons.append((lab, b))
        say(f"### {route} ({len(buttons)} buttons)")
        say()
        for k, (lab, b) in enumerate(buttons):
            shown = lab or f"(no label, at {b[0]},{b[1]})"
            if SKIP.search(lab):
                say(f"- {shown}: skipped")
                continue
            start(open=route)
            time.sleep(2.5)
            shell(f"input tap {(b[0] + b[2]) // 2} {(b[1] + b[3]) // 2}")
            time.sleep(2.5)
            pkg, act = top_package()
            crash = crashes()
            if crash.strip():
                say(f"- {shown}: **CRASH**")
                say("  ```")
                for line in crash.strip().splitlines()[:25]:
                    say("  " + line)
                say("  ```")
                shot(f"{out}/buttons/crash-{name_of(route)}-{k}.png")
                adb("logcat", "-b", "crash", "-c")
                adb("shell", "am", "start", "-n", ACT)
                time.sleep(6)
                continue
            if pkg != PKG:
                say(f"- {shown}: opens {pkg}")
                shell("input keyevent KEYCODE_BACK")
                time.sleep(1)
                if top_package()[0] != PKG:
                    adb("shell", "am", "start", "-n", ACT)
                    time.sleep(2)
                continue
            after = signature(dump())
            if after == before:
                say(f"- {shown}: no visible change")
                dead.append(f"{route}: {shown}")
                shot(f"{out}/buttons/nochange-{name_of(route)}-{k}.png")
            else:
                new = [t for t in after if t not in before][:4]
                say(f"- {shown}: changes the screen" + (f" (shows: {' · '.join(new)})" if new else ""))
            shell("input keyevent KEYCODE_BACK")
            time.sleep(0.5)
        say()

    say("## Plenty Maps not responding")
    say()
    for a in ANRS:
        say(f"- {a}")
    if not ANRS:
        say("None.")
    say()
    say("## Buttons with no visible change")
    say()
    for d in dead:
        say(f"- {d}")
    if not dead:
        say("None.")
    say()
    say("## App log (warnings and errors)")
    say("```")
    pid = shell(f"pidof {PKG}").strip()
    log = adb("logcat", "-d", "--pid=" + pid, "*:W", timeout=120) if pid else adb("logcat", "-d", "*:E", timeout=120)
    say(log[-15000:])
    say("```")

    with open(f"{out}/report.md", "w") as f:
        f.write("\n".join(report) + "\n")


if __name__ == "__main__":
    main()
