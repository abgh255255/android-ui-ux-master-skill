# Android UI/UX Anti-Patterns (Legacy, Modern & Implementation Traps)

Use this checklist to spot and eliminate design clichés, modern visual
gimmicks that hurt usability, and real Android engineering failures.

## 1. Visual & Aesthetic Anti-Patterns
1. **Generic template dashboard**: Repeating "Good morning + 4 identical KPI
   cards + 2×2 shortcut grid + bottom bar" regardless of what the app actually
   does.
2. **2015 Legacy Flat relapse**: Solid harsh colored header bars, `0–4dp` boxy
   cards, cramped `8dp` margins, hamburger drawer hiding primary tabs, and flat
   square `SIGN IN` / `CANCEL` buttons.
3. **Card inflation**: Wrapping every tiny label or single setting inside its
   own elevated rounded card instead of clean typography and grouped sections.
4. **Illegible glassmorphism**: Translucent cards over busy high-contrast
   photography or text without a dark/light contrast scrim or API < 31 opaque
   fallback.
5. **Neon soup & glow overload**: Putting saturated ambient glows, rainbow
   gradients, or neon borders on every tile until nothing stands out.
6. **False luxury**: Pure `#000000` background + gold accents + heavy drop
   shadows slapped onto a utility or clinic app with zero product fit.
7. **Token mismatch on badges/pills**: Putting soft-container text
   (`primary_soft_text` / `on_primary_container`) on a solid `primary` fill,
   breaking legibility in light and dark modes.
8. **White icon on pastel/bright active bubble**: Placing a white icon on a
   volt yellow, light mint, or pale lavender active dock circle instead of dark
   ink (`#111216`).
9. **Invisible active nav icons**: Stacking sibling views with competing
   `elevation` values or fragile tinting so an active bubble covers or blends
   with its icon.
10. **Inconsistent icon families**: Mixing thin outlined strokes, chunky filled
    icons, 3D renders, and raw system emojis inside the same bar or grid.
11. **Decorative meaningless charts**: Fake waves, unlabeled rings, or graphs
    without units, scale, or an actionable question they answer.
12. **Overloaded hero**: Oversized decorative banner pushing the user's real
    next action completely below the fold.
13. **Web-Bootstrap / icon-font look**: Bootstrap-style input groups, Glyph icon
    fonts, or raw emoji used as structural icons instead of Material Symbols
    vectors and Material 3 components.

## 2. UX & Interaction Anti-Patterns
1. **Mystery-meat navigation**: Unfamiliar icon-only tabs/actions with no label
   and no affordance.
2. **Permission ambush**: Firing 3–4 system permission dialogs at first launch
   before showing any product value.
3. **Forced non-skippable onboarding**: Blocking users behind a 5-page marketing
   slideshow when they just want to start a task.
4. **Dead decorative controls**: Search bars, notification bells, toggles, or
   buttons that look interactive but do nothing.
5. **Blank AI prompt box**: Showing an empty AI chat/voice screen with zero
   suggested starter chips or clear state feedback.
6. **Gestures with zero accessible fallback**: Swipe-to-start sliders or radial
   dials that cannot be operated via tap/button or TalkBack.
7. **Lost state & confirmation fatigue**: Dropping form text on error/rotation,
   or popping confirmation modals for harmless toggles while offering no Undo
   for destructive deletes.
8. **Missing non-happy states**: Blank white screen while loading, empty list
   with no guidance, or generic "Error occurred" with no retry button.
9. **Guilt-driven gamification**: Punishing legitimate breaks in adult learning
   or wellness apps with harsh red streak-loss warnings.
10. **Blocking paste or password managers**: Cancelling paste in password/OTP/
    confirmation fields, ignoring `autofillHints`, or wiping valid input after a
    failed submit.
11. **Auto-rotating content with no control**: Carousels/loops that advance
    without a visible pause/play control, keep running on touch, or ignore
    reduced-motion settings.
12. **Layout-shifting press states**: Scale/ripple transitions that move
    surrounding content or jitter; slow press feedback (>150ms) or disabled
    states indistinguishable from enabled ones.
13. **Navigation & gesture overreach**: Hiding primary 3–5 tabs in a drawer on
    compact phones, cascading menus deeper than 2 levels, pull-to-refresh
    enabled on static screens, or an endless refresh spinner blocking content.

## 3. Layout & Ergonomic Anti-Patterns
1. **Top-heavy primary actions**: Putting the most frequent daily CTA in the
   top corner where a one-handed thumb cannot reach it.
2. **Floating dock / sticky footer clipping**: Last list item or bottom button
   hidden underneath a floating capsule nav bar or sticky CTA bar.
3. **Phone-stretched tablet UI**: Stretching a single-column phone card across
   a `900dp` tablet screen instead of adopting a Navigation Rail and multi-pane
   or multi-column layout.
4. **Left/right hardcoding in RTL**: Using `left`/`right` margins, gravity, or
   unmirrored `<layer-list>` offset shadows in Persian/Arabic screens.
5. **Tiny touch targets**: `<48dp` close buttons, calendar days, filter chips,
   or stepper +/- controls.
6. **Clipped localized text**: Fixed-width pills or single-line headlines that
   truncate crucial Persian/localized words at `360dp` width or `1.3x` scale.
7. **Nested scrolling traps**: Two vertical scrollables fighting for touch
   events without clear ownership.

## 4. Android Implementation Anti-Patterns (XML & Compose)
1. **Incomplete Material3 XML font override**: Setting only `android:fontFamily`
   on a `TextAppearance.Material3.*` style (missing unprefixed `fontFamily`),
   or calling `setTypeface(null, BOLD)` which silently falls back to system
   fonts.
2. **Negative letter-spacing on Persian/Arabic**: Applying `-0.02em` display
   tracking to RTL cursive scripts, breaking connected letter shaping.
3. **Cold-start main-thread blocking**: Parsing hundreds of full JSON assets
   with `org.json.JSONObject`, bulk-seeding SQLite on every launch, decoding
   large bitmaps on UI thread, or eagerly inflating all bottom-nav tabs in
   `onCreate()`.
4. **Compose recomposition storms**: Allocating `Brush`/`Path` inside `Canvas`
   without `drawWithCache`, reading animated scroll offsets at composition time
   instead of inside `graphicsLayer { }`, or omitting `key` in `LazyColumn`.
5. **Blurring text directly**: Applying `Modifier.blur` to a parent card that
   contains foreground labels instead of an isolated background layer.
6. **Hardcoded system bar heights**: Using `24dp` or `48dp` static padding
   instead of real `WindowInsets`.
7. **Unverified visual QA claims**: Claiming a screen looks great or passed
   RTL/dark-mode QA without actually building and inspecting rendered output.
8. **Compose state & effect leaks**: Keeping mutable state hidden inside UI
   composables, using plain `remember` for state that must survive rotation,
   `LaunchedEffect(Unit)` with stale keys, or missing `DisposableEffect` cleanup.
9. **Legacy dependency imports in new code**: Adding Bootstrap/Glyph icon fonts,
   `Android-ObservableScrollView`, or old Java carousel/refresh frameworks to
   new Compose/AndroidX projects instead of native primitives and verified
   modern libraries (`references/modern-android-libraries.md`).

## Correction Method
For every defect found:
1. State the exact **user harm** (legibility, reachability, latency, confusion).
2. Identify the **root cause** (token pair, layout hierarchy, draw order, thread).
3. Apply the **smallest structural fix**—not a brittle visual hack.
4. Re-verify across `360dp`, dark/light, RTL, and `1.3x` font scale.
