package com.ar4balt.applimiter.utils

import android.app.usage.UsageStats
import android.app.usage.UsageStatsManager
import android.content.Context
import java.util.*

class AppUsageStatsManager(private val context: Context) {

    private val usageStatsManager =
        context.getSystemService(Context.USAGE_STATS_SERVICE) as UsageStatsManager

    fun getUsageForToday(): Map<String, Long> {
        val endTime = System.currentTimeMillis()
        val startTime = endTime - 24 * 60 * 60 * 1000

        val stats = usageStatsManager.queryUsageStats(
            UsageStatsManager.INTERVAL_DAILY,
            startTime,
            endTime
        )

        android.util.Log.d("USAGE_DEBUG", "Stats size = ${stats.size}")

        val usageMap = mutableMapOf<String, Long>()

        stats.forEach { usage ->
            android.util.Log.d(
                "USAGE_DEBUG",
                "${usage.packageName} foreground=${usage.totalTimeInForeground}"
            )

            if (usage.totalTimeInForeground > 0) {
                usageMap[usage.packageName] = usage.totalTimeInForeground
            }
        }

        return usageMap
    }

}
