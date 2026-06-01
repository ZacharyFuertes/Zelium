package com.zelium.app.ui.screen.newpage

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun NewPageScreen(
    onNavigateBack: () -> Unit,
    onPageCreated: (pageId: String) -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            "Create New Page",
            style = MaterialTheme.typography.headlineLarge
        )
    }
}
