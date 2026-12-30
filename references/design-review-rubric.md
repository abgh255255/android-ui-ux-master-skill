# Visual & UX Design Review Rubric (100-Point Audit System)

Use this rubric to objectively evaluate any designed or implemented Android
screen—turning `android-ui-ux-master` into a rigorous design-and-critique loop.

## 1. The 100-Point Quality Scorecard

| Category | Max | What 10/10 Looks Like |
| --- | --- | --- |
| **1. Hierarchy & 2-Second Scannability** | 15 | One unmistakable hero anchor, single dominant CTA, decisive typography jumps, zero competing focal points. |
| **2. Product Originality & Anti-Cliché** | 15 | Recognizable product signature (surface, lighting, bespoke control/viz) tailored to domain—not a generic template. |
| **3. Surface, Depth & Spacing Craft** | 10 | Coherent tonal ladder, specular rims or clean borders, concentric radii, generous `16–20dp` outer margins and clean rhythm. |
| **4. Color Semantics & Contrast** | 10 | Semantic tokens only, `fill <-> on_fill` pairing respected in light & dark modes, WCAG AA (`≥4.5:1` text, `≥3:1` icons/charts) over all gradients/glass. |
| **5. Typography, Numerals & RTL/Persian** | 10 | ≤6 roles, tabular figures (`tnum`) on live numbers, proper mixed RTL/LTR, dual `fontFamily` in M3 XML, zero glyph clipping at `1.35x` font scale. |
| **6. Navigation & Thumb Ergonomics** | 10 | Primary CTA and dock comfortably in lower third, 3–5 peer tabs, clean scroll clearance beneath floating docks/sticky footers, predictable back behavior. |
| **7. State Completeness & Resilience** | 10 | Purposeful loading/skeleton, empty, error/retry, offline, disabled, and success/milestone states; drafts and scroll positions preserved. |
| **8. Motion, Micro-Interactions & Feedback** | 5 | Responsive press feedback, non-blocking spring physics (spatial only), subtle purposeful haptics, reduced-motion respected. |
| **9. Accessibility & Adaptive Sizing** | 5 | `≥48dp` hit targets, non-color status cues, content descriptions, logical traversal order, crisp `360dp` compact + `600dp+` tablet adaptation. |
| **10. Android Engineering Fidelity** | 10 | Strict stack match (Compose vs XML), zero cold-start/main-thread blocking, real wired actions, clean `assembleDebug`/`assembleRelease` + `lintVitalRelease`. |

### Verdict Thresholds
- **90–100 (Ship-Ready Showcase)**: Distinctive, modern, accessible, and rock-solid.
- **75–89 (Solid — Polish Before Ship)**: Fix specific contrast, spacing, state,
  or hierarchy gaps before releasing.
- **<75 (Needs Redesign)**: Structural hierarchy, cliché layout, accessibility,
  or implementation flaw—re-iterate before shipping.

---

## 2. Pre-Ship Visual & Device QA Checklist
Run through this checklist on rendered screenshots or live device/emulator:

- [ ] **First impression**: Does the screen feel unmistakably modern (2025/2026)
      rather than legacy 2015 flat UI?
- [ ] **360dp stress test**: Zero truncated Persian/English nav labels, badges,
      or cramped bento tiles.
- [ ] **Dark & Light parity**: Every card border, pill text, active nav icon,
      and dialog remains crisp in both supported modes.
- [ ] **RTL mirror check**: Start/end alignment, directional icons, progress
      direction, and offset card shadows all align cleanly in RTL.
- [ ] **Keyboard & Insets**: IME opens cleanly without hiding input or submit
      CTA; content clears status bar, cutout, gesture bar, and floating dock.
- [ ] **Worst-case data**: Tested with 0 items (empty), 2-line titles, huge
      numbers (`$128,450.90`), missing photos, and offline mode.
- [ ] **Build & Lint**: `assembleDebug` passes; before release, `assembleRelease`
      and `lintVitalRelease` pass with zero broken bundled assets.

---

## 3. Continuous Project-to-Skill Learning Loop
After completing or auditing any real Android app:
1. **Audit**: Score key screens using the 100-point rubric and inspect real
   rendered screenshots.
2. **Capture concrete lessons**: Record *specific, generalizable* root causes
   discovered (e.g., OEM rendering quirks, Material3 font pitfalls, RTL mirror
   defects, high-performing component patterns).
3. **Distill into the right reference file**: Add concise, non-redundant rules
   to the matching guide in `references/` or `examples/` and record a version
   bump in `CHANGELOG.md`—never bloat `SKILL.md` with project-specific trivia.
