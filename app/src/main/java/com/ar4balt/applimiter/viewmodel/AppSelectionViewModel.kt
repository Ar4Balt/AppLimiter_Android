package com.ar4balt.applimiter.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.ar4balt.applimiter.data.AppPreferences
import com.ar4balt.applimiter.model.SelectableApp
import com.ar4balt.applimiter.utils.AppListUtils
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateListOf
import android.util.Log
import com.ar4balt.applimiter.utils.AppUsageStatsManager



class AppSelectionViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val prefs = AppPreferences(application)

    val apps = mutableStateListOf<SelectableApp>()


    init {
        loadApps()
        observeSelections()
        val usageManager = AppUsageStatsManager(getApplication())
        val usage = usageManager.getUsageForToday()

        usage.forEach { (pkg, time) ->
            Log.d("USAGE_STATS", "$pkg -> ${time / 1000}s")
        }

    }

    private fun loadApps() {
        val installedApps = AppListUtils.getInstalledApps(getApplication())

        apps.clear()
        apps.addAll(
            installedApps.map {
                SelectableApp(
                    packageName = it.packageName,
                    appName = it.appName,
                    icon = it.icon
                )
            }
        )
    }

    private fun observeSelections() {
        viewModelScope.launch {
            prefs.selectedAppsFlow.collectLatest { selected ->
                apps.forEachIndexed { index, app ->
                    apps[index] = app.copy(isSelected = false)
                }

                selected.forEach { pkg ->
                    val index = apps.indexOfFirst { it.packageName == pkg }
                    if (index != -1) {
                        val app = apps[index]
                        apps[index] = app.copy(isSelected = true)
                    }
                }
            }
        }
    }

    fun toggleSelection(packageName: String) {
        val selected = apps
            .filter { it.isSelected }
            .map { it.packageName }
            .toMutableSet()

        if (selected.contains(packageName)) {
            selected.remove(packageName)
        } else {
            selected.add(packageName)
        }

        viewModelScope.launch {
            prefs.saveSelectedApps(selected)
        }
    }
}
