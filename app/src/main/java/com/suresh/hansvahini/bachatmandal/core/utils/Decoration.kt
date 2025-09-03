package com.suresh.hansvahini.bachatmandal.core.utils

import android.R
import android.annotation.SuppressLint
import android.app.Activity
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext

import androidx.core.app.ComponentActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import com.google.accompanist.systemuicontroller.rememberSystemUiController

fun ComponentActivity.decorateStatusBar() {

    WindowCompat.setDecorFitsSystemWindows(window, false)

    WindowCompat.getInsetsController(window, window.decorView).apply {
        isAppearanceLightStatusBars = false
        isAppearanceLightNavigationBars = false
    }

    window.statusBarColor = android.graphics.Color.BLACK
    window.navigationBarColor = android.graphics.Color.BLACK

    ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.content)) { view, insets ->
        val navBarInsets = insets.getInsets(WindowInsetsCompat.Type.navigationBars())
        val statusBarInsets = insets.getInsets(WindowInsetsCompat.Type.statusBars())
        view.setPadding(0, statusBarInsets.top, 0, navBarInsets.bottom)
        insets
    }
}

@SuppressLint("ContextCastToActivity")
@Composable
fun SetSystemBarsColor(statusBarColor: Color, navigationBarColor: Color, isDarkIcons: Boolean) {
    val activity = LocalContext.current as? Activity
    SideEffect {
        activity?.window?.let {
            it.statusBarColor = statusBarColor.toArgb()
            it.navigationBarColor = navigationBarColor.toArgb()

            WindowCompat.getInsetsController(it, it.decorView).apply {
                isAppearanceLightStatusBars = isDarkIcons
                isAppearanceLightNavigationBars = isDarkIcons
            }
        }
    }
}

