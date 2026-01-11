package com.ar4balt.applimiter.data

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "app_limiter_prefs")

class AppPreferences(private val context: Context) {

    companion object {
        private val SELECTED_APPS =
            stringSetPreferencesKey("selected_apps")
    }

    val selectedAppsFlow: Flow<Set<String>> =
        context.dataStore.data.map { prefs ->
            prefs[SELECTED_APPS] ?: emptySet()
        }

    suspend fun saveSelectedApps(packages: Set<String>) {
        context.dataStore.edit { prefs ->
            prefs[SELECTED_APPS] = packages
        }
    }
}
