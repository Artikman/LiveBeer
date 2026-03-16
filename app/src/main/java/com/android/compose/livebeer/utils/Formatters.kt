package com.android.compose.livebeer.utils

fun formatPhoneHidden(digits: String): String {
    if (digits.length != 10) return "+7 (***) *** ** **"
    val part1 = digits.substring(0, 3)
    val part2 = digits.substring(3, 6)
    return "+7 ($part1) $part2 ** **"
}

fun formatDisplayPhone(digits: String): String {
    val clean = digits.filter { it.isDigit() }
    return if (clean.length == 10) {
        "+7 (${clean.substring(0, 3)}) ${clean.substring(3, 6)} ${
            clean.substring(
                6,
                8
            )
        } ${clean.substring(8, 10)}"
    } else {
        "+7 (111) 111 11 11"
    }
}