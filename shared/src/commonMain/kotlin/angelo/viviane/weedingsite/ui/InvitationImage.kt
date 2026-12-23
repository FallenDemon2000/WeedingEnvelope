package angelo.viviane.weedingsite.ui

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import angelo.viviane.weedingsite.i18n.Language
import angelo.viviane.weedingsite.i18n.LocalLanguage
import angelo.viviane.weedingsite.i18n.UiText
import angelo.viviane.weedingsite.i18n.text
import org.jetbrains.compose.resources.painterResource
import weedingsite.shared.generated.resources.Res
import weedingsite.shared.generated.resources.invite_en
import weedingsite.shared.generated.resources.invite_pt

const val INVITATION_ASPECT_RATIO = 1240f / 1748f
const val INVITATION_REVEAL_FRACTION = 0.6f

@Composable
fun InvitationImage(
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Fit,
    alignment: Alignment = Alignment.Center,
) {
    val resource = when (LocalLanguage.current) {
        Language.Portuguese -> Res.drawable.invite_pt
        Language.English -> Res.drawable.invite_en
    }
    Image(
        painter = painterResource(resource),
        contentDescription = UiText.InvitationImageDescription.text,
        modifier = modifier,
        alignment = alignment,
        contentScale = contentScale,
    )
}
