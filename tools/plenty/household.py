#!/usr/bin/env python3
"""
The household check for Plenty Maps, run by the "screens" workflow on an Android emulator.

The shared one (plenty-apps tools/screens.py) can't open Maps the way it needs: first start downloads the world map,
the map engine starts late, and the screens are CoMaps' own. This does the same checks with Maps' own steps
(tools/plenty/screens.py's helpers), against the test household tools/household.mjs starts:

  1. the Plenty Connect app is installed and joined to the household, the way most people set up;
  2. Maps is installed and joins through "Use Plenty Connect?" in its first-time setup, then opens the map, which
     syncs: Declan's old phone's place must come back (ConnectRestore), his work phone's must stay that phone's;
  3. the joined screens: Saved, Settings, the Plenty Connect page, Sharing lists, Your data;
  4. the scenarios, each checked on the server itself (household_check.mjs): uninstall and install again (nothing
     lost or doubled, the old install replaced), and leave and join again (the same device, nothing lost or doubled).

Usage: household.py <maps apk> <out dir>
Needs PLENTY_HOUSEHOLD (the join link), PLENTY_HOUSEHOLD_DIR (the household's out folder), PLENTY_CONNECT_APK
(signed with the same key as Maps) and PLENTY_CHECK_TOOLS (plenty-apps' tools folder, for household_check.mjs).
"""
import json
import os
import sys
import time

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import screens as s  # noqa: E402

APK, OUT = sys.argv[1], sys.argv[2]
HOUSEHOLD = os.environ["PLENTY_HOUSEHOLD"].strip()
HOUSEHOLD_DIR = os.environ["PLENTY_HOUSEHOLD_DIR"].strip()
CONNECT_APK = os.environ["PLENTY_CONNECT_APK"].strip()
TOOLS = os.environ["PLENTY_CHECK_TOOLS"].strip()
PKG = s.PKG
CONNECT_PKG = "org.plentysoftware.connect"
APP_KEY = "maps"
SHOTS = os.path.join(OUT, "shots")
os.makedirs(SHOTS, exist_ok=True)
report = []
problems = []
n_shot = [0]


def note(line=""):
    print(line)
    report.append(line)


def shot(name):
    n_shot[0] += 1
    safe = "".join(c if c.isalnum() else "-" for c in name.lower()).strip("-")[:60]
    s.shot(os.path.join(SHOTS, f"{n_shot[0]:02d}-{safe}.png"))


def crash_check(where):
    c = s.crashes()
    if c.strip() and PKG not in c:
        # another process's (uiautomator's own, say): not Maps'
        s.adb("logcat", "-b", "crash", "-c")
        return False
    if c.strip():
        problems.append(f"CRASH: {where}\n```\n{c.strip()[-6000:]}\n```")
        s.adb("logcat", "-b", "crash", "-c")
        shot(f"crash {where}")
        return True
    return False


def tap_label(text, pkg=PKG, exact=True):
    r = s.dump()
    for n in s.nodes(r):
        if n.get("package") != pkg or n.get("clickable") != "true":
            continue
        lab = s.label(n)
        if (lab.lower() == text.lower()) if exact else (text.lower() in lab.lower()):
            s.tap(n)
            return True
    return False


def state():
    out = s.sh("node", "--disable-warning=ExperimentalWarning", os.path.join(TOOLS, "household_check.mjs"), HOUSEHOLD_DIR, "state", APP_KEY, timeout=60)
    try:
        return json.loads(out)
    except ValueError:
        note(f"- couldn't read the server: {out[:300]}")
        return None


def live(st):
    seeded = set(st.get("seeded") or [])
    return sorted((d for d in st["devices"] if not d["removed"] and d["prefix"] not in seeded), key=lambda d: d["added"])


def counts(st, prefix):
    return sum(r["byPrefix"].get(prefix, 0) for r in st["records"].values())


def totals(st):
    return {c: r["total"] for c, r in st["records"].items()}


def describe(st):
    return json.dumps({"devices": [(d["name"], d["prefix"], "removed" if d["removed"] else "on", d["replacedBy"]) for d in st["devices"]],
                       "records": {c: r["byPrefix"] for c, r in st["records"].items()}})


def join_connect_app():
    note("## Plenty Connect app first\n")
    s.adb("install", "-r", "-g", CONNECT_APK, timeout=300)
    s.shell(f"monkey -p {CONNECT_PKG} -c android.intent.category.LAUNCHER 1 >/dev/null 2>&1")
    time.sleep(5)
    for _ in range(6):
        if not any(tap_label(c, CONNECT_PKG) for c in ("Let's start", "I agree, carry on", "Start fresh", "Not now", "Got it", "OK")):
            break
        time.sleep(2)
    s.shell(f"am start -a android.intent.action.VIEW -d '{HOUSEHOLD}' -p {CONNECT_PKG}")
    time.sleep(5)
    if not tap_label("Join", CONNECT_PKG):
        shot("Plenty Connect app no Join button")
        problems.append("The Plenty Connect app's join screen had no Join button")
        return
    for _ in range(60):
        time.sleep(2)
        words = " ".join((n.get("text") or "") for n in s.nodes(s.dump()) if n.get("package") == CONNECT_PKG)
        if "joined" in words.lower():
            shot("Plenty Connect app joined")
            for c in ("OK", "Done", "Close"):
                if tap_label(c, CONNECT_PKG):
                    break
            note("- the Plenty Connect app joined the test household")
            return
    shot("Plenty Connect app didnt join")
    problems.append("The Plenty Connect app didn't join the test household")


def install_maps():
    s.adb("install", "-r", "-g", APK, timeout=300)
    for p in ("ACCESS_FINE_LOCATION", "ACCESS_COARSE_LOCATION", "POST_NOTIFICATIONS"):
        s.shell(f"pm grant {PKG} android.permission.{p}")


def first_start(where, use_connect=True):
    """Maps' first start: the welcome (Yes to Use Plenty Connect?), then the world map, then the map itself."""
    s.start()
    time.sleep(10)
    said_yes = False
    for k in range(12):
        shot(f"{where} first start {k + 1}")
        choices = (["Yes, use Plenty Connect"] if use_connect else []) + [
            "Let's start", "I agree, carry on", "Start fresh", "Download the world map", "Download", "Not now",
            "Got it", "Done", "OK", "Continue", "Allow", "While using the app"]
        hit = None
        for c in choices:
            if tap_label(c) or tap_label(c, "com.android.permissioncontroller"):
                hit = c
                break
        if hit is None:
            break
        note(f"- {where}: tapped “{hit}”")
        if hit.startswith("Yes, use"):
            said_yes = True
            # joining and the first sync (skipped until the map is open), until setup closes
            for _ in range(40):
                time.sleep(3)
                words = " ".join(s.signature(s.dump()))
                if "Getting your things" not in words and "Connecting" not in words:
                    break
        time.sleep(4)
        crash_check(f"{where}, first start after “{hit}”")
    if use_connect and not said_yes:
        problems.append(f"{where}: first start never asked “Use Plenty Connect?” (the Plenty Connect app is joined)")
    for _ in range(60):
        if "World.mwm" in s.shell(f"ls -R /sdcard/Android/data/{PKG}/files 2>/dev/null"):
            break
        time.sleep(5)
    time.sleep(5)
    s.to_map()
    time.sleep(3)
    shot(f"{where} map")
    crash_check(f"{where}, the map")


def wait_for(cond, seconds=180):
    """Polls the server until cond(state) holds (the map syncs once it's open), up to [seconds]."""
    st = None
    until = time.time() + seconds
    while time.time() < until:
        st = state()
        if st is not None and cond(st):
            return st
        time.sleep(10)
    return st


def joined_screens():
    note("\n## Joined: the screens\n")
    s.to_map()
    if s.tap_text("Saved", wait=3):
        shot("saved lists joined")
        words = " ".join(s.signature(s.dump()))
        note(f"- Saved: {words[:400]}")
        if "From your other phone" in words:
            problems.append("Saved shows the work phone's place (that phone's own, still on the server)")
        # the old phone's place is in a list: open the lists until it's found
        found = "From your old phone" in words
        for n in [x for x in s.nodes(s.dump()) if x.get("package") == PKG and x.get("resource-id", "").endswith("name")][:4]:
            if found:
                break
            s.tap(n)
            time.sleep(2)
            found = "From your old phone" in " ".join(s.signature(s.dump()))
            if found:
                shot("old phones place in its list")
            s.shell("input keyevent KEYCODE_BACK")
            time.sleep(1.5)
        if not found:
            problems.append("First install: the old phone's place isn't in any list in Saved")
    s.to_map()
    if s.tap_text("Menu", wait=2) and s.tap_text("Settings", wait=3):
        shot("settings joined")
        for page in ("Plenty Connect", "Sharing lists", "Your data"):
            for _ in range(4):
                if tap_label(page):
                    time.sleep(2)
                    shot(f"settings {page}")
                    note(f"- Settings › {page}: opened")
                    crash_check(f"Settings › {page}")
                    s.shell("input keyevent KEYCODE_BACK")
                    time.sleep(1.5)
                    break
                s.swipe(0.5, 0.75, 0.5, 0.35)
                time.sleep(1)
            else:
                problems.append(f"Settings: no {page} row")
    else:
        problems.append("Couldn't open Settings")


def scenarios():
    note("\n## Scenarios (checked on the server)\n")
    st = wait_for(lambda x: bool(live(x)) and not (x["oldPhone"] and counts(x, x["oldPhone"])))
    if st is None:
        problems.append("Scenarios: couldn't read the test server")
        return
    note(f"- first install, after the Plenty Connect app: {describe(st)}")
    on = live(st)
    if not on:
        problems.append("Fresh install after Plenty Connect was joined: Maps didn't join through Use Plenty Connect?")
        return
    first = on[-1]
    if st["oldPhone"] and counts(st, st["oldPhone"]):
        problems.append(f"Fresh install: {counts(st, st['oldPhone'])} things from Declan's old phone didn't come back")
    if st["otherPhone"] and not counts(st, st["otherPhone"]):
        problems.append("Second phone: the work phone's things were taken over, but that phone is still on the server")
    joined_screens()
    before = totals(st)

    # uninstall and install again
    s.adb("uninstall", PKG, timeout=120)
    install_maps()
    s.adb("logcat", "-c", "-b", "crash")
    first_start("reinstalled")
    st = wait_for(lambda x: len(live(x)) >= 1 and live(x)[-1]["id"] != first["id"] and not counts(x, first["prefix"]) and totals(x) == before)
    note(f"- uninstalled and installed again: {describe(st)}")
    on = live(st)
    if not on or on[-1]["id"] == first["id"]:
        problems.append("Reinstall: the new install didn't get a device of its own")
    else:
        old = next((d for d in st["devices"] if d["id"] == first["id"]), None)
        if not old or old["replacedBy"] != on[-1]["id"]:
            problems.append("Reinstall: the old install wasn't marked as replaced")
        if counts(st, first["prefix"]):
            problems.append(f"Reinstall: {counts(st, first['prefix'])} things are still on the old install's name (not taken back)")
        if len(on) > 1:
            problems.append(f"Reinstall: {len(on)} devices for Maps are on the server")
    if totals(st) != before:
        problems.append(f"Reinstall: Declan's things went from {before} to {totals(st)} (lost or doubled)")
    s.to_map()
    if s.tap_text("Saved", wait=3):
        shot("reinstalled saved lists")
        found = "From your old phone" in " ".join(s.signature(s.dump()))
        for n in [x for x in s.nodes(s.dump()) if x.get("package") == PKG and x.get("resource-id", "").endswith("name")][:4]:
            if found:
                break
            s.tap(n)
            time.sleep(2)
            found = "From your old phone" in " ".join(s.signature(s.dump()))
            s.shell("input keyevent KEYCODE_BACK")
            time.sleep(1.5)
        if not found:
            problems.append("Reinstall: the old phone's place isn't in any list in Saved")
    before = totals(st)
    second = live(st)[-1] if live(st) else None

    # leave Plenty Connect in Maps, then join again with a new code
    s.to_map()
    left = False
    if s.tap_text("Menu", wait=2) and s.tap_text("Settings", wait=3):
        for _ in range(5):
            if tap_label("Plenty Connect"):
                break
            s.swipe(0.5, 0.75, 0.5, 0.35)
            time.sleep(1)
        time.sleep(2)
        shot("plenty connect page")
        for _ in range(5):
            if tap_label("Disconnect this app", exact=False):
                time.sleep(1.5)
                ok = next((n for n in s.nodes(s.dump()) if n.get("resource-id") == "android:id/button1"), None)
                if ok is not None:
                    s.tap(ok)
                    left = True
                break
            s.swipe(0.5, 0.75, 0.5, 0.35)
            time.sleep(1)
    if not left:
        problems.append("Leave and join again: no Disconnect this app on the Plenty Connect page")
        return
    time.sleep(4)
    shot("left plenty connect")
    crash_check("leaving Plenty Connect")
    link = s.sh("node", "--disable-warning=ExperimentalWarning", os.path.join(TOOLS, "household_check.mjs"), HOUSEHOLD_DIR, "code", timeout=60).strip()
    s.shell(f"am start -a android.intent.action.VIEW -d '{link}' -p {PKG}")
    time.sleep(5)
    if tap_label("Join"):
        time.sleep(8)
        for c in ("OK", "Done", "Close"):
            if tap_label(c):
                break
    s.to_map()
    st = wait_for(lambda x: totals(x) == before and bool(live(x)), 120)
    note(f"- left and joined again: {describe(st)}")
    on = live(st)
    if second and (not on or on[-1]["id"] != second["id"]):
        problems.append("Leave and join again: Maps got a new device instead of its own back")
    if totals(st) != before:
        problems.append(f"Leave and join again: Declan's things went from {before} to {totals(st)} (lost or doubled)")
    s.to_map()
    if s.tap_text("Saved", wait=3):
        shot("rejoined saved lists")
    crash_check("leave and join again")


def main():
    s.adb("wait-for-device")
    for _ in range(60):
        if s.shell("getprop sys.boot_completed").strip() == "1":
            break
        time.sleep(5)
    s.shell("settings put global hide_error_dialogs 1")
    time.sleep(45)
    s.clear_dialogs("boot")
    s.screen_size()
    s.adb("emu", "geo", "fix", str(s.TOWNSVILLE[0]), str(s.TOWNSVILLE[1]))
    s.adb("logcat", "-b", "crash", "-c")
    join_connect_app()
    install_maps()
    note("\n## Maps' first start, with the Plenty Connect app joined\n")
    first_start("first install")
    scenarios()
    problems.extend(f"Couldn't get back to the map: {x}" for x in s.PROBLEMS)
    problems.extend(f"Not responding: {a}" for a in s.ANRS)
    note("\n## Plenty's log (sync, restore, the engine)\n")
    note("```")
    note(s.adb("logcat", "-d", "-s", "PlentyMapsSync:*", "PlentyEngine:*", "PlentyConnect:*", "ConnectSync:*", "AndroidRuntime:E", timeout=120)[-12000:])
    note("```")
    with open(os.path.join(OUT, "report.md"), "w") as f:
        f.write(f"# Household check: {PKG}\n\n")
        f.write("## Problems\n\n" + ("\n".join(f"- {p}" for p in problems) if problems else "None found.") + "\n\n")
        f.write("\n".join(report) + "\n")
    print(f"{len(problems)} problems")


if __name__ == "__main__":
    main()
