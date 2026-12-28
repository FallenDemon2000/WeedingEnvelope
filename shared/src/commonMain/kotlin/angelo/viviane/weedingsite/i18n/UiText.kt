package angelo.viviane.weedingsite.i18n

/** Fixed interface texts (buttons, labels, hints). Wedding details live in `WeddingContent`. */
object UiText {
    val EnvelopeHeadline = Localized("Recebeu um convite", "You are invited")
    val EnvelopeHint = Localized("Toque no envelope para abrir", "Tap the envelope to open")
    val EnvelopeDescription = Localized("Abrir o envelope do convite de casamento", "Open the wedding invitation envelope")
    val InvitationImageDescription = Localized(
        "Convite de casamento de Ângelo e Viviane",
        "Wedding invitation for Ângelo and Viviane",
    )
    val ScrollHint = Localized("Deslize para ver todos os detalhes", "Scroll down for all the details")
    val OpenInMaps = Localized("Abrir no Google Maps", "Open in Google Maps")
    val ViewWebsite = Localized("Ver website", "View website")
    val WithLove = Localized("Com amor,", "With love,")
    val ReplayEnvelope = Localized("Abrir o envelope novamente", "Open the envelope again")
    val ChooseLanguage = Localized("Idioma", "Language")

    val Today = Localized("É hoje!", "Today is the day!")
    val ThankYou = Localized("Obrigado por celebrarem connosco", "Thank you for celebrating with us")
    val OneDayLeft = Localized("Falta 1 dia", "1 day to go")
    fun daysLeft(days: Long) = Localized("Faltam $days dias", "$days days to go")

    val RsvpOpen = Localized("Confirmar", "Confirm")
    val RsvpClose = Localized("Fechar", "Close")
    val RsvpNameLabel = Localized("O seu nome", "Your name")
    val RsvpNameHint = Localized("Nome e apelido (ou nomes da família)", "Full name (or family names)")
    val RsvpMessageLabel = Localized("Mensagem (opcional)", "Message (optional)")
    val RsvpMessageHint = Localized("Alergias, restrições alimentares…", "Allergies, dietary needs…")
    val RsvpYes = Localized("Sim, vou!", "I'll be there!")
    val RsvpNo = Localized("Não posso ir", "I can't make it")
    val RsvpNameRequired = Localized("Escreva o seu nome antes de responder.", "Please enter your name before replying.")
    val RsvpSending = Localized("A enviar…", "Sending…")
    val RsvpThanksYes = Localized("Obrigado! Mal podemos esperar para celebrar consigo.", "Thank you! We can't wait to celebrate with you.")
    val RsvpThanksNo = Localized("Obrigado por nos avisar. Vamos sentir a sua falta!", "Thank you for letting us know. We will miss you!")
    val RsvpChangeAnswer = Localized("Alterar resposta", "Change answer")
    val RsvpFailed = Localized(
        "Não foi possível enviar a resposta. Tente novamente ou envie-nos um email:",
        "We couldn't send your reply. Please try again or email us:",
    )
}
