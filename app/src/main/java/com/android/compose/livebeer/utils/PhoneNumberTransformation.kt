package com.android.compose.livebeer.utils

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation

class PhoneNumberTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val digits = text.text.filter { it.isDigit() }.take(10)
        val formatted = formatPhoneNumber(digits)
        return TransformedText(
            AnnotatedString(formatted),
            object : OffsetMapping {
                override fun originalToTransformed(offset: Int): Int {
                    if (offset == 0) return 0
                    var transformedIndex = 0
                    var digitCount = 0
                    while (digitCount < offset) {
                        if (formatted[transformedIndex].isDigit()) digitCount++
                        transformedIndex++
                    }
                    return transformedIndex
                }

                override fun transformedToOriginal(offset: Int): Int {
                    if (offset == 0) return 0
                    return formatted.substring(0, offset).count { it.isDigit() }
                }
            }
        )
    }
}

fun formatPhoneNumber(digits: String): String = when (digits.length) {
    0 -> ""
    1 -> "(${digits[0]}"
    2 -> "(${digits[0]}${digits[1]}"
    3 -> "(${digits.substring(0, 3)})"
    4 -> "(${digits.substring(0, 3)}) ${digits[3]}"
    5 -> "(${digits.substring(0, 3)}) ${digits.substring(3, 5)}"
    6 -> "(${digits.substring(0, 3)}) ${digits.substring(3, 6)}"
    7 -> "(${digits.substring(0, 3)}) ${digits.substring(3, 6)}-${digits[6]}"
    8 -> "(${digits.substring(0, 3)}) ${digits.substring(3, 6)}-${digits.substring(6, 8)}"
    9 -> "(${digits.substring(0, 3)}) ${digits.substring(3, 6)}-${
        digits.substring(
            6,
            8
        )
    }-${digits[8]}"

    else -> "(${digits.substring(0, 3)}) ${digits.substring(3, 6)}-${
        digits.substring(
            6,
            8
        )
    }-${digits.substring(8, 10)}"
}