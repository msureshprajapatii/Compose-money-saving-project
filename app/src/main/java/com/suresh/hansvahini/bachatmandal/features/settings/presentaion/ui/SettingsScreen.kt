package com.suresh.hansvahini.bachatmandal.features.settings.presentaion.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Language
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.suresh.hansvahini.bachatmandal.R
import com.suresh.hansvahini.bachatmandal.core.local.language.localizedStringResource
import com.suresh.hansvahini.bachatmandal.core.ui.composition.CompositionLocals.LocalLanguageController
import com.suresh.hansvahini.bachatmandal.core.ui.composition.CompositionLocals.LocalNavController
import com.suresh.hansvahini.bachatmandal.core.utils.Constant
import com.suresh.hansvahini.bachatmandal.features.main.presentation.ui.components.AppTopBar


@Composable
fun SettingsScreen() {
    val navController = LocalNavController.current

    Scaffold(
        topBar = {
            AppTopBar(
                title = localizedStringResource(R.string.settings),
                showBack = true,
                onBackClick = {
                    navController.popBackStack()
                },
            )
        }
    ) { innerPadding ->
        SettingsContainer(modifier = Modifier.padding(innerPadding))
    }
}

@Composable
fun SettingsContainer(modifier: Modifier = Modifier) {
    val languageController = LocalLanguageController.current
    val navController = LocalNavController.current
    val isGujarati = languageController.locale.collectAsState().value.language == Constant.GU
    var isDarkTheme by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        SettingItem(
            icon = Icons.Default.Language,
            title = localizedStringResource(R.string.language),
            subtitle = if (isGujarati) "ગુજરાતી" else "English",
            isChecked = isGujarati,
            onToggle = { newLang ->
                val lang = if (newLang) Constant.GU else Constant.EN
                languageController.updateLocale(lang)
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        SettingItem(
            icon = Icons.Default.DarkMode,
            title = localizedStringResource(R.string.theme),
            subtitle = if (isDarkTheme) "Dark" else "Light",
            isChecked = isDarkTheme,
            onToggle = { isDarkTheme = it }
        )
    }
}

@Composable
fun SettingItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    isChecked: Boolean,
    onToggle: (Boolean) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp),
        shape = RoundedCornerShape(0.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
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
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Switch(
                checked = isChecked,
                onCheckedChange = onToggle
            )
        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun Preview() {
    SettingsScreen()
}