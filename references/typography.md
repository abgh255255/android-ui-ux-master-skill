# Typography for Modern Android Interfaces

## 1. Typography Is Information Architecture
A modern mobile screen feels sharp before a single icon is added when its
typographic hierarchy is decisive. Avoid timid 1–2sp size steps (`14sp` title
above `13sp` body). Create clear contrast through scale jumps, weight pairing,
and intentional ink opacity.

## 2. Semantic Type Scale (Scalable `sp` Roles)
Adapt proportions to product density, keeping **5–6 active roles per screen**:

| Role | Typical Size / Line Height | Weight | Usage |
| --- | --- | --- | --- |
| `DisplayHero` | `32–44sp` / `1.10–1.15x` | Bold / SemiBold | Hero balances (`$8,200`), live timers (`24`, `45:25`), onboarding headlines |
| `Headline` | `24–28sp` / `1.20–1.25x` | SemiBold / Bold | Screen titles, editorial greetings, featured card titles |
| `Title` | `18–20sp` / `1.28–1.35x` | SemiBold / Medium | Section headers, sheet titles, product/course names |
| `Body` | `14–16sp` / `1.45–1.55x` | Regular | Reading copy, descriptions, chat messages, lesson text |
| `BodySmall` | `13–14sp` / `1.40–1.45x` | Regular | Supporting explanations, list subtitles, metadata rows |
| `Label` | `12–14sp` / `1.20x` | SemiBold / Medium | Buttons, chips, tabs, badges, filter pills |
| `Caption` | `11–12sp` / `1.30x` | Medium / Regular | Timestamps, units, chart axis ticks (never below `11sp` for body info) |

## 3. Modern Typographic Craft Techniques
- **Editorial Pairing (High-Craft Lifestyle / Luxury / Reading)**: Pair a
  characterful serif or expressive display face for hero headlines (*"Strong
  today, unstoppable tomorrow"*) with a crisp geometric/neo-grotesque sans
  (`Inter`, `Plus Jakarta Sans`, `DM Sans`, `Manrope`) for all UI controls,
  labels, and numbers. Limit to **at most 2 font families**.
- **Dual-Weight Split Headlines**: Emphasize key words inside one heading using
  weight or color shift (e.g., light `"Good Evening,"` + bold accent `"Alex"`,
  or bold `"Thu"` above light muted `"24th"`).
- **Tabular Numerals & Metric Craft (CRITICAL for Fintech/Fitness/IoT)**:
  - Enable tabular figures (`fontFeatureSettings = "tnum"`) on all balances,
    timers, counters, progress percentages, and chart labels so live updates
    never jitter horizontally.
  - **Value + Muted Unit/Decimal Hierarchy**: Visually separate the primary
    number from secondary decimals or units—e.g., bold white `$8,200` +
    lower-opacity `.28`; bold `8,792` + subtle `Step`; bold `22` + crisp `°C`.
  - **Dot-Matrix / Monospace Telemetry**: Effective strictly for large sensor
    or wearable display readings (`28sp+` like `3.3 Liter`), paired with clean
    sans-serif for surrounding controls.
- **Line Length & Tight Display Tracking**:
  - Apply subtle negative letter spacing (`-0.02em` to `-0.03em`) on large Latin
    display headlines (`≥24sp`). **Never** apply negative letter-spacing to
    Persian/Arabic scripts—it breaks connected glyph joining!
  - Use generous `1.45–1.60x` line height on reading paragraphs and Persian text.

## 4. Persian, Arabic & Bilingual RTL Typography
- **Typeface selection**: Use a clean, Android-licensed Persian family designed
  for screens (e.g., `Vazirmatn`, `IRANSansX`, `Yekan Bakh`, `Peyda`). Verify
  redistribution rights before bundling in `res/font/`.
- **Native RTL direction**: Always rely on Android's RTL layout direction
  (`android:supportsRtl="true"`, `layoutDirection`), never manual string
  reversal.
- **Mixed-direction & bilingual rules**:
  - Explicitly enforce `LTR` text direction on English sentences, code blocks,
    URLs, emails, phone numbers, and IPA phonetics (`/ˈfæməli/`) inside RTL
    screens.
  - In bilingual apps (e.g., Persian + English learning apps), explicitly set
    the Persian typeface on views that always display Persian translations or
    explanations so switching the app UI to English never triggers ugly system
    fallback glyphs.
  - Keep IPA phonetic strings on `sans-serif` (or a verified IPA-capable font)
    if the Persian typeface lacks phonetic glyphs.
- **Line height & glyph clipping**: Persian ascenders/descenders and stacked
  diacritics require slightly taller line height (`1.5–1.65x`) and generous
  vertical padding (`includeFontPadding` check in Compose/XML) so top/bottom
  strokes never clip inside pills or buttons.
- **Long localized strings**: Persian and German strings often run 20–35% wider
  or taller than English. Test all nav labels, pills, and dialog buttons on a
  `360dp`-wide phone at `1.3x` font scale.

## 5. Android Font Resource Pitfalls (XML & Compose)

### Critical XML / Material3 Dual-Font Rule
`TextAppearance.Material3.*` and `Theme.Material3.*` define the unprefixed
`fontFamily` attribute (`app:fontFamily`), which takes precedence over
`android:fontFamily` inside `AppCompatTextHelper`:
- **Always declare BOTH `android:fontFamily` and unprefixed `fontFamily`** in
  app themes, custom dialog themes, bottom-sheet themes, and `TextAppearance`
  styles (and `app:fontFamily` alongside `android:fontFamily` in layout XML).
- **Never call `textView.setTypeface(null, Typeface.BOLD)`** on a custom-font
  view—passing `null` resets the typeface to system Roboto/Noto! Pass the loaded
  custom typeface instead (`setTypeface(customFont, Typeface.BOLD)`).
- **Single-weight Persian fonts** (e.g., single-file Vazir): apply synthetic
  `android:textStyle="bold"` on headings in `values-fa/styles.xml` and preserve
  `Typeface.BOLD` when updating typefaces in code; prefer variable or
  multi-weight `res/font/` XML font families (`Regular`, `Medium`, `Bold`) when
  available.

### Compose Font Family Rule
- Define a single `FontFamily` object in `Type.kt` mapping exact weights
  (`FontWeight.Normal`, `Medium`, `SemiBold`, `Bold`), attach it to every
  `TextStyle` in `MaterialTheme.typography`, and set
  `PlatformTextStyle(includeFontPadding = false)` only after verifying Persian
  descenders/dots do not clip!

## 6. Typography QA Checklist
- [ ] Clear hierarchy readable at a glance (no more than 5–6 roles per screen)?
- [ ] All text uses scalable `sp` and survives `1.3x–1.5x` system font scale?
- [ ] Live counters, currency, and timers use tabular numerals (`tnum`)?
- [ ] Both `android:fontFamily` and `fontFamily` set in Material3 XML themes,
      dialogs, and bottom sheets?
- [ ] Zero clipped Persian/Arabic glyphs, zero broken ligatures, and proper
      mixed RTL/LTR directionality?
- [ ] Important meaning is never communicated solely by bold weight or color?
