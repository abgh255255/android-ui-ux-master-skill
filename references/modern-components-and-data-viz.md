# Modern Mobile Components, Surface Craft & Data Visualization

High-craft mobile products distinguish themselves through purposeful micro-
components and domain-native visualizations—not stock boxes. Use these concrete
component recipes whenever they solve a real user communication problem.

## 1. Signature Card & Container Patterns

### A. Inverted-Corner Cutout Cards
- A hero or featured card with a smooth concave corner notch housing a
  high-contrast action pill (`View Job ↗`, `Lanjut Belajar →`, price badge
  `$159.99`, or circular `↗` button).
- **Why it works**: Integrates the primary CTA or price directly into the
  card's silhouette without wasting a separate footer row.
- **Guardrail**: Keep cutout radius concentric with the card corner (`16–24dp`)
  and ensure at least `48×48dp` interactive hit area around the nested CTA.

### B. 3D / Subject-Breakout Hero Cards
- A clean cutout photo or 3D object (sneaker, graduation cap, athlete, avatar)
  extending `12–24dp` above the card's top border.
- **Implementation**: Reserve top margin on the outer wrapper, disable clipping
  on the parent container (`clipChildren="false"` in XML; unclipped `Box` in
  Compose), and anchor text strictly to the opposite start/end half so the
  subject never collides with localized headlines in LTR or RTL.

### C. Glassmorphic & Specular-Rim Cards
- Layered card: semi-transparent base (`55–72%` dark or `70–85%` light) +
  optional API 31+ blur + `1dp` top-lit gradient hairline border (`#FFFFFF`
  `18%` top -> `4%` bottom).
- Best for overlays above live maps, workout photography, ambient room lighting,
  or top atmospheric color washes.

## 2. Modern Call-to-Action & Interactive Controls

### A. Split-Pill ("Kissing Pill") CTA
- Main pill label (`Start`, `Join in`, `Book Consultation`) paired closely with
  an adjacent circular icon badge (`↗`, `→`, `>`)—either detached with a `6–8dp`
  gap or inset inside the trailing end of the pill.
- Clearly signals forward momentum and gives high-craft visual rhythm.

### B. Swipe-to-Start / Slide-to-Confirm Track
- Full-width capsule track (`56–64dp` height) with a draggable leading circular
  thumb (`48–52dp`), centered action label (`Start Cycling`, `Get Start`), and
  subtle trailing directional chevrons (`>>>`).
- **Best for**: High-intent actions (starting a GPS workout, confirming a
  financial transfer, unlocking a session) where accidental taps should be
  prevented. Always provide an accessible tap/click fallback for TalkBack!

### C. Stepper + Price Primary Bar
- Horizontal bottom bar pairing a compact quantity stepper (`-  1  +` inside a
  tonal pill) on the start side with a full-remaining-width primary CTA showing
  action + live total (`Add to Cart  $6.49`) on the end side.

### D. Tactile Vertical Ruler / Scroll-Wheel Picker
- Large centered active value (`14 /km`) flanked by dimmed adjacent numbers
  (`13`, `15`) and a subtle graduated tick ruler along the trailing edge with
  haptic click detents on each increment.
- Far faster and more ergonomic than typing numbers into a text field for
  distance, weight, duration, or age targets.

## 3. Data Visualization & Biometric Telemetry Patterns
Never insert decorative charts. Every chart must answer one clear user question
in < 2 seconds with explicit units, scales, and active focus states.

### A. Semi-Circular & Segmented Arc Gauges
- `180°–240°` rounded-cap arc gauge showing a single score (`80 Activity Score`,
  `50% Progress`) with a glowing active fill, muted segmented/ticked remaining
  track, and a crisp glowing indicator dot at the tip.
- Center holds large tabular score + concise subtitle (`Activity Score`).

### B. Concentric Multi-Ring Progress Gauges
- 2–3 nested circular progress rings with rounded stroke caps (`10–14dp`
  stroke width, `4–6dp` gap) tracking complementary goals (Move / Exercise /
  Stand; or Total Score `845 of 1,000` + `Excellent ⚡` status pill).
- Pair with a compact color-coded legend showing exact current/target values
  (`520 / 600 kcal`).

### C. Radial Tactile Control Dials (Smart Home / Audio / Timers)
- Full `270°–300°` circular dial with radial tick marks, glowing active arc,
  draggable circular thumb knob, center readout (`22°C`, `64% Brightness`), and
  flanking `-` / `+` accessible step buttons (mandatory for precision and
  accessibility!).
- In smart-lighting screens, sync an ambient glow cone behind the lamp visual
  to the live brightness percentage.

### D. Smooth Area / Spline Charts with Crosshair Tooltips
- Smooth cubic Bézier curve (`2–3dp` stroke) over a soft vertical gradient
  under-fill (`30%` accent -> `0%` transparent).
- Highlight the active/selected point with a vertical dashed crosshair, glowing
  ring marker, and a high-contrast floating capsule tooltip (`$2,589 / 22 Jan`,
  `128 BPM`, `530 kcal`).
- Keep axis labels minimal (3–5 crisp ticks, tabular figures, no heavy grid
  cages).

### E. Rounded Pill Bar Charts & Hatched Comparison Bars
- Thick rounded-top or full-pill vertical bars (`16–28dp` wide) representing
  daily/weekly cadence (`Mon–Sun`).
- Mute non-selected bars (`15–25%` tint) and illuminate ONLY the active/peak
  bar in full brand saturation + floating dark tooltip badge (`4 hours`,
  `4.5hr`).
- **Accessibility & Neo-Editorial enhancement**: Add subtle diagonal stripe
  hatching to distinguish target vs actual or completed vs projected bars
  without relying on color alone.

### F. Sequential Node Roadmaps & Progress Timelines
- **Vertical collapsible roadmap** (courses, career prep): Vertical spine line
  connecting status nodes—solid green check (completed), glowing brand ring
  (in progress + inline progress bar & `Continue` pill), and muted lock icon
  (locked next level).
- **Horizontal milestone timeline** (AI study plans, project sprints): Swimlane
  pills along a `Day / Week / Month / Year` header with a vertical current-
  progress indicator line and percentage pin (`13%`).

### G. Live GPS Map & Social Telemetry Overlays
- Dark or clean light stylized map filling the full viewport, high-contrast
  route polyline (`4dp` with soft outer halo), circular avatar pins with
  compact distance/speed pills (`4.5 km`, `12 km/h`), and a bottom translucent
  telemetry HUD (`45:25` tabular timer, `Kcal`, `Play/Pause`, `bpm`).

## 4. AI Copilot & Conversational Interface Components
- **Floating Contextual AI Composer**: Translucent glass sheet anchored at the
  bottom over app content featuring 2–4 tappable intent chips (`Power`,
  `Mindset`, `Week Summary`), input field (`Ask me anything...`), voice/camera
  quick buttons, and a glowing circular send orb.
- **Live Voice / AI Orb**: Smooth organic animated sphere/mesh inside a calm
  focus card with live status caption (`Hi! How can I assist?`), central
  high-contrast mic button, flanking camera/video toggles, and transparent
  quota/model metadata when relevant (`16 Prompts left`).
- **Compact AI Coach Status Pill**: Header badge showing active assistant state
  (`AI Coach • Active`) that launches contextual guidance without hijacking the
  entire home screen.

## 5. Date, Streak & Quick-Status Micro-Components
- **7-Day Horizontal Strip**: `Mon–Sun` with circular solid highlight on today/
  selected date and subtle completion dot underneath past days.
- **Proportional Overlapping Metric Bubbles**: 3 clustered circles sized by
  relative emphasis (e.g., center primary `Kcal 30` flanked by `Workout 10` and
  `Time 12:00`)—effective for quick visual summaries when kept to 3 data points.
- **Trust & Spec Strip**: 3–4 compact uniform mini-tiles showing key specs or
  guarantees (`Range 580 km`, `Top Speed 233`, `0-100 4.4s`, `346 HP`; or
  `4-Way Stretch`, `Moisture Wicking`, `Squat Proof`, `Breathable`).

## 6. Interaction Components (Recipes & Native Mapping)
Full specs, code mapping, and legacy-to-native migration live in
`references/modern-interaction-patterns.md`. Quick reference:

- **Centered Snap Carousel / Discrete Picker**: One centered active card with
  `16–24%` neighbor peek, neighbor scale `0.92–0.96` + alpha `65–80%`, decisive
  snap + light detent haptic. Compose `HorizontalPager` / `LazyRow` +
  `rememberSnapFlingBehavior`; XML `ViewPager2` / `RecyclerView` +
  `PagerSnapHelper`. Auto-rotating banners require pause/stop control.
- **Collapsing Header / Flexible Hero**: Large hero or search bar collapses into
  a compact pinned toolbar; tonal divider/elevation appears after `8–16dp`
  scroll; optional parallax `≤20%`. Compose `LargeTopAppBar` scroll behavior /
  `NestedScrollConnection`; XML `AppBarLayout.liftOnScroll`.
- **Pull-to-Refresh & Pagination Footer**: M3 `PullToRefreshBox` + bounded
  `PullToRefreshDefaults.Indicator` (XML `SwipeRefreshLayout`); load-more footer
  with explicit *Loading / Retry / End* states and accessible Refresh action.
- **Chips, Swatches, Staggered Grid & Cascade Menu**: Wrapping `FlowRow`/
  `ChipGroup` tag input with `48dp` remove targets; color swatches with ring +
  checkmark non-color cue and color-name labels; `LazyVerticalStaggeredGrid` /
  `StaggeredGridLayoutManager` for varied media feeds only; max 2-level cascade
  menus (Compose `DropdownMenu`, XML `PopupMenu`) or switch to a bottom sheet.
