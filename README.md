# Angelo & Viviane wedding website

A one-page wedding website built with Kotlin/JS and Compose Multiplatform for the browser.
Guests open a glowing envelope, watch it open, and land on the invitation with a sticky menu for
the schedule, location, dress code and accommodation. A floating RSVP button opens the reply form.

- **Languages:** Portuguese by default; English via the PT/EN toggle or by sharing a link with `?lang=en`
  (e.g. `https://your-site.netlify.app/?lang=en`). The choice is remembered on the guest's device.
- **Direct links:** `#location` and other section links skip the envelope and jump to that section.
  `#rsvp` skips the envelope and opens the RSVP dialog.
- **Content:** all texts live in `shared/src/commonMain/kotlin/angelo/viviane/weedingsite/content/WeddingContent.kt`
  (Portuguese and English side by side); interface labels are in `i18n/UiText.kt`.

## Run locally

```
./gradlew :webApp:jsBrowserDevelopmentRun
```

RSVP submissions only work once deployed to Netlify; locally the form shows the "couldn't send" fallback.

## Test

```
./gradlew check
```

Browser tests need Chrome. With another Chromium browser, set `CHROME_BIN`, for example
`CHROME_BIN="/Applications/Microsoft Edge.app/Contents/MacOS/Microsoft Edge" ./gradlew check`.

## Deploy to Netlify

### From GitHub (recommended)

Build settings live in `netlify.toml`, so every push to `main` rebuilds and publishes the site.

1. In Netlify, choose **Add new project → Import an existing project → GitHub** and pick this repository.
2. On the setup page, leave the fields empty (or use the same values as `netlify.toml`):
   - Base directory: empty
   - Build command: `./gradlew :webApp:jsBrowserDistribution --no-daemon -Pkotlin.compiler.execution.strategy=in-process`
   - Publish directory: `webApp/build/dist/js/productionExecutable`
   - Functions directory, Node version, keys and secrets: not needed
3. Deploy. The first build takes a few minutes because Gradle downloads its dependencies.
4. Turn on RSVPs: in the project, go to **Forms** and select **Enable form detection**, then trigger a new deploy
   (**Deploys → Trigger deploy**) so Netlify finds the hidden `rsvp` form in `index.html`.
5. Get every RSVP by email: in the project configuration, open **Notifications → Emails and webhooks →
   Form submission notifications**, add an **Email notification** for the `rsvp` form and enter your email address.
   All replies are also listed under **Forms → rsvp** (and can be exported as CSV).

### Manual upload

Run `./gradlew :webApp:jsBrowserDistribution` and drag the `webApp/build/dist/js/productionExecutable/`
folder onto the project's **Deploys** page (or use the [Netlify CLI](https://docs.netlify.com/cli/get-started/):
`netlify deploy --prod --dir=webApp/build/dist/js/productionExecutable`). Steps 4 and 5 above apply too.
