# Color Systems, Lighting & Surface Depth for Android

## 1. Semantic Token Architecture (Never Hardcode Hexes in UI)
Every color in XML or Compose must reference a semantic role so themes, dark
mode, and brand iterations stay coherent:

- **Canvas & Surface Ladder**:
  - `surface_canvas` (screen backdrop)
  - `surface_container_low` (quiet grouped background)
  - `surface_container` (default card / tile)
  - `surface_container_high` (elevated sheets, dialogs, active cards)
  - `surface_container_highest` (floating docks, chips, pressed layers)
- **Ink & Stroke Hierarchy**:
  - `on_surface` (primary headings & key values — high contrast)
  - `on_surface_variant` (secondary body & labels — medium contrast)
  - `on_surface_muted` (timestamps, hints, inactive icons — still ≥3:1 where meaningful)
  - `outline_subtle` (hairline dividers & dark specular rims, e.g. `1dp` white at 10–14% alpha)
  - `outline_strong` (focused inputs, selected chips, neo-editorial borders)
- **Brand & Accent**:
  - `primary`, `on_primary`, `primary_container`, `on_primary_container`
  - `secondary`, `on_secondary`, `secondary_container`, `on_secondary_container`
- **Status & Semantic Feedback**:
  - `success` / `on_success` / `success_container`
  - `warning` / `on_warning` / `warning_container`
  - `error` / `on_error` / `error_container`
  - `info` / `on_info` / `info_container`

## 2. The 60 / 30 / 10 Color Discipline (Modern Proportion)
- **~65–75% Neutral Canvas & Surfaces**: Let warm alabaster, cool ice-white,
  matte obsidian, or deep midnight carry the layout calmly.
- **~20–25% Surface Stratification & Supporting Tones**: Tonal container cards,
  soft tinted containers, photography, and subtle atmospheric washes.
- **~5–10% High-Energy Brand Accent**: Reserve saturated color for the primary
  CTA, active nav indicator, live data peak, or progress arc. When *everything*
  is vibrant, nothing has hierarchy.

## 3. Modern Surface & Lighting Recipes

### A. Localized Atmospheric Top Wash (Light & Dark)
Instead of a flat rectangular colored app bar, blend a soft radial or vertical
gradient wash from the top edge (`0%` to `28–38%` of viewport height) smoothly
into `surface_canvas`:
- **Light mode example**: Soft sky blue (`#D9ECFF`) or eucalyptus mint
  (`#D9F2EC`) fading into `#F8FAFC` / `#FFFFFF`.
- **Dark mode example**: Deep cobalt (`#1E49B8` at 45% alpha), warm ember
  (`#FF6A2B` at 22% alpha), or espresso bronze fading into `#0A0D14`.
- **Rule**: Ensure status-bar icons (`isAppearanceLightStatusBars`) contrast
  cleanly against the top wash.

### B. Dark Surface Elevation Ladder + Specular Rim Lighting
Shadows nearly disappear on dark backgrounds. Create crisp depth by pairing
**incremental lightness** with **1dp specular borders**:
- Canvas: `#0B0D12` (avoid flat `#000000` everywhere except intentional OLED
  bio-telemetry or graphic poster styles).
- Level 1 Card: `#141720` + `1dp` border `#FFFFFF` at `8–12%` alpha (or a
  top-to-bottom gradient border: `18%` white at top edge -> `4%` at bottom).
- Level 2 Elevated Sheet / Dock: `#1D212E` + `1dp` border `#FFFFFF` at `14%`.
- Optional Ambient Corner Glow: Subtle radial gradient (`12–20%` accent alpha)
  tucked inside a card's top-right or bottom corner (effective on active status
  or featured dark bento tiles—never behind small dense body text).

### C. Frosted Glass Surfaces (High-Craft Rules)
Use glass cards only over atmospheric washes, blurred room/sport photography,
or ambient glows—never over busy high-contrast text:
- **Dark glass**: Fill `#1A1E29` at `55–72%` opacity + optional `RenderEffect`
  blur (API 31+) + `1dp` border `#FFFFFF` at `14–20%`.
- **Light glass**: Fill `#FFFFFF` at `68–82%` opacity + `1dp` border `#FFFFFF`
  at `75%` + subtle tinted shadow (`4–8%` ambient hue alpha).
- **Mandatory fallback**: On Android API < 31 (or when reduced transparency is
  enabled), increase fill opacity to `88–94%` so contrast stays rock-solid.

## 4. Strict Contrast & Token-Pairing Rules (Production-Critical)
Aim for **WCAG AA** minimum (`4.5:1` normal text, `3.0:1` large text `≥18sp`
bold / `≥24sp` regular, icons, and chart boundaries). Verify rendered pixels
including alpha overlays.

- **Strict solid vs container pairing**:
  - Always pair solid brand fills (`primary`) with `on_primary`—**never** with
    `primary_soft_text` / `on_primary_container`. Mixing a solid primary pill
    background with a soft-container text color produces illegible dark-on-dark
    in light mode and light-on-light in dark mode.
  - Always pair soft tinted fills (`primary_container` / `primary_soft`) with
    `on_primary_container` (`primary_soft_text`).
- **Active navigation bubbles & pill tabs**:
  - If an active bubble carries a **white icon**, its fill must be deep enough
    (`≥4.5:1` or `≥3:1` for bold icon glyphs)—avoid pale yellow, light mint, or
    pastel lavender under white icons.
  - If the brand accent is bright (volt yellow `#FFE600`, lime `#D4E84A`, light
    sky), force a **dark ink icon/label** (`#111216`) inside the pill!
- **Never convey status by color alone**: Always combine green/red/amber with
  directional arrows (`↗`/`↙`), icons (`✓`/`!`), labels, or pattern hatching.

## 5. Proven Modern Palette Archetypes (Adapt per Product)
- **Midnight Cobalt Fintech**: Canvas `#080B14`, Card `#121829`, Accent `#3B82F6`,
  Highlight `#93C5FD`, Positive `#34D399`.
- **Obsidian Electric Orange Fitness/AI**: Canvas `#0D1117`, Glass `#1A222E`,
  Accent `#FF6B2C`, Secondary `#38BDF8`.
- **Warm Alabaster & Slate Navy Apparel**: Canvas `#FAF8F5`, Card `#FFFFFF`,
  Primary `#1F2F46`, Accent Sand `#E8D8C8`.
- **Clinical Teal Healthcare**: Canvas `#F5FAFA`, Hero `#124947`, Soft Mint
  `#E3F3F1`, Primary `#166561`.
- **Obsidian Violet Smart Home**: Canvas `#14151D`, Surface `#1E202B`,
  Primary `#9B6DFF`, Air/Cool `#38BDF8`.
- **Warm Cream Neo-Editorial Education**: Canvas `#FAF8F4`, Ink `#1B1C20`,
  Blocks `#C6A8FF` (lilac), `#FFB067` (apricot), `#FDE68A` (butter), `#6EE7B7`
  (mint).
- **Dark Plum Luxury E-Commerce**: Canvas `#131018`, Surface `#1E1926`,
  Primary `#9D7BFF`, Muted Text `#B5AEC4`.

## 6. Light, Dark & Dynamic Color Strategy
- Do not mechanically invert hex codes for dark mode; recalibrate surface
  steps, reduce saturation slightly on large dark containers, and preserve
  semantic meaning.
- Do not add dark mode if project requirements explicitly exclude it.
- Use Android Dynamic Color (`Material You`) when personalization fits the
  product; constrain or disable it when fixed brand identity or domain color
  semantics (finance, medical, kids' learning) are essential.

## 7. Palette QA Checklist
- [ ] Primary CTA pops immediately without shouting over content?
- [ ] Canvas, card, elevated sheet, and floating dock are clearly separated?
- [ ] Every pill, badge, chip, and active nav bubble obeys `fill <-> on_fill`
      pairing in both light and dark themes?
- [ ] Glass and gradient overlays preserve ≥4.5:1 text contrast on worst-case
      bright or dark underlying photos?
- [ ] Disabled, error, warning, and success states are distinct even in
      grayscale / color-vision deficiency?
