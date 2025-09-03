package com.suresh.hansvahini.bachatmandal.features.main.presentation.ui.components

import android.content.Context
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import com.suresh.hansvahini.bachatmandal.R
import com.suresh.hansvahini.bachatmandal.core.local.language.localizedStringResource
import com.suresh.hansvahini.bachatmandal.navigation.Screen


data class BottomNavItem(
    val title: String,
    val icon: ImageVector,
    val route: String
)

@Composable
fun getTabList(): List<BottomNavItem> {
    return listOf(
        BottomNavItem(
            localizedStringResource(R.string.home),
            Icons.Default.Home,
            Screen.Home.route
        ),
        BottomNavItem(
            localizedStringResource(R.string.members),
            Icons.Default.Group,
            Screen.Members.route
        ),
        BottomNavItem(
            localizedStringResource(R.string.loan),
            Icons.Default.ReceiptLong,
            Screen.Loan.route
        ),
        BottomNavItem(
            localizedStringResource(R.string.profile),
            Icons.Default.Person,
            Screen.Profile.route
        )
    )
}


fun getBottomBarScreenRoute(): List<String> {
    return listOf(
        Screen.Home.route,
        Screen.Members.route,
        Screen.Loan.route,
        Screen.Profile.route
    )
}