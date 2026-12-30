# Changelog — android-ui-ux-master

## Version 2.1.0
Focused upgrade grounded in a 9-repository benchmark of Android UI libraries,
compose/XML catalogs, and the `ui-ux-pro-max-skill` design intelligence model—
translating proven interaction ideas to native Material 3/Compose/XML primitives
while filtering out outdated 2015–2021 Java dependencies:

- **Core Skill (`SKILL.md`)**:
  - Added **Design Dials** (Variance, Motion, Density `1–10`) and explicit **RTL
    compatibility levels** (`full` / `partial` / `caveats`).
  - Added a persisted design-brief pattern: write/read
    `design-system/MASTER.md` plus optional `design-system/pages/<screen>.md`
    overrides in the target app repo before creating new screens.
  - Added non-negotiable guards for real input/autofill/paste, stable touch
    feedback, error-summary focus, measured scrims, auto-play controls, and
    native-primitives-before-dependencies.
  - Expanded Progressive Reference Routing Map for the new interaction and library
    guides.
- **New Reference Guides (`references/`)**:
  - `modern-interaction-patterns.md`: Native-first specs and Compose/XML mapping
    for centered snap carousels & discrete pickers, scroll-linked collapsing
    chrome/flexible hero, pull-to-refresh/overscroll/two-level reveal, account
    switcher/expandable drawer/badges, max-2-level cascade menus, staggered
    grids, tag/chip input, color swatch pickers, and a legacy-to-native migration
    table.
  - `modern-android-libraries.md`: Capability → native-first → maintained fallback
    table, dependency acceptance checklist (maintenance, license, compatibility,
    RTL/TalkBack, weight, token theming), and a legacy watchlist for the 9
    benchmarked repositories.
- **Upgraded References (`references/`)**:
  - `mobile-layout-patterns.md`: Added centered discrete carousel snap/transform
    guidance and drawer/account-switcher constraints across compact/medium/
    expanded shells.
  - `modern-components-and-data-viz.md`: Added Section 6 interaction component
    recipes (carousel, collapsing chrome, pull-to-refresh footer, chips, swatches,
    staggered grids, cascade menus).
  - `motion-and-microinteractions.md`: Added press stability rule, carousel/
    header/pull motion timing, auto-rotating content pause/reduced-motion rule,
    and explicit `80–300ms` timing budgets.
  - `ux-patterns.md`: Added password-manager/paste/OTP rules, validation timing &
    forgiving normalization, linked error-summary focus, card/PIN microflows,
    press/disabled clarity, touch spacing, modal focus, measured scrims, and
    expanded accessibility checklist.
  - `design-review-rubric.md`: Expanded pre-ship QA checklist and added 7
    **Auto-Fail Guardrails** that block a ship-ready verdict.
  - `jetpack-compose-guidelines.md`: Added stateless-UI/state/effect rules and
    native-first Compose component APIs (Pager/Snap, PullToRefreshBox, FlowRow,
    NavigationSuiteScaffold, drawer/account sheet, BadgedBox, animateItem).
  - `android-xml-guidelines.md`: Added collapsing-header/pull-to-refresh/snap/
    drawer/chip native patterns, expanded pre-release QA items, and a modern
    dependency / legacy-library guard.
  - `anti-patterns.md`: Added Bootstrap/icon-font visual anti-pattern, blocking
    paste/password managers, auto-rotating content without controls, layout-
    shifting press states, drawer/gesture overreach, Compose state/effect leaks,
    and legacy dependency imports.
- **New Starter Assets (`assets/`)**:
  - `design-brief-template.md`: Copyable Design Brief & persisted
    `design-system/MASTER.md` + per-page override template with dials, 3-direction
    table, tokens, motion/haptics, and pre-delivery gate.
  - `tokens-w3c-dtcg.json`: W3C DTCG design-token export template aligned to the
    Compose and XML token starters.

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
