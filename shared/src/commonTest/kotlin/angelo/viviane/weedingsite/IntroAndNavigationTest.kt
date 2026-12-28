package angelo.viviane.weedingsite

import angelo.viviane.weedingsite.home.countdownLabel
import angelo.viviane.weedingsite.navigation.Section
import angelo.viviane.weedingsite.navigation.isRsvpHash
import angelo.viviane.weedingsite.navigation.shouldShowEnvelope
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class IntroAndNavigationTest {
    @Test
    fun fromHashResolvesSectionIdsCaseInsensitively() {
        assertEquals(Section.DressCode, Section.fromHash("#Dress-Code"))
        assertNull(Section.fromHash(""))
        assertNull(Section.fromHash("#unknown"))
    }

    @Test
    fun rsvpLinkOpensTheDialogInsteadOfASection() {
        assertTrue(isRsvpHash("#RSVP"))
        assertNull(Section.fromHash("#rsvp"))
        assertFalse(isRsvpHash("#location"))
        assertFalse(shouldShowEnvelope(hasOpenedBefore = false, hash = "#rsvp"))
    }

    @Test
    fun envelopeIsShownOnlyOnFirstVisitWithoutRecognizedLink() {
        assertTrue(shouldShowEnvelope(hasOpenedBefore = false, hash = ""))
        assertTrue(shouldShowEnvelope(hasOpenedBefore = false, hash = "#unknown"))
        assertFalse(shouldShowEnvelope(hasOpenedBefore = true, hash = ""))
        assertFalse(shouldShowEnvelope(hasOpenedBefore = false, hash = "#location"))
    }

    @Test
    fun countdownRoundsUpToWholeDaysAndHandlesTheDayAndAfter() {
        val day = 24 * 60 * 60 * 1000L
        val event = 100 * day
        assertEquals("10 days to go", countdownLabel(event - 10 * day, event).en)
        assertEquals("Faltam 10 dias", countdownLabel(event - 10 * day, event).pt)
        assertEquals("1 day to go", countdownLabel(event - 1, event).en)
        assertEquals("Today is the day!", countdownLabel(event + day / 2, event).en)
        assertEquals("Thank you for celebrating with us", countdownLabel(event + 2 * day, event).en)
    }
}
