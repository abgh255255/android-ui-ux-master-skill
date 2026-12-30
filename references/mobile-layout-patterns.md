# Mobile Layout Patterns & Spatial Architecture

Patterns are architectural tools, not cookie-cutter templates. Select layout
geometry based on user task, content type, session length, and frequency.

## 1. Modern App Shell & Edge-to-Edge Framing
- Draw edge-to-edge behind transparent status and navigation bars, respecting
  safe system-bar and IME insets.
- Keep top-level chrome minimal: avatar/brand mark + concise contextual title +
  1–2 utility icons (search/notifications). Push deep screens onto a clean
  back-header shell without repeating bottom navigation chrome.
- Maintain generous outer horizontal padding (`16–20dp`) and consistent
  concentric corner radii: `outer_radius = inner_radius + padding` (e.g.,
  `24dp` card with `8dp` inset holds `16dp` child tiles).

## 2. Modern Bottom Navigation Archetypes (3–5 Peer Destinations)
Use bottom navigation strictly for frequent top-level peers—never sequential
wizard steps or rarely used tools. Pick the variant that fits the visual system:

1. **Floating Capsule / Morphing Pill Dock**:
   - Pill-shaped bar (`height 60–68dp`, `radius 32–36dp`) floating `12–16dp`
     above the bottom gesture inset in dark charcoal (`#161820`), brand cobalt,
     or frosted glass with a `1dp` specular rim.
   - **Active indicator styles**:
     - *Expanding label pill*: Active item expands into a high-contrast white
       or brand pill showing `icon + label`; inactive items show clean circular
       or unboxed icons.
     - *Solid active orb*: Active icon sits inside a filled circle (`44–48dp`)
       in brand accent or pure white with strict contrast pairing.
2. **Notched Center-FAB Bar**:
   - Reserved strictly when there is one unmistakable dominant creation/primary
     action (`+`, Quick Log, Scan, Start Run) with 2 symmetric peer tabs on
     each side.
3. **Clean Edge-Anchored M3 Navigation Bar**:
   - Best for dense productivity, medical, or enterprise apps where explicit
     persistent labels on every tab maximize scan speed and accessibility.

**Critical Navigation Guards**:
- Verify all labels fit without truncation on `360dp` phones in both English
  and localized (e.g., Persian) strings.
- Lazy-create non-initial tab destinations on first selection and preserve
  active tab state across locale, theme, and configuration recreations.
- Reserve bottom padding (`dock_height + 24dp`) on scrollable lists so the
  floating dock or sticky footer never obscures the final item.
- For floating/notched active bubbles, keep icon strictly above bubble without
  sibling `elevation` z-fighting, verify active contrast, and test RTL notch
  alignment.

## 3. Asymmetric Bento Grids (Breaking Monotonous Card Lists)
Modern mobile dashboards achieve scannability through purposeful proportion
instead of identical stacked boxes:
- **60/40 Split Hero Bento**: A tall left/start primary visual card (e.g.,
  concentric activity score gauge) paired with 2–3 compact stacked stat tiles
  on the opposite column (`12dp` gutter).
- **Staggered 2×2 Summary Bento**: Varying tile heights by visual importance
  (e.g., tall `Done` / `Waiting` tiles paired with compact `In Progress` /
  `Ongoing` tiles) with subtle corner glows on the priority status.
- **Full-Width Anchor + Dual Metric Strip**: One dominant hero action/status
  card above a 2-column or 3-column compact metric strip (`bpm`, `mmHg`,
  `SpO2`; or `Lessons`, `Quizzes`, `Hours`).
- **Rule**: Never force unrelated features into a bento grid. Collapse complex
  multi-column bento tiles to clean vertical flow when font scale ≥ `1.35x`.

## 4. Curved Header-to-Sheet & Split-Surface Transitions
- **Brand/Media Hero -> Overlapping Rounded Sheet**: Full-bleed photography,
  3D mascot, or atmospheric colored header smoothly met by an overlapping
  light/dark content sheet (`topCornerRadius 28–32dp`). Ideal for product
  details, lesson details, banking transaction lists, and clinical treatment
  views.
- **Dark Upper Telemetry -> Luminous Lower Control Sheet**: Atmospheric dark
  visual anchor (3D room, chart, card deck) above a crisp high-contrast sheet
  for scannable rows and quick toggles.

## 5. Sticky Translucent-Fade Bottom Action Bars
On long detail screens (job descriptions, product customizers, booking forms,
checkout summaries):
- Anchor the primary CTA (or dual `Add to Cart` + `Buy Now` / stepper + CTA)
  inside a bottom bar backed by a subtle vertical alpha gradient fading from
  `surface_canvas` (`100%`) at the bottom to `0%` at the top edge.
- Content scrolls cleanly beneath the fade with zero harsh horizontal cutoff
  bar, while keeping the primary conversion action perpetually in thumb reach.

## 6. Lists, Horizontal Carousels & Scannable Rows
- Use `RecyclerView` / `LazyColumn` for all dynamic collections.
- **Peek-a-boo horizontal carousels**: Always show `15–25%` of the next card
  peeking at the trailing edge so scrollability is self-evident without arrows.
  For centered discrete pickers, pair this with neighbor scale/alpha falloff,
  decisive snap fling, and `PagerSnapHelper`/`rememberSnapFlingBehavior`
  (`references/modern-interaction-patterns.md`).
- **Row hierarchy**: Leading visual (`40–48dp` rounded thumbnail or tinted icon
  tile) -> Primary title + concise single-line metadata -> Trailing value or
  single contextual action (`Pay Now`, `Continue`, `↗`, directional arrow).
- Don't wrap every list row in an independent elevated card when a clean
  grouped container with subtle dividers scans faster.
- **Scroll-linked chrome & pull-to-refresh**: Collapse large headers smoothly
  into a compact pinned toolbar (`LargeTopAppBar`/`AppBarLayout.liftOnScroll`),
  and keep pull-to-refresh indicators bounded with explicit footer states
  (*Loading / Retry / End*)—never endless spinners or conflicting nested scrolls.

## 7. Tabs, Segmented Controls & Filter Chips
- **Segmented pill switches** (`Day | Week | Month | Year`, `Auto | Cool | Heat`,
  `Words | Phrases`, `HR | Technical | Mock`): Use for 2–4 immediate mode
  switches within one context.
- **Horizontal scrollable filter chips**: Place directly below search bars;
  highlight active chip with solid `primary` fill (`on_primary` text) and keep
  inactive chips in soft tonal surface with subtle border.
- Never use tabs to hide unrelated top-level destinations.

## 8. Detail Pages, Customizers & Booking Layouts
- **Product / Commerce Detail**: Large clean studio hero (with optional left
  vertical thumbnail strip or `360°` indicator), concise title + rating +
  price, horizontal color swatches / size chips, compact benefit/trust strip,
  and sticky stepper + CTA bar.
- **Booking / Scheduling**: Compact provider summary card -> Horizontal
  7-day date strip (active day highlighted pill) -> Wrapping time-slot chip
  grid -> Radio cards for mode (`In-Clinic` vs `Video`) -> Total + sticky CTA.

## 9. Dialogs vs Bottom Sheets
- **Modal Bottom Sheets**: Default choice for mobile contextual pickers,
  filters (categories + price range slider), folder creation, quick quiz
  explanations, and option menus—comfortable in thumb reach and dismissible via
  natural swipe-down.
- **Alert Dialogs**: Reserve strictly for high-consequence interruptions
  requiring explicit confirmation (delete account, discard unsaved edits,
  payment confirmation).

## 10. Adaptive Phone-to-Tablet & Foldable Composition
Never stretch a phone layout across a `600dp+` tablet or unfolded foldable:
- **Compact (`<600dp`)**: Single-column vertical flow, floating or anchored
  bottom nav, modal bottom sheets. Keep primary 3–5 destinations in the bottom
  dock; reserve a drawer for secondary destinations or dense pro/utility apps.
- **Medium (`600–839dp`)**: Left/Start **Navigation Rail**, 2-column grids,
  centered constrained forms (`maxWidth 560dp`).
- **Expanded (`≥840dp`)**: Persistent Navigation Rail or Drawer (e.g., Parent
  Analytics Dashboard alongside left nav rail, 4-column KPI strip, side-by-side
  progress bars + weekly chart, or List-Detail dual pane).
- **Account/workspace switcher**: When multi-account support exists, place a
  `32–40dp` avatar + 2-line account label + chevron in the drawer header (modal
  bottom-sheet picker with checkmark on active + "Add account"). Preserve
  expandable group state, cap badges at `99+`, and keep system back/edge-swipe
  dismissal working (`references/modern-interaction-patterns.md`).

## 11. Pattern Selection Checklist
- Is this destination top-level or contextual?
- Does the screen have ONE clear visual anchor above the fold?
- Is the primary CTA comfortably reachable with one thumb?
- Does scroll content clear floating docks and sticky bars cleanly?
- Does the layout degrade gracefully at `360dp` width and `1.3x` font scale?
