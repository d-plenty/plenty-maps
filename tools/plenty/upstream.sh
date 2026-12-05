#!/usr/bin/env bash
# Brings a newer CoMaps into Plenty Maps.
#   bash tools/plenty/upstream.sh v2026.12.01-5
# 1. Moves the engine submodule to that CoMaps tag.
# 2. Applies CoMaps' own changes to their Android app (engine/android/app, from the old tag to the new one)
#    to Plenty Maps' app/ with a three-way merge, so Plenty's changes stay. Anything that clashes is left
#    marked in the files (<<<<<<<) to sort out by hand.
set -euo pipefail
new="${1:?Say which CoMaps tag, like v2026.12.01-5}"
old=$(git -C engine rev-parse HEAD)
git -C engine fetch --depth 200 origin "refs/tags/$new:refs/tags/$new"
git -C engine fetch --depth 200 origin "$old" || true
git -C engine diff --binary "$old" "$new" -- android/app > /tmp/comaps-app.patch
git -C engine checkout -q "$new"
# their paths are android/app/...; ours are app/...
git apply -3 -p2 --directory=. /tmp/comaps-app.patch || echo "Some changes clash: search app/ for <<<<<<< and sort them out."
# CoMaps' popups in the Plenty look (see app/src/main/java/org/plentysoftware/maps/PlentyAlertBuilder.kt)
grep -rlE "new (com\.google\.android\.material\.dialog\.)?MaterialAlertDialogBuilder\(|new ProgressDialog\(" app/src/main/java/app \
  | xargs -r sed -i -E 's/new (com\.google\.android\.material\.dialog\.)?MaterialAlertDialogBuilder\(/new org.plentysoftware.maps.PlentyAlertBuilder(/g; s/new ProgressDialog\(/new org.plentysoftware.maps.PlentyProgressDialog(/g'  || true
echo "CoMaps $new is in. Check app/build.gradle.kts against engine/android/app/build.gradle.kts by hand."
