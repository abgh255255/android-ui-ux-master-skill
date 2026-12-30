# Android UI/UX Master Skill (v2.1.0)

<p align="center">
  <img src="https://img.shields.io/badge/Version-2.1.0-2563EB?style=for-the-badge" alt="Version 2.1.0" />
  <img src="https://img.shields.io/badge/Android-Compose%20%26%20XML-16A34A?style=for-the-badge" alt="Jetpack Compose & Android XML" />
  <img src="https://img.shields.io/badge/Material%203-Expressive-7C3AED?style=for-the-badge" alt="Material 3 Expressive" />
  <img src="https://img.shields.io/badge/RTL%20%26%20Persian-First--Class-EA580C?style=for-the-badge" alt="RTL & Persian Support" />
  <img src="https://img.shields.io/badge/License-MIT-111827?style=for-the-badge" alt="MIT License" />
</p>

<p align="center">
  <a href="#english">English</a> • <a href="#persian">فارسی</a>
</p>

---

<a id="english"></a>

## English

**Android UI/UX Master** is a production-grade AI Agent Skill (compatible with **Antigravity**, Claude Code, Cursor, Codex, and Agent Skills runners) that turns your coding agent into a **Principal Mobile Product Designer, Design System Architect, and Android UI Engineer**.

It guides the agent through product discovery, 3-direction visual exploration, semantic design systems, modern 2026 visual craft, accessible UX flows, real **Jetpack Compose (Material 3 Expressive)** and **Native Android XML** implementation, Persian/RTL typography, and a 100-point Visual & UX Audit Rubric—preventing generic, repetitive, or outdated flat dashboards.

### What's New in v2.1.0
- **Design Dials & Persisted Brief**: Lock Visual Variance, Motion, and Density (`1–10`) plus RTL compatibility (`full` / `partial` / `caveats`), and persist `design-system/MASTER.md` + per-page overrides in the target app.
- **Modern Interaction Playbook**: Native-first recipes for centered snap carousels/pickers, scroll-linked collapsing chrome, pull-to-refresh/pagination, account-switcher drawers & badges, two-level cascade menus, staggered grids, tag chips, and color swatch pickers.
- **Native-First Library Policy**: Capability table, dependency acceptance checklist, and legacy watchlist converting proven library ideas to Material 3/Compose/XML primitives—no outdated Java/icon-font dependencies.
- **Hardened Pre-Delivery Gate**: Auto-Fail guardrails for paste/password managers, error-summary focus, `80–150ms` stable press feedback, `48dp` targets + `8dp` gaps, measured scrims, decorative-icon semantics, pause controls on auto-rotating content, and reduced-motion behavior.
- **W3C DTCG Token Template**: Added `assets/tokens-w3c-dtcg.json` alongside Compose/XML starters and `assets/design-brief-template.md`.

### Key Highlights (v2.0.0)
- **Dual-Stack Mastery (Compose + XML)**: Built-in Stack Detection Gate that strictly respects existing XML projects (never injecting Compose uninvited) while delivering idiomatic Material 3 Expressive patterns for Jetpack Compose projects.
- **12 Modern Mobile Visual Archetypes**: Concrete recipes for *Atmospheric Dark Glass & Ambient Glow*, *Obsidian Studio & Dark Tactile Neumorphism*, *Monochrome Athletic & Graphic Poster*, *Warm Editorial Minimalism*, *Clinical Serene Light*, *Botanical Wellness*, *Expressive Neo-Editorial*, *Playful 3D Tactile*, *Luxury Dark Editorial Commerce*, *OLED Bio-Telemetry Dot-Matrix*, *Material 3 Expressive Native*, and *Swiss Data-Forward*.
- **Mandatory 3-Direction Visual Exploration**: Explores 3 genuinely distinct visual directions (e.g., *Studio Dark* vs *Editorial Light* vs *Graphic Poster*) before committing—plus a Legacy-2015 vs Modern-2026 modernization table.
- **Modern Components & Data Visualization**: Specs for floating capsule & morphing pill docks, asymmetric bento grids, inverted-corner cutout cards, 3D subject breakouts, semi-circular & concentric activity gauges, radial smart-home dials, spline/bar/hatched charts, split-pill CTAs, swipe-to-start sliders, tactile ruler pickers, and AI copilot/voice orbs.
- **Motion & Haptics**: Material 3 Expressive spatial vs effects springs, gesture-driven sheets, chart scrub haptics, and `reduced motion` compliance.
- **Battle-Tested Persian/RTL & Offline Performance**: Material 3 XML dual-font rule (`android:fontFamily` + `fontFamily`), bilingual Persian/English/IPA handling, RTL shadow mirroring (`drawable-ldrtl/`), safe bottom-nav z-ordering, and fast offline cold-start patterns (`JsonReader`, SQLite WAL, lazy tabs, async bitmap caching).
- **100-Point Design Review Rubric**: Objective scorecard and continuous project-to-skill learning loop.
- **Starter Token Templates**: Copy-ready semantic tokens for both Jetpack Compose (`assets/tokens-material3-compose.kt`) and Android XML (`assets/tokens-android-xml.xml`).

### Repository Structure

```text
android-ui-ux-master-skill/
├── SKILL.md                                     # Core 8-phase workflow & routing hub
├── CHANGELOG.md                                 # Version history (v1.0.0 -> v2.0.0)
├── references/
│   ├── design-principles.md                     # Visual hierarchy, thumb ergonomics & screen briefs
│   ├── visual-styles.md                         # 12 modern archetypes, 3-direction method & Legacy audit
│   ├── color-systems.md                         # Surface ladders, ambient washes, specular rims & WCAG
│   ├── typography.md                            # Type scale, tabular numerals, Persian/RTL & M3 dual-font
│   ├── mobile-layout-patterns.md                # Floating docks, bento grids, sheets & tablet rails
│   ├── modern-components-and-data-viz.md        # Gauges, radial dials, charts, cutouts & AI voice orbs
│   ├── modern-interaction-patterns.md           # Snap carousels, collapsing chrome, pull, drawers, chips
│   ├── modern-android-libraries.md              # Native-first picks, dependency checklist, legacy watchlist
│   ├── motion-and-microinteractions.md          # M3 Expressive springs, haptics & reduced motion
│   ├── android-xml-guidelines.md                # Native XML layouts, RTL shadows & offline startup
│   ├── jetpack-compose-guidelines.md            # Compose M3 Expressive, safe blur, Canvas & insets
│   ├── ux-patterns.md                           # Flows, onboarding, AI UX, booking & accessibility
│   ├── anti-patterns.md                         # Visual, UX, layout, Compose & XML traps to avoid
│   └── design-review-rubric.md                  # 100-point audit scorecard & learning loop
├── examples/
│   ├── dashboard-examples.md
│   ├── education-app-examples.md
│   ├── fintech-and-commerce-examples.md
│   ├── health-fitness-and-iot-examples.md
│   ├── ai-assistant-and-onboarding-examples.md
│   ├── media-app-examples.md
│   ├── productivity-app-examples.md
│   └── state-patterns-and-microflows.md
└── assets/
    ├── tokens-material3-compose.kt              # Jetpack Compose Material 3 token starter
    ├── tokens-android-xml.xml                   # Native Android XML token starter
    ├── tokens-w3c-dtcg.json                     # W3C DTCG design-token export template
    └── design-brief-template.md                 # Persisted design brief / MASTER + page override
```

### Installation

#### Option 1 — Global Install in Antigravity (Recommended)
Clone directly into your global skills directory so it is available across all Android projects:

```bash
# macOS / Linux
git clone https://github.com/abgh255255/android-ui-ux-master-skill.git ~/.gemini/antigravity/skills/android-ui-ux-master

# Windows (PowerShell)
git clone https://github.com/abgh255255/android-ui-ux-master-skill.git "$env:USERPROFILE\.gemini\antigravity\skills\android-ui-ux-master"
```

#### Option 2 — Project-Local Install
```bash
git clone https://github.com/abgh255255/android-ui-ux-master-skill.git .agents/skills/android-ui-ux-master
```

#### Option 3 — Install via Skills CLI
```bash
npx skills add abgh255255/android-ui-ux-master-skill
```

#### Option 4 — Manual ZIP Download
Download `android-ui-ux-master-pack.zip` from [GitHub Releases](https://github.com/abgh255255/android-ui-ux-master-skill/releases), extract the `android-ui-ux-master` folder, and copy it into your skills directory. Reload or restart Antigravity after installing.

---

<a id="persian"></a>

<div dir="rtl">

## فارسی

**Android UI/UX Master** یک اسکیل حرفه‌ای در سطح پروداکشن برای ایجنت‌های هوش مصنوعی (سازگار با **Antigravity**، Claude Code، Cursor و Codex) است که ایجنت کدنویسی شما را به یک **طراح ارشد محصول موبایل، معمار دیزاین سیستم و مهندس رابط کاربری اندروید** تبدیل می‌کند.

این اسکیل کل چرخه طراحی تا پیاده‌سازی واقعی را — از کشف نیاز محصول و کاوش ۳ جهت بصری متفاوت گرفته تا ساخت دیزاین سیستم معنایی، پیاده‌سازی مدرن در **Jetpack Compose (Material 3 Expressive)** و **Android XML**، استانداردهای دقیق **فارسی و راست‌به‌چپ (RTL)** و ارزیابی با کارنامه ۱۰۰ امتیازی — پوشش می‌دهد و از تولید داشبوردهای تکراری، کلیشه‌ای و رابط‌های تخت قدیمی جلوگیری می‌کند.

### ویژگی‌های کلیدی (نسخه ۲.۱.۰)
- **دیال‌های طراحی و سند طراحی ماندگار**: تعیین صریح میزان تنوع بصری (Variance)، میزان حرکت (Motion) و تراکم (Density) از ۱ تا ۱۰ همراه با سطح پشتیبانی RTL (`full` / `partial` / `caveats`) و ذخیره `design-system/MASTER.md` به‌همراه بازنویسی هر صفحه در مخزن پروژه.
- **کتاب راهنمای تعاملات مدرن**: دستورالعمل‌های Native-First برای کاروسل‌ها و انتخابگرهای مرکزی Snap، هدرهای جمع‌شونده همگام با اسکرول، Pull-to-Refresh و صفحه‌بندی، منوی کشویی حساب/ورک‌اسپیس و نشان‌ها، منوی آبشاری دو سطحی، گریدهای Staggered، ورودی تگ/چیپ و انتخابگر رنگ.
- **سیاست کتابخانه‌های Native-First**: جدول قابلیت → Primitive بومی → جایگزین نگهداری‌شده، چک‌لیست پذیرش وابستگی و فهرست کتابخانه‌های منسوخ؛ تبدیل ایده‌های مفید کتابخانه‌های قدیمی به Material 3/Compose/XML بدون افزودن وابستگی‌های Java/icon-font قدیمی.
- **دروازه سخت‌گیرانه پیش از تحویل**: گاردریل‌های Auto-Fail برای Paste/Password Manager، فوکوس خلاصه خطا، بازخورد لمسی پایدار `۸۰–۱۵۰ms`، هدف لمسی `۴۸dp` با فاصله `۸dp`، کنتراست اندازه‌گیری‌شده Scrim، سمانتیک آیکون‌های تزئینی، کنترل توقف محتوای خودگردان و احترام به Reduced Motion.
- **قالب توکن W3C DTCG**: افزودن `assets/tokens-w3c-dtcg.json` در کنار قالب‌های Compose/XML و `assets/design-brief-template.md`.

### ویژگی‌های کلیدی (نسخه ۲.۰.۰)
- **پشتیبانی هم‌سطح از Jetpack Compose و Android XML**: تشخیص خودکار استک پروژه در گام اول؛ در پروژه‌های XML به‌هیچ‌وجه Compose تحمیل نمی‌شود و در پروژه‌های Compose از الگوهای مدرن Material 3 Expressive استفاده می‌شود.
- **۱۲ کهن‌الگوی بصری مدرن موبایل**: دستورالعمل‌های اجرایی برای سبک‌های *Atmospheric Dark Glass*، *Obsidian Dark Neumorphism*، *Monochrome Athletic / Poster*، *Warm Editorial Minimalism*، *Clinical Serene Light*، *Botanical Wellness*، *Expressive Neo-Editorial*، *Playful 3D Tactile*، *Luxury Dark Commerce*، *OLED Bio-Telemetry* و *Material 3 Expressive*.
- **کاوش اجباری ۳ جهت بصری (Studio / Editorial / Poster)**: مقایسه ۳ هویت بصری کاملاً متفاوت برای هر صفحه کلیدی پیش از انتخاب نهایی، همراه با جدول ممیزی رابط‌های قدیمی در برابر مدرن.
- **کامپوننت‌های مدرن و مصورسازی داده**: نوارهای ناوبری کپسولی شناور (Floating Capsule / Morphing Dock)، گریدهای Bento نامتقارن، کارت‌های Cutout و 3D Breakout، دکمه‌های Split-Pill و Swipe-to-Start، گیج‌های نیم‌دایره و حلقه‌های فعالیت، دایال‌های خانه هوشمند، نمودارهای Spline و هاشورخورده و رابط‌های صوتی/چت دستیار هوش مصنوعی.
- **موشن، میکروتعامل‌ها و هپتیک**: سیستم فنری Material 3 Expressive (تفکیک فنرهای Spatial و Effects)، بازخورد لمسی هدفمند و رعایت `reduced motion`.
- **تخصص واقعی در فارسی/RTL و کارایی آفلاین**: قانون دوگانه فونت در Material 3 XML (`android:fontFamily` + `fontFamily`)، تایپوگرافی دوزبانه فارسی/انگلیسی/IPA، مدیریت سایه‌های نامتقارن در `drawable-ldrtl/`، جلوگیری از پنهان‌شدن آیکون‌های فعال ناوبری، و بهینه‌سازی سرعت راه‌اندازی اپ‌های آفلاین (`JsonReader`، SQLite WAL، Lazy Tabs و کش ناهمگام تصاویر).
- **کارنامه ممیزی ۱۰۰ امتیازی**: سیستم ارزیابی کمی و چرخه یادگیری مستمر برای ارتقای تدریجی اسکیل از تجربه پروژه‌های واقعی.
- **فایل‌های استارتر توکن طراحی**: قالب‌های آماده توکن رنگ، فاصله‌گذاری، گردی گوشه‌ها و موشن برای Compose و XML در پوشه `assets/`.

### روش نصب

#### روش ۱ — نصب عمومی در Antigravity (پیشنهادی)
با اجرای دستور زیر در PowerShell، اسکیل برای تمام پروژه‌های اندرویدی شما فعال می‌شود:

</div>

```powershell
git clone https://github.com/abgh255255/android-ui-ux-master-skill.git "$env:USERPROFILE\.gemini\antigravity\skills\android-ui-ux-master"
```

<div dir="rtl">

#### روش ۲ — نصب اختصاصی در یک پروژه
</div>

```powershell
git clone https://github.com/abgh255255/android-ui-ux-master-skill.git .agents/skills/android-ui-ux-master
```

<div dir="rtl">

#### روش ۳ — دانلود دستی فایل ZIP
فایل `android-ui-ux-master-pack.zip` را از بخش [Releases](https://github.com/abgh255255/android-ui-ux-master-skill/releases) دانلود کرده، پوشه `android-ui-ux-master` را استخراج و در مسیر `%USERPROFILE%\.gemini\antigravity\skills\` کپی کنید. سپس Antigravity را یک‌بار Reload یا Restart نمایید.

- **فارسی/RTL**: تعیین سطح پشتیبانی (`full` / `partial` / `caveats`) و بررسی آینه‌ای بودن در `360dp` و بزرگ‌نمایی فونت.

### نحوه استفاده
پس از نصب، کافی است در درخواست خود طراحی، بازطراحی، ارزیابی یا پیاده‌سازی رابط کاربری اندروید را بخواهید (یا مستقیماً `/android-ui-ux-master` را صدا بزنید).

</div>

---

## License
Released under the [MIT License](LICENSE).
