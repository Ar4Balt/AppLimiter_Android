package com.ar4balt.applimiter.service

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

class AppUsageService : AccessibilityService() {

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Позже здесь будем отслеживать активное приложение
    }

    override fun onInterrupt() {
        // Обязательный метод
    }
}
