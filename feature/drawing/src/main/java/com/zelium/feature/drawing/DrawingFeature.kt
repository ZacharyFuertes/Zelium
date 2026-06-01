package com.zelium.feature.drawing

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

/**
 * Drawing feature module - handles handwriting recognition and drawing
 * Supports stylus input and conversion to text
 * Also includes diagram/flowchart and chart creation tools
 */
@Composable
fun DrawingContent() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Drawing Content")
    }
}
