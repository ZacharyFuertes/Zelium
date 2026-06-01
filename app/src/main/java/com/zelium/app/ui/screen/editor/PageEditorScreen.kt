package com.zelium.app.ui.screen.editor

import androidx.compose.runtime.Composable
import com.zelium.feature.editor.screen.EditorScreen

@Composable
fun PageEditorScreen(
    pageId: String,
    onNavigateBack: () -> Unit,
) {
    EditorScreen(
        pageId = pageId,
        onNavigateBack = onNavigateBack,
    )
}
