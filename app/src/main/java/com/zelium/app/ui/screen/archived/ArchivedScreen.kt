package com.zelium.app.ui.screen.archived

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.zelium.app.navigation.NavRoute

@Composable
fun ArchivedScreen(onNavigate: (NavRoute) -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            "Archived Pages",
            style = MaterialTheme.typography.headlineLarge
        )
    }
}
