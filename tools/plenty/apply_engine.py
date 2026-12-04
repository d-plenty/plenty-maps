#!/usr/bin/env python3
"""Plenty's small additions to the CoMaps engine, applied at build time (like apply_palette.py).

CoMaps can only add a saved place while a place page is open (nativeAddBookmarkToLastEditedCategory works on the
place page's selection). Plenty Maps needs to add places without one: places in lists shared with you, your own
places coming back after a reinstall, and the recycle bin. This adds one JNI call for that, used by
org.plentysoftware.maps.PlentyBookmarks.

It only adds code (nothing of CoMaps' is changed), and does nothing if it's there already.

Usage: python3 tools/plenty/apply_engine.py engine   (run from the repo root on a clean CoMaps checkout)
"""
import sys
from pathlib import Path

MARK = "Plenty: PlentyBookmarks.nativeAddBookmark"

CODE = r'''
// ---------------------------------------------------------------------------------------------------------------
// Plenty: PlentyBookmarks.nativeAddBookmark, added by tools/plenty/apply_engine.py (see there)
// A saved place in a list at a spot, without a place page open. Returns its id, or -1 if the list isn't there.
extern "C"
{
JNIEXPORT jlong JNICALL Java_org_plentysoftware_maps_PlentyBookmarks_nativeAddBookmark(JNIEnv * env, jclass,
                                                                                       jlong catId, jdouble lat,
                                                                                       jdouble lon, jstring name,
                                                                                       jint color, jstring descr)
{
  auto & bm = frm()->GetBookmarkManager();
  auto const group = static_cast<kml::MarkGroupId>(catId);
  if (!bm.HasBmCategory(group))
    return static_cast<jlong>(kml::kInvalidMarkId);
  kml::BookmarkData data;
  if (name)
    kml::SetDefaultStr(data.m_customName, jni::ToNativeString(env, name));
  if (descr)
    kml::SetDefaultStr(data.m_description, jni::ToNativeString(env, descr));
  auto const c = static_cast<size_t>(color);
  data.m_color.m_predefinedColor = c < kml::kOrderedPredefinedColors.size() ? kml::kOrderedPredefinedColors[c]
                                                                            : frm()->LastEditedBMColor();
  data.m_point = mercator::FromLatLon(lat, lon);
  auto const * made = bm.GetEditSession().CreateBookmark(std::move(data), group);
  return made != nullptr ? static_cast<jlong>(made->GetId()) : static_cast<jlong>(kml::kInvalidMarkId);
}
}  // extern "C"
'''


def main():
    root = Path(sys.argv[1] if len(sys.argv) > 1 else "engine")
    f = root / "android/sdk/src/main/cpp/app/organicmaps/sdk/bookmarks/data/BookmarkManager.cpp"
    if not f.exists():
        sys.exit(f"apply_engine: {f} isn't there (is the engine checked out?)")
    text = f.read_text()
    if MARK in text:
        print("apply_engine: already there")
        return
    f.write_text(text.rstrip("\n") + "\n" + CODE)
    print(f"apply_engine: added PlentyBookmarks.nativeAddBookmark to {f}")


if __name__ == "__main__":
    main()
