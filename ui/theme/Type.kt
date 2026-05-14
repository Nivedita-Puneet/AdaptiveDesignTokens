package com.example.adaptivetokendesigns.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.adaptivetokendesigns.R

val Hostgrotesk = FontFamily(
    Font(
        resId = R.font.host_grotesk_regular,
        weight = FontWeight.Normal
    ),
    Font(
        resId = R.font.host_grotesk_bold,
        weight = FontWeight.Bold
    ),
    Font(
        resId = R.font.host_grotesk_semibold,
        weight = FontWeight.SemiBold
    ),
    Font(
        resId = R.font.host_grotesk_medium,
        weight = FontWeight.Medium
    )

)

val Typography = Typography(
    titleLarge = TextStyle(
        fontFamily = Hostgrotesk,
        fontWeight = FontWeight.SemiBold
    ),

    titleSmall = TextStyle(
        fontFamily = Hostgrotesk,
        fontWeight = FontWeight.Normal
    ),

    bodyMedium = TextStyle(
        fontFamily = Hostgrotesk,
        fontWeight = FontWeight.SemiBold
    ),

    displayMedium = TextStyle(
        fontFamily = Hostgrotesk,
        fontWeight = FontWeight.Normal
    )

)