package com.zelium.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.zelium.data.local.entity.BlockEntity
import com.zelium.domain.model.BlockType
import com.zelium.domain.model.SyncStatus
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for Block operations.
 * Provides database operations for managing blocks within pages.
 */
@Dao
interface BlockDao {
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBlock(block: BlockEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBlocks(blocks: List<BlockEntity>)
    
    @Update
    suspend fun updateBlock(block: BlockEntity)
    
    @Update
    suspend fun updateBlocks(blocks: List<BlockEntity>)
    
    @Delete
    suspend fun deleteBlock(block: BlockEntity)
    
    @Query("DELETE FROM blocks WHERE id = :blockId")
    suspend fun deleteBlockById(blockId: String)
    
    @Query("SELECT * FROM blocks WHERE id = :blockId LIMIT 1")
    suspend fun getBlockById(blockId: String): BlockEntity?
    
    @Query("SELECT * FROM blocks WHERE id = :blockId LIMIT 1")
    fun getBlockByIdFlow(blockId: String): Flow<BlockEntity?>
    
    @Query("SELECT * FROM blocks WHERE pageId = :pageId AND parentBlockId IS NULL ORDER BY position ASC")
    fun getPageBlocks(pageId: String): Flow<List<BlockEntity>>
    
    @Query("SELECT * FROM blocks WHERE pageId = :pageId AND parentBlockId IS NULL ORDER BY position ASC")
    suspend fun getPageBlocksSync(pageId: String): List<BlockEntity>
    
    @Query("SELECT * FROM blocks WHERE parentBlockId = :blockId ORDER BY position ASC")
    fun getNestedBlocks(blockId: String): Flow<List<BlockEntity>>
    
    @Query("SELECT * FROM blocks WHERE parentBlockId = :blockId ORDER BY position ASC")
    suspend fun getNestedBlocksSync(blockId: String): List<BlockEntity>
    
    @Query("SELECT * FROM blocks WHERE pageId = :pageId ORDER BY position ASC")
    fun getAllBlocksInPage(pageId: String): Flow<List<BlockEntity>>
    
    @Query("SELECT * FROM blocks WHERE blockType = :blockType AND pageId = :pageId")
    fun getBlocksByType(pageId: String, blockType: BlockType): Flow<List<BlockEntity>>
    
    @Query("SELECT COUNT(*) FROM blocks WHERE pageId = :pageId")
    suspend fun getBlockCount(pageId: String): Int
    
    @Query("UPDATE blocks SET position = position + 1 WHERE pageId = :pageId AND position >= :startOrder AND parentBlockId IS NULL")
    suspend fun shiftBlocksDown(pageId: String, startOrder: Int)
    
    @Query("UPDATE blocks SET position = position - 1 WHERE pageId = :pageId AND position > :removedOrder AND parentBlockId IS NULL")
    suspend fun shiftBlocksUp(pageId: String, removedOrder: Int)
    
    @Query("DELETE FROM blocks WHERE pageId = :pageId")
    suspend fun deleteAllBlocksInPage(pageId: String)
    
    @Query("UPDATE blocks SET content = :content, updatedAt = datetime('now') WHERE id = :blockId")
    suspend fun updateBlockContent(blockId: String, content: String)
    
    @Query("UPDATE blocks SET syncStatus = :syncStatus, cloudId = :cloudId WHERE id = :blockId")
    suspend fun setBlockSyncStatus(blockId: String, syncStatus: SyncStatus, cloudId: String? = null)
    
    @Query("SELECT * FROM blocks WHERE syncStatus != 'SYNCED' LIMIT 100")
    suspend fun getPendingSyncBlocks(): List<BlockEntity>
    
    @Query("SELECT * FROM blocks WHERE syncStatus = 'PENDING_DELETE' LIMIT 100")
    suspend fun getPendingDeleteBlocks(): List<BlockEntity>
    
    @Query("UPDATE blocks SET syncStatus = 'PENDING_DELETE' WHERE id = :blockId")
    suspend fun markBlockForDeletion(blockId: String)
    
    @Query("DELETE FROM blocks WHERE id = :blockId AND syncStatus = 'PENDING_DELETE'")
    suspend fun permanentlyDeleteBlock(blockId: String)
    
    @Query("SELECT * FROM blocks WHERE content LIKE '%' || :query || '%' AND pageId = :pageId")
    fun searchBlocksByContent(pageId: String, query: String): Flow<List<BlockEntity>>
}
