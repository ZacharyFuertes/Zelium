package com.zelium.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.zelium.domain.model.SyncStatus
import java.time.LocalDateTime

/**
 * Room Entity representing a Note/Page in the block-based editor.
 * 
 * A page is the top-level container for blocks. Pages support:
 * - Arbitrary metadata (emoji, color, cover image)
 * - Collection features (favorites, archived, trash)
 * - Collaborative features (tags, language, sharing)
 * - Offline-first sync tracking (syncStatus)
 * 
 * All child blocks are cascaded delete/update with this page.
 */
@Entity(
    tableName = "pages",
    indices = [
        Index("syncStatus"),
        Index("createdAt"),
        Index("updatedAt"),
        Index("isFavorite"),
        Index("isArchived"),
    ]
)
data class PageEntity(
    @PrimaryKey
    val id: String,
    
    // ========================================================================
    // PRESENCE & METADATA
    // ========================================================================
    val title: String,
    val emoji: String = "📄",          // Emoji icon (Unicode)
    val color: String = "#FFFFFF",     // Hex background color
    val coverImageUri: String? = null, // Local or remote image URL
    val description: String = "",      // Optional page description
    
    // ========================================================================
    // COLLECTION STATE
    // ========================================================================
    val isFavorite: Boolean = false,   // Pinned to home/quick access
    val isPinned: Boolean = false,     // Ordered pins within favorites
    val isArchived: Boolean = false,   // Archived pages (hidden from default view)
    val isTrash: Boolean = false,      // In trash/deleted (recoverable)
    
    // ========================================================================
    // CONTENT CONFIGURATION
    // ========================================================================
    val primaryLanguage: String = "en",    // ISO 639-1 code
    val allowTranslation: Boolean = true,  // Auto-translate content
    val tags: List<String> = emptyList(),  // User-defined page tags/categories
    
    // ========================================================================
    // COLLABORATIVE FEATURES
    // ========================================================================
    val ownerId: String? = null,           // User ID of creator
    val isShared: Boolean = false,         // Shared with others
    val sharePermissions: String = "PRIVATE", // PRIVATE, SHARED, PUBLIC
    val lastEditedBy: String? = null,      // Last editor's user ID
    
    // ========================================================================
    // SYNC & OFFLINE SUPPORT
    // ========================================================================
    val syncStatus: SyncStatus = SyncStatus.PENDING_UPLOAD,
    val cloudId: String? = null,           // Remote ID on Firebase/Firestore
    val syncErrorMessage: String? = null,  // If syncStatus == SYNC_ERROR
    val lastSyncAttempt: LocalDateTime? = null,
    val conflictResolution: String? = null, // Strategy if conflict detected
    
    // ========================================================================
    // TIMESTAMPS
    // ========================================================================
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
    val deletedAt: LocalDateTime? = null,    // Soft delete timestamp
    val lastAccessedAt: LocalDateTime = LocalDateTime.now(),
)
