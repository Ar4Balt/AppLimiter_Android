package com.ar4balt.applimiter

import android.graphics.drawable.Drawable

data class AppItem(
    val packageName: String,
    val name: String,
    val icon: Drawable,
    var isLimited: Boolean = false
)
