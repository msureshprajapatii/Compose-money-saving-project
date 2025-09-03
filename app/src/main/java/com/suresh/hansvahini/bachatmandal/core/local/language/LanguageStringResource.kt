package com.suresh.hansvahini.bachatmandal.core.local.language

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import com.suresh.hansvahini.bachatmandal.core.ui.composition.CompositionLocals.LocalLocalizedContext

@Composable
fun localizedStringResource(@StringRes id: Int): String {
    val context = LocalLocalizedContext.current
    return context.getString(id)
}