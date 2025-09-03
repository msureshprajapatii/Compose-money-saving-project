package com.suresh.hansvahini.bachatmandal.core.local.language

import android.content.Context
import android.content.res.Configuration
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.navigation.NavHostController
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.util.Locale
import javax.inject.Inject

class LanguageController @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val _locale = MutableStateFlow(getSavedLanguage(context))
    val locale: StateFlow<Locale> = _locale

    fun updateLocale(languageCode: String) {
        val locale = Locale(languageCode)
        saveLanguage(context, languageCode)
        _locale.value = locale
    }

    private fun saveLanguage(context: Context, languageCode: String) {
        val prefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
        prefs.edit().putString("language", languageCode).apply()
    }

    private fun getSavedLanguage(context: Context): Locale {
        val prefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
        val lang = prefs.getString("language", Locale.getDefault().language) ?: "en"
        return Locale(lang)
    }

    fun setLocale(base: Context, langCode: String): Context {
        val locale = Locale(langCode)
        Locale.setDefault(locale)
        val config = Configuration(base.resources.configuration)
        config.setLocale(locale)
        config.setLayoutDirection(locale)
        return base.createConfigurationContext(config)
    }

    fun getCurrentLanguageCode(): String {
        return locale.value.language
    }
}