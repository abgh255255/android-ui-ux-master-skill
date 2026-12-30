# Productivity, Tasks & Utility App Design Examples

## A. Obsidian-Amber Bento Task & Schedule Manager
**Best for**: Personal & team project management, daily sprint tracking.
- **Dashboard (`Obsidian Studio`)**:
  - Clean header (minimal brand mark + avatar, `"Hi [Name] / 6 tasks pending"`).
  - Active-now spotlight card with subtle warm-amber corner glow, overlapping
    collaborator avatars, and live `Now` tag.
  - **Asymmetric 2×2 Monthly Review Bento**: Staggered-height charcoal tiles
    with `1dp` specular borders and warm radial top glow (`22 Done`, `7 In
    progress`, `10 Ongoing`, `12 Waiting for Review`)—instant scan without a
    heavy chart.
- **Schedule Timeline Screen**:
  - Compact month calendar strip highlighting active date in brand orange pill.
  - Vertical hourly timeline (`9 AM`, `10 AM`, `11 AM`, `12 AM`) with a glowing
    current-time horizontal hairline + circular anchor dot (`10 AM •`).
  - Current active block highlighted in solid brand orange (`on_primary` text);
    past/upcoming blocks in calm dark container cards.

## B. Notes & Knowledge Workspace
- **Structure**: Prominent instant search bar -> Pinned/recent notes with clean
  text previews (avoid heavy multi-card borders) -> Collapsible folders/tags ->
  Distraction-free editor with sticky formatting toolbar above the IME keyboard.
- **UX rules**: Auto-save drafts continuously with quiet sync status (`Saved
  locally`), make deletion undoable via Snackbar, and keep metadata (tags,
  word count, backlinks) inside a pull-up sheet rather than cluttering the
  writing canvas.

## C. Cloud Storage & File Manager
- **Visual anchor**: Compact storage overview hero card (`38.4 GB of 64 GB used`
  with clear segmented or linear capacity bar) + segmented `Local | Cloud`
  switch.
- **Organization**: 2×2 soft-tinted category tiles (`Pictures`, `Videos`,
  `Documents`, `Apps`) with consistent icon family + clean `Recent Files` rows
  with leading color-coded file badges and trailing overflow menu.
- **Contextual creation modal**: Curved bottom sheet (`Enter Folder Name`) with
  floating circular folder crest, auto-focused text field with clear `×` button,
  and balanced `Cancel` / `Create` pills.
- **Guardrail**: Clearly distinguish device-visible shared storage from app-
  private storage; support multi-select contextual action bar for move/share/
  delete.

## D. Job & Freelance Marketplace Utility
- **Visual language**: Airy sky-blue atmospheric top wash fading into crisp
  white surfaces (`Clinical / Frosted Light`).
- **Home**: Location selector header (`My Location v`) + search-with-filter-orb
  pill + horizontal category chips + vibrant blue featured card with inverted-
  corner white `View Job ↗` cutout badge + clean `Job List` with high-contrast
  skill chips and `Apply Now` pill.
- **Detail Screen**: Centered company badge + role + hourly rate + compact
  metadata icons (`2 hours ago`, `1–3 months`, `30+ hrs/week`) -> Wrapped skill
  chips -> Structured description scrolling smoothly behind a translucent-fade
  sticky `Apply Now` footer.

## Productivity UX Checklist
- Can a user capture a new task, note, or file in ≤2 taps from launch?
- Are drafts, filters, and undo history preserved across interruptions?
- Are dense lists scannable without excessive decorative chrome?
- Do all time/date/currency displays respect locale and RTL formatting?
