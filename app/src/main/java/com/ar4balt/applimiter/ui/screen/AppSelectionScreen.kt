package com.ar4balt.applimiter.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.unit.dp
import androidx.core.graphics.drawable.toBitmap
import com.ar4balt.applimiter.viewmodel.AppSelectionViewModel

@Composable
fun AppSelectionScreen(
    viewModel: AppSelectionViewModel
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(viewModel.apps) { app ->
            AppRow(
                appName = app.appName,
                icon = app.icon,
                isSelected = app.isSelected,
                onClick = {
                    viewModel.toggleSelection(app.packageName)
                }
            )
        }
    }
}

@Composable
fun AppRow(
    appName: String,
    icon: android.graphics.drawable.Drawable,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            bitmap = icon.toBitmap().asImageBitmap(),
            contentDescription = null,
            modifier = Modifier.size(40.dp)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = appName,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.weight(1f)
        )

        Checkbox(
            checked = isSelected,
            onCheckedChange = { onClick() }
        )
    }
}
