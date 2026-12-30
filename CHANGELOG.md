# Changelog — android-ui-ux-master

## Version 2.0.0
Major architectural and visual-craft upgrade grounded in a 50-sample benchmark of
modern mobile UIs and current Android engineering standards (Jetpack Compose
Material 3 Expressive + native Android XML parity):

- **Core Skill (`SKILL.md`)**:
  - Upgraded to an 8-phase Senior Product Design & Engineering workflow with an
    explicit Stack Detection Gate (Jetpack Compose vs Android XML vs Hybrid).
  - Expanded trigger description for reliable discovery across modern Android UI
    redesigns, design systems, data visualization, AI/IoT/fintech/e-commerce/
    health/education domains, and Persian/RTL localization.
  - Added a progressive-disclosure routing table across all references, examples,
    and starter token assets while preserving every v1.1.0 production guard.
- **New Reference Guides (`references/`)**:
  - `modern-components-and-data-viz.md`: Specs for floating capsule/morphing
    navigation docks, asymmetric bento grids, inverted-corner cutout cards, 3D
    subject breakouts, semi-circular & concentric activity gauges, radial
    thermostat/dimmer dials, spline/bar/hatched charts, split-pill CTAs,
    swipe-to-start sliders, tactile ruler pickers, and AI copilot/voice orbs.
  - `motion-and-microinteractions.md`: Material 3 Expressive spatial vs effects
    spring tokens, gesture-driven sheets, haptic detent patterns, chart reveals,
    and reduced-motion compliance.
  - `jetpack-compose-guidelines.md`: Modern Compose M3 Expressive architecture,
    safe API 31+ `RenderEffect` glassmorphism with translucent fallbacks,
    `Modifier.drawWithCache` Canvas recipes, edge-to-edge `WindowInsets`,
    adaptive `WindowSizeClass` phone-to-tablet layouts, RTL/Persian font wiring,
    and recomposition performance rules.
  - `design-review-rubric.md`: 100-point Visual & UX Audit Scoring Rubric,
    modernization audit checklist, and project-to-skill continuous learning loop.
- **Upgraded Existing References (`references/`)**:
  - `visual-styles.md`: Rebuilt into 12 high-craft modern visual archetypes with
    surface anatomy, lighting/border rules, 3-direction exploration framework
    (Studio / Editorial / Poster), and a Legacy-2015 vs Modern-2026 audit table.
  - `color-systems.md`: Added tonal surface elevation ladders, localized
    atmospheric ambient washes, dark-mode `1dp` specular hairline rims, dual-tone
    brand accents, and dark/light glass contrast guardrails.
  - `typography.md`: Added editorial serif+sans pairings, tabular numeric &
    muted-decimal currency hierarchy, monospace/dot-matrix telemetry styles, and
    expanded bilingual Persian/English/IPA rules.
  - `mobile-layout-patterns.md`: Added floating capsule & morphing pill bottom
    docks, asymmetric bento composition, curved header-to-sheet transitions,
    sticky translucent-fade CTA footers, and adaptive tablet navigation rails.
  - `design-principles.md`, `ux-patterns.md`, `android-xml-guidelines.md`, and
    `anti-patterns.md`: Deepened with thumb-zone ergonomics, AI interaction UX,
    XML atmospheric gradients/custom Canvas gauges, and modern visual/Compose
    anti-patterns while keeping all v1.1.0 battle-tested XML & startup rules.
- **New & Upgraded Domain Examples (`examples/`)**:
  - Added `fintech-and-commerce-examples.md`, `health-fitness-and-iot-examples.md`,
    `ai-assistant-and-onboarding-examples.md`, and `state-patterns-and-microflows.md`.
  - Upgraded `dashboard-examples.md`, `education-app-examples.md`,
    `media-app-examples.md`, and `productivity-app-examples.md`.
- **Starter Token Assets (`assets/`)**:
  - Added `tokens-material3-compose.kt` and `tokens-android-xml.xml` with
    semantic light/dark roles, surface ladders, spacing/shape scales, spring
    specs, and dual-font Persian/RTL setup.

## Version 1.1.0
Production UI/UX & Android XML improvements learned from real offline bilingual
app design (Vocabino & PhraseUp):
- **Typography (`references/typography.md`, `SKILL.md`)**:
  - Added Material3/AppCompat dual font rule (`android:fontFamily` + unprefixed
    `fontFamily`) across themes, dialogs, bottom sheets, and `TextAppearance`
    styles to prevent silent fallback to system fonts.
  - Added bilingual Persian/English/IPA typeface rules, single-weight synthetic
    bold guidance, and warning against `setTypeface(null, BOLD)`.
- **Android XML & Performance (`references/android-xml-guidelines.md`, `SKILL.md`)**:
  - Added safe z-ordering & `SRC_IN` tinting rules for active icons inside
    floating/notched bottom navigation bubbles (avoiding sibling `elevation`
    occlusion).
  - Added RTL physical-inset guidance for asymmetric `<layer-list>` offset
    shadows.
  - Added offline-rich app startup optimization patterns: pre-built compact index
    asset, streaming `android.util.JsonReader`, lazy single-item parsing &
    prefetch, SQLite WAL + skip-once-seeded flag, lazy bottom-nav tab creation,
    and async asset bitmap decoding.
  - Added pre-release validation checklist (`assembleRelease`,
    `lintVitalRelease`, bundled asset integrity checks).
- **Color Contrast (`references/color-systems.md`)**:
  - Added strict surface/on-surface token-pairing rules for pills/badges and
    active nav bubble contrast checks in light & dark modes.
- **Navigation & Examples (`references/mobile-layout-patterns.md`, `examples/education-app-examples.md`)**:
  - Added lazy bottom-nav tab instantiation, 360dp label fit, and RTL notch
    alignment guidance.
  - Expanded language-learning app examples with sequential stage paths, dual
    offline audio controls, lazy SRS flashcards, and offline-first About/catalog
    tabs.
- **Anti-Patterns (`references/anti-patterns.md`)**:
  - Recorded real-world pitfalls: Material3 font override misses, badge contrast
    token mismatches, sibling-elevation nav icon occlusion, and cold-start
    full-dataset parsing/seeding.

## Version 1.0.0
- Initial release of `android-ui-ux-master` skill pack (`SKILL.md`, 8 reference
  guides, 4 domain example guides).
