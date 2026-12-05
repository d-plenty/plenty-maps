# Building Plenty Maps

## How the project fits together

```
app/            Plenty Maps: CoMaps' own Android app with Plenty's screens and features (Java and Kotlin)
engine/         The CoMaps map engine, a Git submodule pinned to one CoMaps commit
plenty-apps/    The shared Plenty Apps code (settings, Plenty Connect, sharing, backups), a Git submodule
tools/plenty/   Plenty map colours (applied to the engine's styles at build time) and CI helpers
(F-Droid: Plenty Maps is in the Plenty Apps repo, plentysoftware/plenty-fdroid)
```

The engine's Android library (`engine/android/sdk`) is included as the Gradle module `:sdk`. Its library versions are read
straight from `engine/android/gradle/libs.versions.toml`; Plenty Maps' own libraries are in `gradle/plenty.versions.toml`.

## Build on your computer

You need JDK 21, the Android SDK with NDK 28.2.13676358, CMake 3.22+, Python 3 with `protobuf<4`, and about 30 GB free.

```bash
git clone --recurse-submodules https://github.com/plentysoftware/plenty-maps.git
cd plenty-maps
python3 tools/plenty/apply_palette.py engine
python3 tools/plenty/apply_engine.py engine   # one JNI call Plenty needs: adding a place without a place page
(cd engine && ./configure.sh)
./gradlew -Parm64 :app:assembleDebug
```

## GitHub builds

- **Plenty Maps check** runs on every push: it compiles the app and runs lint without the native engine build, and writes the
  result to the `ci-results` branch.
- **Plenty Maps screens** runs on every push to `main` (or by hand): it builds an x86_64 test APK with `-Pscreenshots`,
  starts an Android emulator, walks through setup, screenshots every screen in light, dark and true black, taps every
  button, and saves `screens/report.md` and `screens/shots/` to the `ci-results` branch. `-Pscreenshots` switches on
  a small hook (`ui/ScreenshotHook.kt`) that lets the script open any screen; released builds never have it.
- **Plenty Maps Android** runs on a version tag (or by hand): it builds the signed APK, publishes the release and rebuilds the
  F-Droid repository on GitHub Pages.

Release signing uses these repository secrets: `PLENTY_KEYSTORE_B64`, `PLENTY_KEYSTORE_PASSWORD`, `PLENTY_KEY_ALIAS`,
`PLENTY_KEY_PASSWORD`, `FDROID_KEYSTORE_B64` and `FDROID_KEYSTORE_PASSWORD`.

## Android Auto (beta)

The car code in `app/src/main/java/org/plentysoftware/maps/car/` is CoMaps' own (Apache 2.0), with the package renamed and
`compat/` standing in for the bits of CoMaps' app it used. `CarDisplay.kt` hands the map between the phone and the car.
To try it without a car, use Google's Desktop Head Unit (DHU) with Android Auto's developer settings and
"Unknown sources" turned on.

## Updating the CoMaps engine

```bash
cd engine
git fetch origin
git checkout <new CoMaps commit>
cd ..
git add engine
git commit -m "Update the CoMaps engine"
```

If CoMaps added libraries, they come in automatically through its version list. Check that the app still compiles, as engine
APIs can change.
