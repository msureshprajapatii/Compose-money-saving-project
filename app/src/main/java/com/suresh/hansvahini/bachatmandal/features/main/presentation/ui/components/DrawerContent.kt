package com.suresh.hansvahini.bachatmandal.features.main.presentation.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Summarize
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.suresh.hansvahini.bachatmandal.R
import com.suresh.hansvahini.bachatmandal.core.local.language.localizedStringResource
import com.suresh.hansvahini.bachatmandal.core.ui.theme.ThemeColor1
import com.suresh.hansvahini.bachatmandal.navigation.Screen

@Composable
fun DrawerContent(
    onItemClicked: (String) -> Unit
) {
    val context = LocalContext.current
    val appVersion = remember {
        try {
            val pInfo = context.packageManager.getPackageInfo(context.packageName, 0)
            "v${pInfo.versionName}"
        } catch (e: Exception) {
            "v1.0"
        }
    }

    Column(
        modifier = Modifier
            .width(250.dp)
            .fillMaxHeight()
            .background(ThemeColor1, shape = RoundedCornerShape(topEnd = 16.dp, bottomEnd = 16.dp))
            .padding(horizontal = 16.dp, vertical = 24.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.ic_person),
            contentDescription = "User Profile",
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .align(Alignment.CenterHorizontally)
                .border(1.dp, Color.White, CircleShape)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = localizedStringResource(R.string.suresh038),
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Normal,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )


        Spacer(modifier = Modifier.height(24.dp))

        DrawerMenuItem(icon = Icons.Default.Settings, title = localizedStringResource(R.string.home)) {
            onItemClicked(Screen.Home.route)
        }

        HorizontalDivider(color = Color.White.copy(alpha = 0.3f), thickness = 1.dp)
        DrawerMenuItem(icon = Icons.Default.Info, title = localizedStringResource(R.string.settings)) {
            onItemClicked(Screen.Settings.route)
        }

        HorizontalDivider(color = Color.White.copy(alpha = 0.3f), thickness = 1.dp)
        DrawerMenuItem(icon = Icons.Default.Info, title = localizedStringResource(R.string.about_us)) {
            onItemClicked(Screen.AboutUs.route)
        }

        HorizontalDivider(color = Color.White.copy(alpha = 0.3f), thickness = 1.dp)
        DrawerMenuItem(icon = Icons.Default.Summarize, title = localizedStringResource(R.string.summary)) {
            onItemClicked(Screen.Summary.route)
        }

        Spacer(modifier = Modifier.weight(1f))
        HorizontalDivider(color = Color.White.copy(alpha = 0.4f), thickness = 1.dp)

        DrawerMenuItem(icon = Icons.Default.ExitToApp, title = localizedStringResource(R.string.logout)) {
            // Go to login screen
            onItemClicked(Screen.Login.route)

        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = appVersion,
            color = Color.White.copy(alpha = 0.6f),
            fontSize = 14.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}

@Composable
fun DrawerMenuItem(
    icon: ImageVector,
    title: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = Color.White,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = title,
            color = Color.White,
            fontSize = 18.sp
        )
    }
}