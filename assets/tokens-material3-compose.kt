// android-ui-ux-master v2.0 — Starter Semantic Token Template (Jetpack Compose / M3)
// Adapt palette, fonts, and surface materials to your selected visual archetype.

package com.example.app.ui.theme

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
data class ExtendedColors(
    val canvas: Color,
    val surfaceLow: Color,
    val surfaceCard: Color,
    val surfaceHigh: Color,
    val floatingDock: Color,
    val ambientGlow: Color,
    val specularTop: Color,
    val specularBottom: Color,
    val success: Color,
    val warning: Color,
    val info: Color,
)

@Immutable
data class AppSpacing(
    val xs: Dp = 4.dp,
    val sm: Dp = 8.dp,
    val md: Dp = 12.dp,
    val base: Dp = 16.dp,
    val lg: Dp = 20.dp,
    val xl: Dp = 24.dp,
    val section: Dp = 28.dp,
    val dockClearance: Dp = 96.dp,
)

object AppRadii {
    val Sm = RoundedCornerShape(12.dp)
    val Md = RoundedCornerShape(16.dp)
    val Card = RoundedCornerShape(24.dp)
    val Sheet = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    val Pill = RoundedCornerShape(50)
}

object AppMotion {
    // Spatial expressive spring (cards, morphing dock pills, sheets)
    fun <T> spatialExpressive() = spring<T>(
        dampingRatio = 0.72f,
        stiffness = 380f,
    )

    // Spatial snappy spring (press scale, toggle thumb, chip pop)
    fun <T> spatialFast() = spring<T>(
        dampingRatio = 0.80f,
        stiffness = 700f,
    )

    // Non-overshooting effects spring (alpha, color, tint—never bounce!)
    fun <T> effects() = spring<T>(
        dampingRatio = Spring.DampingRatioNoBouncy,
        stiffness = 500f,
    )
}

// Example: Atmospheric Dark Glass archetype
val DarkExtendedColors = ExtendedColors(
    canvas = Color(0xFF0A0D14),
    surfaceLow = Color(0xFF10141F),
    surfaceCard = Color(0xFF161B28),
    surfaceHigh = Color(0xFF1F2638),
    floatingDock = Color(0xE6151924),
    ambientGlow = Color(0x472E6BFF),
    specularTop = Color(0x29FFFFFF),
    specularBottom = Color(0x08FFFFFF),
    success = Color(0xFF34D399),
    warning = Color(0xFFFBBF24),
    info = Color(0xFF38BDF8),
)

// Example: Warm Editorial Light archetype
val LightExtendedColors = ExtendedColors(
    canvas = Color(0xFFFAF8F5),
    surfaceLow = Color(0xFFF3F0EB),
    surfaceCard = Color(0xFFFFFFFF),
    surfaceHigh = Color(0xFFEFECE6),
    floatingDock = Color(0xFF161820),
    ambientGlow = Color(0x3360A5FA),
    specularTop = Color(0x22000000),
    specularBottom = Color(0x0A000000),
    success = Color(0xFF16A34A),
    warning = Color(0xFFD97706),
    info = Color(0xFF0284C7),
)

val LocalExtendedColors = staticCompositionLocalOf { DarkExtendedColors }
val LocalAppSpacing = staticCompositionLocalOf { AppSpacing() }

/**
 * Top-lit 1dp specular hairline border for elevated dark/glass cards.
 */
fun specularRimBorder(colors: ExtendedColors): BorderStroke = BorderStroke(
    width = 1.dp,
    brush = Brush.verticalGradient(listOf(colors.specularTop, colors.specularBottom)),
)

/**
 * Zero-recomposition-allocation localized atmospheric wash at the top of a screen.
 */
fun Modifier.atmosphericTopWash(
    glowColor: Color,
    canvasColor: Color,
): Modifier = drawWithCache {
    val brush = Brush.radialGradient(
        colors = listOf(glowColor, canvasColor.copy(alpha = 0f)),
        center = Offset(size.width * 0.5f, 0f),
        radius = size.width * 0.95f,
    )
    onDrawBehind {
        drawRect(color = canvasColor)
        drawRect(brush = brush)
    }
}

@Composable
fun AppTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit,
) {
    val extended = if (darkTheme) DarkExtendedColors else LightExtendedColors
    val colorScheme = if (darkTheme) {
        darkColorScheme(
            primary = Color(0xFF3B82F6),
            onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFF1B3366),
            onPrimaryContainer = Color(0xFFD6E4FF),
            background = extended.canvas,
            surface = extended.surfaceCard,
            onSurface = Color(0xFFF3F5F8),
            onSurfaceVariant = Color(0xFFA3ABB8),
            outlineVariant = Color(0x24FFFFFF),
        )
    } else {
        lightColorScheme(
            primary = Color(0xFF1F2F46),
            onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFE3EAF3),
            onPrimaryContainer = Color(0xFF132033),
            background = extended.canvas,
            surface = extended.surfaceCard,
            onSurface = Color(0xFF16181D),
            onSurfaceVariant = Color(0xFF5A606D),
            outlineVariant = Color(0x1F16181D),
        )
    }

    CompositionLocalProvider(
        LocalExtendedColors provides extended,
        LocalAppSpacing provides AppSpacing(),
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            content = content,
        )
    }
}
