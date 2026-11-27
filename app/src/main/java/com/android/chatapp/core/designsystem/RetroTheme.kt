package com.android.chatapp.core.designsystem

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.chatapp.R

private val Paper = Color(0xFFF8F0DA)
private val PaperBright = Color(0xFFFFF8E8)
private val PaperTint = Color(0xFFEFE1C0)
private val PaperMuted = Color(0xFFE6D3C0)
private val Ink = Color(0xFF171717)
private val InkSoft = Color(0xFF3A3A3A)
private val InkMuted = Color(0xFF6B5D4B)
private val Green = Color(0xFF45D66F)
private val GreenDeep = Color(0xFF2FA953)
private val Yellow = Color(0xFFFFC52E)
private val YellowDeep = Color(0xFFD99E00)
private val Orange = Color(0xFFF4A62A)
private val OrangeDeep = Color(0xFFC97E12)
private val Red = Color(0xFFF05B5B)
private val RedDeep = Color(0xFFC63A3A)
private val Blue = Color(0xFF4C6FFF)
private val BlueDeep = Color(0xFF3451D6)
private val Purple = Color(0xFF8B5CF6)
private val PurpleDeep = Color(0xFF6D3FE0)
private val Pink = Color(0xFFF06491)
private val PinkDeep = Color(0xFFD04474)
private val Night = Color(0xFF14140F)
private val NightSurface = Color(0xFF1E1C16)
private val NightTint = Color(0xFF2A261D)
private val NightRaised = Color(0xFF2E2A1F)
private val NightMuted = Color(0xFF3A352A)
private val NightInk = Color(0xFFF8F0DA)
private val NightInkSoft = Color(0xFFCBC3B0)
private val NightInkMuted = Color(0xFF9C9484)

@Immutable
data class RetroColors(
    val primary: Color,
    val onPrimary: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val secondary: Color,
    val onSecondary: Color,
    val secondaryContainer: Color,
    val onSecondaryContainer: Color,
    val accent: Color,
    val onAccent: Color,
    val accentContainer: Color,
    val onAccentContainer: Color,
    val background: Color,
    val onBackground: Color,
    val surface: Color,
    val onSurface: Color,
    val surfaceVariant: Color,
    val onSurfaceVariant: Color,
    val surfaceMuted: Color,
    val surfaceRaised: Color,
    val outline: Color,
    val outlineStrong: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textMuted: Color,
    val error: Color,
    val onError: Color,
    val errorContainer: Color,
    val onErrorContainer: Color,
    val success: Color,
    val onSuccess: Color,
    val successContainer: Color,
    val onSuccessContainer: Color,
    val warning: Color,
    val onWarning: Color,
    val warningContainer: Color,
    val onWarningContainer: Color,
    val info: Color,
    val onInfo: Color,
    val infoContainer: Color,
    val onInfoContainer: Color,
    val decorPrimary: Color,
    val decorSecondary: Color,
    val decorAccent: Color,
)

val LightRetroColors = RetroColors(
    primary = Green,
    onPrimary = Ink,
    primaryContainer = Color(0xFFBCF2CD),
    onPrimaryContainer = GreenDeep,
    secondary = Yellow,
    onSecondary = Ink,
    secondaryContainer = Color(0xFFFFE8A8),
    onSecondaryContainer = YellowDeep,
    accent = Purple,
    onAccent = Color(0xFFF7F1FF),
    accentContainer = Color(0xFFE4D8FF),
    onAccentContainer = PurpleDeep,
    background = Paper,
    onBackground = Ink,
    surface = PaperBright,
    onSurface = Ink,
    surfaceVariant = PaperTint,
    onSurfaceVariant = InkSoft,
    surfaceMuted = PaperMuted,
    surfaceRaised = Color(0xFFE9DCB8),
    outline = Ink,
    outlineStrong = Ink,
    textPrimary = Ink,
    textSecondary = InkSoft,
    textMuted = InkMuted,
    error = Red,
    onError = Ink,
    errorContainer = Color(0xFFFBC0C0),
    onErrorContainer = RedDeep,
    success = Green,
    onSuccess = Ink,
    successContainer = Color(0xFFBCF2CD),
    onSuccessContainer = GreenDeep,
    warning = Orange,
    onWarning = Ink,
    warningContainer = Color(0xFFFCD9A8),
    onWarningContainer = OrangeDeep,
    info = Blue,
    onInfo = Color(0xFFF2F4FF),
    infoContainer = Color(0xFFC9D3FF),
    onInfoContainer = BlueDeep,
    decorPrimary = Purple,
    decorSecondary = Blue,
    decorAccent = Pink,
)

val DarkRetroColors = RetroColors(
    primary = Green,
    onPrimary = Night,
    primaryContainer = Color(0xFF1E4A2E),
    onPrimaryContainer = Color(0xFF9BE8B3),
    secondary = Yellow,
    onSecondary = Night,
    secondaryContainer = Color(0xFF4A3B10),
    onSecondaryContainer = Color(0xFFEBCE82),
    accent = Purple,
    onAccent = Color(0xFF15101F),
    accentContainer = Color(0xFF3B2A5E),
    onAccentContainer = Color(0xFFCDB8F5),
    background = Night,
    onBackground = NightInk,
    surface = NightSurface,
    onSurface = NightInk,
    surfaceVariant = NightTint,
    onSurfaceVariant = NightInkSoft,
    surfaceMuted = NightMuted,
    surfaceRaised = NightRaised,
    outline = NightInk,
    outlineStrong = NightInk,
    textPrimary = NightInk,
    textSecondary = NightInkSoft,
    textMuted = NightInkMuted,
    error = Red,
    onError = Night,
    errorContainer = Color(0xFF4A1E1E),
    onErrorContainer = Color(0xFFF5A9A9),
    success = Green,
    onSuccess = Night,
    successContainer = Color(0xFF1E4A2E),
    onSuccessContainer = Color(0xFF9BE8B3),
    warning = Orange,
    onWarning = Night,
    warningContainer = Color(0xFF4A3A14),
    onWarningContainer = Color(0xFFEBCE82),
    info = Blue,
    onInfo = Color(0xFF10142B),
    infoContainer = Color(0xFF1E2A5E),
    onInfoContainer = Color(0xFFB3C2FF),
    decorPrimary = Purple,
    decorSecondary = Blue,
    decorAccent = Pink,
)

@Immutable
data class RetroSpacing(
    val xxs: Dp = 2.dp,
    val xs: Dp = 4.dp,
    val sm: Dp = 8.dp,
    val md: Dp = 12.dp,
    val lg: Dp = 16.dp,
    val xl: Dp = 20.dp,
    val xxl: Dp = 24.dp,
    val xxxl: Dp = 32.dp,
)

@Immutable
data class RetroShapes(
    val button: CornerBasedShape = RoundedCornerShape(6.dp),
    val card: CornerBasedShape = RoundedCornerShape(8.dp),
    val input: CornerBasedShape = RoundedCornerShape(6.dp),
    val chip: CornerBasedShape = RoundedCornerShape(4.dp),
    val dialog: CornerBasedShape = RoundedCornerShape(10.dp),
    val badge: CornerBasedShape = RoundedCornerShape(4.dp),
    val avatar: CornerBasedShape = RoundedCornerShape(6.dp),
    val sheet: CornerBasedShape = RoundedCornerShape(10.dp),
)

@Immutable
data class RetroDimensions(
    val buttonHeight: Dp = 52.dp,
    val buttonHeightSmall: Dp = 38.dp,
    val inputHeight: Dp = 52.dp,
    val topBarHeight: Dp = 68.dp,
    val bottomBarHeight: Dp = 68.dp,
    val avatarSm: Dp = 32.dp,
    val avatarMd: Dp = 44.dp,
    val avatarLg: Dp = 68.dp,
    val avatarXl: Dp = 92.dp,
    val shadowX: Dp = 3.dp,
    val shadowY: Dp = 4.dp,
)

@Immutable
data class RetroBorders(
    val hairline: Dp = 1.dp,
    val default: Dp = 2.dp,
    val emphasis: Dp = 3.dp,
)

@Immutable
data class RetroTypography(
    val display: TextStyle,
    val headline: TextStyle,
    val heading: TextStyle,
    val title: TextStyle,
    val score: TextStyle,
    val label: TextStyle,
    val button: TextStyle,
    val body: TextStyle,
    val bodySmall: TextStyle,
    val caption: TextStyle,
)

private val PressStart = FontFamily(
    Font(R.font.press_start_2p, FontWeight.Normal),
)

private val Pixelify = FontFamily(
    Font(R.font.pixelify_sans, FontWeight.Normal),
    Font(R.font.pixelify_sans, FontWeight.Medium),
    Font(R.font.pixelify_sans, FontWeight.SemiBold),
    Font(R.font.pixelify_sans, FontWeight.Bold),
)

fun buildRetroTypography(): RetroTypography = RetroTypography(
    display = TextStyle(
        fontFamily = PressStart,
        fontSize = 34.sp,
        lineHeight = 40.sp,
        fontWeight = FontWeight.Normal,
        letterSpacing = 0.sp,
    ),
    headline = TextStyle(
        fontFamily = PressStart,
        fontSize = 24.sp,
        lineHeight = 30.sp,
        fontWeight = FontWeight.Normal,
    ),
    heading = TextStyle(
        fontFamily = PressStart,
        fontSize = 20.sp,
        lineHeight = 26.sp,
        fontWeight = FontWeight.Normal,
    ),
    title = TextStyle(
        fontFamily = PressStart,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        fontWeight = FontWeight.Normal,
    ),
    score = TextStyle(
        fontFamily = PressStart,
        fontSize = 20.sp,
        lineHeight = 26.sp,
        fontWeight = FontWeight.Normal,
        letterSpacing = 1.sp,
    ),
    label = TextStyle(
        fontFamily = PressStart,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.Normal,
    ),
    button = TextStyle(
        fontFamily = PressStart,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.Normal,
    ),
    body = TextStyle(
        fontFamily = Pixelify,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        fontWeight = FontWeight.Normal,
    ),
    bodySmall = TextStyle(
        fontFamily = Pixelify,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        fontWeight = FontWeight.Normal,
    ),
    caption = TextStyle(
        fontFamily = Pixelify,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.Normal,
    ),
)

private data class RetroTokens(
    val colors: RetroColors,
    val typography: RetroTypography,
    val spacing: RetroSpacing,
    val dimensions: RetroDimensions,
    val shapes: RetroShapes,
    val borders: RetroBorders,
)

private val LocalRetroTokens = staticCompositionLocalOf {
    RetroTokens(
        colors = LightRetroColors,
        typography = buildRetroTypography(),
        spacing = RetroSpacing(),
        dimensions = RetroDimensions(),
        shapes = RetroShapes(),
        borders = RetroBorders(),
    )
}

object RetroTheme {
    val colors: RetroColors @Composable get() = LocalRetroTokens.current.colors
    val typography: RetroTypography @Composable get() = LocalRetroTokens.current.typography
    val spacing: RetroSpacing @Composable get() = LocalRetroTokens.current.spacing
    val dimensions: RetroDimensions @Composable get() = LocalRetroTokens.current.dimensions
    val shapes: RetroShapes @Composable get() = LocalRetroTokens.current.shapes
    val borders: RetroBorders @Composable get() = LocalRetroTokens.current.borders
}

@Composable
fun RetroTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colors = if (darkTheme) DarkRetroColors else LightRetroColors
    val tokens = RetroTokens(
        colors = colors,
        typography = buildRetroTypography(),
        spacing = RetroSpacing(),
        dimensions = RetroDimensions(),
        shapes = RetroShapes(),
        borders = RetroBorders(),
    )

    CompositionLocalProvider(LocalRetroTokens provides tokens) {
        MaterialTheme(
            colorScheme = colors.toMaterialColorScheme(darkTheme),
            typography = tokens.typography.toMaterialTypography(),
            shapes = Shapes(
                small = tokens.shapes.input,
                medium = tokens.shapes.card,
                large = tokens.shapes.dialog,
                extraLarge = tokens.shapes.sheet,
            ),
            content = content,
        )
    }
}

private fun RetroColors.toMaterialColorScheme(darkTheme: Boolean): ColorScheme {
    val base = if (darkTheme) darkColorScheme() else lightColorScheme()
    return base.copy(
        primary = primary,
        onPrimary = onPrimary,
        primaryContainer = primaryContainer,
        onPrimaryContainer = onPrimaryContainer,
        inversePrimary = primary,
        secondary = secondary,
        onSecondary = onSecondary,
        secondaryContainer = secondaryContainer,
        onSecondaryContainer = onSecondaryContainer,
        tertiary = accent,
        onTertiary = onAccent,
        tertiaryContainer = accentContainer,
        onTertiaryContainer = onAccentContainer,
        background = background,
        onBackground = onBackground,
        surface = surface,
        onSurface = onSurface,
        surfaceVariant = surfaceVariant,
        onSurfaceVariant = onSurfaceVariant,
        surfaceTint = primary,
        inverseSurface = surfaceVariant,
        inverseOnSurface = onSurface,
        error = error,
        onError = onError,
        errorContainer = errorContainer,
        onErrorContainer = onErrorContainer,
        outline = outline,
        outlineVariant = surfaceMuted,
        scrim = Color.Black,
        surfaceBright = surface,
        surfaceDim = if (darkTheme) background else surfaceMuted,
        surfaceContainer = surfaceVariant,
        surfaceContainerHigh = surfaceVariant,
        surfaceContainerHighest = surfaceRaised,
        surfaceContainerLow = surface,
        surfaceContainerLowest = surface,
    )
}

private fun RetroTypography.toMaterialTypography(): Typography = Typography(
    displayLarge = display.copy(fontSize = 40.sp, lineHeight = 48.sp),
    displayMedium = display,
    displaySmall = display.copy(fontSize = 28.sp, lineHeight = 34.sp),
    headlineLarge = headline.copy(fontSize = 28.sp, lineHeight = 34.sp),
    headlineMedium = headline,
    headlineSmall = heading,
    titleLarge = title.copy(fontSize = 18.sp, lineHeight = 24.sp),
    titleMedium = title,
    titleSmall = label,
    bodyLarge = body,
    bodyMedium = bodySmall,
    bodySmall = caption,
    labelLarge = button,
    labelMedium = label,
    labelSmall = caption,
)
