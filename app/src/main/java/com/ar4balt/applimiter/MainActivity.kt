package com.ar4balt.applimiter

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat
import com.ar4balt.applimiter.service.BlockForegroundService
import com.ar4balt.applimiter.ui.theme.AppLimiterTheme
import android.provider.Settings
import com.ar4balt.applimiter.utils.UsageAccessUtils
import com.ar4balt.applimiter.utils.AppListUtils
import com.ar4balt.applimiter.ui.screen.AppSelectionScreen
import androidx.lifecycle.ViewModelProvider
import com.ar4balt.applimiter.viewmodel.AppSelectionViewModel
import com.ar4balt.applimiter.ui.screen.AppSelectionScreen
import com.ar4balt.applimiter.utils.UsageStatsPermissionUtils


class MainActivity : ComponentActivity() {

    private val notificationPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) {
                startAppLimiterService()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        checkNotificationPermission()

        val appSelectionViewModel = ViewModelProvider(this)[AppSelectionViewModel::class.java]
        if (!UsageStatsPermissionUtils.hasUsageAccess(this)) {
            UsageStatsPermissionUtils.openUsageAccessSettings(this)
        }

        setContent {
            AppLimiterTheme {
                AppSelectionScreen(
                    viewModel = appSelectionViewModel
                )
            }
        }


        if (!UsageAccessUtils.hasUsageAccess(this)) {
            requestUsageAccess()
        }

        val apps = AppListUtils.getInstalledApps(this)
        apps.take(5).forEach {
            android.util.Log.d("AppLimiter", "App: ${it.appName}")
        }

    }

    private fun checkNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val permissionGranted = ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED

            if (!permissionGranted) {
                notificationPermissionLauncher.launch(
                    Manifest.permission.POST_NOTIFICATIONS
                )
            } else {
                startAppLimiterService()
            }
        } else {
            startAppLimiterService()
        }
    }

    private fun startAppLimiterService() {
        val intent = Intent(this, BlockForegroundService::class.java)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(intent)
        } else {
            startService(intent)
        }
    }

    private fun requestUsageAccess() {
        val intent = Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS)
        startActivity(intent)
    }

}
