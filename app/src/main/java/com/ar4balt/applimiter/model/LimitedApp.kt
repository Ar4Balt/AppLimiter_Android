package com.ar4balt.applimiter.model

data class LimitedApp(
    val appName: String,
    val packageName: String,
    val icon: android.graphics.drawable.Drawable,
    val isSelected: Boolean,
    val dailyLimitMinutes: Int = 0
)
