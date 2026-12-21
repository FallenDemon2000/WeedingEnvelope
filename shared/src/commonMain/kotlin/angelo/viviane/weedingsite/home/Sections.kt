package angelo.viviane.weedingsite.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import angelo.viviane.weedingsite.content.WeddingContent
import angelo.viviane.weedingsite.i18n.UiText
import angelo.viviane.weedingsite.i18n.text
import angelo.viviane.weedingsite.rsvp.RsvpForm
import angelo.viviane.weedingsite.navigation.Section
import angelo.viviane.weedingsite.theme.WeddingColors
import angelo.viviane.weedingsite.ui.HeartDivider
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

private val ContentMaxWidth = 640.dp
private val CardShape = RoundedCornerShape(20.dp)

@OptIn(ExperimentalTime::class)
@Composable
fun InvitationSection() {
    val colors = MaterialTheme.colorScheme
    val countdown = remember {
        countdownLabel(Clock.System.now().toEpochMilliseconds(), WeddingContent.WEDDING_START_EPOCH_MILLIS)
    }
    Column(
        Modifier
            .fillMaxWidth()
            .background(Brush.verticalGradient(listOf(colors.primaryContainer, colors.background)))
            .padding(horizontal = 24.dp, vertical = 56.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            WeddingContent.INVITATION_INTRO.text.uppercase(),
            style = MaterialTheme.typography.labelLarge,
            color = colors.onSurfaceVariant,
        )
        Spacer(Modifier.height(24.dp))
        Text(WeddingContent.PARTNER_ONE, style = MaterialTheme.typography.displaySmall, color = colors.primary)
        Text("&", style = MaterialTheme.typography.headlineMedium, color = colors.secondary)
        Text(WeddingContent.PARTNER_TWO, style = MaterialTheme.typography.displaySmall, color = colors.primary)
        Spacer(Modifier.height(20.dp))
        Text(
            WeddingContent.INVITATION_MESSAGE.text,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            modifier = Modifier.widthIn(max = 360.dp),
        )
        HeartDivider(Modifier.padding(vertical = 24.dp))
        Text(WeddingContent.DATE_LONG.text, style = MaterialTheme.typography.titleLarge, color = colors.primary, textAlign = TextAlign.Center)
        Spacer(Modifier.height(6.dp))
        Text(
            "${WeddingContent.START_TIME}  |  ${WeddingContent.CITY}",
            style = MaterialTheme.typography.bodyMedium,
            color = colors.onSurfaceVariant,
        )
        Spacer(Modifier.height(24.dp))
        Surface(shape = CircleShape, color = colors.secondaryContainer) {
            Text(
                countdown.text,
                style = MaterialTheme.typography.labelLarge,
                color = colors.onSecondaryContainer,
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
            )
        }
        Spacer(Modifier.height(32.dp))
        Text(UiText.ScrollHint.text, style = MaterialTheme.typography.bodySmall, color = colors.onSurfaceVariant)
    }
}

@Composable
fun ScheduleSection() = SectionContainer(Section.Schedule) {
    InfoCard {
        WeddingContent.schedule.forEachIndexed { index, item ->
            if (index > 0) HorizontalDivider(Modifier.padding(vertical = 12.dp), color = MaterialTheme.colorScheme.outlineVariant)
            Row(Modifier.fillMaxWidth()) {
                Text(
                    item.time,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.width(64.dp),
                )
                Column {
                    Text(item.title.text, style = MaterialTheme.typography.titleMedium)
                    Text(item.description.text, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
fun LocationSection() = SectionContainer(Section.Location) {
    val uriHandler = LocalUriHandler.current
    WeddingContent.venues.forEach { venue ->
        InfoCard {
            Eyebrow(venue.label.text)
            Text(venue.name, style = MaterialTheme.typography.titleLarge)
            Text(venue.time.text, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.secondary)
            Spacer(Modifier.height(8.dp))
            Text(venue.address, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(12.dp))
            OutlinedButton(onClick = { uriHandler.openUri(venue.mapsUrl) }) { Text(UiText.OpenInMaps.text) }
        }
    }
}

@Composable
fun AccommodationSection() = SectionContainer(Section.Accommodation) {
    val uriHandler = LocalUriHandler.current
    BodyText(WeddingContent.ACCOMMODATION_INTRO.text)
    WeddingContent.stays.forEach { stay ->
        InfoCard {
            Text(stay.name, style = MaterialTheme.typography.titleMedium)
            Text(stay.distance.text, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.secondary)
            Text(stay.note.text, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            TextButton(onClick = { uriHandler.openUri(stay.url) }) { Text(UiText.ViewWebsite.text) }
        }
    }
}

@Composable
fun DressCodeSection() = SectionContainer(Section.DressCode) {
    InfoCard(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(WeddingContent.DRESS_CODE_TITLE.text, style = MaterialTheme.typography.titleLarge, textAlign = TextAlign.Center)
        Spacer(Modifier.height(8.dp))
        BodyText(WeddingContent.DRESS_CODE_DESCRIPTION.text)
        Spacer(Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            WeddingContent.DRESS_CODE_COLOURS
                .zip(listOf(WeddingColors.Lavender, WeddingColors.Lilac, WeddingColors.Blush, WeddingColors.Rose))
                .forEach { (name, color) -> Swatch(name.text, color) }
        }
        Spacer(Modifier.height(16.dp))
        Text(WeddingContent.DRESS_CODE_NOTE.text, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun RsvpSection() = SectionContainer(Section.Rsvp) {
    InfoCard(horizontalAlignment = Alignment.CenterHorizontally) {
        BodyText(WeddingContent.RSVP_MESSAGE.text)
        Spacer(Modifier.height(8.dp))
        Text(
            WeddingContent.RSVP_DEADLINE.text,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.secondary,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(20.dp))
        RsvpForm()
    }
}

@Composable
fun GiftsSection() = SectionContainer(Section.Gifts) {
    InfoCard(horizontalAlignment = Alignment.CenterHorizontally) {
        BodyText(WeddingContent.GIFTS_MESSAGE.text)
        Spacer(Modifier.height(16.dp))
        Eyebrow(WeddingContent.GIFTS_ACCOUNT_HOLDER)
        SelectionContainer {
            Text(WeddingContent.GIFTS_IBAN, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
fun Footer(onReplayEnvelope: () -> Unit) {
    Column(
        Modifier.fillMaxWidth().padding(top = 16.dp, bottom = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        HeartDivider()
        Spacer(Modifier.height(12.dp))
        Text("${UiText.WithLove.text} ${WeddingContent.COUPLE_NAMES}", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
        TextButton(onClick = onReplayEnvelope) { Text(UiText.ReplayEnvelope.text) }
    }
}

@Composable
private fun SectionContainer(section: Section, content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier.widthIn(max = ContentMaxWidth).fillMaxWidth().padding(horizontal = 20.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(section.title.text.uppercase(), style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.primary)
            HeartDivider(Modifier.padding(top = 12.dp))
        }
        content()
    }
}

@Composable
private fun InfoCard(
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    content: @Composable ColumnScope.() -> Unit,
) {
    Surface(
        shape = CardShape,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(20.dp), horizontalAlignment = horizontalAlignment, content = content)
    }
}

@Composable
private fun Eyebrow(text: String) {
    Text(text.uppercase(), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary)
}

@Composable
private fun BodyText(text: String) {
    Text(text, style = MaterialTheme.typography.bodyLarge, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
}

@Composable
private fun Swatch(name: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            Modifier
                .size(40.dp)
                .background(color, CircleShape)
                .border(1.dp, MaterialTheme.colorScheme.outlineVariant, CircleShape),
        )
        Spacer(Modifier.height(4.dp))
        Text(name, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
