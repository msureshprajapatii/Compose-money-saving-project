package com.suresh.hansvahini.bachatmandal.core.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import com.suresh.hansvahini.bachatmandal.core.utils.Constant
import kotlinx.coroutines.flow.first

val Context.dataStore by preferencesDataStore(name = Constant.USER_PREFS)

object PreferenceKeys {
    val IS_LOGGED_IN = booleanPreferencesKey(Constant.IS_LOGGED_IN)
}

suspend fun Context.isUserLoggedIn(): Boolean {
    val prefs = dataStore.data.first()
    return prefs[PreferenceKeys.IS_LOGGED_IN] ?: false
}

suspend fun Context.setUserLoggedIn(value: Boolean) {
    dataStore.edit { prefs ->
        prefs[PreferenceKeys.IS_LOGGED_IN] = value
    }
}

suspend fun Context.clearUserData() {
    dataStore.edit {
        it[PreferenceKeys.IS_LOGGED_IN] = false
    }
}