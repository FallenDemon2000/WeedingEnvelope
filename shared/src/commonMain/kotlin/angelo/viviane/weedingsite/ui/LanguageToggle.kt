package angelo.viviane.weedingsite.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import angelo.viviane.weedingsite.i18n.Language
import angelo.viviane.weedingsite.i18n.LocalLanguage
import angelo.viviane.weedingsite.i18n.UiText
import angelo.viviane.weedingsite.i18n.text

/** Small "PT | EN" pill switching the site language. */
@Composable
fun LanguageToggle(onSelect: (Language) -> Unit, modifier: Modifier = Modifier) {
    val current = LocalLanguage.current
    val colors = MaterialTheme.colorScheme
    val description = UiText.ChooseLanguage.text
    Surface(
        modifier = modifier.semantics { contentDescription = description },
        shape = CircleShape,
        color = colors.surface.copy(alpha = 0.85f),
        border = BorderStroke(1.dp, colors.outlineVariant),
    ) {
        Row(Modifier.padding(3.dp)) {
            Language.entries.forEach { language ->
                val isSelected = language == current
                Box(
                    Modifier
                        .clip(CircleShape)
                        .background(if (isSelected) colors.primary else Color.Transparent)
                        .clickable { if (!isSelected) onSelect(language) }
                        .semantics {
                            role = Role.RadioButton
                            selected = isSelected
                        }
                        .padding(horizontal = 10.dp, vertical = 4.dp),
                ) {
                    Text(
                        language.label,
                        style = MaterialTheme.typography.labelMedium,
                        color = if (isSelected) colors.onPrimary else colors.onSurfaceVariant,
                    )
                }
            }
        }
    }
}
