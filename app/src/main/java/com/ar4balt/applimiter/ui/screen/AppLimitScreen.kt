package com.ar4balt.applimiter.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ar4balt.applimiter.viewmodel.AppLimitViewModel

@Composable
fun AppLimitScreen(
    appName: String,
    packageName: String,
    viewModel: AppLimitViewModel = viewModel()
) {
    val limit by viewModel.limitMinutes.collectAsState()

    LaunchedEffect(packageName) {
        viewModel.loadLimit(packageName)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = appName, style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(32.dp))

        Text(text = "Дневной лимит (в минутах)")

        Spacer(modifier = Modifier.height(8.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Button(onClick = { if (limit > 0) viewModel.saveLimit(packageName, limit - 5) }) {
                Text("-5")
            }

            Spacer(modifier = Modifier.width(16.dp))

            Text(text = "$limit мин", style = MaterialTheme.typography.headlineSmall)

            Spacer(modifier = Modifier.width(16.dp))

            Button(onClick = { viewModel.saveLimit(packageName, limit + 5) }) {
                Text("+5")
            }
        }
    }
}
