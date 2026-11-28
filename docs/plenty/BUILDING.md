# Building Plenty Maps

## How the project fits together

```
app/            Plenty Maps: every screen and feature (Kotlin, Jetpack Compose)
engine/         The CoMaps map engine, a Git submodule pinned to one CoMaps commit (unchanged)
tools/plenty/   Plenty map colours (applied to the engine's styles at build time) and CI helpers
fdroid/         Metadata for the Plenty Maps F-Droid repository
```

The engine's Android library (`engine/android/sdk`) is included as the Gradle module `:sdk`. Its library versions are read
straight from `engine/android/gradle/libs.versions.toml`; Plenty Maps' own libraries are in `gradle/plenty.versions.toml`.

## Build on your computer

You need JDK 21, the Android SDK with NDK 28.2.13676358, CMake 3.22+, Python 3 with `protobuf<4`, and about 30 GB free.

```bash
git clone --recurse-submodules https://github.com/d-plenty/plenty-maps.git
cd plenty-maps
python3 tools/plenty/apply_palette.py engine
(cd engine && ./configure.sh)
./gradlew -Parm64 :app:assembleDebug
```

## GitHub builds

- **Plenty Maps check** runs on every push: it compiles the app and runs lint without the native engine build, and writes the
  result to the `ci-results` branch.
- **Plenty Maps Android** runs on a version tag (or by hand): it builds the signed APK, publishes the release and rebuilds the
  F-Droid repository on GitHub Pages.

Release signing uses these repository secrets: `PLENTY_KEYSTORE_B64`, `PLENTY_KEYSTORE_PASSWORD`, `PLENTY_KEY_ALIAS`,
`PLENTY_KEY_PASSWORD`, `FDROID_KEYSTORE_B64` and `FDROID_KEYSTORE_PASSWORD`.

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
