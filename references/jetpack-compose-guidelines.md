# Jetpack Compose Implementation Guidelines (Material 3 / Expressive)

Use this guide whenever building or modernizing a Jetpack Compose Android app.
Follow idiomatic declarative state management, edge-to-edge layouts, and zero-
jank drawing.

## 1. Modern Material 3 Theme & Token Architecture
- Define a dedicated `DesignTokens` layer wrapping `MaterialTheme`:
  - Standard `ColorScheme` (`primary`, `onPrimary`, `surfaceContainerLow`,
    `surfaceContainer`, `surfaceContainerHigh`, `outlineVariant`, etc.).
  - Extended semantic tokens via `CompositionLocalProvider` (`LocalAppColors`,
    `LocalAppSpacing`, `LocalAppShapes`) for brand accents, specular rims
    (`outlineSpecular`), atmospheric washes, positive/warning/info pairs, and
    glass surface alpha tiers.
- Never hardcode hex values or raw `FontFamily.Default` inside composables;
  pull from `MaterialTheme` or `AppTheme` tokens.

## 2. Edge-to-Edge & System Insets (Mandatory)
- Call `enableEdgeToEdge()` in `ComponentActivity.onCreate()` before
  `setContent {}`.
- Configure `WindowInsetsControllerCompat` (`isAppearanceLightStatusBars` /
  `isAppearanceLightNavigationBars`) to match the actual top wash and bottom
  surface luminance—not just dark-mode boolean!
- Handle insets gracefully:
  - Let top atmospheric gradients draw behind `statusBars`, while pushing top
    header content down via `Modifier.statusBarsPadding()`.
  - Anchor floating capsule docks above the gesture bar via
    `Modifier.navigationBarsPadding().padding(bottom = 12.dp)` and pass bottom
    `contentPadding` to `LazyColumn`/`LazyVerticalGrid` so list items scroll
    smoothly behind the dock and stop cleanly above it.
  - Use `Modifier.imePadding()` on forms, chat/AI composers, and modal sheets.

## 3. High-Craft Surfaces, Ambient Washes & Safe Glassmorphism
- **Localized Ambient Top Wash**: Draw with `Modifier.drawWithCache` using
  `Brush.radialGradient` or `Brush.verticalGradient` on the root `Box` so
  gradients allocate once per size change, never per recomposition!
- **Dark Specular Rim Card**:
  ```kotlin
  Surface(
      shape = RoundedCornerShape(24.dp),
      color = AppTheme.colors.surfaceContainer,
      border = BorderStroke(
          width = 1.dp,
          brush = Brush.verticalGradient(
              listOf(Color.White.copy(alpha = 0.16f), Color.White.copy(alpha = 0.03f))
          )
      )
  ) { /* content */ }
  ```
- **Safe Glassmorphism (API 31+ with Automatic Fallback)**:
  - Apply `Modifier.blur(radius)` ONLY to a dedicated background/backdrop layer
    on `Build.VERSION.SDK_INT >= Build.VERSION_CODES.S`—never blur the
    foreground text container itself.
  - On API < 31 (or when high-legibility/reduced-transparency is needed), fall
    back automatically to a `88–92%` opaque tinted scrim + `1dp` specular rim
    so text contrast stays ≥4.5:1 across every Android device.

## 4. Custom Gauges, Radial Dials & Charts in `Canvas`
- Always wrap `Canvas` or `Modifier.drawBehind` inside `Modifier.drawWithCache`
  when creating `Brush`, `Path`, or `PathEffect` objects.
- Use `Stroke(width = ..., cap = StrokeCap.Round)` for modern semi-circular
  gauges, concentric activity rings, and spline charts.
- Pair gesture-driven radial dials (`pointerInput(Unit) { detectDragGestures }`)
  and swipe-to-start sliders with `Modifier.semantics` (`progressBarRangeInfo`,
  `setProgress`, or `onClick`) and flanking `-`/`+` buttons so TalkBack and
  switch-access users have full control.

## 5. Adaptive Layouts (`WindowSizeClass` & Navigation Suites)
Never stretch phone layouts onto tablets or foldables:
- Inspect `currentWindowAdaptiveInfo().windowSizeClass` (`COMPACT`, `MEDIUM`,
  `EXPANDED`).
- Switch top-level chrome automatically:
  - `COMPACT` (`<600dp`): Floating capsule dock or bottom navigation bar.
  - `MEDIUM` / `EXPANDED` (`≥600dp`): Start `NavigationRail` or permanent
    drawer + multi-column bento grids / List-Detail dual panes (e.g., tablet
    analytics dashboard with persistent sidebar).
- Constrain readable forms and articles on wide screens (`widthIn(max = 560.dp)`).

## 6. State Management, Recomposition & Performance Guards
- **Stateless UI by default**: Keep composables small, pure, and stateless where
  possible—hoist state and pass immutable `@Immutable` UI state models down and
  lambda events up. Never put repository/network/business logic inside a UI
  composable; collect `ViewModel` state via `collectAsStateWithLifecycle()`.
- **State & effect rules**: Use `remember` only for transient UI state;
  `rememberSaveable` for state that must survive configuration/process death;
  `derivedStateOf` for state computed from other state; `LaunchedEffect(key)`
  with real keys for side effects; `rememberUpdatedState` when a long-lived
  effect captures a changing callback; and `DisposableEffect` for cleanup.
- **Avoid recomposition storms**:
  - Pass state lambdas (`() -> Float`) into animated or scroll-driven
    modifiers (`Modifier.graphicsLayer { alpha = progressProvider() }`,
    `Modifier.offset { ... }`) to defer reads to layout/draw phases.
  - Always provide stable `key = { item.id }` and `contentType` in `LazyColumn`
    / `LazyRow` / `LazyVerticalGrid`; use `Modifier.animateItem()` for list
    reorders instead of rebuilding adapters.
  - Wrap expensive derived calculations in `remember(keys) { ... }` or
    `derivedStateOf { ... }`.
- **Async images**: Use Coil (`AsyncImage`) with exact sizing, crossfade, and
  meaningful placeholder/error states—never decode bitmaps on the UI thread.
- **Lazy tabs**: Preserve tab scroll/UI state without eagerly querying backend
  data for unvisited tabs on cold start.

## 7. RTL, Persian Typography & Accessibility in Compose
- Android automatically flips `LocalLayoutDirection` for RTL locales; use
  `Arrangement.Start` / `End`, `Alignment.Start` / `End`, and
  `padding(start = ..., end = ...)`.
- Force explicit `LayoutDirection.Ltr` via `CompositionLocalProvider` ONLY on
  strictly LTR widgets inside RTL screens (e.g., code blocks, credit card
  numbers, IPA phonetics, raw URLs, or numeric phone inputs).
- Map all Persian font weights cleanly in `FontFamily(Font(R.font.vazir_regular,
  FontWeight.Normal), ...)` and verify Persian ascenders/descenders do not clip
  when adjusting `lineHeight` or `PlatformTextStyle`.
- Enforce `Modifier.sizeIn(minWidth = 48.dp, minHeight = 48.dp)` or
  `minimumInteractiveComponentSize()` on every custom icon button, pill, and
  floating dock item.

## 8. Modern Compose Component APIs (Native-First)
Prefer Foundation/M3 APIs over deprecated Accompanist or legacy Java widgets:
- **Snap carousel / discrete picker**: `HorizontalPager` / `VerticalPager` +
  `rememberPagerState` + `graphicsLayer` transforms, or `LazyRow` +
  `rememberSnapFlingBehavior(LazyListSnapLayoutInfoProvider(...))`.
- **Pull-to-refresh**: Material 3 `PullToRefreshBox(isRefreshing, onRefresh)`
  with `PullToRefreshDefaults.Indicator`; paginate via `derivedStateOf` on
  `LazyListState.layoutInfo` + `snapshotFlow` (no duplicate triggers).
- **Masonry & chips**: `LazyVerticalStaggeredGrid` for varied media feeds only;
  `FlowRow` + `InputChip`/`FilterChip` for tag input; `BadgedBox` for capped
  badges (`99+`).
- **Collapsing chrome**: `LargeTopAppBar` / `MediumTopAppBar` +
  `exitUntilCollapsedScrollBehavior`; custom scroll effects via
  `NestedScrollConnection`.
- **Adaptive shells & drawers**: `NavigationSuiteScaffold`,
  `ListDetailPaneScaffold`, `NavigationRail`, `ModalNavigationDrawer` /
  `PermanentNavigationDrawer` + `NavigationDrawerItem`, with account switching
  in a `ModalBottomSheet`.
- **Recipes & migration details**: `references/modern-interaction-patterns.md`;
  library selection & dependency checks: `references/modern-android-libraries.md`.

## 9. Previews & Visual QA
- Add `@Preview` functions covering:
  1. `360dp` compact phone (light & dark)
  2. `fontScale = 1.35f` enlarged typography
  3. RTL Persian locale (`locale = "fa"`)
  4. Tablet (`DEVICE = Devices.TABLET`) for key dashboards
- Build with `assembleDebug` (and `assembleRelease` + `lintVitalRelease` before
  shipping) and inspect rendered emulator screenshots whenever available.
