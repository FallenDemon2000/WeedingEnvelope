# Repository Instructions

## Product context

This is a wedding website for a September 2027 wedding. An MVP with placeholder content implements this experience:

1. **Envelope intro**: a closed envelope with a glowing/pulsing effect waits for the guest to click or tap it.
2. **Opening animation**: the envelope opens on tap and transitions into the home page.
3. **Home page**: shows the wedding invitation, then lets guests find practical details.

Guests will mostly open the site on phones from a shared link, so prioritize mobile layouts, touch input, and fast first load.

### Agreed design decisions

- **Visual theme**: the wedding theme is **lavender-pink**. The envelope, home page, and all sections should use soft lavender and pink tones. Define the palette once in a custom Material 3 `ColorScheme` and app theme in `shared`, replacing the default `MaterialTheme`, and reference theme colors instead of hard-coding colors in composables. The palette lives in `theme/WeddingTheme.kt` (`WeddingColors` and `WeddingTheme`). The current colors are an MVP proposal; exact colors and fonts are not decided yet, so confirm them with the user before finalizing.
- **Navigation**: one scrollable page with a sticky menu that jumps to each section (e.g. Invitation, Schedule, Location, Accommodation, Dress code, RSVP, Gifts). Do not use tabs that hide content.
- **Returning guests skip the envelope**: remember in browser storage (e.g. `localStorage`) that the envelope was opened, and go straight to the home page on later visits.
- **Load time**: Compose Web downloads several MB (Skiko/Wasm) before rendering. Show the envelope as early as possible, keep the initial bundle and assets lean, and keep the HTML loading indicator in `index.html` meaningful until Compose takes over.
- **Languages**: Portuguese is the main language and the default. English is shown when the URL has `?lang=en` (links shared with English-speaking guests) or when the guest picks it in the PT/EN toggle (on the envelope and in the sticky menu). Precedence: URL parameter, then the choice saved in `localStorage`, then Portuguese. Every guest-facing text must exist in both languages.
- **RSVP**: as simple as possible, a name field, an optional message and two buttons (yes / no). Replies are POSTed to **Netlify Forms** (no own backend); Netlify stores them and emails the couple. If sending fails, the form shows the couple's email as a fallback.
- **Hosting**: Netlify, built from GitHub on every push using `netlify.toml` (Gradle build command and publish directory; Netlify's build image provides the JDK). Manual upload of the locally built site also works (see `README.md`).
- **Links to sections**: guests must be able to open a direct link to a section (e.g. `#rsvp`). Compose Web has no built-in URL routing, so sync the URL hash with the scrolled section, scroll to the hashed section on load, and skip the envelope when a section link is opened. This is a secondary path: the main shared link is the root URL with the envelope intro, so optimize for that flow first.

## Build and run

Use the Gradle wrapper; there is no separate npm or system-Gradle setup.

- Run the primary web app with the Kotlin/Wasm target: `./gradlew :webApp:wasmJsBrowserDevelopmentRun`
- Run the older JavaScript target: `./gradlew :webApp:jsBrowserDevelopmentRun`
- Build the complete project: `./gradlew build`
- Build the deployable static site, written to `webApp/build/dist/wasmJs/productionExecutable/`: `./gradlew :webApp:wasmJsBrowserDistribution`. Deployment steps for Netlify (including enabling form detection and RSVP email notifications) are in `README.md`.
- Run all configured checks: `./gradlew check`
- Run checks for one module: `./gradlew :shared:check` or `./gradlew :webApp:check`

## Tests

Tests use `kotlin-test` in `shared/src/commonTest` and run in a headless browser through Karma. Karma needs Chrome; if only another Chromium browser is installed, point `CHROME_BIN` at it, for example `CHROME_BIN="/Applications/Microsoft Edge.app/Contents/MacOS/Microsoft Edge"`.

- Run shared-module tests for both targets: `./gradlew :shared:allTests`
- Run one target: `./gradlew :shared:jsTest` or `./gradlew :shared:wasmJsTest`
- Filter a test class or method by Gradle test name: `./gradlew :shared:jsTest --tests '*ClassName*'`
- The web app module exposes the same target tasks; use `:webApp:jsTest`, `:webApp:wasmJsTest`, or `:webApp:allTests` when it gains tests.

Place cross-platform tests under `shared/src/commonTest/kotlin`; use `jsTest` or `wasmJsTest` source sets only for target-specific tests. No standalone lint or formatter task is configured. `check` is the available validation entry point.

## Architecture

- `settings.gradle.kts` defines two modules: `:shared` and `:webApp`.
- `shared` owns all UI and logic, organized by package under `angelo.viviane.weedingsite`:
  - `App.kt`: root composable. It resolves the language (`resolveLanguage`) and provides it through `LocalLanguage`, reads the URL hash and stored flag once, uses `shouldShowEnvelope` to choose between `EnvelopeIntro` and `HomePage`, and crossfades between them. Changing language saves it and rewrites the `lang` query parameter so copied links keep the language.
  - `i18n/`: `Language` (PT default, EN), `Localized(pt, en)` text pairs read in composables with the `.text` extension, URL query helpers, and `UiText` with interface labels (buttons, hints, RSVP messages).
  - `content/WeddingContent.kt`: **all wedding details** (names, date, schedule, venues, stays, RSVP texts, contact email, IBAN), with translatable texts as `Localized` values. It is currently dummy data; edit content here, not in composables.
  - `navigation/Section.kt`: the `Section` enum is the single source of truth for page sections. Its order is both the `LazyColumn` item order and the menu order, `id` is the URL hash, and `Section.ordinal` is used as the list index for scrolling.
  - `envelope/EnvelopeIntro.kt`: Canvas-drawn envelope. Layers are ordered with `zIndex`: back, letter, front pocket, and the flap, which moves behind the letter once it rotates past 90 degrees. A sequence of `Animatable`s runs flap, letter, exit, then calls `onOpened`.
  - `rsvp/`: `rsvpFormBody` encodes a reply for Netlify Forms (`form-name=rsvp`); `RsvpForm` is the name/message/yes/no UI with sending, thank-you and failure states. The field names must match the hidden `<form name="rsvp" data-netlify="true">` in `index.html`, which Netlify needs to detect the form at deploy time.
  - `home/`: `HomePage` (sticky `SectionMenu` with the language toggle, plus a `LazyColumn` with one item per `Section` and a footer; it syncs the URL hash with the section in view), `Sections.kt` (one composable per section), and `Countdown.kt`.
  - `theme/` holds the palette and theme; `ui/Ornaments.kt` holds the Canvas heart and divider.
  - `platform/Browser.kt`: `expect` functions for `localStorage` (envelope-opened flag, language), URL hash and query, the document `lang` attribute, and the form POST (`fetch`), with one `actual` in `shared/src/webMain` using `kotlin-browser` wrappers shared by the JS and Wasm targets.
- `webApp` is the executable browser host. `main.kt` starts Compose through `ComposeViewport`.
- Both modules compile as browser Kotlin/JS and Kotlin/Wasm targets. The shared module is linked into `webApp` through `implementation(project(":shared"))`.
- Compose resources, when added, live in `shared/src/commonMain/composeResources`. Generated Kotlin accessors are imported under `weedingsite.shared.generated.resources`; do not hand-edit generated files.
- `webApp/src/webMain/resources/index.html` shows a themed HTML/CSS loader (`#loader` in `styles.css`) while the Wasm bundle downloads, then loads the Gradle-generated `webApp.js`. A small inline script switches the loader text to English using the same rules as the app. Keep the loader colors in sync with `WeddingColors`.

## Repository conventions

- Use the existing package `angelo.viviane.weedingsite` and the official Kotlin style configured in `gradle.properties`.
- Dependencies and versions belong in `gradle/libs.versions.toml` and are referenced through the `libs` version catalog. Apply Kotlin Multiplatform, Compose, and Compose compiler plugins from that catalog in module build scripts.
- Keep code usable by every target in `commonMain`. Browser APIs go behind `expect`/`actual`, with the `actual` in `webMain` (shared by JS and Wasm) unless a target genuinely needs its own `jsMain` or `wasmJsMain` implementation.
- To add a page section: add a `Section` entry in display order, add its composable in `home/Sections.kt`, and handle it in the `when` in `HomePage`. Put its content in `WeddingContent` as `Localized` texts, and give the `Section` a `Localized` title.
- Text is rendered by Skia with the bundled default font, which has no emoji or symbol glyphs. Draw icons and hearts with Canvas, like `drawHeart`, instead of using Unicode symbols.
- Compose UI entry points live in shared code. The browser entry point should remain a thin `ComposeViewport` wrapper.
- Keep Compose resources in `composeResources` rather than linking or importing files directly from source or build directories.
- Generated output under `build/`, `.gradle/`, `.kotlin/`, `kotlin-js-store/`, and `node_modules/` is ignored and should not be edited or committed.
