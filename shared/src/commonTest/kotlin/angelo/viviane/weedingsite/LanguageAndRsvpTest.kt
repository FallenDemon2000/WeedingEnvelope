package angelo.viviane.weedingsite

import angelo.viviane.weedingsite.i18n.Language
import angelo.viviane.weedingsite.i18n.languageFromQuery
import angelo.viviane.weedingsite.i18n.queryWithLanguage
import angelo.viviane.weedingsite.i18n.resolveLanguage
import angelo.viviane.weedingsite.rsvp.RsvpReply
import angelo.viviane.weedingsite.rsvp.rsvpFormBody
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class LanguageAndRsvpTest {
    @Test
    fun sharedLinkLanguageWinsOverSavedChoiceAndPortugueseIsDefault() {
        assertEquals(Language.Portuguese, resolveLanguage(queryLanguage = null, savedLanguage = null))
        assertEquals(Language.English, resolveLanguage(queryLanguage = null, savedLanguage = Language.English))
        assertEquals(Language.English, resolveLanguage(queryLanguage = Language.English, savedLanguage = Language.Portuguese))
        assertEquals(Language.Portuguese, resolveLanguage(queryLanguage = Language.Portuguese, savedLanguage = Language.English))
    }

    @Test
    fun languageIsReadFromQueryAndUnknownValuesAreIgnored() {
        assertEquals(Language.English, languageFromQuery("?lang=EN"))
        assertEquals(Language.English, languageFromQuery("?utm_source=whatsapp&lang=en"))
        assertNull(languageFromQuery("?lang=fr"))
        assertNull(languageFromQuery(""))
    }

    @Test
    fun queryWithLanguageKeepsOtherParamsAndOmitsDefaultLanguage() {
        assertEquals("?lang=en", queryWithLanguage("", Language.English))
        assertEquals("?utm=x&lang=en", queryWithLanguage("?lang=pt&utm=x", Language.English))
        assertEquals("?utm=x", queryWithLanguage("?utm=x&lang=en", Language.Portuguese))
        assertEquals("", queryWithLanguage("?lang=en", Language.Portuguese))
    }

    @Test
    fun rsvpBodyTargetsNetlifyFormAndEncodesText() {
        val body = rsvpFormBody(RsvpReply(name = " João & Ana ", attending = true, message = "Sem glúten", languageCode = "pt"))
        assertEquals(
            "form-name=rsvp&name=Jo%C3%A3o+%26+Ana&attending=yes&message=Sem+gl%C3%BAten&language=pt",
            body,
        )
    }
}
