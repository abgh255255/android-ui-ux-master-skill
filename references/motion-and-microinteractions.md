# Motion, Micro-Interactions & Tactile Haptics

Motion in a modern Android app should feel **physical, spring-driven, and
instantaneous**—never sluggish, theatrical, or blocking. Good motion explains
spatial relationships, confirms physical touch, and brings data to life.

## 1. Material 3 Expressive Spring System (Prefer Springs Over Linear Curves)
Real objects carry momentum and respond cleanly to mid-flight interruptions
(e.g., reversing a swipe halfway). Prefer spring physics over fixed linear
tweens:

| Motion Category | Spring Feel | Compose Spec | XML / DynamicAnimation |
| --- | --- | --- | --- |
| **Spatial Expressive** (cards, sheets, expanding nav pill, shared containers) | Bouncy, tactile, alive | `spring(dampingRatio = 0.72f, stiffness = 380f)` | `SpringForce` (`DAMPING_RATIO_LOW_BOUNCY`, `STIFFNESS_MEDIUM`) |
| **Spatial Fast** (press scale, FAB pop, toggle thumb, chip select) | Crisp, snappy | `spring(dampingRatio = 0.80f, stiffness = 700f)` | `DAMPING_RATIO_NO_BOUNCY`, `STIFFNESS_HIGH` |
| **Effects** (color, alpha, border glow, text tint—never bounce!) | Smooth, non-overshooting | `tween(180–240ms, FastOutSlowInEasing)` or `spring(dampingRatio = 1.0f, stiffness = 500f)` | `ObjectAnimator` / `ValueAnimator` (`180–220ms`) |

**Golden rule**: Bounce belongs ONLY to **spatial movement and scale**, NEVER
to opacity or color channels (overshooting alpha looks like a flicker bug).

## 2. High-Impact Micro-Interaction Recipes

### A. Tactile Press Feedback
- Every primary CTA, bento card, and circular action button should respond on
  `ACTION_DOWN` / press with a subtle `0.97f` scale compression (`~100ms`) plus
  native Android ripple/state layer, springing cleanly back to `1.0f` on
  release. Press feedback must land within `80–150ms`, stay readable in disabled
  state, and **never shift layout bounds or jiggle surrounding content**.

### B. Morphing Floating Bottom Dock
- When switching tabs in a floating capsule dock, smoothly animate the active
  background pill width/position (`Spatial Expressive`), crossfade the active
  label (`150ms`), and cross-tint icons (`Effects`). Keep total perceived
  transition under `250ms` so tab switching never feels laggy.

### C. Gauge, Ring & Chart Reveal Choreography
- On first viewport entry, sweep arc gauges, concentric rings, and pill bars
  from `0 -> target` over `500–700ms` with a subtle `35–50ms` stagger across
  adjacent bars.
- Animate numeric counters synchronously using tabular figures (`tnum`) so the
  number and arc land together.
- On chart scrubbing (dragging a finger along a spline or bar chart), track
  the user's finger at `1:1` zero-lag frame rate and snap the floating tooltip
  with a subtle haptic tick as it crosses each data point.

### D. Radial Dials, Ruler Pickers & Swipe-to-Start Sliders
- **Dial / Ruler**: Direct `1:1` touch tracking with velocity momentum; trigger
  light haptic tick (`HapticFeedbackConstants.CLOCK_TICK` or `TEXT_HANDLE_MOVE`)
  on each discrete step (`1°C`, `1 km`).
- **Swipe-to-Start**: Thumb follows finger strictly along track; dim leading
  text progressively as thumb advances; snap to completion at `≥80%` threshold
  with a firm confirmation haptic (`CONFIRM`) or spring smoothly back to `0%`
  if released early.

### E. Shared-Element & Container Transitions
- Use shared-element transitions (`SharedTransitionLayout` in Compose;
  `MaterialContainerTransform` in XML) when expanding a product card, workout
  card, or course thumbnail into its full detail sheet so the user never loses
  spatial orientation.

### F. Ambient & Live Indicators
- Keep continuous animations strictly subtle and purposeful:
  - Soft breathing pulse on a `• Live` heart-rate dot or active AI voice orb
    (`1800–2400ms` sine loop).
  - Never run high-frequency looping animations across multiple cards at once—
    it drains battery and creates visual fatigue.

### G. Carousels, Scroll-Linked Chrome & Pull-to-Refresh
- **Snap carousel**: Neighbor cards interpolate scale (`0.92–0.96`) and alpha
  (`65–80%`) directly with page offset; snap settles in `≤300ms`; add a light
  haptic tick per detent on discrete pickers.
- **Scroll-linked header**: Collapse/pin over `200–280ms` tied to scroll;
  parallax ≤20%; add tonal/elevation divider once scrolled `8–16dp`. Disable
  parallax and bounce under reduced motion.
- **Pull-to-refresh**: Apply resistance beyond the refresh threshold rather than
  free scrolling; trigger a subtle haptic when crossing threshold; rebound
  smoothly and stop the indicator deterministically on success/error.

### H. Auto-Rotating & Autoplaying Content
- Every auto-advancing carousel, hero banner, or looping preview must expose a
  visible **Pause/Play** control, stop when the user interacts or focus leaves
  the item, and disable auto-advance when reduced motion is active. Never strip
  away user control for visual polish.

## 3. Haptic Feedback Vocabulary (Use Sparingly!)
Haptics make software feel like precision hardware when reserved for meaningful
moments:
- `CLOCK_TICK` / `SEGMENT_FREQUENT_TICK`: Scrubbing charts, scrolling ruler
  pickers, stepping radial thermostat dials.
- `CONTEXT_CLICK` / `VIRTUAL_KEY`: Toggling smart-home switches, selecting chips
  or tabs.
- `CONFIRM` (API 30+): Completing a workout, finishing a swipe-to-start, payment
  confirmed, quiz correct answer.
- `REJECT` (API 30+): Invalid form submission, locked lesson tap, error shake.

## 4. Performance & Reduced-Motion Compliance
- **Timing budget**: tap/press feedback `80–150ms`; hover/state-layer color
  crossfade `120–180ms`; standard transitions `200–300ms`; expressive spatial
  springs perceptually resolve in `≤300ms`; chart reveals `500–700ms`.
- Animate **only GPU-friendly properties** (`translationX/Y`, `scaleX/Y`,
  `alpha`, `rotation`, `graphicsLayer`)—never animate layout width/height
  causing per-frame re-measurement across a long `RecyclerView` or `LazyColumn`.
- Respect Android system accessibility settings: check
  `Settings.Global.ANIMATOR_DURATION_SCALE == 0f` (or Compose motion scale).
  When reduced motion is active, disable springs/staggers/bounces, parallax, and
  auto-advance; fall back to instant state updates or short `120ms` opacity
  crossfades.
- Never let an animation block user input: navigation taps and back gestures
  must always remain interruptible.
