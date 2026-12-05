"""Generate the TalknLearn app icon, splash logo and notification icon.

One script draws every icon file from the same shapes, so they always match.
See design/icon/README.md for how to run it and what it writes.

The art: two speech bubbles, a white one with "A" and a light-blue one
with "文", plus a small gold sparkle. Letters are cut out of the bubbles,
so the background colour shows through them. A thin gap separates the
two bubbles. Everything fits inside the adaptive-icon safe zone.
"""

from __future__ import annotations

import argparse
import math
from pathlib import Path

import pathops
from fontTools.pens.svgPathPen import SVGPathPen

# ---------------------------------------------------------------- colours
NAVY = "#1A237E"
NAVY_LIGHT = "#3949AB"
WHITE = "#FFFFFF"
SKY = "#4FC3F7"
GOLD = "#FFD54F"

# ---------------------------------------------------------------- geometry
VIEW = 108.0  # adaptive icon viewport (dp)
CENTER = VIEW / 2
SAFE_RADIUS = 31.5  # content stays inside this circle (safe zone is 33)
GAP = 2.6  # gap between the two bubbles
STROKE = 4.4  # letter stroke width


def rounded_rect(x0: float, y0: float, x1: float, y1: float, r: float) -> pathops.Path:
    p = pathops.Path()
    k = 0.5523 * r  # cubic approximation of a quarter circle
    p.moveTo(x0 + r, y0)
    p.lineTo(x1 - r, y0)
    p.cubicTo(x1 - r + k, y0, x1, y0 + r - k, x1, y0 + r)
    p.lineTo(x1, y1 - r)
    p.cubicTo(x1, y1 - r + k, x1 - r + k, y1, x1 - r, y1)
    p.lineTo(x0 + r, y1)
    p.cubicTo(x0 + r - k, y1, x0, y1 - r + k, x0, y1 - r)
    p.lineTo(x0, y0 + r)
    p.cubicTo(x0, y0 + r - k, x0 + r - k, y0, x0 + r, y0)
    p.close()
    return p


def polygon(points: list[tuple[float, float]]) -> pathops.Path:
    p = pathops.Path()
    p.moveTo(*points[0])
    for pt in points[1:]:
        p.lineTo(*pt)
    p.close()
    return p


def union(*paths: pathops.Path) -> pathops.Path:
    result = pathops.Path()
    for path in paths:
        result = pathops.op(result, path, pathops.PathOp.UNION)
    return result


def difference(a: pathops.Path, b: pathops.Path) -> pathops.Path:
    return pathops.op(a, b, pathops.PathOp.DIFFERENCE)


def stroked(path: pathops.Path, width: float) -> pathops.Path:
    out = pathops.Path(path)
    out.stroke(width, pathops.LineCap.ROUND_CAP, pathops.LineJoin.ROUND_JOIN, 4)
    out.convertConicsToQuads()
    return pathops.simplify(out)


def grown(path: pathops.Path, by: float) -> pathops.Path:
    """The shape made bigger on every side by `by`."""
    return union(path, stroked(path, by * 2))


def bubble(x0, y0, x1, y1, r, tail: list[tuple[float, float]]) -> pathops.Path:
    return union(rounded_rect(x0, y0, x1, y1, r), polygon(tail))


def letter_a(cx: float, cy: float, h: float) -> pathops.Path:
    half_w = h * 0.42
    top, bottom = cy - h / 2, cy + h / 2
    legs = pathops.Path()
    legs.moveTo(cx - half_w, bottom)
    legs.lineTo(cx, top)
    legs.lineTo(cx + half_w, bottom)
    bar_y = cy + h * 0.16
    bar_dx = half_w * (bar_y - top) / h
    bar = pathops.Path()
    bar.moveTo(cx - bar_dx, bar_y)
    bar.lineTo(cx + bar_dx, bar_y)
    return union(stroked(legs, STROKE), stroked(bar, STROKE))


def letter_wen(cx: float, cy: float, h: float) -> pathops.Path:
    """文: a dot, a bar, and two crossing sweeps."""
    w = h * 0.5
    top = cy - h / 2
    bar_y = top + h * 0.3
    bottom = cy + h / 2

    dot = pathops.Path()
    dot.moveTo(cx, top)
    dot.lineTo(cx, top + h * 0.1)

    bar = pathops.Path()
    bar.moveTo(cx - w, bar_y)
    bar.lineTo(cx + w, bar_y)

    left_sweep = pathops.Path()  # starts top-right, falls to bottom-left
    left_sweep.moveTo(cx + w * 0.52, bar_y + 1.5)
    left_sweep.quadTo(cx + w * 0.2, cy + h * 0.33, cx - w, bottom)

    right_sweep = pathops.Path()  # starts top-left, falls to bottom-right
    right_sweep.moveTo(cx - w * 0.52, bar_y + 1.5)
    right_sweep.quadTo(cx - w * 0.2, cy + h * 0.33, cx + w, bottom)

    return union(*(stroked(p, STROKE) for p in (dot, bar, left_sweep, right_sweep)))


def sparkle(cx: float, cy: float, r: float) -> pathops.Path:
    """A four-point star with curved sides."""
    p = pathops.Path()
    p.moveTo(cx, cy - r)
    p.quadTo(cx, cy, cx + r, cy)
    p.quadTo(cx, cy, cx, cy + r)
    p.quadTo(cx, cy, cx - r, cy)
    p.quadTo(cx, cy, cx, cy - r)
    p.close()
    return p


def build_layers() -> dict[str, pathops.Path]:
    """All shapes in the 108 x 108 viewport, before fitting."""
    back = bubble(20, 24, 64, 58, 11, [(27, 54), (24, 68), (40, 56)])
    front = bubble(44, 46, 88, 80, 11, [(68, 78), (84, 90), (81, 76)])
    a = letter_a(36.5, 38.5, 18)
    wen = letter_wen(66, 62.5, 20)
    star = sparkle(80, 29, 7.5)
    return {
        "back": difference(difference(back, grown(front, GAP)), a),
        "front": difference(front, wen),
        "sparkle": star,
        "letter_a": a,
        "letter_wen": wen,
    }


def transform_all(layers: dict[str, pathops.Path]) -> dict[str, pathops.Path]:
    """Scale and move the art so it sits in the middle of the safe zone."""
    visible = union(layers["back"], layers["front"], layers["sparkle"])
    left, top, right, bottom = visible.bounds
    mid_x, mid_y = (left + right) / 2, (top + bottom) / 2
    far = max(math.hypot(x - mid_x, y - mid_y) for x, y in points_of(visible))
    scale = SAFE_RADIUS / far
    out = {}
    for name, path in layers.items():
        moved = pathops.Path(path)
        moved = moved.transform(scale, 0, 0, scale, CENTER - mid_x * scale, CENTER - mid_y * scale)
        out[name] = moved
    return out


def points_of(path: pathops.Path):
    for _verb, pts in path.segments:
        yield from pts


def svg_d(path: pathops.Path, scale: float = 1.0, offset: float = 0.0) -> str:
    p = pathops.Path(path)
    if scale != 1.0 or offset:
        p = p.transform(scale, 0, 0, scale, offset, offset)
    pen = SVGPathPen(None, ntos=lambda v: f"{v:.2f}".rstrip("0").rstrip("."))
    p.draw(pen)
    return pen.getCommands()


# ---------------------------------------------------------------- writers
HEADER = '<?xml version="1.0" encoding="utf-8"?>\n'
NOTE = "<!-- Generated by design/icon/generate_icon.py. Do not edit by hand. -->\n"
NS = 'xmlns:android="http://schemas.android.com/apk/res/android"'


def vector(size_dp: float, view: float, body: str, extra_ns: str = "") -> str:
    return (
        HEADER
        + NOTE
        + f"<vector {NS}{extra_ns}\n"
        + f'    android:width="{size_dp:g}dp"\n'
        + f'    android:height="{size_dp:g}dp"\n'
        + f'    android:viewportWidth="{view:g}"\n'
        + f'    android:viewportHeight="{view:g}">\n'
        + body
        + "</vector>\n"
    )


def vpath(d: str, color: str) -> str:
    return f'    <path\n        android:fillColor="{color}"\n        android:pathData="{d}" />\n'


def write_android(res: Path, L: dict[str, pathops.Path]) -> None:
    drawable = res / "drawable"

    background = (
        "    <path android:pathData=\"M0,0h108v108h-108z\">\n"
        '        <aapt:attr name="android:fillColor">\n'
        '            <gradient\n'
        '                android:type="linear"\n'
        '                android:startX="0" android:startY="0"\n'
        '                android:endX="108" android:endY="108">\n'
        f'                <item android:offset="0" android:color="{NAVY_LIGHT}" />\n'
        f'                <item android:offset="1" android:color="{NAVY}" />\n'
        "            </gradient>\n"
        "        </aapt:attr>\n"
        "    </path>\n"
    )
    (drawable / "ic_launcher_background.xml").write_text(
        vector(108, 108, background, '\n    xmlns:aapt="http://schemas.android.com/aapt"')
    )

    fg = vpath(svg_d(L["back"]), WHITE) + vpath(svg_d(L["front"]), SKY) + vpath(svg_d(L["sparkle"]), GOLD)
    (drawable / "ic_launcher_foreground.xml").write_text(vector(108, 108, fg))

    mono_shape = union(L["back"], L["front"], L["sparkle"])
    (drawable / "ic_launcher_monochrome.xml").write_text(vector(108, 108, vpath(svg_d(mono_shape), "#FFFFFF")))

    # Notification icon: the same silhouette, white, in a 24 dp box.
    left, top, right, bottom = mono_shape.bounds
    side = max(right - left, bottom - top)
    s = 20.0 / side
    small = mono_shape.transform(s, 0, 0, s, 12 - (left + right) / 2 * s, 12 - (top + bottom) / 2 * s)
    (drawable / "ic_stat_notification.xml").write_text(vector(24, 24, vpath(svg_d(small), "#FFFFFF")))

    # Splash: same art on the splash circle colour. The letters are filled
    # navy so they stay readable on the lighter dark-mode circle.
    splash = (
        vpath("M0,0h108v108h-108z", "@color/splash_logo_circle")
        + vpath(svg_d(L["back"]), WHITE)
        + vpath(svg_d(L["front"]), SKY)
        + vpath(svg_d(L["sparkle"]), GOLD)
        + vpath(svg_d(L["letter_a"]), NAVY)
        + vpath(svg_d(L["letter_wen"]), NAVY)
    )
    (drawable / "ic_splash_logo.xml").write_text(vector(288, 108, splash))


def preview_svg(L: dict[str, pathops.Path], mask: str, themed: bool = False) -> str:
    """An SVG of the icon as a launcher shows it (for previews and the store icon)."""
    clip = {
        "circle": '<circle cx="54" cy="54" r="36"/>',
        "squircle": '<rect x="18" y="18" width="72" height="72" rx="20"/>',
        "store": '<rect x="18" y="18" width="72" height="72"/>',
    }[mask]
    view = "18 18 72 72"
    if themed:
        bg = '<rect width="108" height="108" fill="#DDE3FF"/>'
        art = f'<path d="{svg_d(union(L["back"], L["front"], L["sparkle"]))}" fill="#2B3A8F"/>'
    else:
        bg = (
            '<defs><linearGradient id="g" x1="0" y1="0" x2="108" y2="108" gradientUnits="userSpaceOnUse">'
            f'<stop offset="0" stop-color="{NAVY_LIGHT}"/><stop offset="1" stop-color="{NAVY}"/>'
            '</linearGradient></defs><rect width="108" height="108" fill="url(#g)"/>'
        )
        art = (
            f'<path d="{svg_d(L["back"])}" fill="{WHITE}"/>'
            f'<path d="{svg_d(L["front"])}" fill="{SKY}"/>'
            f'<path d="{svg_d(L["sparkle"])}" fill="{GOLD}"/>'
        )
    return (
        f'<svg xmlns="http://www.w3.org/2000/svg" viewBox="{view}">'
        f'<clipPath id="m">{clip}</clipPath><g clip-path="url(#m)">{bg}{art}</g></svg>'
    )


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    parser.add_argument("--res", type=Path, default=Path("app/src/main/res"), help="Android res folder")
    parser.add_argument("--svg-out", type=Path, default=Path("design/icon"), help="where to write SVGs")
    args = parser.parse_args()

    layers = transform_all(build_layers())
    write_android(args.res, layers)
    args.svg_out.mkdir(parents=True, exist_ok=True)
    (args.svg_out / "icon-store.svg").write_text(preview_svg(layers, "store"))
    (args.svg_out / "icon-circle.svg").write_text(preview_svg(layers, "circle"))
    (args.svg_out / "icon-squircle.svg").write_text(preview_svg(layers, "squircle"))
    (args.svg_out / "icon-themed.svg").write_text(preview_svg(layers, "circle", themed=True))
    print("Wrote Android drawables to", args.res, "and SVGs to", args.svg_out)


if __name__ == "__main__":
    main()
