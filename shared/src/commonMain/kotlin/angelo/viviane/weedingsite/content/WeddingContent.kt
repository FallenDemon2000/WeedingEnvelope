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
    val WELCOME_MESSAGE = Localized(
        "Estamos muito felizes por partilhar este dia convosco. A vossa presença tornará esta celebração ainda mais especial. Preparámos esta página para encontrarem todos os detalhes e viverem connosco cada momento deste dia inesquecível.\n\n Ângelo & Viviane",
        "We are so happy to share this day with you. Your presence will make our celebration even more special. We created this page so you can find all the details and share every moment of this unforgettable day with us.\n\n Ângelo & Viviane",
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
            name = "Quinta Cascata dos Sonhos",
            time = Localized("A partir das 13:00", "From 13:00"),
            address = "Travessa do Moinho 77, 2715-460 Almargem do Bispo, Sintra, Portugal",
            mapsUrl = "https://www.google.com/maps/search/?api=1&query=Quinta+Cascata+dos+Sonhos%2C+Travessa+do+Moinho+77%2C+Almargem+do+Bispo",
        ),
    )

    val ACCOMMODATION_INTRO = Localized(
        "Para quem vem de longe, sugerimos estes hotéis na zona do Campo Grande, a poucos minutos de carro da igreja. Assim será mais fácil chegar a tempo à cerimónia. Cada convidado deverá fazer a sua própria reserva.",
        "For guests travelling from afar, we suggest these hotels in the Campo Grande area, just a short drive from the church. This will make it easier to arrive at the ceremony on time. Guests are responsible for making their own reservations.",
    )
    val ACCOMMODATION_PRICE_NOTE = Localized(
        "Preço aproximado por noite. Confirme o valor atual no site.",
        "Approximate price per night. Check the current rate on the website.",
    )

    val stays = listOf(
        Stay(
            "Radisson Blu Hotel Lisbon",
            Localized("Campo Grande, perto da igreja", "Campo Grande, near the church"),
            Localized("Próximo do metro e do aeroporto.", "Close to the metro and airport."),
            Localized("€120–€145", "€120–€145"),
            "https://www.radissonhotels.com/pt-br/hoteis/radisson-blu-lisbon",
        ),
        Stay(
            "NH Lisboa Campo Grande",
            Localized("Campo Grande, perto da igreja", "Campo Grande, near the church"),
            Localized("Em frente ao Jardim Mário Soares e perto do metro.", "Opposite Jardim Mário Soares and close to the metro."),
            Localized("€75–€150", "€75–€150"),
            "https://www.nh-hotels.com/pt/hotel/nh-lisboa-campo-grande",
        ),
        Stay(
            "Masa Hotel Campo Grande",
            Localized("Campo Grande, perto da igreja", "Campo Grande, near the church"),
            Localized("Hotel com estacionamento, spa e receção 24 horas.", "Hotel with parking, a spa and 24-hour reception."),
            Localized("€85–€150", "€85–€150"),
            "https://www.masahotels-lisboncollection.com/pt",
        ),
    )

    val DRESS_CODE_TITLE = Localized("Formal / cocktail", "Formal / cocktail attire")
    val DRESS_CODE_DESCRIPTION = Localized(
        "O nosso tema é rosa-lavanda. Adorávamos ver apontamentos desta tonalidade no seu visual.",
        "Our theme is pink-lavender. We would love to see touches of this shade in your outfit.",
    )
    val DRESS_CODE_NOTE = Localized("Por favor, deixe o branco para a noiva.", "Please leave white for the bride.")
    val DRESS_CODE_COLOURS = listOf(
        Localized("Lavanda", "Lavender"),
        Localized("Lilás", "Lilac"),
        Localized("Rosa-claro", "Blush"),
        Localized("Rosa", "Rose"),
    )

    val RSVP_MESSAGE = Localized(
        "Adorávamos saber se pode estar presente na celebração do nosso casamento.",
        "We would love to know if you can be present at our wedding celebration.",
    )
    val RSVP_DEADLINE = Localized("Por favor, responda até 31 de julho de 2027", "Please reply by 31 July 2027")

    /** Shown as a fallback if an RSVP cannot be sent. Netlify also emails each RSVP here (see README). */
    const val CONTACT_EMAIL = "amendona6@gmail.com"
}

data class ScheduleItem(val time: String, val title: Localized, val description: Localized)

data class Venue(
    val label: Localized,
    val name: String,
    val time: Localized,
    val address: String,
    val mapsUrl: String,
)

data class Stay(
    val name: String,
    val distance: Localized,
    val note: Localized,
    val price: Localized,
    val url: String,
)
