package com.suresh.hansvahini.bachatmandal.features.main.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.DrawerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.suresh.hansvahini.bachatmandal.R
import com.suresh.hansvahini.bachatmandal.core.local.language.localizedStringResource
import com.suresh.hansvahini.bachatmandal.core.ui.theme.ThemeColor1
import com.suresh.hansvahini.bachatmandal.navigation.Screen
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch


data class TopBarState(
    val title: String,
    val showBack: Boolean = false,
    val showMenu: Boolean = false,
    val showSearch: Boolean = false,
    val showNotification: Boolean = false,
    val onBackClick: (() -> Unit)? = null,
    val onMenuClick: (() -> Unit)? = null,
    val onSearchClick: (() -> Unit)? = null,
    val onNotificationClick: (() -> Unit)? = null,
)



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    title: String,
    titleFontSize: TextUnit = 22.sp,
    titleColor: Color = Color.White,
    fontWeight: FontWeight = FontWeight.Bold,
    showBack: Boolean = false,
    showMenu: Boolean = false,
    showSearch: Boolean = false,
    showNotification: Boolean = false,
    onBackClick: (() -> Unit)? = null,
    onMenuClick: (() -> Unit)? = null,
    onSearchClick: (() -> Unit)? = null,
    onNotificationClick: (() -> Unit)? = null
) {

    TopAppBar(
        modifier = Modifier
            .fillMaxWidth()
            .background(ThemeColor1)
            .padding(top = 5.dp, bottom = 10.dp),
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = ThemeColor1
        ),
        windowInsets = WindowInsets(0),
        title = {
            Text(

                text = title,
                fontWeight = fontWeight,
                fontSize = titleFontSize,
                color = titleColor
            )
        },
        navigationIcon = {
            when {
                showBack -> {
                    IconButton(onClick = { onBackClick?.invoke() }) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                }

                showMenu -> {
                    IconButton(onClick = { onMenuClick?.invoke() }) {
                        Icon(
                            Icons.Default.Menu,
                            contentDescription = "Menu",
                            tint = Color.White
                        )
                    }
                }
            }
        },
        actions = {
            if (showSearch) {
                IconButton(onClick = { onSearchClick?.invoke() }) {
                    Icon(
                        Icons.Default.Search,
                        contentDescription = "Search",
                        tint = Color.White
                    )
                }
            }
            if (showNotification) {
                IconButton(onClick = { onNotificationClick?.invoke() }) {
                    Icon(
                        Icons.Default.Notifications,
                        contentDescription = "Notifications",
                        tint = Color.White
                    )
                }
            }
        }
    )
}

@Composable
fun rememberTopBarStateForRoute(
    route: String?,
    drawerState: DrawerState,
    scope: CoroutineScope,
    onBackClick: () -> Unit
): TopBarState {
    return when (route) {

        Screen.Home.route -> TopBarState(
            title = localizedStringResource(R.string.app_name),
            showMenu = true,
            showNotification = true,
            onMenuClick = {
                scope.launch {
                    drawerState.open()
                }
            },
            onNotificationClick = {

            }
        )

        Screen.Members.route -> TopBarState(
            title = localizedStringResource(R.string.members),
            showBack = true,
            onBackClick = onBackClick
        )

        Screen.Loan.route -> TopBarState(
            title = localizedStringResource(R.string.loan),
            showBack = true,
            onBackClick = onBackClick
        )


        Screen.Profile.route -> TopBarState(
            title = localizedStringResource(R.string.profile),
            showBack = true,
            onBackClick = onBackClick
        )

        else -> TopBarState(
            title = localizedStringResource(R.string.app_name)
        )
    }
}
