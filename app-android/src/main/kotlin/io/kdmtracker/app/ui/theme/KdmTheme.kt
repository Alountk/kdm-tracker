package io.kdmtracker.app.ui.theme

import android.provider.Settings
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalContext

/**
 * When `true`, non-essential transitions and size/counter animations snap immediately.
 * Defaults to the system's `ANIMATOR_DURATION_SCALE == 0f` accessibility setting.
 */
val LocalReducedMotion = staticCompositionLocalOf { false }

/**
 * The Atramentum Lantern theme. Every screen reads its colours, type and shapes from Material 3
 * roles, so mounting this at the root restyles the whole app without editing any screen.
 */
@Composable
fun KdmTheme(
    reducedMotion: Boolean? = null,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val systemReducedMotion =
        remember(context) {
            runCatching {
                Settings.Global.getFloat(
                    context.contentResolver,
                    Settings.Global.ANIMATOR_DURATION_SCALE,
                    1f,
                ) == 0f
            }.getOrDefault(false)
        }
    CompositionLocalProvider(LocalReducedMotion provides (reducedMotion ?: systemReducedMotion)) {
        MaterialTheme(
            colorScheme = KdmScheme,
            typography = KdmTypography,
            shapes = KdmShapes,
            content = content,
        )
    }
}
