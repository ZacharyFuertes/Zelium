package com.zelium.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.zelium.data.local.entity.PageEntity
import com.zelium.domain.model.SyncStatus
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for Page operations.
 * Provides database operations for managing pages.
 */
@Dao
interface PageDao {
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPage(page: PageEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPages(pages: List<PageEntity>)
    
    @Update
    suspend fun updatePage(page: PageEntity)
    
    @Update
    suspend fun updatePages(pages: List<PageEntity>)
    
    @Delete
    suspend fun deletePage(page: PageEntity)
    
    @Query("DELETE FROM pages WHERE id = :pageId")
    suspend fun deletePageById(pageId: String)
    
    @Query("SELECT * FROM pages WHERE id = :pageId LIMIT 1")
    suspend fun getPageById(pageId: String): PageEntity?
    
    @Query("SELECT * FROM pages WHERE id = :pageId LIMIT 1")
    fun getPageByIdFlow(pageId: String): Flow<PageEntity?>
    
    @Query("SELECT * FROM pages WHERE isTrash = 0 AND isArchived = 0 ORDER BY lastAccessedAt DESC")
    fun getAllPages(): Flow<List<PageEntity>>
    
    @Query("SELECT * FROM pages WHERE isTrash = 0 AND isArchived = 0 ORDER BY updatedAt DESC")
    fun getAllPagesOrderByUpdated(): Flow<List<PageEntity>>
    
    @Query("SELECT * FROM pages WHERE isFavorite = 1 AND isTrash = 0 ORDER BY updatedAt DESC")
    fun getFavoritePages(): Flow<List<PageEntity>>
    
    @Query("SELECT * FROM pages WHERE isArchived = 1 AND isTrash = 0 ORDER BY updatedAt DESC")
    fun getArchivedPages(): Flow<List<PageEntity>>
    
    @Query("SELECT * FROM pages WHERE isTrash = 1 ORDER BY updatedAt DESC")
    fun getTrashedPages(): Flow<List<PageEntity>>
    
    @Query("SELECT * FROM pages WHERE title LIKE '%' || :query || '%' AND isTrash = 0 ORDER BY updatedAt DESC")
    fun searchPages(query: String): Flow<List<PageEntity>>
    
    @Query("UPDATE pages SET isFavorite = :isFavorite WHERE id = :pageId")
    suspend fun setPageFavorite(pageId: String, isFavorite: Boolean)
    
    @Query("UPDATE pages SET isArchived = :isArchived WHERE id = :pageId")
    suspend fun setPageArchived(pageId: String, isArchived: Boolean)
    
    @Query("UPDATE pages SET isTrash = :isTrash WHERE id = :pageId")
    suspend fun setPageTrash(pageId: String, isTrash: Boolean)
    
    @Query("UPDATE pages SET syncStatus = :syncStatus, cloudId = :cloudId WHERE id = :pageId")
    suspend fun setSyncStatus(pageId: String, syncStatus: SyncStatus, cloudId: String? = null)
    
    @Query("SELECT COUNT(*) FROM pages WHERE isTrash = 0")
    suspend fun getPageCount(): Int
    
    @Query("DELETE FROM pages WHERE isTrash = 1")
    suspend fun emptyTrash()
}
