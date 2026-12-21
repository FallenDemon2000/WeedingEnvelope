package angelo.viviane.weedingsite.platform

import js.objects.unsafeJso
import web.dom.document
import web.history.history
import web.http.BodyInit
import web.http.Headers
import web.http.POST
import web.http.RequestInit
import web.http.RequestMethod
import web.http.fetch
import web.location.location
import web.storage.localStorage
import kotlin.coroutines.cancellation.CancellationException
import kotlin.js.ExperimentalWasmJsInterop

private const val ENVELOPE_OPENED_KEY = "weddingsite.envelopeOpened"
private const val LANGUAGE_KEY = "weddingsite.language"

// Storage and history can throw (e.g. disabled storage or private mode). These are best-effort:
// on failure the guest simply sees the envelope again, the default language, or keeps the previous URL.
actual fun hasOpenedEnvelope(): Boolean = readStorage(ENVELOPE_OPENED_KEY) == "true"

actual fun setEnvelopeOpened(opened: Boolean) {
    try {
        if (opened) localStorage.setItem(ENVELOPE_OPENED_KEY, "true")
        else localStorage.removeItem(ENVELOPE_OPENED_KEY)
    } catch (_: Throwable) {
    }
}

actual fun currentUrlHash(): String = location.hash

actual fun replaceUrlHash(sectionId: String?) {
    val target = if (sectionId == null) "" else "#$sectionId"
    if (location.hash != target) replaceUrl(location.pathname + location.search + target)
}

actual fun currentUrlQuery(): String = location.search

actual fun replaceUrlQuery(query: String) {
    if (location.search != query) replaceUrl(location.pathname + query + location.hash)
}

actual fun savedLanguageCode(): String? = readStorage(LANGUAGE_KEY)

actual fun saveLanguageCode(code: String) {
    try {
        localStorage.setItem(LANGUAGE_KEY, code)
    } catch (_: Throwable) {
    }
}

actual fun setDocumentLanguage(code: String) {
    document.documentElement.lang = code
}

@OptIn(ExperimentalWasmJsInterop::class)
actual suspend fun postForm(body: String): Boolean =
    try {
        fetch(
            "/",
            unsafeJso<RequestInit> {
                method = RequestMethod.POST
                headers = Headers().apply { set("Content-Type", "application/x-www-form-urlencoded") }
                this.body = BodyInit(body)
            },
        ).use { it.ok }
    } catch (e: CancellationException) {
        throw e
    } catch (_: Throwable) {
        false
    }

private fun readStorage(key: String): String? =
    try {
        localStorage.getItem(key)
    } catch (_: Throwable) {
        null
    }

@OptIn(ExperimentalWasmJsInterop::class)
private fun replaceUrl(url: String) {
    try {
        history.replaceState(null, "", url)
    } catch (_: Throwable) {
    }
}
