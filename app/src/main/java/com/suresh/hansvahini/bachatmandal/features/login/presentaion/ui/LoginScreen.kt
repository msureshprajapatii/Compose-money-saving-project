package com.suresh.hansvahini.bachatmandal.features.login.presentaion.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.suresh.hansvahini.bachatmandal.core.local.setUserLoggedIn
import com.suresh.hansvahini.bachatmandal.core.ui.composition.CompositionLocals.LocalNavController
import com.suresh.hansvahini.bachatmandal.core.utils.SetSystemBarsColor
import com.suresh.hansvahini.bachatmandal.features.login.presentaion.viewmodel.LoginViewModel
import com.suresh.hansvahini.bachatmandal.navigation.Screen

data class LoginScreenState(
    val userId: String,
    val password: String,
    val isLoading: Boolean,
    val errorMessage: Int?,
    val isSuccess: Boolean,
    val onUserIdChange: (String) -> Unit,
    val onPasswordChange: (String) -> Unit,
    val onLoginClick: () -> Unit
)

/*@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun Preview() {
    val navController: NavHostController = rememberNavController()
    LoginScreen(navController)
}*/

@Composable
fun LoginScreen(viewModel: LoginViewModel = hiltViewModel()) {
    val navController = LocalNavController.current

    SetSystemBarsColor(
        statusBarColor = Color.Black,
        navigationBarColor = Color.Black,
        isDarkIcons = false
    )


    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    val loginState = LoginScreenState(
        userId = uiState.userId,
        password = uiState.password,
        isLoading = uiState.isLoading,
        errorMessage = uiState.errorMessage,
        isSuccess = uiState.isSuccess,
        onUserIdChange = viewModel::onUserIdChange,
        onPasswordChange = viewModel::onPasswordChange,
        onLoginClick = viewModel::onLoginClick
    )

    LaunchedEffect(uiState.isSuccess) {
        if (uiState.isSuccess) {
            context.setUserLoggedIn(true)
            navController.navigate(Screen.Main.route) {
                popUpTo(Screen.Login.route) { inclusive = true }
            }
        }
    }

    LoginScreenContainer(
        loginState = loginState,
    )
}