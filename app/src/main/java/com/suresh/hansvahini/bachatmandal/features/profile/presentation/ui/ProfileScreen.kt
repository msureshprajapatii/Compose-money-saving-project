package com.suresh.hansvahini.bachatmandal.features.profile.presentation.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.suresh.hansvahini.bachatmandal.R
import com.suresh.hansvahini.bachatmandal.core.ui.composition.CompositionLocals.LocalNavController
import com.suresh.hansvahini.bachatmandal.core.ui.theme.ThemeColor1
import com.suresh.hansvahini.bachatmandal.core.local.language.localizedStringResource
import com.suresh.hansvahini.bachatmandal.navigation.Screen

@Composable
fun ProfileScreen() {
    val navController = LocalNavController.current

    Box(modifier = Modifier.fillMaxSize()) {
        WaveHeader(
            backgroundColor = ThemeColor1,
            height = 220.dp
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            Image(
                painter = painterResource(id = R.drawable.ic_person),
                contentDescription = localizedStringResource(R.string.profile_image),
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(Color.White),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = localizedStringResource(R.string.suresh038),
                fontSize = 22.sp,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = "msureshprajapati@gmail.com",
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                ProfileSettingCard(
                    icon = Icons.Default.Edit,
                    title = localizedStringResource(R.string.edit_profile),
                    subtitle = localizedStringResource(R.string.update_name_email)
                ) {
                    // navController.navigate("edit_profile")
                }

                ProfileSettingCard(
                    icon = Icons.Default.Lock,
                    title = localizedStringResource(R.string.change_password),
                    subtitle = localizedStringResource(R.string.update_login_security)
                ) {
                    // Change password logic
                }

                ProfileSettingCard(
                    icon = Icons.Default.Settings,
                    title = localizedStringResource(R.string.settings),
                    subtitle = localizedStringResource(R.string.manage_preferences)
                ) {
                    navController.navigate(Screen.Settings.route)
                }

                ProfileSettingCard(
                    icon = Icons.AutoMirrored.Filled.Logout,
                    title = localizedStringResource(R.string.logout),
                    subtitle = localizedStringResource(R.string.logout_subtitle),
                    isDestructive = true
                ) {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileSettingCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    isDestructive: Boolean = false,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(0.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (isDestructive) Color.Red else MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = if (isDestructive) Color.Red else MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun WaveHeader(backgroundColor: Color, height: Dp) {
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(height)
    ) {
        val width = size.width
        val heightPx = size.height

        val path = Path().apply {
            moveTo(0f, heightPx * 0.4f)
            quadraticBezierTo(
                width / 2, heightPx,
                width, heightPx * 0.4f
            )
            lineTo(width, 0f)
            lineTo(0f, 0f)
            close()
        }

        drawPath(path = path, color = backgroundColor)
    }
}