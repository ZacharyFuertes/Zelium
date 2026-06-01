package com.zelium.data.local.converter

import androidx.room.TypeConverter
import com.zelium.domain.model.BlockContent
import com.zelium.domain.model.BlockType
import com.zelium.domain.model.SyncStatus
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

/**
 * Room type converters for custom Kotlin data types
 * 
 * Handles serialization/deserialization of:
 * - LocalDateTime ↔ String (ISO format)
 * - BlockContent ↔ JSON (sealed class hierarchy via Kotlinx Serialization)
 * - SyncStatus ↔ String (enum)
 * - BlockType ↔ String (enum)
 * - List<String> ↔ JSON (tags, labels, etc.)
 */
class RoomConverters {
    private val dateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME
    private val json = Json {
        ignoreUnknownKeys = true
        encodeDefaults = true
    }
    
    // ========================================================================
    // DATE/TIME CONVERTERS
    // ========================================================================
    
    /**
     * Converts LocalDateTime to ISO 8601 string for storage
     */
    @TypeConverter
    fun localDateTimeToString(value: LocalDateTime?): String? {
        return value?.format(dateTimeFormatter)
    }
    
    /**
     * Converts ISO 8601 string back to LocalDateTime
     */
    @TypeConverter
    fun stringToLocalDateTime(value: String?): LocalDateTime? {
        return value?.let { LocalDateTime.parse(it, dateTimeFormatter) }
    }
    
    // ========================================================================
    // BLOCK CONTENT CONVERTERS (Kotlinx Serialization)
    // ========================================================================
    
    /**
     * Serializes sealed BlockContent class to JSON string
     * Preserves type information for deserialization
     */
    @TypeConverter
    fun blockContentToString(value: BlockContent?): String? {
        return value?.let {
            try {
                json.encodeToString(BlockContent.serializer(), it)
            } catch (e: Exception) {
                // Fallback for unknown block types
                "{}"
            }
        }
    }
    
    /**
     * Deserializes JSON string back to BlockContent sealed class
     * Handles all 25+ block type variants
     */
    @TypeConverter
    fun stringToBlockContent(value: String?): BlockContent? {
        return value?.let {
            try {
                json.decodeFromString(BlockContent.serializer(), it)
            } catch (e: Exception) {
                // Fallback for corrupted/unknown data
                BlockContent.UnknownContent(rawData = value)
            }
        }
    }
    
    // ========================================================================
    // SYNC STATUS CONVERTER
    // ========================================================================
    
    /**
     * Converts SyncStatus enum to string for storage
     * Options: SYNCED, PENDING_UPLOAD, PENDING_DELETE, CONFLICT, SYNC_ERROR
     */
    @TypeConverter
    fun syncStatusToString(value: SyncStatus?): String? {
        return value?.name
    }
    
    /**
     * Converts string back to SyncStatus enum
     */
    @TypeConverter
    fun stringToSyncStatus(value: String?): SyncStatus? {
        return value?.let { SyncStatus.valueOf(it) }
    }
    
    // ========================================================================
    // BLOCK TYPE CONVERTER
    // ========================================================================
    
    /**
     * Converts BlockType enum to string for storage
     */
    @TypeConverter
    fun blockTypeToString(value: BlockType?): String? {
        return value?.name
    }
    
    /**
     * Converts string back to BlockType enum
     */
    @TypeConverter
    fun stringToBlockType(value: String?): BlockType? {
        return value?.let { BlockType.valueOf(it) }
    }
    
    // ========================================================================
    // LIST<STRING> CONVERTERS (for tags, labels, etc.)
    // ========================================================================
    
    /**
     * Serializes List<String> to JSON array string
     * Used for: tags, labels, keywords
     */
    @TypeConverter
    fun stringListToString(value: List<String>?): String? {
        return value?.let { json.encodeToString(it) }
    }
    
    /**
     * Deserializes JSON array string back to List<String>
     */
    @TypeConverter
    fun stringToStringList(value: String?): List<String> {
        return value?.let {
            try {
                json.decodeFromString<List<String>>(it)
            } catch (e: Exception) {
                emptyList()
            }
        } ?: emptyList()
    }
    
    // ========================================================================
    // MAP<STRING, STRING> CONVERTER (for flexible metadata)
    // ========================================================================
    
    /**
     * Serializes Map<String, String> to JSON for flexible metadata storage
     */
    @TypeConverter
    fun mapToString(value: Map<String, String>?): String? {
        return value?.let { json.encodeToString(it) }
    }
    
    /**
     * Deserializes JSON back to Map<String, String>
     */
    @TypeConverter
    fun stringToMap(value: String?): Map<String, String> {
        return value?.let {
            try {
                json.decodeFromString<Map<String, String>>(it)
            } catch (e: Exception) {
                emptyMap()
            }
        } ?: emptyMap()
    }
}
