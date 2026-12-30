# Modern Android Interaction Patterns (Legacy-to-Native Translation)

Modern Android interactions should be built from **Material 3 + Compose/XML
platform primitives and design tokens**, not by adding unmaintained 2015–2021
Java libraries. Each pattern below preserves the proven ergonomic idea from
earlier Android UI libraries while mapping it to current idiomatic code,
accessible fallbacks, and RTL-safe behavior.

## 1. Centered Discrete Selector & Snap Carousel (Peek · Pick · Page)

Best for featured cards, date/size/option pickers, onboarding panels, or media
decks where one item is clearly active.

- **Visual choreography**: Center the active item; keep `16–24%` of adjacent
  items peeking (or a deliberate `PageSize.Fixed`/`Fixed` with `pageSpacing`).
  Scale neighbors to `0.92–0.96` and fade to `65–80%` opacity while the active
  item rests at `1.0 / 100%`. Animate transforms through `graphicsLayer` (Compose)
  or `scaleX/scaleY/alpha` (XML)—never relayout per frame.
- **Tactile snap**: Snap decisively on fling; fire a light haptic tick
  (`CLOCK_TICK`) when crossing each detent on pickers. Use infinite looping only
  when users expect cyclical browsing; otherwise show a clear end edge.
- **Position cues**: Use dots only for `≤7` pages; use a tabular counter
  (`3 / 12`) or a slim progress bar for larger sets.
- **Compose**: `HorizontalPager` / `VerticalPager` + `rememberPagerState` with
  `Modifier.graphicsLayer { ... }` driven by current page offset; or `LazyRow` +
  `rememberSnapFlingBehavior(LazyListSnapLayoutInfoProvider(...))`.
- **XML**: `ViewPager2` or `RecyclerView` + `PagerSnapHelper` /
  `LinearSnapHelper`; apply scale/alpha in `OnScrollListener` using view
  properties, never layout params.
- **Guardrails**: Vertical scroll stays primary; never hijack the horizontal
  system-back edge gesture. Auto-advancing carousels need a visible pause/play
  control, stop when the user touches/scrolls, and disable auto-advance under
  reduced motion. Keep touch targets `≥48dp` and expose `selected` state +
  meaningful labels to TalkBack.

## 2. Scroll-Linked Collapsing Chrome & Flexible Hero

Best for detail pages, profiles, dashboards, and media/product headers.

- **Behavior**: A large hero/header or search bar collapses smoothly into a
  compact pinned toolbar as content scrolls; add a subtle tonal/elevation or
  hairline divider once scrolled (`8–16dp` past rest). Optional parallax must
  stay subtle (`≤20%`) and never compromise text contrast.
- **Compose**: `TopAppBarScrollBehavior` with `LargeTopAppBar` /
  `MediumTopAppBar` and `exitUntilCollapsedScrollBehavior`, or a custom
  `NestedScrollConnection` + `LazyListState`. Read scroll offsets inside
  `graphicsLayer { }` / `derivedStateOf` so scrolling never recomposes content.
- **XML**: `CoordinatorLayout` + `AppBarLayout` + `MaterialToolbar` +
  `CollapsingToolbarLayout` with `app:liftOnScroll="true"`; use
  `OnOffsetChangedListener` only for lightweight property updates.
- **Guardrails**: Never collapse away back navigation or the screen title
  entirely; keep toolbars at a `48dp` minimum interactive height. Restore the
  expanded header when the list is at rest or the active tab is reselected.
  Disable parallax under reduced motion.

## 3. Pull-to-Refresh, Overscroll & Two-Level Reveal

Best for feeds, inboxes, dashboards, and lists with remote data.

- **Refresh**: Enable pull-to-refresh only where re-fetching makes sense. Use the
  platform indicator (M3 `PullToRefreshBox` + `PullToRefreshDefaults.Indicator`;
  XML `SwipeRefreshLayout`) with a clear threshold, then resolve deterministically
  to success/error (never an endless spinner). Do not cover an initial skeleton
  or loading state with a second pull indicator.
- **Overscroll & rebound**: Keep overscroll bounce restrained; nested scrolling
  inside sheets, horizontal carousels, and tab pages must have one clear owner.
- **Pagination footer**: Trigger load-more near the bottom (`lastVisible >= total - 5`)
  guarded by a loading flag; render explicit footer states: *Loading*,
  *Retry after error*, and *You're all caught up*.
- **Two-level pull reveal (optional)**: A "second floor" gesture that reveals
  secondary info (mini player, quick stats) must be hinted once, never conflict
  with system notification shade/back gestures, and always have an equivalent
  tappable affordance.
- **Accessibility**: Expose a TalkBack "Refresh" action (`semantics { customActions }`
  in Compose or accessibility action in XML), and announce completion/errors via
  Snackbar. Respect reduced motion for custom pull animations.
- **Compose**: `PullToRefreshBox(isRefreshing, onRefresh) { LazyColumn(...) }`;
  observe end-of-list with `derivedStateOf` + `snapshotFlow`.
- **XML**: `SwipeRefreshLayout` wrapping `RecyclerView`/`NestedScrollView`;
  `RecyclerView.OnScrollListener` with a boolean `isLoadingMore` guard;
  `android:clipToPadding="false"` so content scrolls behind floating docks.

## 4. Account Switcher, Expandable Drawer & Badges

Best for workspaces, multi-account apps, and secondary navigation on compact or
dense utility apps.

- **Shell choice**: On compact phones, keep primary 3–5 destinations in a bottom
  dock/nav bar and reserve the `ModalNavigationDrawer` for secondary destinations
  or dense productivity/enterprise apps. On `≥600dp` tablets/foldables use a
  `NavigationRail` or `PermanentNavigationDrawer`.
- **Account/workspace switcher header**: Avatar (`32–40dp`) + 2-line label
  (account/workspace name + role/email) + chevron; opens a bottom sheet listing
  accounts with a clear checkmark on the active one and an "Add account" action.
- **Grouped expandable items**: Preserve expanded/collapsed state across
  configuration changes; animate the chevron and child reveal (`animateContentSize`
  in Compose, `TransitionManager` in XML). Sticky section headers and a pinned
  footer (Settings, Help, app version) aid orientation.
- **Badges & selection**: Cap counts at `99+`; use a small dot for low-priority
  indicators. Active rows combine a shaped tonal indicator + icon + bold label
  with strict `fill ↔ on_fill` contrast pairing—never color alone.
- **Compose**: `ModalNavigationDrawer` / `PermanentNavigationDrawer` +
  `NavigationDrawerItem`, `BadgedBox`, `animateContentSize()`; swap accounts via
  `ModalBottomSheet`.
- **XML**: `DrawerLayout` + `NavigationView` (custom header layout) or
  `RecyclerView` drawer rows; account sheet as `BottomSheetDialogFragment`;
  expandable rows via a small adapter/view holder; `ActionBarDrawerToggle` with
  localized content descriptions.
- **Guardrails**: System back and edge-swipe gestures must dismiss the drawer
  naturally; the scrim must preserve legibility over the real background; open
  drawer state survives rotation and restores focus sensibly for TalkBack.

## 5. Cascade Menu & Multi-Level Context Actions

Best for compact contextual actions on cards, lists, and toolbars.

- **Limit depth**: Maximum two levels on phones; if a hierarchy needs three or
  more levels or long scrollable options, replace it with a full-screen picker
  or `ModalBottomSheet` instead of a cascading popup.
- **Behavior**: Anchor next to the trigger, keep the parent item highlighted while
  the child menu is open, cascade toward the inline-end direction in both LTR and
  RTL, and dismiss on back/outside tap/Escape.
- **Compose**: `DropdownMenu` + nested submenu or a parent-triggered second menu;
  use `ModalBottomSheet` for complex trees.
- **XML**: `PopupMenu`, RTL-aware `PopupWindow`, or `BottomSheetDialogFragment`.
- **Guardrails**: Destructive items sit last in error color and require
  confirmation only when irreversible. Menu items must be focusable and announce
  `expanded` state to TalkBack.

## 6. Vertical Staggered Grid (Masonry) Discipline

- Use `LazyVerticalStaggeredGrid` (Compose) or `StaggeredGridLayoutManager` (XML)
  for media, notes, or product feeds with varied aspect ratios—never for dense
  numeric tables, settings, forms, or task lists where row alignment drives scan
  speed.
- Always provide stable `key`/`contentType` values, clamp extreme item heights or
  reserve aspect-ratio placeholders, and preserve scroll position across
  configuration changes.

## 7. Tag/Chip Input & Color Swatch Picker

- **Tag/chip input**: Use wrapping `FlowRow` + `InputChip`/`FilterChip` (Compose)
  or `ChipGroup`/`Chip` (XML). Trim/deduplicate entries, create on IME Done or
  comma, cap visible rows and summarize overflow (`+3 more`), and give each
  remove icon a `48dp` hit area + TalkBack "Remove {tag}" action.
- **Color swatch picker**: Swatches need `≥48dp` touch targets (expand visual
  circles if smaller), a selection ring **and** checkmark/shape cue for non-color
  states, contrast-safe check icons (dark ink on light swatches, light on dark),
  color-name content descriptions (`"Ocean blue, selected"`), and a "Custom"
  entry that opens a full picker sheet. Never rely on hue alone to signal
  selection, stock status, or errors.

## 8. Legacy Pattern → Native Primitive Migration Table

| Proven idea / legacy library | Modern Compose | Modern Android XML | Rule |
| --- | --- | --- | --- |
| `DiscreteScrollView` centered carousel | `HorizontalPager` / `LazyRow` + `rememberSnapFlingBehavior` | `ViewPager2` / `RecyclerView` + `PagerSnapHelper` | Reuse the snap/scale choreography, not the unmaintained Java dependency. |
| `Android-ObservableScrollView` scroll-linked headers | `TopAppBarScrollBehavior` / `NestedScrollConnection` + `graphicsLayer` | `CoordinatorLayout` + `AppBarLayout` `liftOnScroll="true"` | Prefer platform nested scrolling over listener-based scroll hacks. |
| `SmartRefreshLayout` pull/overscroll framework | M3 `PullToRefreshBox` + `PullToRefreshDefaults.Indicator` | `SwipeRefreshLayout` | Keep M3 indicator look, bounded physics, and explicit footer states. |
| `MaterialDrawer` account switcher / mini drawer | `ModalNavigationDrawer` / `PermanentNavigationDrawer` + `NavigationDrawerItem` | `DrawerLayout` + `NavigationView` (or MaterialDrawer only in existing XML/Kotlin apps) | Drawer is secondary navigation; never hide primary tabs by default. |
| `Android-Bootstrap` Bootstrap widgets / Glyph fonts | Material 3 components + Material Symbols vectors | Material 3 XML styles + VectorDrawables | No web-Bootstrap aesthetics or icon fonts. |
| `ComposeCookBook` component & demo catalog | Native Foundation/M3 primitives (`NavSuiteScaffold`, `ListDetailPaneScaffold`, `FlowRow`, `LazyVerticalStaggeredGrid`) | Matching M3/AndroidX views | Mine pattern ideas; always rebuild with current BOM APIs and our token rules. |
| `awesome-android-ui` / `awesome-github-android-ui` lists | Platform primitives first; curated modern fallbacks in `modern-android-libraries.md` | Same | Re-verify maintenance, license, and Compose/AGP compatibility before recommending. |
