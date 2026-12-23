package angelo.viviane.weedingsite.content

import angelo.viviane.weedingsite.i18n.Localized

/**
 * All guest-facing wedding information, with Portuguese and English side by side.
 * Some details are still placeholder data and should be replaced as plans are confirmed.
 */
object WeddingContent {
    const val PARTNER_ONE = "Ângelo"
    const val PARTNER_TWO = "Viviane"
    const val COUPLE_NAMES = "$PARTNER_ONE & $PARTNER_TWO"
    const val MONOGRAM = "Â & V"

    val DATE_LONG = Localized("Sábado, 04 de Setembro de 2027", "Saturday, 04 September 2027")
    const val DATE_SHORT = "04.09.2027"
    const val START_TIME = "10:00"
    const val CITY = "Lumiar, Lisboa"

    /** Guest-facing ceremony start, 2027-09-04 10:00 Lisbon time (UTC+1). */
    const val WEDDING_START_EPOCH_MILLIS = 1_820_048_400_000L

    val INVITATION_INTRO = Localized("Juntamente com as nossas famílias", "Together with our families")
    val INVITATION_MESSAGE = Localized(
        "temos a alegria de o convidar para celebrar o nosso casamento",
        "we joyfully invite you to celebrate our wedding",
    )

    val schedule = listOf(
        ScheduleItem(START_TIME, Localized("Cerimónia na igreja", "Church ceremony"), Localized("Igreja de São João Batista do Lumiar.", "At Igreja de São João Batista do Lumiar.")),
        ScheduleItem("12:00", Localized("Autocarro para o espaço", "Bus to the venue"), Localized("Partida após a cerimónia.", "Departure after the ceremony.")),
        ScheduleItem("13:00", Localized("Chegada ao espaço", "Arrival at the venue"), Localized("Receção dos convidados.", "Guest reception.")),
        ScheduleItem("14:00", Localized("Sessão de fotografias", "Photo session"), Localized("Fotografias dos noivos e convidados.", "Photos with the newlyweds and guests.")),
        ScheduleItem("14:30", Localized("Entrada dos noivos", "Newlyweds' entrance"), Localized("Entrada dos noivos no espaço.", "The newlyweds enter the venue.")),
        ScheduleItem("15:00", Localized("Almoço", "Lunch"), Localized("Almoço de celebração.", "Celebration lunch.")),
        ScheduleItem("16:00", Localized("Primeira dança", "First dance"), Localized("A primeira dança dos noivos.", "The newlyweds' first dance.")),
        ScheduleItem("16:30", Localized("Abertura da pista", "Dance floor opens"), Localized("Início da dança.", "Dancing begins.")),
        ScheduleItem("18:00", Localized("Bolo dos noivos", "Wedding cake"), Localized("Corte do bolo.", "Cake cutting.")),
        ScheduleItem("20:00", Localized("Autocarro de regresso à igreja", "Bus back to the church"), Localized("Partida do espaço em direção à igreja.", "Departure from the venue back to the church.")),
    )

    val venues = listOf(
        Venue(
            label = Localized("Cerimónia", "Ceremony"),
            name = "Igreja de São João Batista do Lumiar",
            time = Localized(START_TIME, START_TIME),
            address = "Largo São João Baptista 1, 1600-483 Lisboa, Portugal",
            mapsUrl = "https://www.google.com/maps/search/?api=1&query=Igreja+de+Sao+Joao+Batista+do+Lumiar%2C+Lisboa",
        ),
        Venue(
            label = Localized("Copo-d'água", "Reception"),
            name = "Quinta das Rosas",
            time = Localized("A partir das 17:00", "17:00 onwards"),
            address = "Estrada da Serra 45, 2710-000 Sintra, Portugal",
            mapsUrl = "https://www.google.com/maps/search/?api=1&query=Sintra%2C+Portugal",
        ),
    )

    val ACCOMMODATION_INTRO = Localized(
        "Para quem vem de longe, estes locais ficam perto da quinta. Mencione o nosso casamento para obter um preço especial.",
        "For guests travelling from afar, these places are close to the venue. Mention our wedding for a special rate.",
    )

    val stays = listOf(
        Stay("Hotel Lavanda", Localized("A 5 min da quinta", "5 min from the venue"), Localized("Inclui transporte.", "Shuttle service included."), "https://example.com/hotel-lavanda"),
        Stay("Casa Rosa Guesthouse", Localized("A 10 min da quinta", "10 min from the venue"), Localized("Quartos acolhedores no centro histórico.", "Cosy rooms in the old town."), "https://example.com/casa-rosa"),
        Stay("Serra Boutique Hotel", Localized("A 15 min da quinta", "15 min from the venue"), Localized("Piscina e spa.", "Pool and spa."), "https://example.com/serra-boutique"),
    )

    val DRESS_CODE_TITLE = Localized("Formal / cocktail", "Formal / cocktail attire")
    val DRESS_CODE_DESCRIPTION = Localized(
        "O nosso tema é lavanda e rosa. Adorávamos ver apontamentos destas cores no seu visual.",
        "Our theme is lavender and pink. We would love to see touches of these colours in your outfit.",
    )
    val DRESS_CODE_NOTE = Localized("Por favor, deixe o branco para a noiva.", "Please leave white for the bride.")
    val DRESS_CODE_COLOURS = listOf(
        Localized("Lavanda", "Lavender"),
        Localized("Lilás", "Lilac"),
        Localized("Rosa-claro", "Blush"),
        Localized("Rosa", "Rose"),
    )

    val RSVP_MESSAGE = Localized(
        "Adorávamos saber se pode celebrar connosco.",
        "We would love to know if you can celebrate with us.",
    )
    val RSVP_DEADLINE = Localized("Por favor, responda até 31 de julho de 2027", "Please reply by 31 July 2027")

    /** Shown as a fallback if an RSVP cannot be sent. Netlify also emails each RSVP here (see README). */
    const val CONTACT_EMAIL = "amendona6@gmail.com"

    val GIFTS_MESSAGE = Localized(
        "A sua presença é o melhor presente. Se quiser contribuir para a nossa lua de mel, pode usar a conta abaixo.",
        "Your presence is the greatest gift. If you would like to contribute to our honeymoon, you can use the account below.",
    )
    const val GIFTS_ACCOUNT_HOLDER = "Angelo & Viviane"
    const val GIFTS_IBAN = "PT50 0000 0000 0000 0000 0000 0"
}

data class ScheduleItem(val time: String, val title: Localized, val description: Localized)

data class Venue(
    val label: Localized,
    val name: String,
    val time: Localized,
    val address: String,
    val mapsUrl: String,
)

data class Stay(val name: String, val distance: Localized, val note: Localized, val url: String)
