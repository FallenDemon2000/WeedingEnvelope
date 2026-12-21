package angelo.viviane.weedingsite.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.dp

/** Draws a heart of [size] px centered on [center]. Drawn instead of a text glyph, since web fonts lack symbols/emoji. */
fun DrawScope.drawHeart(center: Offset, size: Float, color: Color) {
    val left = center.x - size / 2
    val top = center.y - size / 2
    val path = Path().apply {
        moveTo(left + size / 2, top + size * 0.92f)
        cubicTo(left - size * 0.12f, top + size * 0.45f, left + size * 0.12f, top - size * 0.08f, left + size / 2, top + size * 0.25f)
        cubicTo(left + size * 0.88f, top - size * 0.08f, left + size * 1.12f, top + size * 0.45f, left + size / 2, top + size * 0.92f)
        close()
    }
    drawPath(path, color)
}

@Composable
fun HeartDivider(modifier: Modifier = Modifier) {
    val line = MaterialTheme.colorScheme.outline
    val heart = MaterialTheme.colorScheme.secondary
    Row(modifier, verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Canvas(Modifier.size(48.dp, 1.dp)) { drawRect(line) }
        Canvas(Modifier.size(14.dp)) { drawHeart(center, size.minDimension, heart) }
        Canvas(Modifier.size(48.dp, 1.dp)) { drawRect(line) }
    }
}
