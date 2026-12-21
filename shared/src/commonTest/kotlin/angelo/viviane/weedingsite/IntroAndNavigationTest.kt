package angelo.viviane.weedingsite

import angelo.viviane.weedingsite.home.countdownLabel
import angelo.viviane.weedingsite.navigation.Section
import angelo.viviane.weedingsite.navigation.shouldShowEnvelope
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class IntroAndNavigationTest {
    @Test
    fun fromHashResolvesSectionIdsCaseInsensitively() {
        assertEquals(Section.Rsvp, Section.fromHash("#rsvp"))
        assertEquals(Section.DressCode, Section.fromHash("#Dress-Code"))
        assertNull(Section.fromHash(""))
        assertNull(Section.fromHash("#unknown"))
    }

    @Test
    fun envelopeIsShownOnlyOnFirstVisitWithoutSectionLink() {
        assertTrue(shouldShowEnvelope(hasOpenedBefore = false, linkedSection = null))
        assertFalse(shouldShowEnvelope(hasOpenedBefore = true, linkedSection = null))
        assertFalse(shouldShowEnvelope(hasOpenedBefore = false, linkedSection = Section.Rsvp))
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
