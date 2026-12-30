# Design Principles for Modern Android Products

## 1. Product before pixels
A screen succeeds when a user completes a meaningful job with speed and
confidence. Lock down the product promise, user context, information
architecture, and interaction logic before selecting colors, blurs, or
illustrations.

## 2. Unmistakable visual hierarchy
Use scale, weight, surface contrast, spatial isolation, and focal color to make
every screen readable in under 2 seconds:
- **One hero focal point per viewport**: a primary metric/gauge, active media
  canvas, dominant action card, or featured item.
- **One dominant primary CTA per screen**: avoid two saturated pills competing
  for attention on the same plane.
- **Three-tier scan order**: Anchor (display/hero) -> Supporting context
  (structured bento/list) -> Secondary chrome (navigation/metadata).

## 3. Thumb-zone ergonomics (one-handed mobile reality)
On 6.3"–6.9" Android phones, the top 30% of the screen is hard to reach with
one thumb:
- Place **read-only orientation** at the top (brand mark, greeting/status,
  current balance, ambient header, passive filters).
- Place **frequent controls and primary CTAs** in the middle-to-lower third
  (floating bottom dock, sticky bottom CTA bar, bottom sheets, lower-half dials
  and sliders).
- Keep top-corner icons to low-frequency actions (back, notification bell,
  overflow menu, share).

## 4. Reduce cognitive load through progressive disclosure
- Show only what supports the current decision; push advanced filters,
  specifications, and secondary settings into bottom sheets or expandable rows.
- Group related controls by intent (e.g., live telemetry together, device
  toggles together, destructive controls isolated).
- Use plain outcome-oriented copy ("Book Consultation", "Start 5-Min Mobility",
  "Transfer \$230") instead of vague system verbs ("Submit", "Process").
- Preserve drafts, scroll positions, filters, and form inputs across
  interruptions.

## 5. Intentional craft & material honesty
Modern mobile UI feels elevated because of disciplined material cues—not visual
clutter:
- **Surface stratification**: separate canvas, primary containers, elevated
  sheets, and floating controls via subtle tonal steps, hairline `1dp` specular
  borders, or soft ambient light rather than heavy drop shadows everywhere.
- **Spatial breathing room**: generous outer margins (`16–20dp`), internal card
  padding (`16–20dp`), and deliberate vertical rhythm (`12dp` within groups,
  `24–28dp` between distinct sections) create calm and luxury.
- **Tactile affordance**: interactive controls should visibly invite touch—clear
  pill/capsule shapes, arrow/chevron cues, active rings, pressed scale/ripple
  feedback, and distinct disabled styling.

## 6. Consistency with meaningful variation
Consistency means shared design tokens (colors, type roles, radii, spacing,
motion springs) and predictable interaction rules. It does **not** mean cookie-
cutter layouts: an onboarding hero, telemetry dashboard, product detail sheet,
roadmap list, and live timer should each take the geometry that serves its job.

## 7. Content is the interface
Always design with realistic stress data—never ideal 2-word placeholders:
- Long titles, multi-line Persian/Arabic/German translations, and mixed RTL/LTR
  strings (e.g., Persian sentence + English brand + price).
- Large numbers (`12,456`, `$8,200.28`, `118/76 mmHg`), zero states, missing
  thumbnails, and slow/offline data.
- Enlarged system font scales (`1.3x`–`1.5x`) and compact `360dp`-wide phones.

## 8. Feedback, control, and forgiveness
- Acknowledge every tap immediately (ripple, tactile scale, haptic tick,
  optimistic toggle).
- Show real progress for long jobs, cancellation when safe, **Undo** via
  Snackbar for reversible edits, and explicit consequence confirmation for
  irreversible actions.
- Make live/connected states explicit (e.g., `• Live`, `Auto mode •`, `Offline
  mode`).

## 9. Accessibility is foundational (never a post-hoc patch)
- Minimum `4.5:1` contrast for body text and `3:1` for large display text,
  icons, and meaningful chart strokes—verified against actual rendered
  gradients and translucent surfaces.
- Minimum `48×48dp` interactive hit target (even when the visible icon is
  `24dp` or a compact pill).
- Never rely on color alone for status (pair red/green/amber with arrows,
  icons, labels, or pattern hatching).
- Preserve logical screen-reader traversal order, explicit `contentDescription`
  for icon buttons, and respect system reduced-motion preferences.

## 10. Platform respect & interruption resilience
Honor Android system bars (edge-to-edge), predictive back gesture, IME keyboard
insets, scoped photo/document pickers, contextual permission prompts, and
process-death state restoration.

## 11. Trust, privacy, and honest states
Request permissions only at the moment a feature needs them and explain the
user benefit first. In finance, health, and personal productivity apps, offer
privacy-aware previews, clear offline/sync indicators, and transparent pricing
or confirmation summaries before commitment.

## 12. Measure real quality
Aesthetic appeal without usability fails. Evaluate every screen on:
- 2-second scannability & primary action clarity
- Task completion speed & error recovery
- Distinctiveness vs generic templates
- Light/dark, RTL, and font-scale resilience
- Real device frame rate & cold-start responsiveness

## Screen Design Brief Template
Before building any key screen, define:
- **Goal**: What single user job does this screen complete?
- **Visual Anchor**: What dominates the first glance?
- **Primary Action**: One clear CTA (and its thumb-zone placement).
- **Supporting Modules**: Max 2–4 purposeful content regions.
- **Entry & Exit Paths**: How users arrive, navigate deeper, and go back.
- **States**: Loading/skeleton, empty, error/offline, disabled, success.
- **Accessibility & RTL**: Contrast pairs, hit targets, mixed-direction text.
- **Adaptive Behavior**: Compact `360dp` phone vs `600dp+` tablet/foldable.
