package com.suresh.hansvahini.bachatmandal.core.ui.composition

import android.content.Context
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.navigation.NavHostController
import com.suresh.hansvahini.bachatmandal.core.local.language.LanguageController
import java.util.Locale

object CompositionLocals {
    val LocalNavController = staticCompositionLocalOf<NavHostController> {
        error("NavController not provided")
    }
    val LocalLanguageController = staticCompositionLocalOf<LanguageController> {
        error("LanguageController not provided")
    }
    val LocalAppLocale = compositionLocalOf { Locale.getDefault() }
    val LocalLocalizedContext = staticCompositionLocalOf<Context> {
        error("Localized context not provided")
    }
}