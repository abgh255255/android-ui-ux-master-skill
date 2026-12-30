# Education & Learning App Design Examples

## A. Offline Bilingual Language-Learning App (Battle-Tested Pattern)
**Primary job**: Progress cleanly through structured lessons, master vocabulary
and pronunciation offline, and retain via spaced repetition.
- **Sequential unit stage path**: Horizontal scrollable stage nodes (`Lesson
  sections -> Key vocabulary -> Individual exercises -> Final unit test`) with
  clear completed / current / locked states and one dominant CTA.
- **Bilingual typography & direction**: Enforce explicit `LTR` direction on
  target-language English sentences and IPA phonetics (`/ˈfæməli/`), and
  explicit `RTL` + Persian typeface on Persian meanings, hints, and grammar
  notes—even when the app's UI locale is switched to English.
- **Offline audio & illustrations**: Pair compact dual-accent offline
  pronunciation controls (British / American) with tap-to-zoom illustrations
  decoded asynchronously off the main thread (`LruCache` + view-tag checks).
- **Instant SRS flashcards**: Load card queues lazily per unit using streaming
  `JsonReader` and prefetch the next card's unit in the background so reviewing
  thousands of cards opens instantaneously.
- **Offline-first About & catalog tab**: Combine version badge, brand identity,
  store/support/share actions, and a cached + background-synced list of related
  apps that works cleanly without internet.

## B. Career & Technical Exam Prep (Roadmap + Code/MCQ Practice)
**Best for**: Coding/interview prep, university entrance exams, certifications.
- **Home**: Daily goal progress bar (`1/3 sessions`) + 3 vertical subject
  donut cards (`Technical 72%`, `Aptitude 65%`, `Interview 50%` with semantic
  hue coding and `Continue →` pills) + dark motivational unlock banner.
- **Collapsible Vertical Node Roadmap**: Top level hero card (`Level 1 • 72%`)
  above a connected vertical spine—completed nodes (green check + duration),
  expanded active node (sub-topics with inline `Continue` pill & lock icons),
  and locked next level with clear unlock criteria.
- **Focused Practice Modes**:
  - Top thin progress bar (`3/15`) + live tabular countdown pill (`00:14:20`).
  - *Coding practice*: Embedded dark syntax-highlighted editor block +
    collapsible `Hint` accordion + solid `Submit Answer` / outline `Skip`.
  - *MCQ practice*: Tall touch-friendly radio cards (`56dp+`) + bottom
    `Previous` / `Next →` split bar.
  - *Readiness overview*: Segmented tabs (`HR | Technical | Mock Interview`) +
    large readiness ring (`78%`) + checked topic grid.

## C. AI-Powered Language Tutor & Roadmap
**Best for**: Conversational fluency, personalized AI study companions.
- **Home**: Electric cobalt + airy ice-blue palette, top 2-column metric tiles
  (`1.5 Hours`, `10 Lessons`), diagonal-hatched featured lesson card with
  circular corner `↗` button, and a floating translucent bottom dock.
- **Interactive Visual Quiz**: Generous 3D/clean visual prompt centered above
  a 2×2 pill answer grid (immediate selected-state fill) and full-width `Next`
  CTA + top remaining-time pill (`Time left: 08:41`).
- **AI Voice & Study Roadmap Screen**: Calm blue focus card with animated 3D
  voice orb (`Hi! How can I assist?`), central mic button flanked by camera/
  video toggles, prompt budget indicator (`16 Prompts left`), quick suggestion
  chips (`Week Summary`, `Create New Plan`), and a horizontal `Day/Week/Month`
  roadmap timeline with a live `%` marker.

## D. Dual-Mode Kids Learning (Child Phone + Adaptive Parent Tablet)
**Best for**: Early-grade math, phonics, reading, and family learning apps.
- **Child mode (Phone)**: Friendly mascot hero, warm pastel cards, oversized
  tactile keypad exercises (visual objects + big circular `5 6 7 8 9 10`
  buttons + `Hint` bulb + `Check` pill), joyful trophy reward modals, illustrated
  audio storybook reader (`Play/Pause`, `3/8`), and collectible badge shelf.
- **Parent Dashboard (Tablet `≥600dp`)**: Start Navigation Rail + 4-KPI top
  strip (`Lessons Completed`, `Study Time`, `Accuracy`, `Streak`) + side-by-side
  subject progress bars and weekly bar chart + recent milestones feed.

## E. Expressive Neo-Editorial Student Progress
**Best for**: Youth courses, olympiad prep, modern university/self-study apps.
- **Visual language**: Warm cream canvas (`#FAF8F4`) + playful saturated color
  blocks (lilac, apricot, mint, butter) with crisp `1.5dp` ink borders, striped
  diagonal-hatch weekly bar charts with floating dark tooltip (`4.5hr`),
  stacked student-avatar social proof, and chunky charcoal floating dock.

## Education UX Guardrails
- Progress must reflect real mastery—not mere screen opens.
- Always explain *why* an answer was wrong and provide a clear next action.
- Match visual tone to age: never infantilize adults or overwhelm young kids.
- Preserve exact lesson/quiz resume state across interruptions and offline gaps.
