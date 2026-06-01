package com.zelium.domain.model

import kotlinx.serialization.Serializable

/**
 * BlockContent - Sealed class hierarchy for all supported block types
 * 
 * Kotlin Serialization compatible for Room database type conversion and Firebase sync
 * Each block type encapsulates all necessary content data
 * 
 * Extends Material 3 text styles for proper typography hierarchy
 * Supports nested blocks via parent-child relationships in Block entity
 */
@Serializable
sealed class BlockContent {
    
    // ========================================================================
    // TEXT BLOCKS
    // ========================================================================
    
    /**
     * Plain text content (default block type)
     * Can be formatted: bold, italic, strikethrough, underline
     */
    @Serializable
    data class TextContent(
        val text: String = "",
        val formatting: List<TextFormatting> = emptyList(),
    ) : BlockContent()
    
    /**
     * Heading blocks (3 levels for hierarchy)
     */
    @Serializable
    data class HeadingContent(
        val text: String = "",
        val level: Int = 1, // 1, 2, or 3
        val formatting: List<TextFormatting> = emptyList(),
    ) : BlockContent()
    
    // ========================================================================
    // LIST BLOCKS
    // ========================================================================
    
    /**
     * Checkbox todo item
     */
    @Serializable
    data class TodoContent(
        val text: String = "",
        val isChecked: Boolean = false,
        val formatting: List<TextFormatting> = emptyList(),
    ) : BlockContent()
    
    /**
     * Bullet point list item
     */
    @Serializable
    data class BulletContent(
        val text: String = "",
        val formatting: List<TextFormatting> = emptyList(),
    ) : BlockContent()
    
    /**
     * Numbered/ordered list item
     */
    @Serializable
    data class NumberedContent(
        val text: String = "",
        val number: Int = 0, // Auto-calculated server-side
        val formatting: List<TextFormatting> = emptyList(),
    ) : BlockContent()
    
    /**
     * Toggle/collapsible section
     */
    @Serializable
    data class ToggleContent(
        val text: String = "",
        val isExpanded: Boolean = false,
        val formatting: List<TextFormatting> = emptyList(),
    ) : BlockContent()
    
    // ========================================================================
    // MEDIA BLOCKS
    // ========================================================================
    
    /**
     * Image block with optional caption
     */
    @Serializable
    data class ImageContent(
        val imageUri: String = "", // Local or Remote URL
        val caption: String = "",
        val width: Int? = null,
        val height: Int? = null,
        val alignment: String = "center", // left, center, right
    ) : BlockContent()
    
    /**
     * Video embed (YouTube, Vimeo, etc.)
     */
    @Serializable
    data class VideoContent(
        val embedUrl: String = "",
        val caption: String = "",
        val provider: String = "", // youtube, vimeo, etc.
        val videoId: String = "",
    ) : BlockContent()
    
    /**
     * Audio/voice note block
     */
    @Serializable
    data class AudioContent(
        val audioUri: String = "",
        val duration: Long = 0, // milliseconds
        val title: String = "",
        val isVoiceNote: Boolean = false,
    ) : BlockContent()
    
    /**
     * File attachment/link
     */
    @Serializable
    data class FileContent(
        val fileUri: String = "",
        val fileName: String = "",
        val fileSize: Long = 0,
        val mimeType: String = "",
    ) : BlockContent()
    
    /**
     * Drawing/sketch block
     */
    @Serializable
    data class DrawingContent(
        val imageUri: String = "", // Saved PNG/raster export
        val strokesJson: String = "", // SVG or proprietary format
        val width: Int = 0,
        val height: Int = 0,
    ) : BlockContent()
    
    /**
     * Voice note with transcription
     */
    @Serializable
    data class VoiceNoteContent(
        val audioUri: String = "",
        val duration: Long = 0,
        val transcription: String = "",
        val language: String = "en",
    ) : BlockContent()
    
    // ========================================================================
    // CODE & MARKUP BLOCKS
    // ========================================================================
    
    /**
     * Syntax-highlighted code block
     */
    @Serializable
    data class CodeContent(
        val code: String = "",
        val language: String = "plaintext", // javascript, python, etc.
        val lineNumbers: Boolean = true,
    ) : BlockContent()
    
    /**
     * Math equation block
     */
    @Serializable
    data class EquationContent(
        val latex: String = "", // LaTeX math notation
        val plainText: String = "", // Optional human-readable version
    ) : BlockContent()
    
    /**
     * Quote/blockquote
     */
    @Serializable
    data class QuoteContent(
        val text: String = "",
        val attribution: String = "",
        val formatting: List<TextFormatting> = emptyList(),
    ) : BlockContent()
    
    /**
     * Callout box (info, success, warning, error)
     */
    @Serializable
    data class CalloutContent(
        val text: String = "",
        val icon: String = "", // emoji or icon identifier
        val type: String = "info", // info, success, warning, error
        val formatting: List<TextFormatting> = emptyList(),
    ) : BlockContent()
    
    // ========================================================================
    // STRUCTURED DATA BLOCKS
    // ========================================================================
    
    /**
     * Table block (grid of cells)
     */
    @Serializable
    data class TableContent(
        val rows: List<List<TableCell>> = emptyList(),
        val headerRow: Boolean = true,
    ) : BlockContent()
    
    /**
     * Chart/graph visualization
     */
    @Serializable
    data class ChartContent(
        val chartType: String = "line", // line, bar, pie, scatter, etc.
        val title: String = "",
        val data: List<ChartDataPoint> = emptyList(),
        val xAxisLabel: String = "",
        val yAxisLabel: String = "",
    ) : BlockContent()
    
    /**
     * Diagram/mermaid flowchart
     */
    @Serializable
    data class DiagramContent(
        val diagramType: String = "flowchart", // flowchart, sequence, state, etc.
        val mermaidSyntax: String = "",
        val title: String = "",
    ) : BlockContent()
    
    // ========================================================================
    // REFERENCE & LINK BLOCKS
    // ========================================================================
    
    /**
     * Web bookmark/link preview
     */
    @Serializable
    data class BookmarkContent(
        val url: String = "",
        val title: String = "",
        val description: String = "",
        val imageUrl: String? = null,
        val siteName: String = "",
    ) : BlockContent()
    
    /**
     * Link to another page in Zelium
     */
    @Serializable
    data class PageLinkContent(
        val targetPageId: String = "",
        val pageTitle: String = "",
        val pageEmoji: String = "",
    ) : BlockContent()
    
    /**
     * Database/relation reference
     */
    @Serializable
    data class RelationContent(
        val relationId: String = "",
        val relationName: String = "",
        val linkedPageIds: List<String> = emptyList(),
    ) : BlockContent()
    
    // ========================================================================
    // AI & SPECIAL BLOCKS
    // ========================================================================
    
    /**
     * AI-generated suggestion/completion
     */
    @Serializable
    data class AiSuggestionContent(
        val suggestion: String = "",
        val context: String = "",
        val confidence: Float = 0.5f, // 0.0 to 1.0
        val isAccepted: Boolean = false,
    ) : BlockContent()
    
    /**
     * Divider/separator line
     */
    @Serializable
    class DividerContent : BlockContent()
    
    /**
     * Fallback for unknown/future block types
     */
    @Serializable
    data class UnknownContent(
        val rawData: String = "",
        val blockType: String = "unknown",
    ) : BlockContent()
}

// ============================================================================
// SUPPORTING DATA CLASSES
// ============================================================================

/**
 * Text formatting information for inline formatting (bold, italic, etc.)
 */
@Serializable
data class TextFormatting(
    val type: String, // bold, italic, strikethrough, underline, link, code
    val startIndex: Int,
    val endIndex: Int,
    val metadata: String? = null, // URL for links, etc.
)

/**
 * Table cell structure
 */
@Serializable
data class TableCell(
    val content: String = "",
    val formatting: List<TextFormatting> = emptyList(),
    val backgroundColor: String? = null,
)

/**
 * Chart data point
 */
@Serializable
data class ChartDataPoint(
    val label: String = "",
    val value: Double = 0.0,
    val category: String = "",
)

// ============================================================================
// BLOCK TYPE ENUM
// ============================================================================

enum class BlockType {
    TEXT,
    HEADING_1,
    HEADING_2,
    HEADING_3,
    TODO,
    TOGGLE,
    BULLET,
    NUMBERED,
    IMAGE,
    VIDEO,
    FILE,
    AUDIO,
    CODE,
    EQUATION,
    TABLE,
    DIVIDER,
    CALLOUT,
    QUOTE,
    CHART,
    DIAGRAM,
    DRAWING,
    BOOKMARK,
    VOICE_NOTE,
    AI_SUGGESTION,
    PAGE_LINK,
    RELATION,
    HANDWRITING,
    VOICE,
    PDF,
}

// ============================================================================
// SYNC STATUS ENUM
// ============================================================================

enum class SyncStatus {
    SYNCED,                // Successfully synced to Firebase/cloud
    PENDING_UPLOAD,        // Waiting to be synced to cloud
    PENDING_DELETE,        // Marked for deletion, waiting for cloud sync
    CONFLICT,              // Conflicting changes on cloud vs local
    SYNC_ERROR,            // Error occurred during sync
}