# Mobile UX Patterns, Flows & Interaction Guidance

## 1. Navigation & Orientation
- Keep top-level destinations limited (3–5 peers) and mutually exclusive.
- Preserve scroll position and sub-stack state when switching bottom tabs.
- Ensure predictable system back behavior (back dismisses sheets/search before
  leaving a screen, and returns cleanly from detail views).
- Never bury critical daily actions inside overflow menus or hidden drawers.

## 2. Progressive Onboarding & Personalization
- **Show value before walls**: Let users feel the product immediately; keep
  onboarding to 1–3 crisp screens with a visible `Skip` affordance whenever
  account creation is not strictly mandatory.
- **Interactive goal/interest selection**: Replace passive marketing carousels
  with lightweight single-tap personalization cards (e.g., *"What's your
  fitness focus?"*, *"Pick your learning interests"*) that immediately tailor
  the home screen.
- **Contextual permissions**: Request camera, location, notification, or
  microphone access only at the exact moment the user taps the feature that
  needs it—paired with a 1-line explanation of the benefit and graceful fallback
  if denied.

## 3. Authentication & Account Flows
- Keep login/sign-up airy and low-friction: social SSO options + clear email/
  password inputs with visible show/hide toggle, inline `Forgot Password`, and
  a single dominant CTA.
- Use Android Autofill hints (`autofillHints`), Credential Manager / passkey
  support, and password-manager-friendly fields. Never reset typed email on a
  wrong password error; pair biometrics with a PIN/password fallback.
- **Never block paste** in password, email confirmation, or OTP fields—validate
  pasted values instead. OTP inputs should accept SMS autofill/one-time-code
  paste into segmented boxes and advance/auto-submit predictably.
- If a cognitive alternative (e.g., security question / email link) exists,
  offer it without hiding the primary login path.

## 4. Forms, Booking & Checkout UX
- Match keyboard input types (`email`, `numberDecimal`, `phone`, `search`) and
  IME action buttons (`Next`, `Done`, `Search`).
- Keep field labels **persistent**—never rely solely on disappearing placeholders.
- **Validation timing & recovery**: Don't show errors on first keystroke or on
  leaving an untouched empty field; validate filled fields on blur and required
  fields on submit. Use forgiving input normalization (trim spaces, accept
  hyphens/brackets in phone numbers/cards, preserver accents/apostrophes).
- **Never block paste** in any input. Clear inline errors the moment a corrected
  value passes validation (including dependent confirms). On failed submit keep
  every entered value (secrets may be excluded) and never reload an empty form.
- Validate close to the error source with actionable recovery copy (*"Card
  expired — check MM/YY"* instead of *"Invalid input"*). For multi-error
  submits, focus and announce a linked error summary (or the first invalid field)
  via a TalkBack live region so users aren't left hunting.
- **Payment / card & PIN microflows**: Auto-format card groups, detect brand,
  use numeric keyboards, show card errors inline, and keep PIN/OTP cells
  segmented with paste + autofill support; give haptic reject feedback on wrong
  submission without clearing valid fields.
- For appointment booking or checkout: show the selected item/provider summary,
  clear total amount, transparent fees, and a clear post-action confirmation
  receipt with next step (`View Booking`, `Track Order`, `Done`).

## 5. Search, Filtering & Discovery
- Make active query and applied filter count clearly visible (`Price`, `Brand`,
  `Year`, `Sort by: Popular`).
- Provide one-tap filter removal (`Reset filters`) and live result counts
  (`1,286 Cars Found`).
- Distinguish clearly between *No content yet* vs *No results matching your
  filters* (with a direct `Clear Filters` action).
- Preserve search scroll position when opening and returning from a result.

## 6. AI Assistant & Voice Interaction UX
- **Zero blank-page intimidation**: Always seed AI inputs with 2–4 contextual
  quick-prompt chips (`Week Summary`, `Create New Plan`, `Explain Mistake`)
  tailored to the user's current screen.
- **Visible state & boundaries**: Clearly show listening, thinking/streaming,
  error/retry, and usage limits (`16 Prompts left`) when applicable.
- **Multimodal parity**: Pair voice orbs with a fast text/keyboard fallback so
  users in noisy or quiet environments are never blocked.

## 7. Feedback, Loading & Long-Running Tasks
- **Skeletons over generic spinners**: Use shape-matched shimmer placeholders
  whenever layout geometry is known; reserve indeterminate spinners for tiny
  button-inline states, and don't flash a spinner for near-instant work—use
  stable busy state / accessible announcements instead.
- **Actionable feedback**:
  - Inline validation for form fields.
  - `Snackbar` (positioned above floating docks!) for brief confirmations and
    **Undo** on reversible actions (archived item, completed task, removed item).
  - Confirmation dialog strictly for irreversible destructive actions, with
    explicit consequence labels (`Delete Project` / `Keep`, never ambiguous
    `OK` / `Cancel`).
- **Long jobs (uploads, AI transcription, exports, workouts)**: Show current
  stage, real progress, safe cancellation, and process-death recovery.
- **Press & disabled clarity**: Interactive elements respond within `80–150ms`
  with ripple/opacity/elevation feedback without changing layout bounds.
  Disabled controls remain clearly labeled and visibly distinct from enabled
  ones—not just lower opacity that fails contrast.

## 8. Empty, Error & Offline-First States
Every screen must handle all four non-happy states deliberately:
1. **Empty (first-time)**: Friendly minimal visual + 1-line explanation of what
   will appear here + 1 clear primary CTA to create/import/explore.
2. **Error (recoverable)**: Plain explanation of what failed + reassurance that
   user data is safe + primary `Retry` button preserving input context.
3. **Offline**: Non-blocking subtle status pill (`Offline — showing cached
   lessons`) rather than a full-screen blocker whenever local data is usable.
4. **Milestone / Success**: Celebrate meaningful user achievements (completed
   unit, personal record, level up) cleanly with a single forward CTA—never
   punish legitimate breaks with guilt-inducing streak losses.

## 9. Accessibility, Touch & Localization Checklist
- **Touch targets & spacing**: `≥48dp` hit area on every interactive control
  (expand hit area when the glyph is smaller) with `≥8dp` spacing between
  adjacent targets. Keep vertical scroll primary; horizontal swipe carousels
  must not fight system back-edge gestures.
- **Contextual semantics**: Hide decorative icons beside visible text from the
  accessibility tree; give meaningful standalone icons a clear label and
  icon-only controls an accessible name plus selected/pressed/expanded state.
  Meaningful icons and control boundaries maintain `≥3:1` contrast.
- **Modal & dialog focus**: Move TalkBack focus into a modal on open, keep
  background content unreachable while open, dismiss via back/outside tap, and
  return focus to the trigger on close.
- **Never color alone**: Pair selection, error, stock, and chart states with a
  shape/icon/text cue. Use official, unmodified brand logos with proper clear
  space.
- **Measured scrims**: Measure composed contrast against the real background
  (photography, gradients, glass) and strengthen the scrim until text stays
  `≥4.5:1`; never reuse a fixed opacity guess.
- Logical TalkBack focus order across bento grids, overlapping sheets, and
  sticky bottom bars. Auto-rotating carousels/content provide pause/stop
  controls and stop on touch or reduced motion.
- Never concatenate translated sentence fragments; use Android string format
  placeholders (`%1$s`, `%2$d`) and `<plurals>`.
- Use locale-aware currency, date, time, and number formatting, and verify full
  RTL mirroring across mixed-direction content (declare `full` / `partial` /
  `caveats` in the project brief).
