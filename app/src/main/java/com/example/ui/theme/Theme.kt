package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.domain.model.Subject
import com.example.domain.model.ThemeMode

private val DarkColorScheme = darkColorScheme(
    primary = SagePrimaryDark,
    onPrimary = SageOnPrimaryDark,
    primaryContainer = SagePrimaryContainerDark,
    onPrimaryContainer = SageOnPrimaryContainerDark,
    secondary = SlateSecondaryDark,
    onSecondary = SlateOnSecondaryDark,
    secondaryContainer = SlateSecondaryContainerDark,
    onSecondaryContainer = SlateOnSecondaryContainerDark,
    tertiary = AmberTertiaryDark,
    onTertiary = AmberOnTertiaryDark,
    tertiaryContainer = AmberTertiaryContainerDark,
    onTertiaryContainer = AmberOnTertiaryContainerDark,
    background = CharcoalBackgroundDark,
    onBackground = CharcoalOnBackgroundDark,
    surface = CharcoalSurfaceDark,
    onSurface = CharcoalOnBackgroundDark,
    surfaceVariant = CharcoalSurfaceVariantDark,
    onSurfaceVariant = CharcoalOnSurfaceVariantDark,
    outline = CharcoalOutlineDark,
    outlineVariant = CharcoalOutlineVariantDark
)

private val LightColorScheme = lightColorScheme(
    primary = SagePrimaryLight,
    onPrimary = SageOnPrimaryLight,
    primaryContainer = SagePrimaryContainerLight,
    onPrimaryContainer = SageOnPrimaryContainerLight,
    secondary = SlateSecondaryLight,
    onSecondary = SlateOnSecondaryLight,
    secondaryContainer = SlateSecondaryContainerLight,
    onSecondaryContainer = SlateOnSecondaryContainerLight,
    tertiary = AmberTertiaryLight,
    onTertiary = AmberOnTertiaryLight,
    tertiaryContainer = AmberTertiaryContainerLight,
    onTertiaryContainer = AmberOnTertiaryContainerLight,
    background = PaperBackgroundLight,
    onBackground = PaperOnBackgroundLight,
    surface = PaperSurfaceLight,
    onSurface = PaperOnBackgroundLight,
    surfaceVariant = PaperSurfaceVariantLight,
    onSurfaceVariant = PaperOnSurfaceVariantLight,
    outline = PaperOutlineLight,
    outlineVariant = PaperOutlineVariantLight
)

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp)
)

data class SubjectColors(
    val cm: Color,
    val fmt: Color,
    val ophtha: Color,
    val ent: Color,
    val isDark: Boolean
) {
    fun forSubject(subject: Subject): Color = when (subject) {
        Subject.CM -> cm
        Subject.FMT -> fmt
        Subject.OPHTHA -> ophtha
        Subject.ENT -> ent
    }
}

val LocalSubjectColors = staticCompositionLocalOf {
    SubjectColors(
        cm = SubjectCmColor,
        fmt = SubjectFmtColor,
        ophtha = SubjectOphthaColor,
        ent = SubjectEntColor,
        isDark = false
    )
}

@Composable
fun MedPrepTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    content: @Composable () -> Unit
) {
    val darkTheme = when (themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }

    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val subjectColors = if (darkTheme) {
        SubjectColors(
            cm = SubjectCmColorDark,
            fmt = SubjectFmtColorDark,
            ophtha = SubjectOphthaColorDark,
            ent = SubjectEntColorDark,
            isDark = true
        )
    } else {
        SubjectColors(
            cm = SubjectCmColor,
            fmt = SubjectFmtColor,
            ophtha = SubjectOphthaColor,
            ent = SubjectEntColor,
            isDark = false
        )
    }

    CompositionLocalProvider(LocalSubjectColors provides subjectColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = AppShapes,
            content = content
        )
    }
}
