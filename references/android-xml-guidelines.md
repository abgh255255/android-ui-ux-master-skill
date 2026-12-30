# Android XML Implementation Guidelines

Use this guide whenever working in a native Android XML codebase (Java or
Kotlin). Do not introduce Jetpack Compose into an XML codebase unless a
migration is explicitly requested.

## 1. Inspect before editing
Identify Gradle configuration, language (Kotlin/Java), `minSdk`/`targetSdk`,
AppCompat/Material versions, existing themes, navigation, and architecture.
Preserve project conventions unless there is a concrete defect to fix.

## 2. Resource organization
Use semantic resource names (never tied to a temporary visual color like
`blue_box_1`):
- `res/layout/` — XML layouts (screen, item, include, sheet)
- `res/drawable/` & `res/drawable-ldrtl/` — vector icons, shape/layer drawables,
  gradients, and RTL-mirrored asymmetric drawables
- `res/mipmap/` — adaptive launcher icons
- `res/values/` & `res/values-night/` — semantic colors, dimens, strings,
  styles, themes
- `res/values-fa/` (or other locales) — localized strings and script-specific
  typography styles
- `res/font/` — licensed font families
- `res/menu/` & `res/navigation/` — menus and navigation graphs

## 3. Modern Layout Construction
- Prefer `ConstraintLayout` for responsive bento grids, overlapping hero/sheet
  transitions, and flat hierarchies without deep nesting.
- Use `LinearLayout` or `FrameLayout` for simple single-axis or stacked blocks.
- Use `CoordinatorLayout` + `BottomSheetBehavior` or `NestedScrollView` when
  coordinating collapsing headers, sticky footers, or modal sheets.
- **Collapsing headers**: `CoordinatorLayout` + `AppBarLayout` + `MaterialToolbar`
  / `CollapsingToolbarLayout` with `app:liftOnScroll="true"`; avoid legacy
  scroll-listener header hacks.
- **Pull-to-refresh & pagination**: `SwipeRefreshLayout` wrapping `RecyclerView`,
  load-more via `RecyclerView.OnScrollListener` guarded by an `isLoadingMore`
  flag, with explicit *Loading / Retry / End* footer states.
- **Snap carousel / centered selector**: `ViewPager2` or `RecyclerView` +
  `PagerSnapHelper` / `LinearSnapHelper`; update neighbor scale/alpha via
  `OnScrollListener` using view properties only (no layout params per frame).
- **Drawer & account switcher**: `DrawerLayout` + `NavigationView` with a custom
  header (avatar `32–40dp`, 2-line account label, chevron); switch accounts in a
  `BottomSheetDialogFragment`; expandable rows via a dedicated drawable and
  preserved expanded state.
- **Tag/chip input**: `ChipGroup` + `Chip` with trimmed/deduplicated entries,
  accessible remove labels, and `≥48dp` touch targets.
- Reserve `clipChildren="false"` and `clipToPadding="false"` carefully on parent
  containers when implementing 3D subject-breakout hero cards or floating docks
  with soft shadows.

## 4. Dimensions, Shapes & Modern Surfaces in XML
- Use `dp` for layout and `sp` for text; centralize repeated spacing (`8/12/16/
  20/24dp`) and radii (`12/16/20/24/28dp`) in `dimens.xml`.
- **Atmospheric top wash**: Create a lightweight `<shape>` `<gradient
  android:type="radial" .../>` or linear fade drawable behind the top `35%` of
  the root `ConstraintLayout`—zero bitmap bloat, instant render, smooth across
  all densities.
- **Dark-mode specular hairline card**: Use `<layer-list>` or
  `MaterialCardView` with `app:cardBackgroundColor="@color/surface_container"`,
  `app:strokeWidth="1dp"`, `app:strokeColor="@color/outline_specular_rim"`, and
  `app:cardElevation="0dp"`.
- **Translucent glass fallback (XML)**: On API 31+, optional
  `RenderEffect.createBlurEffect(...)` may be applied to a dedicated backdrop
  view (never directly onto text!). On API < 31, use a high-legibility tinted
  translucent shape drawable (`85–92%` alpha) + `1dp` light stroke.
- **Custom gauges, dials & spline charts**: Build lightweight custom `View`
  subclasses using pre-allocated `Paint`, `Path`, and `RectF` objects initialized
  outside `onDraw()` (zero allocations in `onDraw()`!) with hardware-accelerated
  rounded stroke caps (`Paint.Cap.ROUND`).

## 5. RTL & Asymmetric Shadow Rules
- Always set `android:supportsRtl="true"` and prefer `start`/`end`
  (`paddingStart`, `paddingEnd`, `layout_marginStart`, `layout_marginEnd`,
  `layout_constraintStart_toStartOf`).
- Test mixed-direction strings, directional icons (`autoMirrored="true"` for
  arrows/chevrons, `false` for clocks/media play/checkmarks), and transitions.
- **Asymmetric `<layer-list>` offset shadows**: `<item android:left/right>`
  insets are physical and do **not** mirror automatically in RTL. Either provide
  a mirrored drawable under `drawable-ldrtl/` or match the physical shadow
  offset with physical `paddingLeft`/`paddingRight` so card content stays
  visually centered.

## 6. Themes, Styles & Critical Material3 Dual-Font Rule
- Use theme attributes (`?attr/colorSurface`, `?attr/colorPrimary`) and clean
  reusable styles.
- **Mandatory Material3/AppCompat dual font declaration**: Because
  `TextAppearance.Material3.*` and `Theme.Material3.*` define unprefixed
  `fontFamily` (`app:fontFamily`), which overrides `android:fontFamily` in
  `AppCompatTextHelper`, **always declare BOTH `android:fontFamily` and
  unprefixed `fontFamily`** in app themes, custom dialog themes, bottom-sheet
  themes, and `TextAppearance` styles (and `app:fontFamily` alongside
  `android:fontFamily` in layout XML overrides).
- Never call `textView.setTypeface(null, Typeface.BOLD)` on custom-font views;
  load and pass the custom `Typeface` explicitly.

## 7. Drawables & Custom Floating/Notched Navigation Chrome
- Prefer VectorDrawables over raster PNGs for UI icons; use `<shape>` drawables
  for pills, badges, and cards.
- **Layered active nav items (bubble + icon)**:
  - Do **not** rely on sibling `elevation` stacking (e.g., bubble at `8dp`,
    icon at `10dp` with `outlineProvider="none"`), which can occlude the icon
    across OEMs or render layers. Keep bubble and icon at `0dp` elevation so
    strict child draw order guarantees the icon renders on top, and apply the
    circular elevation + `ViewOutlineProvider` shadow to their parent container
    only while active.
  - Apply active/inactive icon tints explicitly with `SRC_IN`
    (`ImageViewCompat.setImageTintList` plus mutated `DrawableCompat.setTint`)
    and verify legibility against every tab's active bubble color in light and
    dark modes.

## 8. Lists, Cold-Start & Offline Content Performance (Battle-Tested)
- Use `RecyclerView` with `DiffUtil` / `ListAdapter`, stable IDs when helpful,
  and lightweight flat item layouts.
- Decode asset/disk bitmaps off the main thread with an `LruCache` and view-tag
  staleness checks in both `RecyclerView` rows and detail/practice screens.
- **Content-heavy offline apps (hundreds of bundled JSON units/lessons)**:
  - Never parse all full content JSON files on cold start with
    `org.json.JSONObject`, and never block the first screen on bulk SQLite
    seeding every launch.
  - Ship a compact pre-built index asset (e.g., `units_index.json` with
    metadata, counts, stage keys, and IDs) and stream-parse it with
    `android.util.JsonReader` so list/summary tabs render in tens of
    milliseconds.
  - Parse individual detail files lazily on demand with `JsonReader`, cache in
    memory, and prefetch the next item asynchronously (e.g., next flashcard).
  - Enable SQLite WAL (`enableWriteAheadLogging()`), skip redundant first-launch
    seeding once persisted (re-seeding only after user data reset or content
    version bump), and deduplicate repeated per-rebuild DB queries.
  - Lazy-instantiate non-visible bottom-navigation tab fragments on first visit
    instead of inflating and querying every tab inside `Activity.onCreate()`.

## 9. ViewBinding, Architecture & Insets
- Use ViewBinding; keep database, file I/O, and business logic out of
  Activities/Fragments.
- Handle edge-to-edge cleanly via `WindowCompat.setDecorFitsSystemWindows(window,
  false)` (or `enableEdgeToEdge()`) and `ViewCompat.setOnApplyWindowInsetsListener`
  for `statusBars`, `navigationBars`, `displayCutout`, and `ime`. Never hardcode
  status bar heights.
- Define full selector states (`pressed`, `focused`, `selected`, `disabled`)
  and `contentDescription` on interactive controls.

## 10. Pre-Release Validation Checklist
- Build `assembleDebug`, plus `assembleRelease` and `lintVitalRelease` before
  publishing.
- Verify bundled offline assets (JSON, images, audio variants, answer keys)
  have zero broken references.
- Inspect rendered screens on emulator/device across `360dp` and large screens,
  light & dark modes (pills/badges/active nav icons), font scaling, Persian/RTL
  (including offset shadows), keyboard overlap, and scroll clearance above
  floating docks.
- Verify input/autofill behavior (`android:autofillHints`, password managers,
  OTP paste never blocked), error-summary focus/announcement on multi-error
  submit, and that entered values survive failed submits.
- Verify `≥48dp` targets, `≥8dp` target gaps, stable pressed/selected bounds,
  decorative icons marked `importantForAccessibility="no"` beside text, and
  standalone meaningful icons labeled with `≥3:1` contrast.
- Verify auto-rotating banners/carousels provide pause/stop controls and stop on
  touch/reduced motion; measure scrim contrast against real backgrounds.

## 11. Modern Dependencies & Legacy Library Guard
- Prefer AndroidX, Material Components, ConstraintLayout, RecyclerView,
  ViewPager2, SwipeRefreshLayout, Coil, and MotionLayout over third-party widgets.
- Before adding any library, run the acceptance checklist in
  `references/modern-android-libraries.md` (maintenance, license, AGP/Gradle
  compatibility, RTL/TalkBack, APK size, token theming).
- Never introduce Bootstrap/Glyph icon fonts, `Android-ObservableScrollView`,
  old Java carousel/refresh frameworks, or 2015–2017 unmaintained widgets into a
  new or actively modernized project. Use Material Symbols vectors and native
  behavior primitives; migrate existing legacy dependencies incrementally.
