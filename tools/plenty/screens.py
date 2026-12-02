#!/usr/bin/env python3
"""
Screenshot check for Plenty Maps, run by the "screens" workflow on an Android emulator.

Since 0.4.0 Plenty Maps is CoMaps' own app with Plenty's changes, so this goes through it like a person:
starts it, gets through first start (world map download), then opens the map, Search, Saved, Menu and every
Settings page, taking a screenshot of each, and taps every button on the map screen to see what it does.
Any crash is caught with its stack trace. Everything goes in <out>/report.md.

Usage: screens.py <apk> <out dir>
"""
import os
import re
import subprocess
import sys
import time
import xml.etree.ElementTree as ET

PKG = "family.plenty.maps"
ACT = PKG + "/app.organicmaps.SplashActivity"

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


def start():
    """Opens Plenty Maps from the launcher, or brings it back to the front."""
    adb("shell", "am", "start", "-n", ACT)
    time.sleep(1)
    clear_dialogs("start")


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
    os.makedirs(out, exist_ok=True)
    report = []

    def say(line=""):
        print(line)
        report.append(line)

    def note_crash(where):
        c = crashes()
        if c.strip():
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
    else:
        say("- settings: **couldn't open**")
    say()

    # ---- Every button on the map ----
    say("## Every button on the map")
    say()
    start()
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
        start()
        time.sleep(2)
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

    say("## Plenty Maps not responding")
    say()
    for a in ANRS:
        say(f"- {a}")
    if not ANRS:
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
