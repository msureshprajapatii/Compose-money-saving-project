package com.suresh.hansvahini.bachatmandal.navigation

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.suresh.hansvahini.bachatmandal.core.local.isUserLoggedIn
import com.suresh.hansvahini.bachatmandal.features.home.presentation.ui.HomeScreen
import com.suresh.hansvahini.bachatmandal.features.loans.presentation.ui.LoansScreen
import com.suresh.hansvahini.bachatmandal.features.login.presentaion.ui.LoginScreen
import com.suresh.hansvahini.bachatmandal.features.main.presentation.ui.components.MainScreen
import com.suresh.hansvahini.bachatmandal.features.memberdetail.presentation.ui.MemberDetailsScreen
import com.suresh.hansvahini.bachatmandal.features.memberlist.presentation.ui.MemberListScreen
import com.suresh.hansvahini.bachatmandal.features.profile.presentation.ui.ProfileScreen
import com.suresh.hansvahini.bachatmandal.features.settings.presentaion.ui.SettingsScreen
import com.suresh.hansvahini.bachatmandal.features.transaction.presentation.ui.TransactionsScreen

@Composable
fun AppNavGraph(navController: NavHostController) {

 //   val navController = rememberNavControlleNar()
    val context = LocalContext.current
    var startDestination by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        startDestination = if (context.isUserLoggedIn()) {
            Screen.Main.route
        } else {
            Screen.Login.route
        }
    }

    Log.d("startDestination", "AppNavGraph: $startDestination")
    startDestination?.let {
        NavHostNavigation(
            navController = navController,
            startDestination = it
        )
    }
}

@Composable
fun NavHostNavigation( navController: NavHostController, startDestination: String, modifier: Modifier = Modifier) {

    NavHost(navController = navController, startDestination = startDestination, modifier = modifier) {

        composable(Screen.Login.route) {
            LoginScreen()
        }

        composable(Screen.Main.route) {
            MainScreen()
        }

        composable(Screen.Home.route) {
            HomeScreen()
        }

        composable(Screen.Members.route) {
            MemberListScreen()
        }

        composable(
            route = Screen.MemberDetails.route,
            arguments = listOf(navArgument("memberId") { type = NavType.IntType })
        ) { backStackEntry ->
            val memberId = backStackEntry.arguments?.getInt("memberId") ?: 0
            MemberDetailsScreen(memberId)
        }

        composable(Screen.Loan.route) {
            LoansScreen()
        }

        composable(Screen.Transactions.route) {
            TransactionsScreen()
        }

        composable(Screen.Profile.route) {
            ProfileScreen()
        }
        composable(Screen.Settings.route) {
            SettingsScreen()
        }
    }
}