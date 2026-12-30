# Complete State Patterns & Micro-Flows

Great Android apps feel polished not on the ideal happy-path mockup, but in
how gracefully they handle loading, emptiness, offline drops, filtering,
booking, and celebration.

## 1. Skeleton & Loading States
- **Match final geometry**: Mirror the exact card corners (`20–24dp`), avatar
  circles, and text line widths of the real layout using low-contrast tonal
  blocks (`surface_container_high`) with a gentle slow shimmer (`1400ms`,
  disabled when reduced motion is enabled).
- **Never block the entire screen** if cached/offline data is already
  available: render cached content immediately and display a subtle top or
  inline sync indicator.
- **Inline button loading**: Preserve button width, replace label with a small
  `20dp` circular progress indicator in `on_primary`, and disable duplicate
  taps.

## 2. Empty States (Actionable, Never Blank)
Structure every empty state with 3 calm elements centered in the content area:
1. Soft themed icon or lightweight vector spot (`64–80dp`, never an oversized
   billboard).
2. Clear 1-line headline + 1-line explanation (*"No saved workouts yet — star
   any routine to build your quick library"*).
3. One clear primary CTA pill (*"Explore Workouts"*).
- **Search no-results variant**: Echo the query/active filter count and offer a
  direct `Clear Filters` pill.

## 3. Error & Offline Recovery States
- **Inline / Non-blocking offline banner**: Compact pill at the top (`Offline —
  changes will sync automatically`) so users can keep reading, reviewing
  flashcards, or drafting notes.
- **Recoverable load failure**: Calm state card explaining what failed without
  stack traces, reassuring that user work is safe, with a primary `Try Again`
  pill and secondary `Check Settings` / `Use Offline` option when applicable.
- **Form validation error**: Highlight offending field with `error` border +
  `1dp` icon + concise fix instruction directly beneath the field; keep all
  entered values intact.

## 4. Milestone, Level-Up & Checkout Success Modals
- **Learning Milestone / Level-Up**:
  - Celebratory badge/trophy crest (`Level 3 — Great Learner`), concise summary
    of real accomplishments with green checkmarks (`Complete 20 lessons ✓`,
    `Score 90% in quizzes ✓`, `Read 5 books 3/5`), and one dominant `Continue`
    or `Share Achievement` pill.
- **Payment / Booking Confirmed**:
  - Clean modal or full-screen receipt with soft success icon, concise key-
    value summary (item/doctor, date/time, total paid, reference ID), and clear
    `Done` + secondary `View Receipt / Add to Calendar` action.

## 5. Filter, Booking & Review Bottom Sheets
- **Multi-Filter Bottom Sheet**:
  - Drag handle + header (`Filter` + trailing `Reset filter` text button).
  - Wrapping category chips (multi-select tonal -> solid primary).
  - Dual-thumb range slider (`Price $200 — $2,000`) with live tabular value
    labels.
  - Sticky bottom `Apply Filters (24)` CTA showing live match count.
- **Review / Rating Bottom Sheet**:
  - Large tappable 5-star row (`48dp` targets, haptic tick on tap), optional
    quick-tag chips (`Fast`, `Helpful`, `Clear`), multiline comment box with
    `imePadding()`, and `Submit Review` pill.

## 6. Destructive Confirmation Dialog
- Use only for irreversible actions (deleting account, wiping local progress,
  canceling a paid booking).
- Title names the exact action (*"Reset all learning progress?"*).
- Body states exact consequences (*"Your 14-day history and quiz scores on this
  device will be permanently removed."*).
- Explicit button labels: muted `Keep Progress` + error-styled `Reset Progress`
  (never generic `Cancel` / `OK`).
