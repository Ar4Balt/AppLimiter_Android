package com.ar4balt.applimiter.utils

import android.content.Context
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.content.pm.PackageManager
import com.ar4balt.applimiter.data.model.AppInfo

object AppListUtils {

    fun getInstalledApps(context: Context): List<AppInfo> {
        val pm = context.packageManager

        val apps = pm.getInstalledApplications(PackageManager.GET_META_DATA)

        return apps
            .map {
                AppInfo(
                    appName = pm.getApplicationLabel(it).toString(),
                    packageName = it.packageName,
                    icon = pm.getApplicationIcon(it)
                )
            }
            .sortedBy { it.appName.lowercase() }
    }

    private fun isVisibleUserApp(
        pm: PackageManager,
        appInfo: ApplicationInfo
    ): Boolean {

        // 1️⃣ Есть launcher activity (ОБЯЗАТЕЛЬНО)
        val hasLauncher = pm.queryIntentActivities(
            Intent(Intent.ACTION_MAIN).apply {
                addCategory(Intent.CATEGORY_LAUNCHER)
                setPackage(appInfo.packageName)
            },
            0
        ).isNotEmpty()

        if (!hasLauncher) return false

        // 2️⃣ Отсекаем ТОЛЬКО чистые системные приложения
        val isPureSystemApp =
            (appInfo.flags and ApplicationInfo.FLAG_SYSTEM) == 0 &&
                    (appInfo.flags and ApplicationInfo.FLAG_UPDATED_SYSTEM_APP) == 0

        return !isPureSystemApp
    }
}
