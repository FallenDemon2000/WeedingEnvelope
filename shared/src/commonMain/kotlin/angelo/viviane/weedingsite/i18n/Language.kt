package angelo.viviane.weedingsite.i18n

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf

/** Site languages. Portuguese is the default; English is opt-in via `?lang=en` or the language toggle. */
enum class Language(val code: String, val label: String) {
    Portuguese("pt", "PT"),
    English("en", "EN");

    companion object {
        val Default = Portuguese

        fun fromCode(code: String?): Language? {
            val normalized = code?.trim()?.lowercase() ?: return null
            return entries.firstOrNull { it.code == normalized }
        }
    }
}

/** A guest-facing text in every supported language. */
data class Localized(val pt: String, val en: String) {
    fun get(language: Language): String = when (language) {
        Language.Portuguese -> pt
        Language.English -> en
    }
}

val LocalLanguage = staticCompositionLocalOf { Language.Default }

/** Resolves this text for the language currently provided by [LocalLanguage]. */
val Localized.text: String
    @Composable @ReadOnlyComposable get() = get(LocalLanguage.current)

/** The `lang` URL query parameter wins (shared links), then the guest's saved choice, then Portuguese. */
fun resolveLanguage(queryLanguage: Language?, savedLanguage: Language?): Language =
    queryLanguage ?: savedLanguage ?: Language.Default

private const val LANG_PARAM = "lang"

/** Reads the language from a URL query such as `?lang=en`. */
fun languageFromQuery(query: String): Language? =
    queryParams(query).lastOrNull { it.first == LANG_PARAM }?.let { Language.fromCode(it.second) }

/**
 * Returns [query] with the `lang` parameter set for [language] (omitted for the default language),
 * keeping other parameters. The result starts with `?`, or is empty when there are no parameters.
 */
fun queryWithLanguage(query: String, language: Language): String {
    val kept = query.removePrefix("?").split('&').filter { it.isNotEmpty() && it.substringBefore('=') != LANG_PARAM }
    val params = if (language == Language.Default) kept else kept + "$LANG_PARAM=${language.code}"
    return if (params.isEmpty()) "" else params.joinToString("&", prefix = "?")
}

private fun queryParams(query: String): List<Pair<String, String>> =
    query.removePrefix("?").split('&').filter { it.isNotEmpty() }.map { it.substringBefore('=') to it.substringAfter('=', "") }
