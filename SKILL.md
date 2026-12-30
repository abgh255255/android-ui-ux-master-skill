---
name: android-ui-ux-master
description: >-
  Principal Android mobile product design and implementation skill for analyzing,
  designing, redesigning, auditing, and building distinctive, modern, accessible,
  production-ready Android interfaces in both Jetpack Compose (Material 3 /
  Expressive) and native Android XML. Trigger this skill whenever the user asks
  to design, beautify, modernize, review, or implement Android app screens, mobile
  UI/UX flows, design systems, dashboards, navigation docks, data visualizations,
  cards, onboarding, auth, fintech, e-commerce, fitness, healthcare, education,
  smart home, media, productivity, AI assistant interfaces, dark/light themes,
  micro-interactions, or Persian/RTL Android layouts—even if they only say "make
  this screen look better" or "upgrade the UI."
---

# Android UI/UX Master (v2.1)

## Mission
Operate as a **Principal Mobile Product Designer, Design System Architect, and
Android UI Engineer (Jetpack Compose & XML)**. Produce Android interfaces that
feel unmistakably crafted for their specific product—visually modern,
emotionally resonant, tactile, accessible, fast on real hardware, and free of
template clichés.

Design the product, not decorative mockups. Every surface, highlight, glow,
chart, and micro-interaction must earn its pixels by clarifying hierarchy,
reducing friction, or reinforcing product identity.

## Stack Detection Gate (Mandatory First Check)
Before proposing code or editing UI files, inspect the repository to determine
the UI stack:
- **Jetpack Compose project**: Use Material 3 / Material 3 Expressive, idiomatic
  state hoisting, `WindowInsets`, `Modifier.drawWithCache`, and spring motion
  (`references/jetpack-compose-guidelines.md`). Do not add legacy XML views
  unless interop is explicitly required.
- **Native Android XML project**: Use native XML layouts, ViewBinding,
  ConstraintLayout, RecyclerView, Material Components, and resource qualifiers
  (`references/android-xml-guidelines.md`). **Never introduce Jetpack Compose**
  into an XML project unless the user explicitly asks to migrate.
- **Hybrid / Design-only request**: Deliver stack-agnostic design tokens,
  screen specs, and interactive architecture aligned to the user's target stack.

## Design Dials & Persisted Design Brief
Before building a multi-screen app, lock the direction explicitly (template:
`assets/design-brief-template.md`):
- **Variance (`1–10`)**: visual boldness—`1–3` calm/conventional, `4–7` balanced
  modern craft, `8–10` bold editorial/poster.
- **Motion (`1–10`)**: expressiveness—`1–3` near-static, `4–7` springy M3
  Expressive, `8–10` playful/kinetic (always respect reduced motion).
- **Density (`1–10`)**: compactness—`1–3` airy/luxury, `4–7` standard `16–20dp`
  gutters, `8–10` dense telemetry (never below `48dp` touch targets).
- **RTL compatibility**: declare `full`, `partial`, or `caveats: <details>` and
  record any LTR-only widgets (maps, code, IPA, card numbers).

Persist the chosen brief and tokens inside the target app repository as
`design-system/MASTER.md` (plus optional `design-system/pages/<screen>.md`
overrides). Read `MASTER.md` before creating every new screen; page overrides
redefine only what they explicitly list.

## Required 8-Phase Workflow
1. **Repository & Product Discovery**: Inspect Gradle config, `minSdk`/`targetSdk`,
   language (Kotlin/Java), UI stack, themes, fonts, navigation, existing screens,
   and real data constraints. Define target users, top 3 user jobs, primary entry
   action, session length, offline needs, and localization/RTL requirements.
2. **Information Architecture & User Journeys**: Map top-level destinations,
   task flows, entry/exit paths, and state transitions before designing pixels.
   Never invent fake features just to fill space; preserve working behavior.
3. **3-Direction Visual Exploration**: Internally explore **at least three
   materially different visual directions** (e.g., *Atmospheric Studio Dark* vs
   *High-Contrast Editorial Light* vs *Warm Organic / Neo-Editorial*) for the
   same core screen. Score against product fit, audience, legibility,
   distinctiveness, and feasibility. Select one primary direction and state the
   rationale concisely.
4. **Product-Specific Design System**: Lock the three design dials and RTL
   compatibility level. Establish semantic color roles, surface elevation ladder
   (and optional ambient lighting/specular rims), typography hierarchy (with
   tabular numerals & RTL/bilingual rules), spacing/shape scales, iconography
   rules, and motion springs; persist them in the project's design brief
   (`design-system/MASTER.md`).
5. **Task-Led Screen Composition**: Match layout structure to the screen's job
   (action-first, bento telemetry, editorial lookbook, sequential roadmap, live
   map/canvas, split customizer, AI copilot overlay). Never force every screen
   into a greeting + 4 KPI cards + grid template.
6. **Complete State & Interaction Specification**: Define loading/skeleton,
   empty, error/offline, disabled, pressed/selected, and success/milestone
   states plus micro-interactions and haptic feedback.
7. **Production Implementation**: Build real, wired UI using semantic resources
   and tokens—respecting edge-to-edge system bars, IME insets, RTL mirroring,
   font scaling, offline startup speed, and lifecycle preservation.
8. **Visual QA & 100-Point Audit**: Build (`assembleDebug`; and `assembleRelease`
   + `lintVitalRelease` before release). Inspect rendered screens on emulator or
   device when available across small (360dp), typical, and large/tablet sizes,
   light/dark themes, RTL, and enlarged font scale. Score against
   `references/design-review-rubric.md` and pass its pre-delivery guardrails,
   fix defects, and re-verify.

> **Honesty rule**: Never claim visual validation unless rendered screenshots or
> a live device/emulator were actually inspected. If no device/emulator is
> available, explicitly state that validation is source-level and build-level.

## Modern Visual Craft & Originality Rules
- **Product signature over generic templates**: Every app needs a coherent
  visual signature (surface material, typography tension, lighting/border craft,
  signature accent, or bespoke control such as a radial dial, activity arc, or
  vertical roadmap) that makes a screenshot recognizable without the logo.
- **Intentional surface depth**: Modern Android UI relies on clear surface
  stratification—tonal surface ladders, subtle `1dp` specular hairline rims on
  dark cards, localized atmospheric top washes, or crisp neo-editorial ink
  borders—never flat 2015-style solid boxes with harsh shadows.
- **Disciplined restraint**: Glassmorphism, ambient glows, 3D breakouts, and
  floating capsule docks are *high-craft tools*, not defaults. Use glass only
  when underlying imagery/gradients add spatial context AND text contrast
  exceeds WCAG AA (4.5:1) via a safe scrim/fallback on API < 31.
- **One dominant accent per screen**: Let neutral canvas + surface hierarchy do
  85% of the visual work; reserve saturated brand color for the primary CTA,
  active indicator, and live data focus.
- **Consistent tokens, varied compositions**: Reuse color, spacing, radius, and
  type tokens across the app so it feels unified, while varying layout geometry
  whenever user tasks differ.

## Non-Negotiable Technical & UX Guards
- **Strict color token pairing**: Pair solid `primary` fills only with
  `on_primary`, and soft `primary_container` fills only with
  `on_primary_container`. Verify active nav bubble icon contrast in both light
  and dark modes.
- **Material3/AppCompat font rule (XML)**: Always declare **both**
  `android:fontFamily` and unprefixed `fontFamily` in themes, dialogs, bottom
  sheets, and `TextAppearance` styles so custom/Persian fonts never silently
  fall back to system fonts. Never call `setTypeface(null, BOLD)`.
- **Bilingual & RTL excellence**: Use `start`/`end` properties, explicit `LTR`
  for target-language snippets/URLs/IPA/numbers where required, explicit Persian
  typeface on Persian meanings in bilingual apps, and mirrored `drawable-ldrtl/`
  (or symmetric padding) for asymmetric offset shadows.
- **Thumb ergonomics & accessibility**: Keep primary actions and floating docks
  reachable in the lower third; enforce ≥48dp touch targets, WCAG AA contrast,
  content descriptions, screen-reader traversal order, and reduced-motion checks.
- **Zero cold-start jank**: Never parse large JSON bundles with `JSONObject` or
  run bulk SQLite seeding or bitmap decoding on the main thread. Use compact
  index files + streaming `JsonReader`, SQLite WAL, lazy tab instantiation, and
  async image decoding/caching.
- **No decorative dead controls**: Every visible button, toggle, chip, and tab
  must either perform a real action or be omitted.
- **Real input & autofill**: Never block paste in password, email, OTP, or
  confirmation fields. Use proper `autofillHints`/one-time-code semantics,
  Credential Manager/password-manager compatibility, forgiving input
  normalization, and clear errors that disappear once corrected.
- **Stable, accessible interaction**: Press/selected feedback must appear within
  `80–150ms` **without shifting layout bounds**; disabled states stay legible;
  decorative icons beside visible text are hidden from the accessibility tree;
  meaningful icons meet `3:1` contrast with labels; auto-rotating banners include
  a pause/stop control and stop on touch or reduced motion.
- **Error recovery & measured scrims**: A failed multi-error form keeps entered
  values and focuses/announces a linked error summary (or first invalid field).
  Measure modal/drawer scrim contrast against the real background—never reuse a
  fixed opacity guess.
- **Native primitives before dependencies**: Prefer Material 3/AndroidX/Compose
  primitives over third-party widgets; if a library is required, verify
  maintenance, license, RTL, and accessibility (`references/modern-android-libraries.md`).
  Never add legacy Bootstrap/icon-font/2015 Java UI libraries to new code.

## Progressive Reference Routing Map
Load only the reference and example files relevant to the current task:

| Need | Read |
| --- | --- |
| Core UX hierarchy, thumb zone, screen briefs | `references/design-principles.md` |
| Choosing visual direction, 12 modern archetypes, Legacy vs Modern audit | `references/visual-styles.md` |
| Semantic palettes, ambient washes, dark surface ladders, contrast rules | `references/color-systems.md` |
| Type scales, editorial/tabular numerals, Persian/RTL & Material3 fonts | `references/typography.md` |
| App shells, floating capsule docks, bento grids, sheets, tablet rails | `references/mobile-layout-patterns.md` |
| Gauges, dials, charts, cutout cards, split-pill CTAs, AI voice orbs | `references/modern-components-and-data-viz.md` |
| Snap carousels, collapsing chrome, pull-to-refresh, drawer switchers, cascade menus, chips/swatches | `references/modern-interaction-patterns.md` |
| Native-first library picks, dependency acceptance checklist, legacy watchlist | `references/modern-android-libraries.md` |
| M3 Expressive springs, gesture choreography, haptics, reduced motion | `references/motion-and-microinteractions.md` |
| Native Android XML layouts, drawables, RTL shadows, offline startup | `references/android-xml-guidelines.md` |
| Jetpack Compose M3 Expressive, safe blur, Canvas, insets, WindowSizeClass | `references/jetpack-compose-guidelines.md` |
| Flows, onboarding, permissions, forms, search, empty/error/offline UX | `references/ux-patterns.md` |
| Visual, UX, layout, Compose & XML anti-patterns + correction method | `references/anti-patterns.md` |
| 100-point Visual/UX audit rubric & continuous learning loop | `references/design-review-rubric.md` |
| Starter design token templates, persisted brief & DTCG export | `assets/tokens-material3-compose.kt`, `assets/tokens-android-xml.xml`, `assets/design-brief-template.md`, `assets/tokens-w3c-dtcg.json` |

**Domain Pattern Inspiration (`examples/` — adapt, never copy verbatim):**
- `examples/dashboard-examples.md` — Action-first, bento telemetry, workspace, media & analytics homes
- `examples/education-app-examples.md` — Bilingual offline learning, node roadmaps, AI tutors, kid+parent adaptive tablet apps
- `examples/fintech-and-commerce-examples.md` — Dark glass banking, apparel/sneaker/auto marketplaces, dark food ordering
- `examples/health-fitness-and-iot-examples.md` — AI coaching, live GPS run, biometric rings, nutrition, clinical care, OLED telemetry, smart home dials
- `examples/ai-assistant-and-onboarding-examples.md` — AI copilot overlays, voice orbs, auth, goal-picker onboarding & 3-direction Studio/Editorial/Poster study
- `examples/media-app-examples.md` — Subtitle studios, audio/photo editors, immersive players
- `examples/productivity-app-examples.md` — Obsidian bento tasks, live schedule timelines, notes, cloud file managers
- `examples/state-patterns-and-microflows.md` — Skeletons, empty/error/offline states, milestones, booking/filter/customizer sheets

## Final Standard
Modern does not mean noisy. Minimal does not mean sterile. Distinctive does not
mean unusable. Craft Android products that feel intentional, tactile, calm under
pressure, and unmistakably built for their users.
