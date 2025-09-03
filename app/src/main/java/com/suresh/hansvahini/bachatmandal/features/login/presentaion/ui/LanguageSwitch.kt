package com.suresh.hansvahini.bachatmandal.features.login.presentaion.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.suresh.hansvahini.bachatmandal.R
import com.suresh.hansvahini.bachatmandal.core.local.language.localizedStringResource


@Composable
fun LanguageToggleSwitch(
    isGujarati: Boolean,
    onToggle: (Boolean) -> Unit
) {
    val backgroundColor = if (isGujarati) Color(0xFF3E8EDE) else Color.Gray
    val textColor = Color.White

    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(backgroundColor)
            .clickable { onToggle(!isGujarati) }
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = localizedStringResource(R.string.language_type),
            color = textColor,
            style = MaterialTheme.typography.labelMedium
        )
    }
}