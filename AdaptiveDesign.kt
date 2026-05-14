package com.example.adaptivetokendesigns

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.adaptivetokendesigns.ui.theme.Hostgrotesk

@Immutable
data class AppSpacing(
    val cardPadding: Dp,
    val contentSpacing: Dp,
    val elementSpacing: Dp,
    val buttonPadding: Dp
)

@Immutable
data class AppTypography(
    val name: TextStyle,
    val title: TextStyle,
    val label: TextStyle,
    val value: TextStyle,
    val button: TextStyle
)

val CompactSpacing = AppSpacing(
    cardPadding = 12.dp,
    contentSpacing = 8.dp,
    elementSpacing = 4.dp,
    buttonPadding = 8.dp
)

val ComfortableSpacing = AppSpacing(
    cardPadding = 16.dp,
    contentSpacing = 16.dp,
    elementSpacing = 8.dp,
    buttonPadding = 12.dp
)

val ExpandedSpacing = AppSpacing(
    cardPadding = 24.dp,
    contentSpacing = 24.dp,
    elementSpacing = 12.dp,
    buttonPadding = 16.dp
)

val CompactTypography = AppTypography(
    name = TextStyle(fontFamily = Hostgrotesk, fontSize = 18.sp, fontWeight = FontWeight.SemiBold),
    title = TextStyle(fontFamily = Hostgrotesk, fontSize = 12.sp, color = Color.Gray, fontWeight = FontWeight.Normal),
    label = TextStyle(fontFamily = Hostgrotesk, fontSize = 10.sp, fontWeight = FontWeight.Medium, color = Color.Gray),
    value = TextStyle(fontFamily = Hostgrotesk, fontSize = 16.sp, fontWeight = FontWeight.SemiBold),
    button = TextStyle(fontFamily = Hostgrotesk, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
)

val ComfortableTypography = AppTypography(
    name = TextStyle(fontFamily = Hostgrotesk, fontSize = 22.sp, fontWeight = FontWeight.SemiBold),
    title = TextStyle(fontFamily = Hostgrotesk, fontSize = 14.sp, color = Color.Gray, fontWeight = FontWeight.Normal),
    label = TextStyle(fontFamily = Hostgrotesk, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = Color.Gray),
    value = TextStyle(fontFamily = Hostgrotesk, fontSize = 20.sp, fontWeight = FontWeight.SemiBold),
    button = TextStyle(fontFamily = Hostgrotesk, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
)

val ExpandedTypography = AppTypography(
    name = TextStyle(fontFamily = Hostgrotesk, fontSize = 26.sp, fontWeight = FontWeight.SemiBold),
    title = TextStyle(fontFamily = Hostgrotesk, fontSize = 16.sp, color = Color.Gray, fontWeight = FontWeight.Normal),
    label = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Medium, color = Color.Gray),
    value = TextStyle(fontSize = 24.sp, fontWeight = FontWeight.Bold),
    button = TextStyle(fontSize = 18.sp, fontWeight = FontWeight.Bold)
)

val LocalAppSpacing = staticCompositionLocalOf { ComfortableSpacing }
val LocalAppTypography = staticCompositionLocalOf { ComfortableTypography }

object AppTheme {
    val spacing: AppSpacing
        @Composable
        get() = LocalAppSpacing.current

    val typography: AppTypography
        @Composable
        get() = LocalAppTypography.current
}
