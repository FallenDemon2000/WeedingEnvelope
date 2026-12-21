package angelo.viviane.weedingsite.platform

expect fun hasOpenedEnvelope(): Boolean

expect fun setEnvelopeOpened(opened: Boolean)

/** Current URL hash including the leading `#`, or an empty string. */
expect fun currentUrlHash(): String

/** Replaces the URL hash without adding a history entry; `null` removes it. */
expect fun replaceUrlHash(sectionId: String?)

/** Current URL query including the leading `?`, or an empty string. */
expect fun currentUrlQuery(): String

/** Replaces the URL query (starting with `?`, or empty) without adding a history entry, keeping the hash. */
expect fun replaceUrlQuery(query: String)

/** Language code the guest chose earlier on this device, if any. */
expect fun savedLanguageCode(): String?

expect fun saveLanguageCode(code: String)

/** Sets the page's `lang` attribute (used by screen readers and browser translation prompts). */
expect fun setDocumentLanguage(code: String)

/** POSTs a URL-encoded form [body] to the site root; returns whether the server accepted it. */
expect suspend fun postForm(body: String): Boolean
