package com.android.compose.livebeer.ui.theme

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

object Typography {
    val h1 = TextStyle(
        fontSize = 36.sp,
        fontWeight = FontWeight(600),
        lineHeight = 36.sp * 1.2f
    )
    val h2 = TextStyle(
        fontSize = 32.sp,
        fontWeight = FontWeight(600),
        lineHeight = 36.sp
    )
    val bodyXXLarge = TextStyle(
        fontSize = 24.sp,
        fontWeight = FontWeight.SemiBold,
        lineHeight = 22.sp,
        letterSpacing = (-0.41).sp
    )
    val bodyXLarge = TextStyle(
        fontSize = 20.sp,
        fontWeight = FontWeight.SemiBold,
        lineHeight = 22.sp,
        letterSpacing = (-0.41).sp
    )
    val bodyLarge = TextStyle(
        fontSize = 17.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 22.sp,
        letterSpacing = (-0.41).sp
    )
    val bodyMedium = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.SemiBold,
        lineHeight = 22.sp,
        letterSpacing = (-0.41).sp
    )
    val bodySmall = TextStyle(
        fontSize = 15.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 20.sp
    )
    val label = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 22.sp,
        letterSpacing = (-0.41).sp
    )
    val tiny = TextStyle(
        fontSize = 12.sp,
        fontWeight = FontWeight.Normal
    )
}