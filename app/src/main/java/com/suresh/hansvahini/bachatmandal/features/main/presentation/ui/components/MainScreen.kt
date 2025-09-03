package com.suresh.hansvahini.bachatmandal.features.main.presentation.ui.components

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.suresh.hansvahini.bachatmandal.core.local.clearUserData
import com.suresh.hansvahini.bachatmandal.core.ui.composition.CompositionLocals.LocalNavController
import com.suresh.hansvahini.bachatmandal.core.ui.theme.ThemeColor1
import com.suresh.hansvahini.bachatmandal.core.utils.SetSystemBarsColor
import com.suresh.hansvahini.bachatmandal.navigation.NavHostNavigation
import com.suresh.hansvahini.bachatmandal.navigation.Screen
import kotlinx.coroutines.launch

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MainScreenPreview() {
   // MainScreen()
}


@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("CoroutineCreationDuringComposition")
@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val context = LocalContext.current


    val topBarState = rememberTopBarStateForRoute(
        route = currentRoute,
        drawerState = drawerState,
        scope = scope,
        onBackClick = { navController.popBackStack() }
    )


    SetSystemBarsColor(
        statusBarColor = ThemeColor1,
        navigationBarColor = Color.Black,
        isDarkIcons = false
    )

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            DrawerContent { route ->
                scope.launch {
                    drawerState.close()

                    when (route) {
                        Screen.Login.route -> {
                            context.clearUserData()
                            navController.navigate(Screen.Login.route) {
                                popUpTo(0) { inclusive = true }
                            }
                        }
                        Screen.Home.route -> {

                        }
                        Screen.Settings.route -> {
                            navController.navigate(Screen.Settings.route)
                        }
                    }
                }
            }
        }
    ) {

        if (getBottomBarScreenRoute().contains(currentRoute)) {
            Scaffold(
                topBar = {
                    AppTopBar(
                        title = topBarState.title,
                        showBack = topBarState.showBack,
                        showMenu = topBarState.showMenu,
                        showSearch = topBarState.showSearch,
                        showNotification = topBarState.showNotification,
                        onBackClick = topBarState.onBackClick,
                        onMenuClick = topBarState.onMenuClick,
                        onSearchClick = topBarState.onSearchClick,
                        onNotificationClick = topBarState.onNotificationClick,
                    )
                },
                bottomBar = {
                    BottomBar(navController)
                }
            ) { innerPadding ->

                CompositionLocalProvider(LocalNavController provides navController){
                    NavHostNavigation(
                        navController = navController,
                        startDestination = Screen.Home.route,
                        modifier = Modifier.padding(innerPadding)
                    )
                }

            }
        } else {
            CompositionLocalProvider(LocalNavController provides navController) {
                NavHostNavigation(
                    navController = navController,
                    startDestination = Screen.Home.route,
                )
            }
        }
    }
}