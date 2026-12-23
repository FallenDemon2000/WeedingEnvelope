package angelo.viviane.weedingsite.envelope

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.min
import androidx.compose.ui.zIndex
import angelo.viviane.weedingsite.i18n.Language
import angelo.viviane.weedingsite.i18n.UiText
import angelo.viviane.weedingsite.i18n.text
import angelo.viviane.weedingsite.theme.WeddingColors
import angelo.viviane.weedingsite.ui.INVITATION_ASPECT_RATIO
import angelo.viviane.weedingsite.ui.INVITATION_REVEAL_FRACTION
import angelo.viviane.weedingsite.ui.InvitationImage
import angelo.viviane.weedingsite.ui.LanguageToggle
import angelo.viviane.weedingsite.ui.drawHeart
import kotlinx.coroutines.delay

private const val FLAP_HEIGHT_RATIO = 0.58f
private const val ENVELOPE_HEIGHT_RATIO = 0.64f
private const val LETTER_WIDTH_RATIO = 0.9f
private const val ENVELOPE_MAX_WIDTH = 440
private const val ENVELOPE_VIEWPORT_WIDTH_RATIO = 0.86f
private const val ENVELOPE_VIEWPORT_HEIGHT_RATIO = 0.52f

/**
 * Closed, glowing envelope that waits for a tap, then opens the flap, slides the invitation
 * letter out and fades away before calling [onOpened].
 */
@Composable
fun EnvelopeIntro(onOpened: () -> Unit, onLanguageSelect: (Language) -> Unit, modifier: Modifier = Modifier) {
    val currentOnOpened by rememberUpdatedState(onOpened)
    var opening by remember { mutableStateOf(false) }
    val flap = remember { Animatable(0f) }
    val letter = remember { Animatable(0f) }
    val exit = remember { Animatable(0f) }

    LaunchedEffect(opening) {
        if (!opening) return@LaunchedEffect
        flap.animateTo(1f, tween(durationMillis = 700, easing = FastOutSlowInEasing))
        letter.animateTo(1f, tween(durationMillis = 900, easing = FastOutSlowInEasing))
        delay(450)
        exit.animateTo(1f, tween(durationMillis = 600))
        currentOnOpened()
    }

    val pulse = rememberInfiniteTransition(label = "envelopePulse")
    val glow by pulse.animateFloat(
        initialValue = 0.35f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1400, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "glow",
    )
    val breathe by pulse.animateFloat(
        initialValue = 1f,
        targetValue = 1.03f,
        animationSpec = infiniteRepeatable(tween(1400, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "breathe",
    )

    val colors = MaterialTheme.colorScheme
    BoxWithConstraints(
        modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(colors.background, colors.primaryContainer, colors.secondaryContainer))),
        contentAlignment = Alignment.Center,
    ) {
        val viewportHeight = maxHeight
        Column(
            Modifier.graphicsLayer {
                alpha = 1f - exit.value
                scaleX = 1f + exit.value * 0.2f
                scaleY = 1f + exit.value * 0.2f
            },
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            BoxWithConstraints(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                val width = min(
                    min(maxWidth * ENVELOPE_VIEWPORT_WIDTH_RATIO, ENVELOPE_MAX_WIDTH.dp),
                    viewportHeight * ENVELOPE_VIEWPORT_HEIGHT_RATIO,
                )
                val letterHeightRatio = LETTER_WIDTH_RATIO / INVITATION_ASPECT_RATIO
                val revealHeightRatio = letterHeightRatio * INVITATION_REVEAL_FRACTION
                val heightRatio = ENVELOPE_HEIGHT_RATIO + revealHeightRatio
                Box(Modifier.size(width, width * heightRatio)) {
                    Envelope(
                        flapProgress = flap.value,
                        letterProgress = letter.value,
                        glow = if (opening) glow * (1f - flap.value) else glow,
                        scale = if (opening) 1f else breathe,
                        onClick = { opening = true },
                        clickEnabled = !opening,
                        modifier = Modifier.fillMaxSize(),
                    )
                    Text(
                        UiText.EnvelopeHeadline.text,
                        style = MaterialTheme.typography.headlineSmall,
                        color = colors.primary,
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .offset(y = width * revealHeightRatio - 48.dp)
                            .graphicsLayer { alpha = 1f - flap.value },
                    )
                }
            }
            Spacer(Modifier.height(20.dp))
            Text(
                UiText.EnvelopeHint.text,
                style = MaterialTheme.typography.bodyLarge,
                color = colors.onSurfaceVariant,
                modifier = Modifier.graphicsLayer { alpha = if (opening) 0f else 0.5f + glow * 0.5f },
            )
        }
        if (!opening) {
            LanguageToggle(onLanguageSelect, Modifier.align(Alignment.TopEnd).padding(16.dp))
        }
    }
}

@Composable
private fun Envelope(
    flapProgress: Float,
    letterProgress: Float,
    glow: Float,
    scale: Float,
    onClick: () -> Unit,
    clickEnabled: Boolean,
    modifier: Modifier = Modifier,
) {
    val glowColor = MaterialTheme.colorScheme.secondary
    val description = UiText.EnvelopeDescription.text
    val sealColor = MaterialTheme.colorScheme.secondary
    BoxWithConstraints(
        modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .drawBehind {
                val envelopeHeight = size.width * ENVELOPE_HEIGHT_RATIO
                val glowCenter = Offset(size.width / 2f, size.height - envelopeHeight / 2f)
                val glowRadius = size.width * 0.85f
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(glowColor.copy(alpha = 0.5f * glow), Color.Transparent),
                        center = glowCenter,
                        radius = glowRadius,
                    ),
                    radius = glowRadius,
                    center = glowCenter,
                )
            }
            .clickable(
                enabled = clickEnabled,
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick,
            )
            .semantics {
                role = Role.Button
                contentDescription = description
            },
    ) {
        val envelopeHeight = maxWidth * ENVELOPE_HEIGHT_RATIO
        val revealHeight = maxHeight - envelopeHeight
        val flapOpenedPastHalf = flapProgress > 0.5f
        val cornerShape = RoundedCornerShape(4.dp)

        Box(
            Modifier
                .offset(y = revealHeight)
                .fillMaxWidth()
                .height(envelopeHeight)
                .zIndex(0f)
                .shadow(10.dp, cornerShape)
                .background(WeddingColors.EnvelopeBack, cornerShape),
        )

        Box(
            Modifier
                .zIndex(1f)
                .fillMaxSize()
                .clipToBounds(),
        ) {
            Letter(
                Modifier
                    .align(Alignment.TopCenter)
                    .offset(y = revealHeight)
                    .fillMaxWidth(LETTER_WIDTH_RATIO)
                    .aspectRatio(INVITATION_ASPECT_RATIO)
                    .graphicsLayer {
                        translationY = -letterProgress * size.height * INVITATION_REVEAL_FRACTION
                    },
            )
        }

        Canvas(
            Modifier
                .offset(y = revealHeight)
                .fillMaxWidth()
                .height(envelopeHeight)
                .zIndex(2f)
                .clip(cornerShape),
        ) {
            val w = size.width
            val h = size.height
            val notch = Offset(w / 2, h * 0.52f)
            val pocket = Path().apply {
                moveTo(0f, 0f)
                lineTo(notch.x, notch.y)
                lineTo(w, 0f)
                lineTo(w, h)
                lineTo(0f, h)
                close()
            }
            drawPath(pocket, WeddingColors.EnvelopePocket)
            val folds = Path().apply {
                moveTo(0f, h)
                lineTo(w / 2, h * 0.5f)
                lineTo(w, h)
            }
            drawPath(folds, WeddingColors.EnvelopeFold, style = Stroke(width = 2f))
        }

        Canvas(
            Modifier
                .zIndex(if (flapOpenedPastHalf) 0.5f else 3f)
                .offset(y = revealHeight)
                .fillMaxWidth()
                .height(envelopeHeight * FLAP_HEIGHT_RATIO)
                .graphicsLayer {
                    transformOrigin = TransformOrigin(0.5f, 0f)
                    rotationX = -180f * flapProgress
                    cameraDistance = 14f * density
                },
        ) {
            val w = size.width
            val h = size.height
            val flapPath = Path().apply {
                moveTo(0f, 0f)
                lineTo(w, 0f)
                lineTo(w / 2, h)
                close()
            }
            drawPath(flapPath, if (flapOpenedPastHalf) WeddingColors.EnvelopeFlapInside else WeddingColors.EnvelopeFlap)
            drawPath(flapPath, WeddingColors.EnvelopeFold, style = Stroke(width = 2f))
            if (!flapOpenedPastHalf) {
                val sealRadius = w * 0.07f
                val sealCenter = Offset(w / 2, h - sealRadius * 0.9f)
                drawCircle(sealColor, radius = sealRadius, center = sealCenter)
                drawCircle(Color.White.copy(alpha = 0.35f), radius = sealRadius * 0.8f, center = sealCenter, style = Stroke(width = 2f))
                drawHeart(sealCenter, sealRadius, Color.White)
            }
        }
    }
}

@Composable
private fun Letter(modifier: Modifier = Modifier) {
    InvitationImage(
        modifier
            .shadow(2.dp, RoundedCornerShape(4.dp))
            .background(WeddingColors.Paper, RoundedCornerShape(4.dp))
            .clip(RoundedCornerShape(4.dp)),
    )
}
