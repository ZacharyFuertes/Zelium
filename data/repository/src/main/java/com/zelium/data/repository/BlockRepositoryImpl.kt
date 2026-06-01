package com.zelium.data.repository

import com.zelium.data.local.dao.BlockDao
import com.zelium.data.local.entity.BlockEntity
import com.zelium.domain.model.Block
import com.zelium.domain.model.BlockType
import com.zelium.domain.model.SyncStatus
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDateTime
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BlockRepositoryImpl @Inject constructor(
    private val blockDao: BlockDao,
) : BlockRepository {

    override fun getPageBlocks(pageId: String): Flow<List<Block>> =
        blockDao.getPageBlocks(pageId).map { entities -> entities.map { it.toDomain() } }

    override fun getAllBlocksInPage(pageId: String): Flow<List<Block>> =
        blockDao.getAllBlocksInPage(pageId).map { entities -> entities.map { it.toDomain() } }

    override fun getNestedBlocks(blockId: String): Flow<List<Block>> =
        blockDao.getNestedBlocks(blockId).map { entities -> entities.map { it.toDomain() } }

    override fun getBlocksByType(pageId: String, blockType: BlockType): Flow<List<Block>> =
        blockDao.getBlocksByType(pageId, blockType).map { entities -> entities.map { it.toDomain() } }

    override fun getBlockByIdFlow(blockId: String): Flow<Block?> =
        blockDao.getBlockByIdFlow(blockId).map { it?.toDomain() }

    override suspend fun getBlockById(blockId: String): Block? =
        blockDao.getBlockById(blockId)?.toDomain()

    override suspend fun getPageBlocksSync(pageId: String): List<Block> =
        blockDao.getPageBlocksSync(pageId).map { it.toDomain() }

    override suspend fun createBlock(block: Block) {
        blockDao.insertBlock(block.toEntity())
    }

    override suspend fun updateBlock(block: Block) {
        blockDao.updateBlock(block.toEntity())
    }

    override suspend fun deleteBlock(blockId: String) {
        blockDao.deleteBlockById(blockId)
    }

    override suspend fun deleteAllBlocksInPage(pageId: String) {
        blockDao.deleteAllBlocksInPage(pageId)
    }

    override suspend fun getBlockCount(pageId: String): Int =
        blockDao.getBlockCount(pageId)

    override suspend fun updateBlockContent(blockId: String, content: String) {
        blockDao.updateBlockContent(blockId, content)
    }

    override suspend fun shiftBlocksDown(pageId: String, startOrder: Int) {
        blockDao.shiftBlocksDown(pageId, startOrder)
    }

    override suspend fun shiftBlocksUp(pageId: String, removedOrder: Int) {
        blockDao.shiftBlocksUp(pageId, removedOrder)
    }
}

private fun BlockEntity.toDomain(): Block = Block(
    id = id,
    pageId = pageId,
    parentBlockId = parentBlockId,
    order = position,
    type = blockType,
    content = content,
    createdAt = createdAt,
    updatedAt = updatedAt,
)

private fun Block.toEntity(): BlockEntity = BlockEntity(
    id = id.ifEmpty { UUID.randomUUID().toString() },
    pageId = pageId,
    parentBlockId = parentBlockId,
    position = order,
    blockType = type,
    content = content,
    createdAt = createdAt,
    updatedAt = updatedAt,
)
