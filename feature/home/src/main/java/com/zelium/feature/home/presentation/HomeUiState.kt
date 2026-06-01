package com.zelium.feature.home.presentation

import com.zelium.domain.model.Page
import java.time.LocalDateTime

/**
 * Home Screen UI State (MVI Pattern)
 * 
 * Represents complete immutable state for the home screen.
 * All user interactions produce new state via intents.
 */
data class HomeUiState(
    // Loading/Error states
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    
    // User Profile
    val userName: String = "User",
    val userAvatarUrl: String? = null,
    val profileCompletionPercent: Int = 0, // 0-100
    
    // Recent Notes (for quick access)
    val recentPages: List<PageUiModel> = emptyList(),
    val favoritePages: List<PageUiModel> = emptyList(),
    
    // Statistics
    val totalNoteCount: Int = 0,
    val todayNoteCount: Int = 0,
    val syncStatus: SyncStatusUi = SyncStatusUi.IDLE,
    val lastSyncTime: LocalDateTime? = null,
    
    // UI Interactions
    val selectedBottomNavIndex: Int = 0,
    val showNewNoteDialog: Boolean = false,
    val showNewTaskDialog: Boolean = false,
)

/**
 * UI model for pages (simplified for display)
 */
data class PageUiModel(
    val id: String,
    val title: String,
    val emoji: String,
    val preview: String,
    val lastEdited: LocalDateTime,
    val isFavorite: Boolean,
    val coverImageUri: String? = null,
)

/**
 * Sync status for UI display
 */
enum class SyncStatusUi {
    IDLE,
    SYNCING,
    SUCCESS,
    ERROR,
}

/**
 * Quick action item for the grid
 */
data class QuickActionUi(
    val id: String,
    val title: String,
    val icon: String,
    val backgroundColor: Long = 0xFFFFD000,
)
