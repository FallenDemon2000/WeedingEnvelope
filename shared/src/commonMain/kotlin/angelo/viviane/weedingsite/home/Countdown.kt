package angelo.viviane.weedingsite.home

import angelo.viviane.weedingsite.i18n.Localized
import angelo.viviane.weedingsite.i18n.UiText

private const val DAY_MILLIS = 24 * 60 * 60 * 1000L

fun countdownLabel(nowMillis: Long, eventMillis: Long): Localized {
    val remaining = eventMillis - nowMillis
    return when {
        remaining > 0 -> {
            val days = (remaining + DAY_MILLIS - 1) / DAY_MILLIS
            if (days == 1L) UiText.OneDayLeft else UiText.daysLeft(days)
        }
        remaining > -DAY_MILLIS -> UiText.Today
        else -> UiText.ThankYou
    }
}
