package angelo.viviane.weedingsite

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import angelo.viviane.weedingsite.envelope.EnvelopeIntro
import angelo.viviane.weedingsite.home.HomePage
import angelo.viviane.weedingsite.i18n.Language
import angelo.viviane.weedingsite.i18n.LocalLanguage
import angelo.viviane.weedingsite.i18n.languageFromQuery
import angelo.viviane.weedingsite.i18n.queryWithLanguage
import angelo.viviane.weedingsite.i18n.resolveLanguage
import angelo.viviane.weedingsite.navigation.Section
import angelo.viviane.weedingsite.navigation.isRsvpHash
import angelo.viviane.weedingsite.navigation.shouldShowEnvelope
import angelo.viviane.weedingsite.platform.currentUrlHash
import angelo.viviane.weedingsite.platform.currentUrlQuery
import angelo.viviane.weedingsite.platform.hasOpenedEnvelope
import angelo.viviane.weedingsite.platform.replaceUrlHash
import angelo.viviane.weedingsite.platform.replaceUrlQuery
import angelo.viviane.weedingsite.platform.saveLanguageCode
import angelo.viviane.weedingsite.platform.savedLanguageCode
import angelo.viviane.weedingsite.platform.setDocumentLanguage
import angelo.viviane.weedingsite.platform.setEnvelopeOpened
import angelo.viviane.weedingsite.rsvp.RsvpFormState
import angelo.viviane.weedingsite.theme.WeddingTheme

@Composable
fun App() {
    var language by remember {
        mutableStateOf(resolveLanguage(languageFromQuery(currentUrlQuery()), Language.fromCode(savedLanguageCode())))
    }
    LaunchedEffect(language) { setDocumentLanguage(language.code) }
    val selectLanguage: (Language) -> Unit = { selected ->
        language = selected
        saveLanguageCode(selected.code)
        // Keep the URL in sync so a copied link opens in the same language.
        replaceUrlQuery(queryWithLanguage(currentUrlQuery(), selected))
    }

    CompositionLocalProvider(LocalLanguage provides language) {
        WeddingTheme {
            var initialHash by remember { mutableStateOf(currentUrlHash()) }
            var showEnvelope by remember { mutableStateOf(shouldShowEnvelope(hasOpenedEnvelope(), initialHash)) }
            val rsvpScope = rememberCoroutineScope()
            val rsvpState = remember(rsvpScope) { RsvpFormState(rsvpScope) }

            AnimatedContent(
                targetState = showEnvelope,
                transitionSpec = { fadeIn(tween(700)) togetherWith fadeOut(tween(300)) },
                label = "intro",
            ) { envelopeVisible ->
                if (envelopeVisible) {
                    EnvelopeIntro(
                        onOpened = {
                            setEnvelopeOpened(true)
                            showEnvelope = false
                        },
                        onLanguageSelect = selectLanguage,
                    )
                } else {
                    HomePage(
                        initialSection = Section.fromHash(initialHash),
                        openRsvpOnStart = isRsvpHash(initialHash),
                        rsvpState = rsvpState,
                        onReplayEnvelope = {
                            setEnvelopeOpened(false)
                            replaceUrlHash(null)
                            initialHash = ""
                            showEnvelope = true
                        },
                        onLanguageSelect = selectLanguage,
                    )
                }
            }
        }
    }
}
