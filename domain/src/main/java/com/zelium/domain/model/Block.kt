package com.zelium.domain.model

import java.time.LocalDateTime

/**
 * Domain model for text language support
 */
enum class TextLanguage {
    ENGLISH,
    TAGALOG,
    AUTO_DETECT,
}

/**
 * Domain model representing a Block in the editor.
 */
data class Block(
    val id: String,
    val pageId: String,
    val parentBlockId: String? = null,
    val order: Int = 0,
    val type: BlockType,
    val content: String = "",
    val formattedContent: String = "",
    val language: TextLanguage = TextLanguage.AUTO_DETECT,
    
    // Styling
    val backgroundColor: String? = null,
    val textColor: String? = null,
    val fontSize: Int = 16,
    val fontFamily: String = "Roboto",
    val isBold: Boolean = false,
    val isItalic: Boolean = false,
    val isUnderline: Boolean = false,
    val isStrikethrough: Boolean = false,
    val codeLanguage: String? = null,
    
    // Media
    val mediaUri: String? = null,
    val mediaType: String? = null,
    val mediaWidth: Int? = null,
    val mediaHeight: Int? = null,
    
    // State
    val isChecked: Boolean = false,
    val isToggled: Boolean = false,
    
    // Tables & Data
    val tableData: String? = null,
    val tableColumns: Int = 0,
    val tableRows: Int = 0,
    val diagramData: String? = null,
    val chartData: String? = null,
    val chartType: String? = null,
    
    // Handwriting & Voice
    val handwritingImageUri: String? = null,
    val handwritingText: String? = null,
    val voiceRecordingUri: String? = null,
    val voiceDuration: Long = 0L,
    val voiceTranscription: String? = null,
    
    // AI
    val aiGeneratedSummary: String? = null,
    val aiSuggestions: String? = null,
    val aiTone: String? = null,
    
    // Metadata
    val isFavorite: Boolean = false,
    val hasMention: Boolean = false,
    val isSyncedWithCloud: Boolean = false,
    val cloudId: String? = null,
    val isLocalOnly: Boolean = true,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
)

/**
 * Domain model for simplified block data
 */
data class BlockSummary(
    val id: String,
    val type: BlockType,
    val content: String,
    val order: Int,
)
