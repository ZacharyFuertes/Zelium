package com.zelium.feature.editor

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zelium.data.repository.BlockRepository
import com.zelium.data.repository.PageRepository
import com.zelium.domain.model.Block
import com.zelium.domain.model.BlockType
import com.zelium.domain.model.Page
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class EditorViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val pageRepository: PageRepository,
    private val blockRepository: BlockRepository,
) : ViewModel() {

    private val pageId: String = savedStateHandle.get<String>("pageId") ?: ""

    private val _uiState = MutableStateFlow(EditorUiState(pageId = pageId))
    val uiState: StateFlow<EditorUiState> = _uiState.asStateFlow()

    init {
        if (pageId.isNotBlank()) {
            processIntent(EditorIntent.LoadPage)
        }
    }

    fun processIntent(intent: EditorIntent) {
        viewModelScope.launch {
            when (intent) {
                is EditorIntent.LoadPage -> handleLoadPage()
                is EditorIntent.AddBlock -> handleAddBlock(intent.type, intent.afterBlockId)
                is EditorIntent.UpdateBlockContent -> handleUpdateContent(intent.blockId, intent.content)
                is EditorIntent.DeleteBlock -> handleDeleteBlock(intent.blockId)
                is EditorIntent.MoveBlock -> handleMoveBlock(intent.blockId, intent.newPosition)
                is EditorIntent.ToggleTodo -> handleToggleTodo(intent.blockId, intent.isChecked)
                is EditorIntent.ToggleToggle -> handleToggleToggle(intent.blockId, intent.isExpanded)
                is EditorIntent.UpdateHeadingLevel -> handleUpdateHeading(intent.blockId, intent.level)
                is EditorIntent.UpdateCodeLanguage -> handleUpdateCodeLang(intent.blockId, intent.language)
                is EditorIntent.UpdateTableData -> handleUpdateTable(intent.blockId, intent.rows, intent.cols)
                is EditorIntent.InsertImage -> handleInsertImage(intent.blockId, intent.imageUri)
                is EditorIntent.InsertVideo -> handleInsertVideo(intent.blockId, intent.embedUrl)
                is EditorIntent.InsertFile -> handleInsertFile(intent.blockId, intent.fileName, intent.fileUri)
                is EditorIntent.InsertBookmark -> handleInsertBookmark(intent.blockId, intent.url, intent.title)
                is EditorIntent.InsertPageLink -> handleInsertPageLink(intent.blockId, intent.targetPageId, intent.pageTitle)
                is EditorIntent.UpdateCalloutType -> handleUpdateCallout(intent.blockId, intent.calloutType)
                is EditorIntent.UpdateEquation -> handleUpdateEquation(intent.blockId, intent.latex)
                is EditorIntent.UpdateChartData -> handleUpdateChart(intent.blockId, intent.chartType, intent.dataJson)
                is EditorIntent.UpdateDiagram -> handleUpdateDiagram(intent.blockId, intent.diagramType, intent.mermaidSyntax)
                is EditorIntent.UpdateBlockColor -> handleUpdateColor(intent.blockId, intent.backgroundColor, intent.textColor)
                is EditorIntent.SavePage -> handleSave(intent.title)
                is EditorIntent.UpdateTitle -> handleUpdateTitle(intent.title)
                is EditorIntent.ToggleFavorites -> handleToggleFav()
                is EditorIntent.ArchivePage -> handleArchive()
                is EditorIntent.DeletePage -> handleDeletePage()
                is EditorIntent.AddBlockBelow -> handleAddBlock(BlockType.TEXT, intent.blockId)
                is EditorIntent.ShowBlockPicker -> _uiState.update { it.copy(showBlockPicker = true) }
                is EditorIntent.DismissBlockPicker -> _uiState.update { it.copy(showBlockPicker = false) }
            }
        }
    }

    private suspend fun handleLoadPage() {
        _uiState.update { it.copy(isLoading = true) }
        try {
            val page = pageRepository.getPageById(pageId)
            if (page != null) {
                _uiState.update {
                    it.copy(
                        pageTitle = page.title,
                        pageEmoji = page.icon,
                        pageColor = page.color,
                        isFavorite = page.isFavorite,
                        isArchived = page.isArchived,
                    )
                }
            }
            observeBlocks()
        } catch (e: Exception) {
            _uiState.update { it.copy(isLoading = false, errorMessage = e.message) }
        }
    }

    private fun observeBlocks() {
        viewModelScope.launch {
            blockRepository.getAllBlocksInPage(pageId).collect { blocks ->
                _uiState.update {
                    it.copy(
                        blocks = blocks.map { block -> block.toUiModel() },
                        isLoading = false,
                    )
                }
            }
        }
    }

    private suspend fun handleAddBlock(type: BlockType, afterBlockId: String?) {
        try {
            val blocks = blockRepository.getPageBlocksSync(pageId)
            val newOrder = if (afterBlockId != null) {
                val afterBlock = blocks.find { it.id == afterBlockId }
                (afterBlock?.order ?: blocks.size) + 1
            } else blocks.size

            if (afterBlockId != null) {
                blockRepository.shiftBlocksDown(pageId, newOrder)
            }

            val now = LocalDateTime.now()
            val block = Block(
                id = UUID.randomUUID().toString(),
                pageId = pageId,
                order = newOrder,
                type = type,
                content = if (type == BlockType.DIVIDER) "---" else "",
                createdAt = now,
                updatedAt = now,
            )
            blockRepository.createBlock(block)
            _uiState.update { it.copy(showBlockPicker = false) }
        } catch (e: Exception) {
            _uiState.update { it.copy(errorMessage = e.message) }
        }
    }

    private suspend fun handleUpdateContent(blockId: String, content: String) {
        blockRepository.updateBlockContent(blockId, content)
    }

    private suspend fun handleDeleteBlock(blockId: String) {
        val block = blockRepository.getBlockById(blockId) ?: return
        blockRepository.deleteBlock(blockId)
        blockRepository.shiftBlocksUp(pageId, block.order)
    }

    private suspend fun handleMoveBlock(blockId: String, newPosition: Int) {
        val block = blockRepository.getBlockById(blockId) ?: return
        if (newPosition == block.order) return
        blockRepository.shiftBlocksUp(pageId, block.order)
        blockRepository.shiftBlocksDown(pageId, newPosition)
        val updated = block.copy(order = newPosition)
        blockRepository.updateBlock(updated)
    }

    private suspend fun handleToggleTodo(blockId: String, isChecked: Boolean) {
        val block = blockRepository.getBlockById(blockId) ?: return
        blockRepository.updateBlock(block.copy(content = if (isChecked) "checked" else ""))
    }

    private suspend fun handleToggleToggle(blockId: String, isExpanded: Boolean) {
        _uiState.update { state ->
            state.copy(
                blocks = state.blocks.map {
                    if (it.id == blockId) it.copy(isExpanded = isExpanded) else it
                }
            )
        }
    }

    private suspend fun handleUpdateHeading(blockId: String, level: Int) {
        _uiState.update { state ->
            state.copy(
                blocks = state.blocks.map {
                    if (it.id == blockId) it.copy(headingLevel = level) else it
                }
            )
        }
    }

    private suspend fun handleUpdateCodeLang(blockId: String, language: String) {
        _uiState.update { state ->
            state.copy(
                blocks = state.blocks.map {
                    if (it.id == blockId) it.copy(codeLanguage = language) else it
                }
            )
        }
    }

    private suspend fun handleUpdateTable(blockId: String, rows: Int, cols: Int) {
        _uiState.update { state ->
            state.copy(
                blocks = state.blocks.map {
                    if (it.id == blockId) it.copy(tableRows = rows, tableCols = cols) else it
                }
            )
        }
    }

    private suspend fun handleInsertImage(blockId: String, imageUri: String) {
        _uiState.update { state ->
            state.copy(
                blocks = state.blocks.map {
                    if (it.id == blockId) it.copy(mediaUri = imageUri) else it
                }
            )
        }
    }

    private suspend fun handleInsertVideo(blockId: String, embedUrl: String) {
        _uiState.update { state ->
            state.copy(
                blocks = state.blocks.map {
                    if (it.id == blockId) it.copy(embedUrl = embedUrl) else it
                }
            )
        }
    }

    private suspend fun handleInsertFile(blockId: String, fileName: String, fileUri: String) {
        _uiState.update { state ->
            state.copy(
                blocks = state.blocks.map {
                    if (it.id == blockId) it.copy(fileName = fileName, fileUri = fileUri) else it
                }
            )
        }
    }

    private suspend fun handleInsertBookmark(blockId: String, url: String, title: String) {
        _uiState.update { state ->
            state.copy(
                blocks = state.blocks.map {
                    if (it.id == blockId) it.copy(bookmarkUrl = url, bookmarkTitle = title) else it
                }
            )
        }
    }

    private suspend fun handleInsertPageLink(blockId: String, targetPageId: String, pageTitle: String) {
        _uiState.update { state ->
            state.copy(
                blocks = state.blocks.map {
                    if (it.id == blockId) it.copy(targetPageId = targetPageId, pageLinkTitle = pageTitle) else it
                }
            )
        }
    }

    private suspend fun handleUpdateCallout(blockId: String, calloutType: String) {
        _uiState.update { state ->
            state.copy(
                blocks = state.blocks.map {
                    if (it.id == blockId) it.copy(calloutType = calloutType) else it
                }
            )
        }
    }

    private suspend fun handleUpdateEquation(blockId: String, latex: String) {
        _uiState.update { state ->
            state.copy(
                blocks = state.blocks.map {
                    if (it.id == blockId) it.copy(latex = latex) else it
                }
            )
        }
    }

    private suspend fun handleUpdateChart(blockId: String, chartType: String, dataJson: String) {
        _uiState.update { state ->
            state.copy(
                blocks = state.blocks.map {
                    if (it.id == blockId) it.copy(chartType = chartType, content = dataJson) else it
                }
            )
        }
    }

    private suspend fun handleUpdateDiagram(blockId: String, diagramType: String, mermaidSyntax: String) {
        _uiState.update { state ->
            state.copy(
                blocks = state.blocks.map {
                    if (it.id == blockId) it.copy(diagramType = diagramType, mermaidSyntax = mermaidSyntax) else it
                }
            )
        }
    }

    private suspend fun handleUpdateColor(blockId: String, backgroundColor: String, textColor: String) {
        _uiState.update { state ->
            state.copy(
                blocks = state.blocks.map {
                    if (it.id == blockId) it.copy(backgroundColor = backgroundColor, textColor = textColor) else it
                }
            )
        }
    }

    private suspend fun handleSave(title: String) {
        _uiState.update { it.copy(isSaving = true) }
        try {
            val page = pageRepository.getPageById(pageId) ?: return
            pageRepository.updatePage(page.copy(title = title, updatedAt = LocalDateTime.now()))
            _uiState.update { it.copy(isSaving = false, pageTitle = title) }
        } catch (e: Exception) {
            _uiState.update { it.copy(isSaving = false, errorMessage = e.message) }
        }
    }

    private suspend fun handleUpdateTitle(title: String) {
        _uiState.update { it.copy(pageTitle = title) }
    }

    private suspend fun handleToggleFav() {
        try {
            val newFav = !_uiState.value.isFavorite
            pageRepository.setPageFavorite(pageId, newFav)
            _uiState.update { it.copy(isFavorite = newFav) }
        } catch (_: Exception) { }
    }

    private suspend fun handleArchive() {
        try {
            pageRepository.setPageArchived(pageId, true)
            _uiState.update { it.copy(isArchived = true) }
        } catch (_: Exception) { }
    }

    private suspend fun handleDeletePage() {
        try {
            pageRepository.setPageTrash(pageId, true)
        } catch (_: Exception) { }
    }

    companion object {
        private fun Block.toUiModel() = BlockUiModel(
            id = id,
            type = type,
            content = content,
            order = order,
        )
    }
}
