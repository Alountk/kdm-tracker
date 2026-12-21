package io.kdmtracker.app.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import io.kdmtracker.app.ui.theme.LocalReducedMotion

/**
 * Displays an integer counter with a directional vertical slide + fade when the value changes,
 * or swaps immediately when [LocalReducedMotion] is enabled.
 */
@Composable
fun AnimatedNumericText(
    value: Int,
    modifier: Modifier = Modifier,
    style: TextStyle = LocalTextStyle.current,
    color: Color = Color.Unspecified,
    fontWeight: FontWeight? = null,
    label: String = "numericCounter",
) {
    if (LocalReducedMotion.current) {
        Text(
            text = value.toString(),
            style = style,
            color = color,
            fontWeight = fontWeight,
            modifier = modifier,
        )
        return
    }

    AnimatedContent(
        targetState = value,
        modifier = modifier,
        contentAlignment = Alignment.Center,
        transitionSpec = {
            val upward = targetState > initialState
            val enter =
                slideInVertically(animationSpec = tween(durationMillis = 180)) { height ->
                    if (upward) height / 2 else -height / 2
                } + fadeIn(animationSpec = tween(durationMillis = 150))
            val exit =
                slideOutVertically(animationSpec = tween(durationMillis = 180)) { height ->
                    if (upward) -height / 2 else height / 2
                } + fadeOut(animationSpec = tween(durationMillis = 120))
            (enter togetherWith exit).using(SizeTransform(clip = false))
        },
        label = label,
    ) { count ->
        Text(
            text = count.toString(),
            style = style,
            color = color,
            fontWeight = fontWeight,
        )
    }
}

/**
 * Applies a subtle tactile spring press scale (`0.96f`) while [interactionSource] is pressed,
 * disabled automatically when [LocalReducedMotion] is enabled or [enabled] is false.
 */
fun Modifier.pressScale(
    interactionSource: InteractionSource,
    enabled: Boolean = true,
): Modifier =
    composed {
        val reducedMotion = LocalReducedMotion.current
        if (reducedMotion || !enabled) return@composed this
        val pressed by interactionSource.collectIsPressedAsState()
        val scale by animateFloatAsState(
            targetValue = if (pressed) 0.96f else 1f,
            animationSpec = spring(stiffness = Spring.StiffnessMedium, dampingRatio = 0.85f),
            label = "pressScale",
        )
        graphicsLayer {
            scaleX = scale
            scaleY = scale
        }
    }
