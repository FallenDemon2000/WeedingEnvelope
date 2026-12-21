# Angelo & Viviane wedding website

A one-page wedding website built with Kotlin and Compose Multiplatform for the browser (Kotlin/Wasm).
Guests open a glowing envelope, watch it open, and land on the invitation with a sticky menu for
the schedule, location, accommodation, dress code, RSVP and gifts.

- **Languages:** Portuguese by default; English via the PT/EN toggle or by sharing a link with `?lang=en`
  (e.g. `https://your-site.netlify.app/?lang=en`). The choice is remembered on the guest's device.
- **Section links:** `#rsvp`, `#location`, etc. open a section directly and skip the envelope.
- **Content:** all texts live in `shared/src/commonMain/kotlin/angelo/viviane/weedingsite/content/WeddingContent.kt`
  (Portuguese and English side by side); interface labels are in `i18n/UiText.kt`.

## Run locally

```
./gradlew :webApp:wasmJsBrowserDevelopmentRun
```

RSVP submissions only work once deployed to Netlify; locally the form shows the "couldn't send" fallback.

## Test

```
./gradlew check
```

Browser tests need Chrome. With another Chromium browser, set `CHROME_BIN`, for example
`CHROME_BIN="/Applications/Microsoft Edge.app/Contents/MacOS/Microsoft Edge" ./gradlew check`.

## Deploy to Netlify

1. Build the static site:
   ```
   ./gradlew :webApp:wasmJsBrowserDistribution
   ```
   The site is written to `webApp/build/dist/wasmJs/productionExecutable/`.
2. Create a free account at [netlify.com](https://www.netlify.com/) and add a new project by
   **deploying manually**: drag the `productionExecutable` folder onto the upload area.
   For later updates, open the project's **Deploys** page and drag the rebuilt folder again
   (or use the [Netlify CLI](https://docs.netlify.com/cli/get-started/):
   `netlify deploy --prod --dir=webApp/build/dist/wasmJs/productionExecutable`).
3. Turn on RSVPs: in the project, go to **Forms** and select **Enable form detection**, then deploy once more
   so Netlify finds the hidden `rsvp` form in `index.html`.
4. Get every RSVP by email: in the project configuration, open **Notifications → Emails and webhooks →
   Form submission notifications**, add an **Email notification** for the `rsvp` form and enter your email address.
   All replies are also listed under **Forms → rsvp** (and can be exported as CSV).

Building on Netlify from a Git repository is possible too, but the build needs a JDK and Gradle,
so manual deploys of the locally built folder are the simplest option.
