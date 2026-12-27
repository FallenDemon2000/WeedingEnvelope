package angelo.viviane.weedingsite.navigation

import angelo.viviane.weedingsite.i18n.Localized

/** Sections of the single scrollable home page, in display order. [id] is the URL hash (e.g. `#rsvp`) in every language. */
enum class Section(val id: String, val title: Localized) {
    Invitation("invitation", Localized("Convite", "Invitation")),
    Welcome("welcome", Localized("Bem-vindos", "Welcome")),
    Schedule("schedule", Localized("Programa", "Schedule")),
    Location("location", Localized("Local", "Location")),
    DressCode("dress-code", Localized("Dress code", "Dress code")),
    Rsvp("rsvp", Localized("Confirmar", "RSVP")),
    Accommodation("accommodation", Localized("Sugestões de alojamento", "Suggested stays"));

    companion object {
        fun fromHash(hash: String): Section? {
            val id = hash.removePrefix("#").trim().lowercase()
            return entries.firstOrNull { it.id == id }
        }
    }
}

/** The envelope is shown only on a guest's first visit via the main link, not via a direct section link. */
fun shouldShowEnvelope(hasOpenedBefore: Boolean, linkedSection: Section?): Boolean =
    !hasOpenedBefore && linkedSection == null
