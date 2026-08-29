package com.autopilot.driver

import android.content.Context
import android.content.SharedPreferences

object BotConfig {
    private const val PREFS = "autopilot_config"
    private const val KEY_MIN_PRICE = "min_price"

    const val RAPIDO_CAPTAIN_PACKAGE = "com.rapido.rider"
    const val MOCK_PACKAGE = "com.mockblacklane"

    // Labels used by the Rapido Captain UI and by localized device builds.
    val ACCEPT_LABELS = setOf(
        "Accept",
        "स्वीकार करें",
        "ಸ್ವೀಕರಿಸಿ",
        "అంగీకరించండి",
        "ஏற்றுக்கொள்",
        "গ্রহণ করুন",
        "स्वीकारा",
        "സ്വീകരിക്കുക"
    )

    fun getMinPrice(ctx: Context): Float = prefs(ctx).getFloat(KEY_MIN_PRICE, 0.0f)

    fun save(ctx: Context, minPrice: Float) {
        prefs(ctx).edit().putFloat(KEY_MIN_PRICE, minPrice).apply()
    }

    private fun prefs(ctx: Context): SharedPreferences =
        ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
}
