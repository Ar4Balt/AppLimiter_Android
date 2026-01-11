package com.ar4balt.applimiter.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.ar4balt.applimiter.data.AppLimitsDataStore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AppLimitViewModel(application: Application) : AndroidViewModel(application) {

    private val dataStore = AppLimitsDataStore(application)

    private val _limitMinutes = MutableStateFlow(0)
    val limitMinutes: StateFlow<Int> = _limitMinutes

    fun loadLimit(packageName: String) {
        viewModelScope.launch {
            dataStore.getLimit(packageName).collect {
                _limitMinutes.value = it
            }
        }
    }

    fun saveLimit(packageName: String, minutes: Int) {
        viewModelScope.launch {
            dataStore.setLimit(packageName, minutes)
        }
    }
}
