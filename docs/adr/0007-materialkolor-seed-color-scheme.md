# 0007. Build every colour role from the palette seed with MaterialKolor

- **Status:** Accepted
- **Date:** 2026-11-29

## Context

The app has 11 colour palettes (`ui/theme/ColorPalette.kt`). Each palette
stored a few hand-picked colours for light and dark mode, and `Theme.kt`
filled the other Material 3 roles with fixed values:

- The "on" colours (text on a coloured background) were hardcoded, so some
  palettes failed WCAG contrast (text under 4.5:1).
- The `surfaceContainer*`, `surfaceBright`/`surfaceDim` and inverse roles were
  missing, so Material components fell back to the default purple-ish values.
- The Startup screen used its own hardcoded colours, so it ignored the palette.

The redesign (Phase 2) needs a complete, readable scheme for every palette,
in light and dark mode, without hand-tuning 11 × 2 × 36 colours.

## Decision

We build the whole `ColorScheme` from each palette's seed colours with
**MaterialKolor's `material-color-utilities` 2.0.0**, a Kotlin port of
Google's material-color-utilities (the same code Android uses for wallpaper
colours). Code: `ui/theme/SeedColorScheme.kt`.

- **Tonal Spot tones.** Containers are soft tints (tone 90 in light, 30 in
  dark), as in standard Material 3, so the existing screens that put
  `primary` text on `primaryContainer` stay readable.
- **Full-strength primary and tertiary palettes.** The palette keeps the
  seed's chroma (colour strength), so `primary` is clearly the brand colour.
  Secondary is calmer (chroma − 32, but at least half). Neutral surfaces
  carry a faint tint of the primary hue (chroma / 8).
- **The palette's own secondary and tertiary seeds** drive those roles, so
  palettes that share a primary seed (Ocean and Emerald, Sunset and Amber)
  still look different.
- **Extra roles** in `ui/theme/ExtendedColors.kt`, read with
  `MaterialTheme.extendedColors`:
  - `brandContainer` / `onBrandContainer`: the exact seed colour, for one hero
    card per screen. With wallpaper colours on, it follows the wallpaper's
    `primary` instead.
  - `success` roles: a fixed, calm green for right answers and completed
    goals, so "correct" never depends on the palette colour.
- **Wallpaper (dynamic) colour stays** for the "default" palette on
  Android 12+ when `dynamicColor` is true.
- **Only the `light*` fields of `ColorPalette` are seeds.** The `dark*` fields
  are no longer read by the theme (the palette picker still shows `light*`
  swatches).
- **Shapes.** `ui/theme/Shape.kt` adds a Material `Shapes` scale (4, 8, 16,
  20, 28 dp) that matches `AppCorners` in `Dimens.kt`. `Dimens.kt` also adds
  `AppSizes` (touch target, icons, avatar, FAB) and `AppMotion` (durations).

**Why version 2.0.0:** it is the newest release built with Kotlin 2.0.x.
2.0.2 and later need Kotlin 2.1+, and 3.x needs 2.2+; AGENTS.md says not to
bump Kotlin. We use the pure-Kotlin module, which has no Compose dependency.

## Consequences

### Positive

- `SeedColorSchemeTest` checks every palette in light and dark mode: 23 text
  pairs reach 4.5:1, outline reaches 3:1 on the surface, the extended roles
  are readable, and all 11 schemes differ.
- All 36 Material roles exist, so Material components look right with every
  palette.
- A new palette needs only seed colours.

### Negative / accepted trade-offs

- One new runtime dependency (about 100 KB, pure Kotlin).
- Colours shift a little from the old hand-picked values; the screenshot
  baselines were re-recorded.
- `ColorPalette`'s `dark*` fields are now unused data. They stay for now so
  the palette model and saved settings do not change.

### Follow-ups

- Phase 2c (component kit) uses `brandContainer`, `success` and the tokens
  in new shared components.
- Screens that tint containers with `.copy(alpha = …)` should move to the
  `surfaceContainer*` roles as each screen is redesigned (Phases 3–6).
