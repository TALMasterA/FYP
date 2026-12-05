# App icon

![Icon previews](preview.png)

The app icon shows two speech bubbles on a navy background: a white one with "A" and a light-blue one with "文". It means "talk and learn across languages". The letters are cut out of the bubbles, so the background shows through them.

All the icon files come from one script, [`generate_icon.py`](generate_icon.py), so they always match. **Do not edit the generated XML files by hand.** Change the script and run it again.

## What the script writes

| File | What it is |
| --- | --- |
| `app/src/main/res/drawable/ic_launcher_background.xml` | Navy gradient (adaptive icon background layer) |
| `app/src/main/res/drawable/ic_launcher_foreground.xml` | Bubbles and sparkle (adaptive icon foreground layer) |
| `app/src/main/res/drawable/ic_launcher_monochrome.xml` | One-colour shape for the Android 13+ themed icon |
| `app/src/main/res/drawable/ic_splash_logo.xml` | Splash screen logo (same art on `@color/splash_logo_circle`) |
| `app/src/main/res/drawable/ic_stat_notification.xml` | White notification small icon (24 dp) |
| `design/icon/icon-circle.svg`, `icon-squircle.svg`, `icon-themed.svg` | Previews with launcher masks |
| `design/icon/icon-store.svg` | Square crop used for the Play Store icon |

`mipmap-anydpi-v26/ic_launcher.xml` and `ic_launcher_round.xml` point at the three `ic_launcher_*` drawables. They are short and written by hand.

## How to run it

From the repo root:

```bash
python3 -m venv /tmp/icon-venv
```

```bash
/tmp/icon-venv/bin/pip install skia-pathops fonttools
```

```bash
/tmp/icon-venv/bin/python design/icon/generate_icon.py
```

Then rebuild the app (`./gradlew :app:assembleDebug`) to check that the drawables compile.

## How to remake the PNGs

`preview.png` and `store-icon-512.png` are rendered from the SVGs with any SVG renderer. For example, with Playwright's Chromium, open `icon-store.svg` in a 512 x 512 page, take a screenshot, and save it as an RGB PNG with no alpha (Play rejects icons with transparency).

## Design rules

- All the art stays inside a circle of radius 31.5 around the centre of the 108 dp canvas. Android's safe zone is 33, so no launcher mask cuts it.
- Colours: navy `#1A237E` → `#3949AB` gradient, white bubble, sky `#4FC3F7` bubble, gold `#FFD54F` sparkle.
- The letters are round-capped strokes drawn by the script, not font glyphs, so there is no font licence to track.
