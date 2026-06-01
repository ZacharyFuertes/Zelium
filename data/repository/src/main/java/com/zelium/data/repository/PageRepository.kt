package com.zelium.data.repository

import com.zelium.domain.model.Page
import com.zelium.domain.model.PageSummary
import kotlinx.coroutines.flow.Flow

interface PageRepository {
    fun getAllPages(): Flow<List<Page>>
    fun getAllPagesOrderByUpdated(): Flow<List<Page>>
    fun getFavoritePages(): Flow<List<Page>>
    fun getArchivedPages(): Flow<List<Page>>
    fun getTrashedPages(): Flow<List<Page>>
    fun searchPages(query: String): Flow<List<Page>>
    fun getPageByIdFlow(pageId: String): Flow<Page?>
    suspend fun getPageById(pageId: String): Page?
    suspend fun createPage(page: Page)
    suspend fun updatePage(page: Page)
    suspend fun deletePage(pageId: String)
    suspend fun setPageFavorite(pageId: String, isFavorite: Boolean)
    suspend fun setPageArchived(pageId: String, isArchived: Boolean)
    suspend fun setPageTrash(pageId: String, isTrash: Boolean)
    suspend fun getPageCount(): Int
    suspend fun emptyTrash()
}
