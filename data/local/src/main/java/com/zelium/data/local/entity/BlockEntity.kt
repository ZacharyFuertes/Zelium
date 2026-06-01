package com.zelium.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.zelium.domain.model.BlockContent
import com.zelium.domain.model.BlockType
import com.zelium.domain.model.SyncStatus
import java.time.LocalDateTime

/**
 * Room Entity representing a Block in the Notion-like editor.
 * 
 * Architecture:
 * - Uses sealed BlockContent class for type-safe content handling
 * - Supports nested blocks via parentBlockId relationship
 * - Ordered within siblings via position field
 * - Tracks sync status for offline-first functionality
 * 
 * Blocks are organized hierarchically:
 * - Root blocks belong to a page (pageId)
 * - Child blocks reference parent (parentBlockId)
 * - Order preserved via position field and indentLevel
 */
@Entity(
    tableName = "blocks",
    foreignKeys = [
        ForeignKey(
            entity = PageEntity::class,
            parentColumns = ["id"],
            childColumns = ["pageId"],
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = BlockEntity::class,
            parentColumns = ["id"],
            childColumns = ["parentBlockId"],
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index("pageId"),
        Index("parentBlockId"),
        Index("pageId", "position"),
        Index("syncStatus", "createdAt"),
    ]
)
data class BlockEntity(
    @PrimaryKey
    val id: String,
    
    // ========================================================================
    // HIERARCHY & STRUCTURE
    // ========================================================================
    val pageId: String,                  // Foreign key - parent page
    val parentBlockId: String? = null,   // Foreign key - parent block (for nesting)
    val position: Int = 0,               // Order within siblings (0-indexed)
    val indentLevel: Int = 0,            // Nesting depth (0 = root level)
    
    // ========================================================================
    // BLOCK CONTENT
    // ========================================================================
    val blockType: BlockType = BlockType.TEXT,     // Discriminator for content type
    val content: String = "",                       // Serialized BlockContent (JSON)
    
    // ========================================================================
    // BLOCK STATE
    // ========================================================================
    val isExpanded: Boolean = true,      // For collapsible blocks (toggle, callout)
    val isFavorite: Boolean = false,     // Pinned/favorite in search
    val hasMention: Boolean = false,     // Contains @mention reference
    
    // ========================================================================
    // COLLABORATIVE FEATURES
    // ========================================================================
    val editorId: String? = null,        // User who last edited this block
    val tags: List<String> = emptyList(), // User-added tags/labels
    val language: String = "en",         // Text language for spellcheck/translation
    
    // ========================================================================
    // SYNC & OFFLINE SUPPORT
    // ========================================================================
    val syncStatus: SyncStatus = SyncStatus.PENDING_UPLOAD,
    val cloudId: String? = null,         // Remote ID on Firebase/Firestore
    val syncErrorMessage: String? = null, // If syncStatus == SYNC_ERROR
    val lastSyncAttempt: LocalDateTime? = null,
    val conflictResolution: String? = null, // Strategy if conflict detected
    
    // ========================================================================
    // TIMESTAMPS
    // ========================================================================
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
    val deletedAt: LocalDateTime? = null, // For soft deletes (PENDING_DELETE status)
)
