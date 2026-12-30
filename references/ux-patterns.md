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
- Use Android Autofill hints (`autofillHints`) and Credential Manager / passkey
  support where appropriate. Never reset typed email on a wrong password error.

## 4. Forms, Booking & Checkout UX
- Match keyboard input types (`email`, `numberDecimal`, `phone`, `search`) and
  IME action buttons (`Next`, `Done`, `Search`).
- Keep field labels persistent (never rely solely on disappearing placeholders).
- Validate close to the error source with actionable recovery copy (*"Card
  expired — check MM/YY"* instead of *"Invalid input"*).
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
  button-inline states.
- **Actionable feedback**:
  - Inline validation for form fields.
  - `Snackbar` (positioned above floating docks!) for brief confirmations and
    **Undo** on reversible actions (archived item, completed task, removed item).
  - Confirmation dialog strictly for irreversible destructive actions, with
    explicit consequence labels (`Delete Project` / `Keep`, never ambiguous
    `OK` / `Cancel`).
- **Long jobs (uploads, AI transcription, exports, workouts)**: Show current
  stage, real progress, safe cancellation, and process-death recovery.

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

## 9. Accessibility & Localization Checklist
- Explicit `contentDescription` for meaningful icons/images; mark decorative
  glows/illustrations as non-important for accessibility.
- Logical TalkBack focus order across bento grids, overlapping sheets, and
  sticky bottom bars.
- Never concatenate translated sentence fragments; use Android string format
  placeholders (`%1$s`, `%2$d`) and `<plurals>`.
- Use locale-aware currency, date, time, and number formatting, and verify full
  RTL mirroring across mixed-direction content.
