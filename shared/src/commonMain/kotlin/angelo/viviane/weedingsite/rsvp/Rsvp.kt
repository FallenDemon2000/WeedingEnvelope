package angelo.viviane.weedingsite.rsvp

/**
 * Name of the Netlify form that receives RSVPs. It must match the hidden `<form name="rsvp">`
 * in `webApp/src/webMain/resources/index.html`, which Netlify detects at deploy time.
 */
const val RSVP_FORM_NAME = "rsvp"

data class RsvpReply(val name: String, val attending: Boolean, val message: String, val languageCode: String)

/** Encodes [reply] as the `application/x-www-form-urlencoded` body Netlify Forms expects. */
fun rsvpFormBody(reply: RsvpReply): String =
    listOf(
        "form-name" to RSVP_FORM_NAME,
        "name" to reply.name.trim(),
        "attending" to if (reply.attending) "yes" else "no",
        "message" to reply.message.trim(),
        "language" to reply.languageCode,
    ).joinToString("&") { (key, value) -> "${formEncode(key)}=${formEncode(value)}" }

private const val HEX = "0123456789ABCDEF"

private fun formEncode(value: String): String = buildString {
    for (byte in value.encodeToByteArray()) {
        val b = byte.toInt() and 0xFF
        val c = b.toChar()
        when {
            c in 'a'..'z' || c in 'A'..'Z' || c in '0'..'9' || c in "-._*" -> append(c)
            c == ' ' -> append('+')
            else -> append('%').append(HEX[b shr 4]).append(HEX[b and 0x0F])
        }
    }
}
