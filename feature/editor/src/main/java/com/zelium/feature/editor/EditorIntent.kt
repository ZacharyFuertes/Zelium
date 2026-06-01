package com.zelium.feature.editor

import com.zelium.domain.model.BlockType

sealed class EditorIntent {
    object LoadPage : EditorIntent()
    data class AddBlock(val type: BlockType, val afterBlockId: String? = null) : EditorIntent()
    data class UpdateBlockContent(val blockId: String, val content: String) : EditorIntent()
    data class DeleteBlock(val blockId: String) : EditorIntent()
    data class MoveBlock(val blockId: String, val newPosition: Int) : EditorIntent()
    data class ToggleTodo(val blockId: String, val isChecked: Boolean) : EditorIntent()
    data class ToggleToggle(val blockId: String, val isExpanded: Boolean) : EditorIntent()
    data class UpdateHeadingLevel(val blockId: String, val level: Int) : EditorIntent()
    data class UpdateCodeLanguage(val blockId: String, val language: String) : EditorIntent()
    data class UpdateTableData(val blockId: String, val rows: Int, val cols: Int) : EditorIntent()
    data class InsertImage(val blockId: String, val imageUri: String) : EditorIntent()
    data class InsertVideo(val blockId: String, val embedUrl: String) : EditorIntent()
    data class InsertFile(val blockId: String, val fileName: String, val fileUri: String) : EditorIntent()
    data class InsertBookmark(val blockId: String, val url: String, val title: String) : EditorIntent()
    data class InsertPageLink(val blockId: String, val targetPageId: String, val pageTitle: String) : EditorIntent()
    data class UpdateCalloutType(val blockId: String, val calloutType: String) : EditorIntent()
    data class UpdateEquation(val blockId: String, val latex: String) : EditorIntent()
    data class UpdateChartData(val blockId: String, val chartType: String, val dataJson: String) : EditorIntent()
    data class UpdateDiagram(val blockId: String, val diagramType: String, val mermaidSyntax: String) : EditorIntent()
    data class UpdateBlockColor(val blockId: String, val backgroundColor: String, val textColor: String) : EditorIntent()
    data class SavePage(val title: String) : EditorIntent()
    data class UpdateTitle(val title: String) : EditorIntent()
    object ToggleFavorites : EditorIntent()
    object ArchivePage : EditorIntent()
    object DeletePage : EditorIntent()
    data class AddBlockBelow(val blockId: String) : EditorIntent()
    object ShowBlockPicker : EditorIntent()
    object DismissBlockPicker : EditorIntent()
}
