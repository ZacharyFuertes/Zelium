package com.zelium.feature.home.presentation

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
import java.time.temporal.ChronoUnit
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val pageRepository: PageRepository,
    private val blockRepository: BlockRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        processIntent(HomeIntent.ScreenInitialized)
    }

    fun processIntent(intent: HomeIntent) {
        viewModelScope.launch {
            when (intent) {
                is HomeIntent.ScreenInitialized -> handleScreenInitialized()
                is HomeIntent.ScreenResumed -> handleScreenResumed()
                is HomeIntent.OpenNewPageDialog -> handleOpenNewPageDialog()
                is HomeIntent.OpenNewTaskDialog -> handleOpenNewTaskDialog()
                is HomeIntent.OpenPage -> handleOpenPage(intent.pageId)
                is HomeIntent.ToggleFavoritePage -> handleToggleFavoritePage(intent.pageId)
                is HomeIntent.SearchPages -> handleSearchPages(intent.query)
                is HomeIntent.QuickActionTapped -> handleQuickActionTapped(intent.actionId)
                is HomeIntent.BottomNavItemTapped -> handleBottomNavItemTapped(intent.index)
                is HomeIntent.CreateNewPageFab -> handleCreateNewPageFab()
                is HomeIntent.RefreshData -> handleRefreshData()
                is HomeIntent.SyncPages -> handleSyncPages()
                is HomeIntent.DismissDialog -> handleDismissDialog()
                is HomeIntent.CreatePageConfirmed -> handleCreatePageConfirmed(
                    intent.title,
                    intent.emoji
                )
                is HomeIntent.CreateTaskConfirmed -> handleCreateTaskConfirmed(intent.title)
            }
        }
    }

    private fun observePages() {
        viewModelScope.launch {
            pageRepository.getAllPagesOrderByUpdated().collect { pages ->
                val recent = pages.take(10).map { it.toUiModel() }
                val favorites = pages.filter { it.isFavorite }.take(5).map { it.toUiModel() }
                _uiState.update {
                    it.copy(
                        recentPages = recent,
                        favoritePages = favorites,
                        totalNoteCount = pages.size,
                        isLoading = false,
                    )
                }
            }
        }
        viewModelScope.launch {
            pageRepository.getPageCount().let { count ->
                // today count
            }
        }
    }

    private suspend fun handleScreenInitialized() {
        _uiState.update { it.copy(isLoading = true) }
        observePages()
        _uiState.update {
            it.copy(
                syncStatus = SyncStatusUi.SUCCESS,
                lastSyncTime = LocalDateTime.now(),
            )
        }
    }

    private suspend fun handleScreenResumed() { }

    private suspend fun handleOpenNewPageDialog() {
        _uiState.update { it.copy(showNewNoteDialog = true) }
    }

    private suspend fun handleOpenNewTaskDialog() {
        _uiState.update { it.copy(showNewTaskDialog = true) }
    }

    private suspend fun handleOpenPage(pageId: String) { }

    private suspend fun handleToggleFavoritePage(pageId: String) {
        try {
            val page = pageRepository.getPageById(pageId) ?: return
            pageRepository.setPageFavorite(pageId, !page.isFavorite)
        } catch (_: Exception) { }
    }

    private suspend fun handleSearchPages(query: String) { }

    private suspend fun handleQuickActionTapped(actionId: String) { }

    private suspend fun handleBottomNavItemTapped(index: Int) {
        _uiState.update { it.copy(selectedBottomNavIndex = index) }
    }

    private suspend fun handleCreateNewPageFab() {
        _uiState.update { it.copy(showNewNoteDialog = true) }
    }

    private suspend fun handleRefreshData() {
        _uiState.update { it.copy(syncStatus = SyncStatusUi.SYNCING) }
        try {
            observePages()
            _uiState.update {
                it.copy(
                    syncStatus = SyncStatusUi.SUCCESS,
                    lastSyncTime = LocalDateTime.now(),
                )
            }
        } catch (e: Exception) {
            _uiState.update {
                it.copy(
                    syncStatus = SyncStatusUi.ERROR,
                    errorMessage = e.message,
                )
            }
        }
    }

    private suspend fun handleSyncPages() {
        _uiState.update { it.copy(syncStatus = SyncStatusUi.SYNCING) }
        try {
            _uiState.update {
                it.copy(
                    syncStatus = SyncStatusUi.SUCCESS,
                    lastSyncTime = LocalDateTime.now(),
                )
            }
        } catch (e: Exception) {
            _uiState.update {
                it.copy(
                    syncStatus = SyncStatusUi.ERROR,
                    errorMessage = e.message,
                )
            }
        }
    }

    private suspend fun handleDismissDialog() {
        _uiState.update {
            it.copy(showNewNoteDialog = false, showNewTaskDialog = false)
        }
    }

    private suspend fun handleCreatePageConfirmed(title: String, emoji: String) {
        try {
            val now = LocalDateTime.now()
            val pageId = UUID.randomUUID().toString()
            val page = Page(
                id = pageId,
                title = title,
                icon = emoji,
                createdAt = now,
                updatedAt = now,
                lastAccessedAt = now,
            )
            pageRepository.createPage(page)

            val block = Block(
                id = UUID.randomUUID().toString(),
                pageId = pageId,
                order = 0,
                type = BlockType.TEXT,
                content = "",
                createdAt = now,
                updatedAt = now,
            )
            blockRepository.createBlock(block)

            _uiState.update {
                it.copy(showNewNoteDialog = false)
            }
        } catch (e: Exception) {
            _uiState.update {
                it.copy(
                    errorMessage = "Failed to create page: ${e.message}",
                    showNewNoteDialog = false,
                )
            }
        }
    }

    private suspend fun handleCreateTaskConfirmed(title: String) {
        try {
            val now = LocalDateTime.now()
            val pageId = UUID.randomUUID().toString()
            val page = Page(
                id = pageId,
                title = title,
                icon = "✅",
                createdAt = now,
                updatedAt = now,
                lastAccessedAt = now,
            )
            pageRepository.createPage(page)

            val block = Block(
                id = UUID.randomUUID().toString(),
                pageId = pageId,
                order = 0,
                type = BlockType.TODO,
                content = title,
                createdAt = now,
                updatedAt = now,
            )
            blockRepository.createBlock(block)

            _uiState.update {
                it.copy(showNewTaskDialog = false)
            }
        } catch (e: Exception) {
            _uiState.update {
                it.copy(
                    errorMessage = "Failed to create task: ${e.message}",
                    showNewTaskDialog = false,
                )
            }
        }
    }

    private fun Page.toUiModel() = PageUiModel(
        id = id,
        title = title,
        emoji = icon,
        preview = description,
        lastEdited = updatedAt,
        isFavorite = isFavorite,
        coverImageUri = coverImage,
    )
}
