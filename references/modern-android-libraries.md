# Curated Modern Android UI Libraries & Dependency Guardrails

Prefer **platform and Material 3 primitives first**. Add a third-party UI
library only when it clearly reduces risk or effort compared with the native
option, and verify its current maintenance, license, RTL/TalkBack behavior, and
Compose BOM / AGP compatibility before recommending it.

## 1. Capability → Native First → Maintained Fallback

| Capability | Platform / Material 3 first | Maintained fallback (verify current release) | Notes |
| --- | --- | --- | --- |
| **Adaptive navigation** | Compose `NavigationSuiteScaffold`, `ListDetailPaneScaffold`; `NavigationBar`, `NavigationRail`, `ModalNavigationDrawer` | Navigation Compose / Navigation 3; XML `BottomNavigationView`, `NavigationRailView`, `DrawerLayout` + `NavigationView`, Navigation component | Use window size class; never stretch a phone bottom bar onto tablets. |
| **Pager & snap carousel** | Compose Foundation `HorizontalPager` / `VerticalPager` + `rememberSnapFlingBehavior`; XML `ViewPager2` or `RecyclerView` + `PagerSnapHelper` | — | Accompanist Pager is deprecated (merged into foundation). |
| **Pull-to-refresh** | Compose Material 3 `PullToRefreshBox` + `PullToRefreshDefaults.Indicator`; XML `SwipeRefreshLayout` | `SmartRefreshLayout` only in existing XML codebases already using it | New projects should not add the old Java framework. |
| **Lists, grids, masonry** | Compose `LazyColumn`, `LazyRow`, `LazyVerticalGrid`, `LazyVerticalStaggeredGrid`; XML `RecyclerView` + `ListAdapter`/`ConcatAdapter`, `StaggeredGridLayoutManager` | — | Stable `key`/`contentType`, `DiffUtil`, `clipToPadding="false"` for floating docks. |
| **Image loading** | Platform `BitmapFactory`/`ImageDecoder` for local assets | **Coil** (`coil-compose` / `coil` for XML) as default; `Landscapist` (Compose) for transformations/placeholders | Exact sizing, crossfade, placeholder + error states, off-main-thread decode & caching. |
| **Charts** | Custom Canvas (`Modifier.drawWithCache`) / custom `View` with pre-allocated `Paint`/`Path` for bespoke gauges, rings, sparklines | **Vico** (Compose charts with axes/zoom); legacy XML `MPAndroidChart` only if already present | Every chart answers one question with units, scale, and accessible summary. |
| **Motion & shared transitions** | Compose `AnimatedContent`, `AnimatedVisibility`, `SharedTransitionLayout`, `Modifier.animateItem`; XML `MotionLayout`, `DynamicAnimation` (`SpringAnimation`/`FlingAnimation`) | Lottie (`lottie-compose` / `lottie`) for vector micro-animations | Respect reduced motion; animate transform/alpha only, never layout bounds. |
| **Blur / glass surfaces** | `Modifier.blur` (Compose) / `RenderEffect` on API 31+ with opaque/tinted fallback | Optional Compose blur library only after verifying API 31+ behavior & perf | Never blur foreground text; guarantee ≥4.5:1 contrast over scrims. |
| **Icons** | Material Symbols / VectorDrawables / `androidx.compose.material.icons` | Android-Iconics when multi-pack icons are a real product requirement (e.g., existing MaterialDrawer setups) | No icon fonts (Glyph/Bootstrap) and no emoji as structural icons. |
| **Complex account-switcher drawer** | Compose `ModalNavigationDrawer` / `PermanentNavigationDrawer` + `NavigationDrawerItem`; XML `DrawerLayout` + `NavigationView` | **MaterialDrawer** (active Kotlin, XML views) only for existing XML/View-based projects | Do not mix into pure Compose apps. |
| **Media playback / camera** | Media3 (`ExoPlayer`, `MediaSession`); CameraX + ML Kit for scanning | — | Handle audio focus, lifecycle, and permission denials gracefully. |
| **Auth, permissions, autofill** | Activity Result APIs, Credential Manager / passkeys, AndroidX Biometric, Android Autofill hints | — | Accompanist Permissions is deprecated; never block paste or password managers. |
| **State & lifecycle** | `ViewModel`, `StateFlow` + `collectAsStateWithLifecycle()`, `rememberSaveable`, `SavedStateHandle` | Hilt/Koin for DI if the project already uses them | Immutable UI state, unidirectional data flow. |
| **Testing & previews** | Compose `@Preview` (phone, font scale, RTL, tablet), `compose-ui-test-junit4`; Espresso/RecyclerView tests for XML | Roborazzi / Paparazzi for optional screenshot regression | Never claim visual QA without rendering. |

## 2. Dependency Acceptance Checklist

Before adding or recommending any UI library, confirm:

- [ ] **Maintained**: release/commit within the last ~12 months, active issue triage, no abandoned "beta forever" status.
- [ ] **Compatible**: current Gradle/AGP namespace, Kotlin/Compose compiler or Compose BOM alignment, `minSdk` compatibility; no transitive `com.android.support` or dead JCenter dependencies.
- [ ] **Licensed**: Apache-2.0 / MIT (or product-approved license), with attribution if required.
- [ ] **Native-first**: the library only wraps a capability Material 3/AndroidX does not already provide cleanly.
- [ ] **Accessible & RTL**: exposes semantics/TalkBack, supports RTL mirroring, dark/light theming via resources/tokens, and font scaling.
- [ ] **Lean**: no oversized native binaries or extra SDKs for a single screen; check method count/APK impact.
- [ ] **Visually coherent**: can adopt our color/shape/typography tokens instead of forcing a foreign design language.

## 3. Legacy Watchlist (Use Ideas, Not Dependencies)

| Source / library | Status | Guidance |
| --- | --- | --- |
| `Bearded-Hen/Android-Bootstrap` | Legacy (Java, 2021) | Bootstrap web look + Glyph icon font. Never use in new Android projects; take only form/button completeness checklists. |
| `ksoichiro/Android-ObservableScrollView` | Legacy (Java, 2021) | Replace with `AppBarLayout` `liftOnScroll` / CoordinatorLayout or Compose scroll behaviors. |
| `opendigg/awesome-github-android-ui` | Stale snapshot (2017) | Useful only to recall component categories; re-verify every candidate library from scratch. |
| `wasabeef/awesome-android-ui` | Curated, occasionally updated | Useful taxonomy + Jetpack Compose section; apply the acceptance checklist and prefer Compose-first entries. |
| `yarolegovich/DiscreteScrollView` | Unmaintained (Java) | Translate centered snap/scale interaction to Compose Pager / `PagerSnapHelper`. |
| `scwang90/SmartRefreshLayout` | Legacy Java framework | Existing XML projects only; new apps use M3 `PullToRefreshBox` / `SwipeRefreshLayout`. |
| `mikepenz/MaterialDrawer` | Actively maintained (Kotlin, XML views) | Valid fallback for complex View-based drawers; use M3 drawers in Compose projects. |
| `Gurupreet/ComposeCookBook` | Active Compose catalog/demos | Mine component, template, and demo patterns (charts, carousel, chips, cascade menu, onboarding, payment/PIN flows); rewrite with current BOM APIs and tokens. |
| `nextlevelbuilder/ui-ux-pro-max-skill` | Active design-intelligence skill | Borrow process ideas (design dials, persisted master brief, priority-ranked pre-delivery checklist, RTL compatibility levels); keep this skill Android-native and lightweight. |
