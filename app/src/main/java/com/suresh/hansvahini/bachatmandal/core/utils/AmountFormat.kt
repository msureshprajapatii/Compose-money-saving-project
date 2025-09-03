package com.suresh.hansvahini.bachatmandal.core.utils

import java.text.NumberFormat
import java.util.Locale

fun formatAmount(amount: Double, locale: Locale = Locale.getDefault()): String {
    val currencySymbol = if (locale.language == Constant.GU) "રૂ." else "₹"

    val formatted = NumberFormat.getNumberInstance(locale).format(amount)

    val finalAmount = "$currencySymbol $formatted"

    return if (locale.language == Constant.GU) {
        convertToGujaratiDigits(finalAmount)
    } else {
        finalAmount
    }
}


private fun convertToGujaratiDigits(input: String): String {
    val gujaratiDigits = listOf('૦', '૧', '૨', '૩', '૪', '૫', '૬', '૭', '૮', '૯')
    return input.map {
        if (it.isDigit()) gujaratiDigits[it.digitToInt()] else it
    }.joinToString("")
}