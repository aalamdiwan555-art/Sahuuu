package com.autopilot.driver

import android.util.Log
import java.util.regex.Pattern

object OfferParser {
    private const val TAG = "Autopilot-Parser"

    private val CURRENCY_PRICE_PATTERN = Pattern.compile(
        "(?i)(?:₹|rs\\.?|inr|usd|\\$|cad|a\\$|€|£)\\s*([0-9][0-9,]*(?:\\.\\d{1,2})?)"
    )

    private val LABELED_PRICE_PATTERN = Pattern.compile(
        "(?i)(?:fare|price|earning|you earn|amount|total)\\s*[:\\-]?\\s*(?:₹|rs\\.?|inr|usd|\\$|cad|a\\$|€|£)?\\s*([0-9][0-9,]*(?:\\.\\d{1,2})?)"
    )

    fun extractPrice(text: String): Float? {
        val currencyMatcher = CURRENCY_PRICE_PATTERN.matcher(text)
        val labeledMatcher = LABELED_PRICE_PATTERN.matcher(text)
        val matcher = if (currencyMatcher.find()) currencyMatcher else if (labeledMatcher.find()) labeledMatcher else null
        val value = matcher?.group(1)?.replace(",", "")?.toFloatOrNull()
        Log.d(TAG, "Parsed price=$value from: ${text.take(100)}")
        return value
    }

    fun isPriceMatch(text: String, minPrice: Float): Boolean {
        val price = extractPrice(text) ?: return false
        val matches = price >= minPrice
        Log.d(TAG, "Price check: price=$price minimum=$minPrice matches=$matches")
        return matches
    }
}
