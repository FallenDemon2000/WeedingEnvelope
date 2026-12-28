package angelo.viviane.weedingsite.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import angelo.viviane.weedingsite.content.WeddingContent
import angelo.viviane.weedingsite.i18n.UiText
import angelo.viviane.weedingsite.i18n.text
import angelo.viviane.weedingsite.navigation.Section
import angelo.viviane.weedingsite.theme.WeddingColors
import angelo.viviane.weedingsite.ui.HeartDivider
import angelo.viviane.weedingsite.ui.INVITATION_ASPECT_RATIO
import angelo.viviane.weedingsite.ui.InvitationImage
import org.jetbrains.compose.resources.painterResource
import weedingsite.shared.generated.resources.Res
import weedingsite.shared.generated.resources.angelo_viviane
import weedingsite.shared.generated.resources.dress_code_examples

private val ContentMaxWidth = 640.dp
private val CardShape = RoundedCornerShape(20.dp)
private const val CouplePhotoAspectRatio = 900f / 1600f

@Composable
fun InvitationSection() {
    val colors = MaterialTheme.colorScheme
    Column(
        Modifier
            .fillMaxWidth()
            .background(Brush.verticalGradient(listOf(colors.primaryContainer, colors.background)))
            .padding(horizontal = 12.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        InvitationImage(
            Modifier
                .widthIn(max = ContentMaxWidth)
                .fillMaxWidth()
                .aspectRatio(INVITATION_ASPECT_RATIO)
                .shadow(8.dp, RoundedCornerShape(4.dp))
                .clip(RoundedCornerShape(4.dp)),
        )
    }
}

@Composable
fun WelcomeSection() = SectionContainer(Section.Welcome) {
    InfoCard(horizontalAlignment = Alignment.CenterHorizontally) {
        BodyText(WeddingContent.WELCOME_MESSAGE.text)
    }
}

@Composable
fun ScheduleSection() = SectionContainer(Section.Schedule) {
    InfoCard {
        WeddingContent.schedule.forEachIndexed { index, item ->
            if (index > 0) HorizontalDivider(Modifier.padding(vertical = 12.dp), color = MaterialTheme.colorScheme.outlineVariant)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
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
fun DressCodeSection() = SectionContainer(Section.DressCode) {
    InfoCard(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(WeddingContent.DRESS_CODE_TITLE.text, style = MaterialTheme.typography.titleLarge, textAlign = TextAlign.Center)
        Spacer(Modifier.height(8.dp))
        BodyText(WeddingContent.DRESS_CODE_DESCRIPTION.text)
        Spacer(Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            WeddingContent.DRESS_CODE_COLOURS
                .zip(listOf(WeddingColors.Lavender, WeddingColors.Lilac, WeddingColors.Blush, WeddingColors.Rose))
                .forEach { [name, color] -> Swatch(name.text, color) }
        }
        Spacer(Modifier.height(16.dp))
        Image(
            painter = painterResource(Res.drawable.dress_code_examples),
            contentDescription = UiText.DressCodeExamplesDescription.text,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 12.dp, top = 12.dp, end = 12.dp),
        )
        Spacer(Modifier.height(16.dp))
        Text(WeddingContent.DRESS_CODE_NOTE.text, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun AccommodationSection() = SectionContainer(Section.Accommodation) {
    val uriHandler = LocalUriHandler.current
    BodyText(WeddingContent.ACCOMMODATION_INTRO.text)
    WeddingContent.stays.forEach { stay ->
        InfoCard {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.Top,
            ) {
                Column(Modifier.weight(1f)) {
                    Text(stay.name, style = MaterialTheme.typography.titleMedium)
                    Text(stay.distance.text, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.secondary)
                    Text(stay.note.text, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    TextButton(onClick = { uriHandler.openUri(stay.url) }) { Text(UiText.ViewWebsite.text) }
                }
                Column(
                    modifier = Modifier.width(104.dp),
                    horizontalAlignment = Alignment.End,
                ) {
                    Text(
                        stay.price.text,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.secondary,
                        textAlign = TextAlign.End,
                    )
                    Text(
                        WeddingContent.ACCOMMODATION_PRICE_NOTE.text,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.End,
                    )
                }
            }
        }
    }
}

@Composable
fun Footer(onReplayEnvelope: () -> Unit) {
    Column(
        Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        HeartDivider()
        Text("${UiText.WithLove.text} ${WeddingContent.COUPLE_NAMES}", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
        Image(
            painter = painterResource(Res.drawable.angelo_viviane),
            contentDescription = UiText.CouplePhotoDescription.text,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .widthIn(max = 320.dp)
                .fillMaxWidth()
                .aspectRatio(CouplePhotoAspectRatio)
                .shadow(6.dp, CardShape)
                .clip(CardShape)
                .border(1.dp, MaterialTheme.colorScheme.outlineVariant, CardShape),
        )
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
            Text(
                text = section.title.text.uppercase(),
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center,
            )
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
    Text(
        text = text,
        style = MaterialTheme.typography.bodyLarge,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth(),
    )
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
