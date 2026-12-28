package angelo.viviane.weedingsite.navigation

import angelo.viviane.weedingsite.i18n.Localized

/** Sections of the single scrollable home page, in display order. [id] is the URL hash in every language. */
enum class Section(val id: String, val title: Localized) {
    Invitation("invitation", Localized("Convite", "Invitation")),
    Welcome("welcome", Localized("Bem-vindos", "Welcome")),
    Schedule("schedule", Localized("Programa", "Schedule")),
    Location("location", Localized("Local", "Location")),
    DressCode("dress-code", Localized("Dress code", "Dress code")),
    Accommodation("accommodation", Localized("Sugestões de alojamento", "Suggested stays"));

    companion object {
        fun fromHash(hash: String): Section? {
            val id = hashDestination(hash)
            return entries.firstOrNull { it.id == id }
        }
    }
}

const val RSVP_HASH_ID = "rsvp"

private fun hashDestination(hash: String): String = hash.removePrefix("#").trim().lowercase()

fun isRsvpHash(hash: String): Boolean = hashDestination(hash) == RSVP_HASH_ID

/** The envelope is shown on a first visit unless the link opens a section or the RSVP dialog. */
fun shouldShowEnvelope(hasOpenedBefore: Boolean, hash: String): Boolean =
    !hasOpenedBefore && !isRsvpHash(hash) && Section.fromHash(hash) == null
