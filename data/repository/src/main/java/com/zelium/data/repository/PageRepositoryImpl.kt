package com.zelium.data.repository

import com.zelium.data.local.dao.PageDao
import com.zelium.data.local.entity.PageEntity
import com.zelium.domain.model.Page
import com.zelium.domain.model.PageSummary
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDateTime
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PageRepositoryImpl @Inject constructor(
    private val pageDao: PageDao,
) : PageRepository {

    override fun getAllPages(): Flow<List<Page>> =
        pageDao.getAllPages().map { entities -> entities.map { it.toDomain() } }

    override fun getAllPagesOrderByUpdated(): Flow<List<Page>> =
        pageDao.getAllPagesOrderByUpdated().map { entities -> entities.map { it.toDomain() } }

    override fun getFavoritePages(): Flow<List<Page>> =
        pageDao.getFavoritePages().map { entities -> entities.map { it.toDomain() } }

    override fun getArchivedPages(): Flow<List<Page>> =
        pageDao.getArchivedPages().map { entities -> entities.map { it.toDomain() } }

    override fun getTrashedPages(): Flow<List<Page>> =
        pageDao.getTrashedPages().map { entities -> entities.map { it.toDomain() } }

    override fun searchPages(query: String): Flow<List<Page>> =
        pageDao.searchPages(query).map { entities -> entities.map { it.toDomain() } }

    override fun getPageByIdFlow(pageId: String): Flow<Page?> =
        pageDao.getPageByIdFlow(pageId).map { it?.toDomain() }

    override suspend fun getPageById(pageId: String): Page? =
        pageDao.getPageById(pageId)?.toDomain()

    override suspend fun createPage(page: Page) {
        pageDao.insertPage(page.toEntity())
    }

    override suspend fun updatePage(page: Page) {
        pageDao.updatePage(page.toEntity())
    }

    override suspend fun deletePage(pageId: String) {
        pageDao.deletePageById(pageId)
    }

    override suspend fun setPageFavorite(pageId: String, isFavorite: Boolean) {
        pageDao.setPageFavorite(pageId, isFavorite)
    }

    override suspend fun setPageArchived(pageId: String, isArchived: Boolean) {
        pageDao.setPageArchived(pageId, isArchived)
    }

    override suspend fun setPageTrash(pageId: String, isTrash: Boolean) {
        pageDao.setPageTrash(pageId, isTrash)
    }

    override suspend fun getPageCount(): Int = pageDao.getPageCount()

    override suspend fun emptyTrash() = pageDao.emptyTrash()
}

private fun PageEntity.toDomain(): Page = Page(
    id = id,
    title = title,
    description = description,
    icon = emoji,
    color = color,
    coverImage = coverImageUri,
    isFavorite = isFavorite,
    isArchived = isArchived,
    isTrash = isTrash,
    createdAt = createdAt,
    updatedAt = updatedAt,
    lastAccessedAt = lastAccessedAt,
    primaryLanguage = primaryLanguage,
    allowTranslation = allowTranslation,
    isShared = isShared,
    sharePermissions = sharePermissions,
)

private fun Page.toEntity(): PageEntity = PageEntity(
    id = id.ifEmpty { UUID.randomUUID().toString() },
    title = title,
    emoji = icon,
    color = color,
    coverImageUri = coverImage,
    description = description,
    isFavorite = isFavorite,
    isArchived = isArchived,
    isTrash = isTrash,
    primaryLanguage = primaryLanguage,
    allowTranslation = allowTranslation,
    isShared = isShared,
    sharePermissions = sharePermissions,
    createdAt = createdAt,
    updatedAt = updatedAt,
    lastAccessedAt = lastAccessedAt,
)
