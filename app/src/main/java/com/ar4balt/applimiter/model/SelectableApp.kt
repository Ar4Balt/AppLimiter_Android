package com.ar4balt.applimiter.model

import android.graphics.drawable.Drawable

data class SelectableApp(
    val packageName: String,
    val appName: String,
    val icon: Drawable,
    val isSelected: Boolean = false
)
