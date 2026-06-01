package com.zelium.data.repository

import com.zelium.domain.model.Block
import com.zelium.domain.model.BlockType
import kotlinx.coroutines.flow.Flow

interface BlockRepository {
    fun getPageBlocks(pageId: String): Flow<List<Block>>
    fun getAllBlocksInPage(pageId: String): Flow<List<Block>>
    fun getNestedBlocks(blockId: String): Flow<List<Block>>
    fun getBlocksByType(pageId: String, blockType: BlockType): Flow<List<Block>>
    fun getBlockByIdFlow(blockId: String): Flow<Block?>
    suspend fun getBlockById(blockId: String): Block?
    suspend fun getPageBlocksSync(pageId: String): List<Block>
    suspend fun createBlock(block: Block)
    suspend fun updateBlock(block: Block)
    suspend fun deleteBlock(blockId: String)
    suspend fun deleteAllBlocksInPage(pageId: String)
    suspend fun getBlockCount(pageId: String): Int
    suspend fun updateBlockContent(blockId: String, content: String)
    suspend fun shiftBlocksDown(pageId: String, startOrder: Int)
    suspend fun shiftBlocksUp(pageId: String, removedOrder: Int)
}
