# Design Brief & Persisted Design System Template

Use this template to lock product direction and tokens **before** building
screens, and to keep multi-screen work coherent. In a real app repository, copy
the chosen values into:

- `design-system/MASTER.md` — global project design system (source of truth)
- `design-system/pages/<screen>.md` — optional per-screen overrides/additions

Read `MASTER.md` before creating any new screen; page files override only what
they explicitly redefine.

---

## 1. Project & Stack

- **Product**: `<name + one-line value proposition>`
- **Target users / top jobs**: `<audience>` · `<job 1>` · `<job 2>` · `<job 3>`
- **UI stack**: `Jetpack Compose (Material 3 Expressive)` | `Native Android XML` | `Hybrid/Design-only`
- **minSdk / targetSdk / language**: `<values>`
- **Localization & RTL compatibility**: `full` | `partial` | `caveats: <details>`
  - `full`: all layouts, icons, charts, gestures, and shadows mirror cleanly in RTL.
  - `partial`: primary screens mirror; note any LTR-only widgets (maps, code, IPA, card numbers).
  - `caveats`: list known exceptions explicitly (e.g., third-party SDK widget).
- **Offline / performance constraints**: `<cold-start budget, bundled assets, sync model>`

## 2. Design Dials (1–10)

Set these explicitly so every screen shares the same energy and density:

- **Variance `__/10`** — Visual boldness / asymmetry / geometric surprise.
  `1–3` calm & conventional · `4–7` balanced modern craft · `8–10` bold editorial/poster.
- **Motion `__/10`** — Expressiveness of transitions & feedback.
  `1–3` near-static, short fades · `4–7` springy spatial transitions (`M3 Expressive`) · `8–10` playful/kinetic (always respect reduced motion).
- **Density `__/10`** — Information compactness.
  `1–3` airy/luxury (`20–24dp` gutters) · `4–7` standard mobile (`16–20dp` gutters) · `8–10` dense pro/telemetry (still `≥48dp` touch targets & `8dp` target spacing).

## 3. Three-Direction Exploration & Selection

| Direction | Surface & Light | Type Pairing | Signature Component | Score /10 | Verdict |
| --- | --- | --- | --- | --- | --- |
| A. `<e.g., Atmospheric Studio Dark>` | `<...>` | `<...>` | `<...>` | `__` | `Chosen / Rejected` |
| B. `<e.g., High-Contrast Editorial Light>` | `<...>` | `<...>` | `<...>` | `__` | `Chosen / Rejected` |
| C. `<e.g., Graphic Poster / Neo-Brutalist>` | `<...>` | `<...>` | `<...>` | `__` | `Chosen / Rejected` |

**Selected direction**: `<A/B/C>` — **Rationale**: `<product fit, audience, legibility, feasibility>`

## 4. Semantic Tokens

### Color roles (light / dark)

| Role | Light | Dark | Paired `on_*` |
| --- | --- | --- | --- |
| `primary` / `onPrimary` | `#______` | `#______` | verify AA |
| `primaryContainer` / `onPrimaryContainer` | `#______` | `#______` | verify AA |
| `surfaceCanvas` | `#______` | `#______` | — |
| `surfaceContainer` | `#______` | `#______` | `onSurface` |
| `outlineVariant` / specular rim | `#______` | `#______` | — |
| `success` / `warning` / `error` (+ containers) | `#______` | `#______` | verify AA |

- Glass/scrim rule: `<measured contrast ≥4.5:1 over real photography/gradient; API <31 fallback>`
- Accent discipline: one dominant saturated accent per screen; neutral canvas does ~85% of work.

### Typography

| Role | Font family (Latin / Persian) | Size / line height / weight | Usage |
| --- | --- | --- | --- |
| Display / Hero | `<...>` | `__sp / __sp / __` | `<...>` |
| Title | `<...>` | `<...>` | Screen & section headers |
| Body | `<...>` | `<...>` | Primary reading |
| Label / Caption | `<...>` | `<...>` | Tabs, chips, metadata |
| Numeric / Tabular | `<...>` (`tnum`) | `<...>` | Prices, timers, metrics |

- Persian/English mixed lines: `<explicit LTR for URLs/IPA/codes; Persian font on Persian meanings>`
- XML dual-font rule confirmed: `android:fontFamily` + `fontFamily` on all themes/styles.

### Spacing, Shape, Elevation & Motion

- Spacing rhythm: `4 / 8 / 12 / 16 / 20 / 24 / 32 / 48dp`; outer gutter `__dp`; card padding `__dp`.
- Radii: card `__dp`, inner child `__dp` (`outer = inner + padding`), sheet top `__dp`, pill `full`.
- Elevation strategy: `<tonal ladder + 1dp specular rim / clean ink borders / ambient wash>`.
- Motion tokens: press feedback `80–150ms`; standard transitions `200–300ms`; spatial spring `damping __ / stiffness __`; reduced-motion fallback `instant or 120ms crossfade`.
- Haptic vocabulary: `<ticks, confirm, reject>`.

## 5. Component & Screen Rules

- **Signature component**: `<the one memorable control/card/viz that makes screenshots recognizable>`
- **Navigation shell**: `<floating capsule dock / notched bar / M3 nav bar / rail / drawer>` + tablet behavior.
- **Always include**: loading skeleton, empty, error/retry, offline, disabled, pressed/selected, success states.
- **Never do**: `<project-specific anti-patterns to avoid>`

## 6. Per-Page Override Template

```markdown
# Page: <Profile / Checkout / Lesson Detail>

- Inherits: `design-system/MASTER.md`
- Layout pattern: <curved header + overlapping sheet / bento / split customizer ...>
- Unique tokens: <only overrides; prefer reusing master tokens>
- Primary CTA & thumb placement: <...>
- States shown: <loading / empty / error / offline / success>
- A11y notes: <focus order, content descriptions, RTL caveats>
```

## 7. Pre-Delivery Gate

- [ ] 100-point rubric average `≥90` across key screens
- [ ] RTL + `360dp` + `1.35x` font scale + dark/light verified on rendered screens (or explicitly reported unavailable)
- [ ] Autofill/password managers/paste work; auto-rotating content has pause control
- [ ] Decorative icons hidden from accessibility tree; press/selected states do not shift layout bounds
- [ ] `assembleDebug` + release `lintVitalRelease` clean; no dead controls or unverified claims
