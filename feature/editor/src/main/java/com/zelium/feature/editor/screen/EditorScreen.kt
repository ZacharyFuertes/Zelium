package com.zelium.feature.editor.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DragHandle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.zelium.core.theme.ExtendedTypography
import com.zelium.core.theme.ZeliumBlack
import com.zelium.core.theme.ZeliumBlue
import com.zelium.core.theme.ZeliumDarkGray
import com.zelium.core.theme.ZeliumGreen
import com.zelium.core.theme.ZeliumLightGray
import com.zelium.core.theme.ZeliumMidGray
import com.zelium.core.theme.ZeliumOrange
import com.zelium.core.theme.ZeliumRed
import com.zelium.core.theme.ZeliumTypography
import com.zelium.core.theme.ZeliumWhite
import com.zelium.core.theme.ZeliumYellow
import com.zelium.domain.model.BlockType
import com.zelium.feature.editor.BlockUiModel
import com.zelium.feature.editor.EditorIntent
import com.zelium.feature.editor.EditorViewModel
import com.zelium.feature.editor.availableBlockTypes

private val ZeliumPurple = Color(0xFF7C5CFC)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditorScreen(
    pageId: String,
    onNavigateBack: () -> Unit,
    viewModel: EditorViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()
    val listState = rememberLazyListState()

    LaunchedEffect(pageId) {
        viewModel.processIntent(EditorIntent.LoadPage)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.processIntent(EditorIntent.ToggleFavorites) }) {
                        Icon(
                            if (uiState.isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                            contentDescription = "Favorite",
                            tint = if (uiState.isFavorite) ZeliumRed else ZeliumMidGray,
                        )
                    }
                    var menuExpanded by remember { mutableStateOf(false) }
                    IconButton(onClick = { menuExpanded = true }) {
                        Icon(Icons.Filled.MoreHoriz, contentDescription = "More")
                    }
                    DropdownMenu(expanded = menuExpanded, onDismissRequest = { menuExpanded = false }) {
                        DropdownMenuItem(text = { Text("Archive") }, onClick = {
                            viewModel.processIntent(EditorIntent.ArchivePage)
                            menuExpanded = false
                        })
                        DropdownMenuItem(text = { Text("Delete") }, onClick = {
                            viewModel.processIntent(EditorIntent.DeletePage)
                            menuExpanded = false
                        })
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = ZeliumWhite),
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { viewModel.processIntent(EditorIntent.ShowBlockPicker) },
                containerColor = ZeliumYellow,
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Add Block", tint = ZeliumBlack)
            }
        }
    ) { paddingValues ->
        if (uiState.isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = ZeliumYellow)
            }
        } else {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .background(ZeliumWhite)
                    .padding(paddingValues),
            ) {
                item {
                    PageTitleEditor(
                        title = uiState.pageTitle,
                        emoji = uiState.pageEmoji,
                        onTitleChange = { viewModel.processIntent(EditorIntent.UpdateTitle(it)) },
                        onSave = { viewModel.processIntent(EditorIntent.SavePage(it)) },
                    )
                }
                itemsIndexed(uiState.blocks, key = { _, block -> block.id }) { _, block ->
                    BlockEditor(
                        block = block,
                        isSelected = block.id == uiState.selectedBlockId,
                        onContentChange = { content ->
                            viewModel.processIntent(EditorIntent.UpdateBlockContent(block.id, content))
                        },
                        onDelete = { viewModel.processIntent(EditorIntent.DeleteBlock(block.id)) },
                        onAddBelow = { viewModel.processIntent(EditorIntent.AddBlockBelow(block.id)) },
                        onToggleTodo = { checked ->
                            viewModel.processIntent(EditorIntent.ToggleTodo(block.id, checked))
                        },
                        onSelect = {
                            viewModel.processIntent(EditorIntent.UpdateBlockContent(block.id, block.content))
                        },
                    )
                    Spacer(Modifier.height(2.dp))
                }
                item { Spacer(Modifier.height(80.dp)) }
            }
        }

        if (uiState.showBlockPicker) {
            BlockPickerDialog(
                onDismiss = { viewModel.processIntent(EditorIntent.DismissBlockPicker) },
                onBlockSelected = { type ->
                    viewModel.processIntent(EditorIntent.AddBlock(type))
                },
            )
        }

        if (uiState.isSaving) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = ZeliumYellow)
            }
        }

        uiState.errorMessage?.let { error ->
            AlertDialog(
                onDismissRequest = {},
                title = { Text("Error") },
                text = { Text(error) },
                confirmButton = { Button(onClick = {}) { Text("OK") } },
            )
        }
    }
}

@Composable
private fun PageTitleEditor(
    title: String,
    emoji: String,
    onTitleChange: (String) -> Unit,
    onSave: (String) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
    ) {
        Text(text = emoji, style = ZeliumTypography.displayLarge.copy(fontSize = 40.sp))
        Spacer(Modifier.height(8.dp))
        BasicTextField(
            value = title,
            onValueChange = onTitleChange,
            textStyle = ZeliumTypography.displaySmall.copy(color = ZeliumBlack),
            cursorBrush = SolidColor(ZeliumYellow),
            modifier = Modifier.fillMaxWidth(),
            decorationBox = { inner ->
                Box {
                    if (title.isEmpty()) {
                        Text("Untitled", style = ZeliumTypography.displaySmall.copy(color = ZeliumMidGray))
                    }
                    inner()
                }
            },
        )
    }
}

@Composable
private fun BlockEditor(
    block: BlockUiModel,
    isSelected: Boolean,
    onContentChange: (String) -> Unit,
    onDelete: () -> Unit,
    onAddBelow: () -> Unit,
    onToggleTodo: (Boolean) -> Unit,
    onSelect: () -> Unit,
) {
    val borderColor = if (isSelected) ZeliumYellow else Color.Transparent
    val bgColor = if (isSelected) ZeliumLightGray else ZeliumWhite

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(bgColor)
            .border(0.5.dp, borderColor, RoundedCornerShape(4.dp))
            .clickable(onClick = onSelect)
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            Icons.Filled.DragHandle,
            contentDescription = "Drag",
            tint = ZeliumMidGray,
            modifier = Modifier.size(20.dp),
        )
        Spacer(Modifier.width(4.dp))
        when (block.type) {
            BlockType.TEXT -> TextBlock(block.content, onContentChange)
            BlockType.HEADING_1 -> HeadingBlock(block.content, 1, onContentChange)
            BlockType.HEADING_2 -> HeadingBlock(block.content, 2, onContentChange)
            BlockType.HEADING_3 -> HeadingBlock(block.content, 3, onContentChange)
            BlockType.BULLET -> BulletBlock(block.content, onContentChange)
            BlockType.NUMBERED -> NumberedBlock(block.content, block.order, onContentChange)
            BlockType.TODO -> TodoBlock(block.content, block.isChecked, onContentChange, onToggleTodo)
            BlockType.TOGGLE -> ToggleBlock(block.content, block.isExpanded, onContentChange)
            BlockType.DIVIDER -> DividerBlock()
            BlockType.CODE -> CodeBlock(block.content, block.codeLanguage, onContentChange)
            BlockType.QUOTE -> QuoteBlock(block.content, onContentChange)
            BlockType.CALLOUT -> CalloutBlock(block.content, block.calloutType, onContentChange)
            BlockType.EQUATION -> EquationBlock(block.latex)
            BlockType.IMAGE -> ImageBlock(block.mediaUri)
            BlockType.VIDEO -> VideoBlock(block.embedUrl)
            BlockType.FILE -> FileBlock(block.fileName, block.fileUri)
            BlockType.AUDIO -> AudioBlock(block.mediaUri)
            BlockType.BOOKMARK -> BookmarkBlock(block.bookmarkUrl, block.bookmarkTitle)
            BlockType.PAGE_LINK -> PageLinkBlock(block.pageLinkTitle, block.targetPageId)
            BlockType.TABLE -> TableBlock(block.tableRows, block.tableCols)
            BlockType.CHART -> ChartBlock(block.chartType)
            BlockType.DIAGRAM -> DiagramBlock(block.diagramType, block.mermaidSyntax)
            BlockType.DRAWING -> DrawingBlock()
            BlockType.VOICE_NOTE -> VoiceNoteBlock()
            BlockType.RELATION -> RelationBlock()
            BlockType.AI_SUGGESTION -> AiSuggestionBlock()
            BlockType.HANDWRITING -> HandwritingBlock()
            BlockType.VOICE -> VoiceBlock()
            BlockType.PDF -> PdfBlock()
            else -> TextBlock(block.content, onContentChange)
        }
        Spacer(Modifier.weight(1f))
        Column {
            IconButton(onClick = onDelete, modifier = Modifier.size(28.dp)) {
                Icon(Icons.Filled.Delete, contentDescription = "Delete", tint = ZeliumRed, modifier = Modifier.size(16.dp))
            }
            IconButton(onClick = onAddBelow, modifier = Modifier.size(28.dp)) {
                Icon(Icons.Filled.Add, contentDescription = "Add Below", tint = ZeliumMidGray, modifier = Modifier.size(16.dp))
            }
        }
    }
}

@Composable
private fun RowScope.TextBlock(content: String, onContentChange: (String) -> Unit) {
    BasicTextField(
        value = content,
        onValueChange = onContentChange,
        textStyle = ExtendedTypography.BlockText.copy(color = ZeliumBlack),
        cursorBrush = SolidColor(ZeliumYellow),
        modifier = Modifier.weight(1f).padding(vertical = 10.dp),
        decorationBox = { inner ->
            Box {
                if (content.isEmpty()) Text("Type / for commands...", style = ExtendedTypography.BlockText.copy(color = ZeliumMidGray))
                inner()
            }
        },
    )
}

@Composable
private fun RowScope.HeadingBlock(content: String, level: Int, onContentChange: (String) -> Unit) {
    val style = when (level) {
        1 -> ExtendedTypography.BlockHeading1
        2 -> ExtendedTypography.BlockHeading2
        else -> ExtendedTypography.BlockHeading3
    }
    BasicTextField(
        value = content,
        onValueChange = onContentChange,
        textStyle = style.copy(color = ZeliumBlack),
        cursorBrush = SolidColor(ZeliumYellow),
        modifier = Modifier.weight(1f).padding(vertical = 8.dp),
        decorationBox = { inner ->
            Box {
                if (content.isEmpty()) Text("Heading $level", style = style.copy(color = ZeliumMidGray))
                inner()
            }
        },
    )
}

@Composable
private fun RowScope.BulletBlock(content: String, onContentChange: (String) -> Unit) {
    Row(Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
        Text("•", color = ZeliumYellow, fontSize = 18.sp, modifier = Modifier.padding(end = 8.dp))
        BasicTextField(
            value = content,
            onValueChange = onContentChange,
            textStyle = ExtendedTypography.BlockText.copy(color = ZeliumBlack),
            cursorBrush = SolidColor(ZeliumYellow),
            modifier = Modifier.weight(1f).padding(vertical = 10.dp),
            decorationBox = { inner ->
                Box { if (content.isEmpty()) Text("List item", style = ExtendedTypography.BlockText.copy(color = ZeliumMidGray)); inner() }
            },
        )
    }
}

@Composable
private fun RowScope.NumberedBlock(content: String, number: Int, onContentChange: (String) -> Unit) {
    Row(Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
        Text("${number + 1}.", color = ZeliumYellow, fontSize = 14.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(end = 8.dp))
        BasicTextField(
            value = content,
            onValueChange = onContentChange,
            textStyle = ExtendedTypography.BlockText.copy(color = ZeliumBlack),
            cursorBrush = SolidColor(ZeliumYellow),
            modifier = Modifier.weight(1f).padding(vertical = 10.dp),
            decorationBox = { inner ->
                Box { if (content.isEmpty()) Text("List item", style = ExtendedTypography.BlockText.copy(color = ZeliumMidGray)); inner() }
            },
        )
    }
}

@Composable
private fun RowScope.TodoBlock(content: String, isChecked: Boolean, onContentChange: (String) -> Unit, onToggle: (Boolean) -> Unit) {
    Row(Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = { onToggle(!isChecked) }, modifier = Modifier.size(24.dp)) {
            Icon(
                if (isChecked) Icons.Filled.Check else Icons.Filled.CheckBoxOutlineBlank,
                contentDescription = "Toggle",
                tint = if (isChecked) ZeliumGreen else ZeliumMidGray,
                modifier = Modifier.size(20.dp),
            )
        }
        BasicTextField(
            value = content,
            onValueChange = onContentChange,
            textStyle = ExtendedTypography.BlockText.copy(
                color = if (isChecked) ZeliumMidGray else ZeliumBlack,
                textDecoration = if (isChecked) TextDecoration.LineThrough else TextDecoration.None,
            ),
            cursorBrush = SolidColor(ZeliumYellow),
            modifier = Modifier.weight(1f).padding(vertical = 10.dp),
            decorationBox = { inner ->
                Box { if (content.isEmpty()) Text("To-do", style = ExtendedTypography.BlockText.copy(color = ZeliumMidGray)); inner() }
            },
        )
    }
}

@Composable
private fun RowScope.ToggleBlock(content: String, isExpanded: Boolean, onContentChange: (String) -> Unit) {
    Row(Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
        Text(if (isExpanded) "▼" else "▶", color = ZeliumMidGray, fontSize = 12.sp, modifier = Modifier.padding(end = 8.dp))
        BasicTextField(
            value = content,
            onValueChange = onContentChange,
            textStyle = ExtendedTypography.BlockText.copy(color = ZeliumBlack),
            cursorBrush = SolidColor(ZeliumYellow),
            modifier = Modifier.weight(1f).padding(vertical = 10.dp),
            decorationBox = { inner ->
                Box { if (content.isEmpty()) Text("Toggle", style = ExtendedTypography.BlockText.copy(color = ZeliumMidGray)); inner() }
            },
        )
    }
}

@Composable
private fun RowScope.DividerBlock() {
    Box(
        Modifier
            .weight(1f)
            .padding(vertical = 12.dp, horizontal = 4.dp)
            .fillMaxWidth()
            .height(2.dp)
            .background(ZeliumLightGray, RoundedCornerShape(1.dp)),
    )
}

@Composable
private fun RowScope.CodeBlock(content: String, language: String, onContentChange: (String) -> Unit) {
    Column(Modifier.weight(1f)) {
        Row(
            Modifier
                .fillMaxWidth()
                .background(ZeliumDarkGray.copy(alpha = 0.1f), RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                .padding(horizontal = 8.dp, vertical = 4.dp),
        ) {
            Icon(Icons.Filled.Code, contentDescription = null, tint = ZeliumMidGray, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(6.dp))
            Text(language, style = ZeliumTypography.labelSmall.copy(color = ZeliumMidGray))
        }
        BasicTextField(
            value = content,
            onValueChange = onContentChange,
            textStyle = TextStyle(fontFamily = FontFamily.Monospace, fontSize = 13.sp, color = ZeliumBlack),
            cursorBrush = SolidColor(ZeliumYellow),
            modifier = Modifier
                .fillMaxWidth()
                .background(ZeliumLightGray, RoundedCornerShape(bottomStart = 8.dp, bottomEnd = 8.dp))
                .padding(12.dp),
            decorationBox = { inner ->
                Box { if (content.isEmpty()) Text("Code...", style = TextStyle(fontFamily = FontFamily.Monospace, fontSize = 13.sp, color = ZeliumMidGray)); inner() }
            },
        )
    }
}

@Composable
private fun RowScope.QuoteBlock(content: String, onContentChange: (String) -> Unit) {
    Row(Modifier.weight(1f)) {
        Box(
            Modifier
                .width(4.dp)
                .height(40.dp)
                .background(ZeliumYellow, RoundedCornerShape(2.dp)),
        )
        Spacer(Modifier.width(8.dp))
        BasicTextField(
            value = content,
            onValueChange = onContentChange,
            textStyle = ExtendedTypography.BlockText.copy(color = ZeliumBlack, fontStyle = FontStyle.Italic),
            cursorBrush = SolidColor(ZeliumYellow),
            modifier = Modifier.weight(1f).padding(vertical = 10.dp),
            decorationBox = { inner ->
                Box { if (content.isEmpty()) Text("Quote", style = ExtendedTypography.BlockText.copy(color = ZeliumMidGray, fontStyle = FontStyle.Italic)); inner() }
            },
        )
    }
}

@Composable
private fun RowScope.CalloutBlock(content: String, calloutType: String, onContentChange: (String) -> Unit) {
    val bgColor = when (calloutType) {
        "info" -> ZeliumBlue.copy(alpha = 0.1f)
        "success" -> ZeliumGreen.copy(alpha = 0.1f)
        "warning" -> ZeliumOrange.copy(alpha = 0.1f)
        "error" -> ZeliumRed.copy(alpha = 0.1f)
        else -> ZeliumLightGray
    }
    val iconColor = when (calloutType) {
        "info" -> ZeliumBlue; "success" -> ZeliumGreen; "warning" -> ZeliumOrange; "error" -> ZeliumRed
        else -> ZeliumMidGray
    }
    Row(
        Modifier
            .weight(1f)
            .background(bgColor, RoundedCornerShape(8.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(Icons.Filled.Info, contentDescription = null, tint = iconColor, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(8.dp))
        BasicTextField(
            value = content,
            onValueChange = onContentChange,
            textStyle = ExtendedTypography.BlockText.copy(color = ZeliumBlack),
            cursorBrush = SolidColor(ZeliumYellow),
            modifier = Modifier.weight(1f),
            decorationBox = { inner ->
                Box { if (content.isEmpty()) Text("Callout text", style = ExtendedTypography.BlockText.copy(color = ZeliumMidGray)); inner() }
            },
        )
    }
}

@Composable
private fun RowScope.EquationBlock(latex: String) {
    Box(
        Modifier
            .weight(1f)
            .background(ZeliumLightGray, RoundedCornerShape(8.dp))
            .padding(16.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            if (latex.isEmpty()) "$$ \\text{Equation} $$" else latex,
            style = TextStyle(fontFamily = FontFamily.Monospace, fontSize = 14.sp, color = ZeliumBlack),
        )
    }
}

@Composable
private fun RowScope.ImageBlock(uri: String?) {
    Box(
        Modifier
            .weight(1f)
            .height(120.dp)
            .background(ZeliumLightGray, RoundedCornerShape(8.dp)),
        contentAlignment = Alignment.Center,
    ) {
        if (uri != null) {
            AsyncImage(
                model = uri,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(8.dp)),
            )
        } else {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Filled.Image, contentDescription = null, tint = ZeliumMidGray, modifier = Modifier.size(32.dp))
                Text("Tap to add image", style = ZeliumTypography.labelSmall.copy(color = ZeliumMidGray))
            }
        }
    }
}

@Composable
private fun RowScope.VideoBlock(embedUrl: String?) {
    Box(
        Modifier
            .weight(1f)
            .height(100.dp)
            .background(ZeliumDarkGray, RoundedCornerShape(8.dp)),
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Filled.PlayArrow, contentDescription = null, tint = ZeliumWhite, modifier = Modifier.size(40.dp))
            Text(embedUrl ?: "Video URL", style = ZeliumTypography.labelSmall.copy(color = ZeliumWhite))
        }
    }
}

@Composable
private fun RowScope.FileBlock(fileName: String?, fileUri: String?) {
    Row(
        Modifier
            .weight(1f)
            .background(ZeliumLightGray, RoundedCornerShape(8.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(Icons.Filled.Add, contentDescription = null, tint = ZeliumOrange, modifier = Modifier.size(24.dp))
        Spacer(Modifier.width(8.dp))
        Text(fileName ?: "Tap to attach file", style = ExtendedTypography.BlockText.copy(color = ZeliumBlack))
    }
}

@Composable
private fun RowScope.AudioBlock(uri: String?) {
    Row(
        Modifier
            .weight(1f)
            .background(ZeliumLightGray, RoundedCornerShape(8.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(Icons.Filled.PlayArrow, contentDescription = null, tint = ZeliumGreen, modifier = Modifier.size(24.dp))
        Spacer(Modifier.width(8.dp))
        Text(if (uri != null) "Audio file" else "Tap to add audio", style = ExtendedTypography.BlockText.copy(color = ZeliumBlack))
    }
}

@Composable
private fun RowScope.BookmarkBlock(url: String?, title: String?) {
    Box(
        Modifier
            .weight(1f)
            .border(1.dp, ZeliumLightGray, RoundedCornerShape(8.dp))
            .padding(12.dp),
    ) {
        Column {
            Text(title ?: "Bookmark", style = ZeliumTypography.titleSmall.copy(color = ZeliumBlack), maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(url ?: "URL", style = ZeliumTypography.bodySmall.copy(color = ZeliumMidGray), maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
private fun RowScope.PageLinkBlock(pageTitle: String?, targetPageId: String?) {
    Row(
        Modifier
            .weight(1f)
            .background(ZeliumYellow.copy(alpha = 0.1f), RoundedCornerShape(8.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text("🔗", fontSize = 16.sp)
        Spacer(Modifier.width(8.dp))
        Text(pageTitle ?: "Linked page", style = ExtendedTypography.BlockText.copy(color = ZeliumBlue))
    }
}

@Composable
private fun RowScope.TableBlock(rows: Int, cols: Int) {
    Column(Modifier.weight(1f)) {
        Row(
            Modifier.fillMaxWidth().background(ZeliumLightGray, RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp)).padding(8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text("${rows} × ${cols} Table", style = ZeliumTypography.labelSmall.copy(color = ZeliumBlack))
            Icon(Icons.Filled.TableChart, contentDescription = null, tint = ZeliumMidGray, modifier = Modifier.size(16.dp))
        }
        Box(
            Modifier.fillMaxWidth().height(60.dp).border(1.dp, ZeliumLightGray).padding(8.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text("Table placeholder", style = ZeliumTypography.bodySmall.copy(color = ZeliumMidGray))
        }
    }
}

@Composable
private fun RowScope.ChartBlock(chartType: String) {
    Box(
        Modifier
            .weight(1f)
            .height(80.dp)
            .background(ZeliumLightGray, RoundedCornerShape(8.dp))
            .padding(12.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            when (chartType) { "bar" -> "📊 Bar Chart"; "pie" -> "🥧 Pie Chart"; "line" -> "📈 Line Chart"; else -> "📊 Chart" },
            style = ZeliumTypography.titleMedium.copy(color = ZeliumBlack),
        )
    }
}

@Composable
private fun RowScope.DiagramBlock(diagramType: String, mermaidSyntax: String) {
    Box(
        Modifier
            .weight(1f)
            .background(ZeliumLightGray, RoundedCornerShape(8.dp))
            .padding(12.dp),
    ) {
        Column {
            Text(diagramType.replaceFirstChar { it.uppercase() } + " Diagram", style = ZeliumTypography.titleSmall.copy(color = ZeliumBlack))
            Spacer(Modifier.height(4.dp))
            Text(
                mermaidSyntax.ifEmpty { "// Mermaid diagram syntax" },
                style = TextStyle(fontFamily = FontFamily.Monospace, fontSize = 11.sp, color = ZeliumMidGray),
                maxLines = 3,
            )
        }
    }
}

@Composable
private fun RowScope.DrawingBlock() {
    Box(
        Modifier
            .weight(1f)
            .height(80.dp)
            .background(ZeliumLightGray, RoundedCornerShape(8.dp)),
        contentAlignment = Alignment.Center,
    ) {
        Text("✏️ Drawing canvas", style = ZeliumTypography.titleSmall.copy(color = ZeliumMidGray))
    }
}

@Composable
private fun RowScope.VoiceNoteBlock() {
    Row(
        Modifier
            .weight(1f)
            .background(ZeliumLightGray, RoundedCornerShape(8.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text("🎤", fontSize = 20.sp)
        Spacer(Modifier.width(8.dp))
        Text("Voice note", style = ExtendedTypography.BlockText.copy(color = ZeliumBlack))
    }
}

@Composable
private fun RowScope.RelationBlock() {
    Box(
        Modifier
            .weight(1f)
            .background(ZeliumLightGray, RoundedCornerShape(8.dp))
            .padding(12.dp),
    ) {
        Text("🔗 Database relation", style = ZeliumTypography.titleSmall.copy(color = ZeliumMidGray))
    }
}

@Composable
private fun RowScope.AiSuggestionBlock() {
    Box(
        Modifier
            .weight(1f)
            .background(ZeliumPurple.copy(alpha = 0.1f), RoundedCornerShape(8.dp))
            .padding(12.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("✨", fontSize = 16.sp)
            Spacer(Modifier.width(8.dp))
            Text("AI Suggestion", style = ExtendedTypography.BlockText.copy(color = ZeliumPurple))
        }
    }
}

@Composable
private fun RowScope.HandwritingBlock() {
    Box(
        Modifier
            .weight(1f)
            .height(80.dp)
            .background(ZeliumLightGray, RoundedCornerShape(8.dp)),
        contentAlignment = Alignment.Center,
    ) {
        Text("✍️ Handwriting canvas", style = ZeliumTypography.titleSmall.copy(color = ZeliumMidGray))
    }
}

@Composable
private fun RowScope.VoiceBlock() {
    Row(
        Modifier
            .weight(1f)
            .background(ZeliumLightGray, RoundedCornerShape(8.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text("🎙️ Voice transcription placeholder", style = ExtendedTypography.BlockText.copy(color = ZeliumBlack))
    }
}

@Composable
private fun RowScope.PdfBlock() {
    Row(
        Modifier
            .weight(1f)
            .background(ZeliumLightGray, RoundedCornerShape(8.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text("📄 PDF Document placeholder", style = ExtendedTypography.BlockText.copy(color = ZeliumBlack))
    }
}

@Composable
private fun BlockPickerDialog(
    onDismiss: () -> Unit,
    onBlockSelected: (BlockType) -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Block", style = ZeliumTypography.titleLarge.copy(color = ZeliumBlack)) },
        text = {
            Column {
                availableBlockTypes.chunked(2).forEach { row ->
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        row.forEach { (type, label) ->
                            Button(
                                onClick = { onBlockSelected(type) },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = ZeliumLightGray),
                                shape = RoundedCornerShape(8.dp),
                            ) {
                                Text(label, style = ZeliumTypography.labelSmall.copy(color = ZeliumBlack))
                            }
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                }
            }
        },
        confirmButton = {},
    )
}
