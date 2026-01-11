package com.ar4balt.applimiter.data

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "app_limits")

class AppLimitsDataStore(private val context: Context) {

    fun getLimit(packageName: String): Flow<Int> {
        val key = intPreferencesKey(packageName)
        return context.dataStore.data.map { prefs ->
            prefs[key] ?: 0
        }
    }

    suspend fun setLimit(packageName: String, minutes: Int) {
        val key = intPreferencesKey(packageName)
        context.dataStore.edit { prefs ->
            prefs[key] = minutes
        }
    }
}
