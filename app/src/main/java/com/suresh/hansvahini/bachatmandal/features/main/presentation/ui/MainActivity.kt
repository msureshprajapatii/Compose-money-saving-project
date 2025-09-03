package com.suresh.hansvahini.bachatmandal.features.main.presentation.ui

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.suresh.hansvahini.bachatmandal.core.local.language.LanguageController
import com.suresh.hansvahini.bachatmandal.core.ui.composition.CompositionLocals.LocalAppLocale
import com.suresh.hansvahini.bachatmandal.core.ui.composition.CompositionLocals.LocalLanguageController
import com.suresh.hansvahini.bachatmandal.core.ui.composition.CompositionLocals.LocalLocalizedContext
import com.suresh.hansvahini.bachatmandal.core.ui.composition.CompositionLocals.LocalNavController
import com.suresh.hansvahini.bachatmandal.core.ui.theme.HansvahiniBachatMandalTheme
import com.suresh.hansvahini.bachatmandal.core.utils.decorateStatusBar
import com.suresh.hansvahini.bachatmandal.navigation.AppNavGraph
import dagger.hilt.android.AndroidEntryPoint
import java.util.Locale
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject
    lateinit var languageController: LanguageController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        decorateStatusBar()
        setContent {
            val locale by languageController.locale.collectAsState()
            AppContent(appLocale = locale)
        }
    }

    override fun attachBaseContext(newBase: Context) {
        val controller = LanguageController(newBase)
        val newLocaleContext = controller.setLocale(newBase, controller.getCurrentLanguageCode())
        super.attachBaseContext(newLocaleContext)
    }

    @Composable
    fun AppContent(appLocale: Locale) {
        val navController = rememberNavController()
        val currentLocale by languageController.locale.collectAsState()
        val context = LocalContext.current

        val localizedContext = remember(currentLocale) {
            languageController.setLocale(context, currentLocale.language)
        }

        CompositionLocalProvider(
            LocalNavController provides navController,
            LocalAppLocale provides appLocale,
            LocalLanguageController provides languageController,
            LocalLocalizedContext provides localizedContext
        ) {
            HansvahiniBachatMandalTheme {
                AppNavGraph(navController)
            }
        }
    }
}