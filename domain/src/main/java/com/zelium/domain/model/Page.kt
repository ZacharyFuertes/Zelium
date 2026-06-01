package com.zelium.domain.model

import java.time.LocalDateTime

/**
 * Domain model representing a Page/Note.
 * This is separate from the Room entity to maintain separation of concerns.
 */
data class Page(
    val id: String,
    val title: String,
    val description: String = "",
    val icon: String = "📄",
    val color: String = "#FFFFFF",
    val coverImage: String? = null,
    val isFavorite: Boolean = false,
    val isArchived: Boolean = false,
    val isTrash: Boolean = false,
    val isSyncedWithCloud: Boolean = false,
    val cloudId: String? = null,
    val isLocalOnly: Boolean = true,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
    val lastAccessedAt: LocalDateTime = LocalDateTime.now(),
    val primaryLanguage: String = "en",
    val allowTranslation: Boolean = true,
    val isShared: Boolean = false,
    val sharePermissions: String = "PRIVATE",
)

/**
 * Domain model for summarized page data (for lists)
 */
data class PageSummary(
    val id: String,
    val title: String,
    val icon: String,
    val color: String,
    val updatedAt: LocalDateTime,
    val isFavorite: Boolean,
)
