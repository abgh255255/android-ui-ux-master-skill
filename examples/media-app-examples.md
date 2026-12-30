# Media & Creative App Design Examples

## A. Video Subtitle & Editing Studio
**Primary job**: Import video, generate/edit subtitles or clips, preview live,
and export reliably.
- **Information architecture**: Projects Home -> Media Import -> Processing /
  Model Selection -> Studio Editor -> Export Settings -> History.
- **Studio composition (Dark Studio surface `#0E1015`)**:
  - Edge-to-edge video preview as the visual anchor (clean `16:9` or adaptive
    aspect canvas).
  - Compact transport bar anchored directly below preview (`Play/Pause`,
    tabular timecode `00:42 / 02:32`, undo/redo).
  - Scrollable waveform/timeline or subtitle segment list below.
  - Progressive disclosure tool tray (Timing, Split, Merge, Style) switching
    cleanly in a lower panel rather than cramming all controls onto a small
    phone at once.
- **Critical states**: No media selected, unsupported codec, model unavailable,
  transcribing (with live `%` and cancel), interrupted recovery, empty
  transcript, low storage warning, export failed (retry), export completed
  (share + explicit output path).

## B. Immersive Audio & Podcast Player
- **Visual anchor**: Large rounded album/episode artwork (`24dp` radius) casting
  a subtle tinted ambient wash behind the upper dark canvas.
- **Controls**: Clean waveform or scrubbable progress bar with tabular elapsed/
  remaining times, prominent center Play/Pause button (`64dp`), `15s` skip
  controls, and compact bottom strip for playback speed (`1.2x`), sleep timer,
  chapters sheet, and audio output picker.
- **Mini-player**: Docked cleanly above bottom navigation (or morphing pill)
  with artwork, single-line title, play/pause toggle, and thin bottom progress
  line.

## C. Photo & Visual Canvas Editor
- Keep the image canvas dominant (`≥60%` viewport height) on a neutral dark
  matte backdrop (`#121317`) so colors are never skewed by bright UI chrome.
- Provide instant press-and-hold **Before / After** comparison, visible Undo /
  Redo buttons, tactile horizontal tick-ruler sliders for exposure/contrast/
  crop rotation (with haptic center-zero detent), and an always-reachable top-
  end `Export` pill.

## D. Immersive Workout / Video Player
- Full-bleed vertical video/animation occupying top `72%` of viewport, overlaid
  with a thin top segmented step progress bar (`3/5`).
- High-contrast lower control surface (stark dark or crisp white editorial
  sheet) showing oversized tabular timer (`02:23` or `24`), current instruction
  headline + 2-line form cue, and 3 generous thumb-zone buttons (`Previous`,
  prominent `Pause`, `Next/Skip`).

## Media Quality Checklist
- Are thumbnails large enough to recognize clips/projects without squinting?
- Are original source files preserved non-destructively?
- Are long processing/export jobs cancellable and resilient to backgrounding?
- Do playback and scrubbing controls stay usable in both portrait and
  landscape where relevant?
