package angelo.viviane.weedingsite.rsvp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import angelo.viviane.weedingsite.content.WeddingContent
import angelo.viviane.weedingsite.i18n.LocalLanguage
import angelo.viviane.weedingsite.i18n.UiText
import angelo.viviane.weedingsite.i18n.text
import angelo.viviane.weedingsite.platform.postForm
import kotlinx.coroutines.launch

private enum class RsvpStatus { Editing, Sending, SentYes, SentNo, Failed }

/** Name, optional message and two buttons; the reply is sent to Netlify Forms, which emails the couple. */
@Composable
fun RsvpForm(modifier: Modifier = Modifier) {
    val language = LocalLanguage.current
    val scope = rememberCoroutineScope()
    val uriHandler = LocalUriHandler.current
    var name by rememberSaveable { mutableStateOf("") }
    var message by rememberSaveable { mutableStateOf("") }
    var nameMissing by rememberSaveable { mutableStateOf(false) }
    var status by rememberSaveable { mutableStateOf(RsvpStatus.Editing) }

    fun reply(attending: Boolean) {
        if (name.isBlank()) {
            nameMissing = true
            return
        }
        status = RsvpStatus.Sending
        scope.launch {
            val sent = postForm(rsvpFormBody(RsvpReply(name, attending, message, language.code)))
            status = when {
                !sent -> RsvpStatus.Failed
                attending -> RsvpStatus.SentYes
                else -> RsvpStatus.SentNo
            }
        }
    }

    Column(modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        if (status == RsvpStatus.SentYes || status == RsvpStatus.SentNo) {
            Text(
                (if (status == RsvpStatus.SentYes) UiText.RsvpThanksYes else UiText.RsvpThanksNo).text,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center,
            )
            TextButton(onClick = { status = RsvpStatus.Editing }) { Text(UiText.RsvpChangeAnswer.text) }
            return@Column
        }

        val sending = status == RsvpStatus.Sending
        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it
                if (it.isNotBlank()) nameMissing = false
            },
            label = { Text(UiText.RsvpNameLabel.text) },
            placeholder = { Text(UiText.RsvpNameHint.text) },
            isError = nameMissing,
            supportingText = if (nameMissing) ({ Text(UiText.RsvpNameRequired.text) }) else null,
            singleLine = true,
            enabled = !sending,
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words, imeAction = ImeAction.Next),
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = message,
            onValueChange = { message = it },
            label = { Text(UiText.RsvpMessageLabel.text) },
            placeholder = { Text(UiText.RsvpMessageHint.text) },
            minLines = 2,
            enabled = !sending,
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(Modifier.height(16.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { reply(attending = true) }, enabled = !sending, modifier = Modifier.weight(1f)) {
                Text(UiText.RsvpYes.text, textAlign = TextAlign.Center)
            }
            OutlinedButton(onClick = { reply(attending = false) }, enabled = !sending, modifier = Modifier.weight(1f)) {
                Text(UiText.RsvpNo.text, textAlign = TextAlign.Center)
            }
        }
        if (sending) {
            Spacer(Modifier.height(12.dp))
            Text(UiText.RsvpSending.text, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        if (status == RsvpStatus.Failed) {
            Spacer(Modifier.height(12.dp))
            Text(
                UiText.RsvpFailed.text,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.error,
                textAlign = TextAlign.Center,
            )
            TextButton(onClick = { uriHandler.openUri("mailto:${WeddingContent.CONTACT_EMAIL}?subject=RSVP") }) {
                Text(WeddingContent.CONTACT_EMAIL)
            }
        }
    }
}
