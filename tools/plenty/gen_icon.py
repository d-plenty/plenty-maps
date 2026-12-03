#!/usr/bin/env python3
"""Plenty Maps icon (concept A, folded map) as SVG and Android VectorDrawables.

Elements are described once and written in both formats so they always match.
Usage: python3 gen_icon.py <out_dir>
"""
import sys
from pathlib import Path

G, CORAL, CORAL2 = "#37653F", "#E4572E", "#F4B59A"
OUTLINE = "M16 30 L40 22 L66 30 L92 22 L92 88 L66 96 L40 88 L16 96Z"


def ellipse(cx, cy, rx, ry):
    return (f"M{cx - rx} {cy} a{rx} {ry} 0 1 0 {2 * rx} 0 a{rx} {ry} 0 1 0 {-2 * rx} 0Z")


def circle(cx, cy, r):
    return ellipse(cx, cy, r, r)


def pin_paths(x, tip, r):
    cy = tip - r * 2.0
    head = (f"M{x} {tip} C{x} {tip} {x - r} {cy + r * .9:.2f} {x - r} {cy:.2f} a{r} {r} 0 0 1 {2 * r} 0 "
            f"C{x + r} {cy + r * .9:.2f} {x} {tip} {x} {tip}Z")
    sx, top, w, h = x - r * .32, cy - r * .5, r * .36, r * .62
    p = f"M{sx:.2f} {cy + r * .55:.2f} V{top:.2f} h{w:.2f} a{h / 2:.2f} {h / 2:.2f} 0 0 1 0 {h:.2f} h-{w:.2f}"
    return head, p


def bezier(p0, p1, p2, p3, t):
    u = 1 - t
    return tuple(u ** 3 * a + 3 * u * u * t * b + 3 * u * t * t * c + t ** 3 * d for a, b, c, d in zip(p0, p1, p2, p3))


def route_dots():
    # route M24 86 C 32 80, 38 84, 46 76  S 60 62, 70 56 -> reflect control point for S
    seg1 = ((24, 86), (32, 80), (38, 84), (46, 76))
    c2 = (2 * 46 - 38, 2 * 76 - 84)
    seg2 = ((46, 76), c2, (60, 62), (70, 56))
    dots = []
    for seg, n in ((seg1, 4), (seg2, 4)):
        for i in range(1, n + 1):
            dots.append(bezier(*seg, i / (n + .5)))
    return dots


def elements(include_bg):
    """Return list of drawing ops: ('path', d, attrs) | ('group_start', attrs) | ('group_end',)."""
    ops = []
    if include_bg:
        ops.append(("path", "M0 0 H108 V108 H0Z", {"fill": G}))
    ops.append(("group_start", {"translate": (2, 4)}))
    ops.append(("path", OUTLINE, {"fill": "#244A2C", "alpha": .55}))
    ops.append(("group_end",))
    ops.append(("path", OUTLINE, {"fill": "#F2F6EE"}))
    ops.append(("group_start", {"clip": OUTLINE}))
    ops.append(("path", ellipse(28, 40, 11, 8), {"fill": "#C8E0C2"}))
    ops.append(("path", ellipse(84, 76, 12, 9), {"fill": "#C8E0C2"}))
    ops.append(("path", "M46 70 H60 V80 H46Z", {"fill": "#E2E5E0"}))
    ops.append(("path", "M10 56 C 26 48, 38 64, 54 58 S 80 42, 98 46", {"stroke": "#9CC3DE", "sw": 5.5, "cap": "round"}))
    streets = "M16 70 L92 62 M22 24 L30 100 M58 22 L52 100 M78 22 L86 100 M16 84 L60 80"
    ops.append(("path", streets, {"stroke": "#D5DCD2", "sw": 3.6, "alpha": .5}))
    ops.append(("path", streets, {"stroke": "#FFFFFF", "sw": 2.6}))
    ops.append(("path", "M10 96 C 30 80, 50 44, 100 30", {"stroke": CORAL2, "sw": 4}))
    ops.append(("path", "M40 22 L66 30 L66 96 L40 88Z", {"fill": "#1E3A24", "alpha": .13}))
    ops.append(("path", "M66 30 L92 22 L92 88 L66 96Z", {"fill": "#FFFFFF", "alpha": .25}))
    ops.append(("group_end",))
    ops.append(("path", "M40 22 L40 88 M66 30 L66 96", {"stroke": "#1E3A24", "sw": 1, "alpha": .25}))
    for (x, y) in route_dots():
        ops.append(("path", circle(round(x, 2), round(y, 2), 1.8), {"fill": CORAL}))
    ops.append(("path", circle(24, 86, 4.8), {"fill": "#FFFFFF"}))
    ops.append(("path", circle(24, 86, 4), {"fill": CORAL}))
    ops.append(("path", ellipse(76, 55, 6, 2), {"fill": "#1E3A24", "alpha": .35}))
    head, p = pin_paths(76, 54, 13)
    ops.append(("path", head, {"fill": G, "stroke": "#FFFFFF", "sw": 2.4}))
    ops.append(("path", p, {"stroke": "#FFFFFF", "sw": 3.6, "cap": "round", "join": "round"}))
    return ops


def to_svg(ops, size, radius):
    out = [f'<svg xmlns="http://www.w3.org/2000/svg" width="{size}" height="{size}" viewBox="0 0 108 108">',
           f'<defs><clipPath id="r"><rect width="108" height="108" rx="{radius}"/></clipPath>'
           f'<clipPath id="m"><path d="{OUTLINE}"/></clipPath></defs><g clip-path="url(#r)">']
    for op in ops:
        if op[0] == "group_start":
            a = op[1]
            if "translate" in a:
                out.append(f'<g transform="translate({a["translate"][0]} {a["translate"][1]})">')
            else:
                out.append('<g clip-path="url(#m)">')
        elif op[0] == "group_end":
            out.append("</g>")
        else:
            _, d, a = op
            attrs = [f'd="{d}"']
            attrs.append(f'fill="{a["fill"]}"' if "fill" in a else 'fill="none"')
            if "stroke" in a:
                attrs += [f'stroke="{a["stroke"]}"', f'stroke-width="{a["sw"]}"']
                if "cap" in a:
                    attrs.append(f'stroke-linecap="{a["cap"]}"')
                if "join" in a:
                    attrs.append(f'stroke-linejoin="{a["join"]}"')
            if "alpha" in a:
                attrs.append(f'opacity="{a["alpha"]}"')
            out.append(f'<path {" ".join(attrs)}/>')
    out.append("</g></svg>")
    return "".join(out)


def to_vector(ops, scale=1.0, dp=108):
    """Android VectorDrawable. scale < 1 shrinks artwork around the centre (adaptive icon safe zone)."""
    off = 54 * (1 - scale)
    out = ['<?xml version="1.0" encoding="utf-8"?>',
           '<!-- Plenty Maps icon (folded map). Generated by tools/plenty/gen_icon.py; edit that, not this. -->',
           f'<vector xmlns:android="http://schemas.android.com/apk/res/android" android:width="{dp}dp" android:height="{dp}dp" '
           'android:viewportWidth="108" android:viewportHeight="108">',
           f'  <group android:scaleX="{scale}" android:scaleY="{scale}" android:translateX="{off:.2f}" android:translateY="{off:.2f}">']
    for op in ops:
        if op[0] == "group_start":
            a = op[1]
            if "translate" in a:
                out.append(f'  <group android:translateX="{a["translate"][0]}" android:translateY="{a["translate"][1]}">')
            else:
                out.append('  <group>')
                out.append(f'    <clip-path android:pathData="{OUTLINE}"/>')
        elif op[0] == "group_end":
            out.append("  </group>")
        else:
            _, d, a = op
            attrs = [f'android:pathData="{d}"']
            if "fill" in a:
                attrs.append(f'android:fillColor="{a["fill"]}"')
                if "alpha" in a:
                    attrs.append(f'android:fillAlpha="{a["alpha"]}"')
            if "stroke" in a:
                attrs += [f'android:strokeColor="{a["stroke"]}"', f'android:strokeWidth="{a["sw"]}"']
                if "alpha" in a:
                    attrs.append(f'android:strokeAlpha="{a["alpha"]}"')
                if "cap" in a:
                    attrs.append(f'android:strokeLineCap="{a["cap"]}"')
                if "join" in a:
                    attrs.append(f'android:strokeLineJoin="{a["join"]}"')
            out.append("    <path " + " ".join(attrs) + "/>")
    out.append("  </group>")
    out.append("</vector>")
    return "\n".join(out) + "\n"


def mono_vector(dp, viewport_note, tint=None, white="#FFFFFFFF", soft="#BFFFFFFF", scale=1.0):
    """Single-colour silhouette: folded map (soft) + pin with a round hole (solid)."""
    off = 54 * (1 - scale)
    head, _ = pin_paths(76, 54, 13)
    hole = circle(76, 28, 5.2)
    tint_attr = f' android:tint="{tint}"' if tint else ""
    return "\n".join([
        '<?xml version="1.0" encoding="utf-8"?>',
        f'<!-- Plenty Maps {viewport_note}. Generated by tools/plenty/gen_icon.py. -->',
        f'<vector xmlns:android="http://schemas.android.com/apk/res/android" android:width="{dp}dp" android:height="{dp}dp"{tint_attr} '
        'android:viewportWidth="108" android:viewportHeight="108">',
        f'  <group android:scaleX="{scale}" android:scaleY="{scale}" android:translateX="{off:.2f}" android:translateY="{off:.2f}">',
        f'    <path android:pathData="{OUTLINE}" android:fillColor="{soft}"/>',
        f'    <path android:pathData="{head} {hole}" android:fillType="evenOdd" android:fillColor="{white}"/>',
        "  </group>",
        "</vector>", ""])


def main(out):
    out = Path(out)
    out.mkdir(parents=True, exist_ok=True)
    full = elements(True)
    (out / "plenty-maps-icon.svg").write_text(to_svg(full, 1024, 29))
    (out / "plenty-maps-icon-round.svg").write_text(to_svg(full, 1024, 54))
    (out / "plenty-maps-icon-square.svg").write_text(to_svg(full, 1024, 0))
    # adaptive foreground: art only, shrunk into the 72dp safe zone
    (out / "ic_launcher_foreground.xml").write_text(to_vector(elements(False), scale=0.70))
    # full-colour logo for in-app use (About page etc.)
    (out / "ic_logo.xml").write_text(to_vector(full, scale=1.0, dp=64))
    (out / "ic_launcher_foreground_monochrome.xml").write_text(mono_vector(108, "themed icon", scale=0.70))
    (out / "ic_logo_monochrome.xml").write_text(mono_vector(64, "monochrome logo"))
    (out / "ic_logo_monochrome_settings.xml").write_text(mono_vector(22, "settings row icon", tint="?iconTint"))
    (out / "ic_logo_small.xml").write_text(mono_vector(24, "notification icon", white="#FFFFFFFF", soft="#80FFFFFF"))


if __name__ == "__main__":
    main(sys.argv[1])
