package com.example.yenimobiluygulama.ui.theme
import androidx.compose.material3.Typography
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun YeniMobilUygulamaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            background = Background,
            surface = SurfaceLight,
            primary = PrimaryBlue,
            secondary = AccentOrange,
            tertiary = SuccessGreen,
            onPrimary = Color(0xFFFFFFFF),
            onBackground = TextPrimary,
            onSurface = TextPrimary,
            onSecondary = Color(0xFFFFFFFF),
            surfaceVariant = GlassSurface,
            outline = GlassBorder
        ),
        typography = AppTypography,
        content = content
    )
}