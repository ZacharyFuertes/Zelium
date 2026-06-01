package com.zelium.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.zelium.core.theme.ZeliumBlack
import com.zelium.core.theme.ZeliumLightGray
import com.zelium.core.theme.ZeliumMidGray
import com.zelium.core.theme.ZeliumTypography
import com.zelium.core.theme.ZeliumWhite

/**
 * Note card component for displaying page/note previews
 * 
 * Features:
 * - Optional cover image
 * - Emoji icon + title
 * - Preview text snippet
 * - Edit timestamp
 * - Favorite button
 * - Tap to open note
 * 
 * @param title Note title
 * @param emoji Note emoji/icon
 * @param preview Preview text (first paragraph)
 * @param lastEdited "Last edited" timestamp text
 * @param coverImageUri Optional cover image URL
 * @param isFavorite Whether note is favorited
 * @param onClick Callback when card is clicked
 * @param onFavoriteClick Callback for favorite button
 * @param modifier The modifier
 */
@Composable
fun ZeliumNoteCard(
    title: String,
    emoji: String = "📄",
    preview: String = "",
    lastEdited: String = "",
    coverImageUri: String? = null,
    isFavorite: Boolean = false,
    onClick: () -> Unit = {},
    onFavoriteClick: ((Boolean) -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    ZeliumCard(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        backgroundColor = ZeliumWhite,
        onClick = onClick,
        content = {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                // Cover image (if present)
                if (!coverImageUri.isNullOrEmpty()) {
                    AsyncImage(
                        model = coverImageUri,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .background(color = ZeliumLightGray, shape = RoundedCornerShape(8.dp))
                            .padding(bottom = 12.dp)
                    )
                }
                
                // Header with emoji, title, and favorite button
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Emoji
                    Text(
                        text = emoji,
                        style = ZeliumTypography.headlineSmall,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    
                    // Title
                    Text(
                        text = title,
                        style = ZeliumTypography.titleLarge.copy(color = ZeliumBlack),
                        modifier = Modifier.weight(1f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    
                    // Favorite button
                    if (onFavoriteClick != null) {
                        IconButton(
                            onClick = { onFavoriteClick(!isFavorite) },
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                imageVector = if (isFavorite) {
                                    Icons.Filled.Favorite
                                } else {
                                    Icons.Filled.FavoriteBorder
                                },
                                contentDescription = "Favorite",
                                tint = if (isFavorite) {
                                    com.zelium.core.theme.ZeliumRed
                                } else {
                                    ZeliumMidGray
                                },
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
                
                // Preview text
                if (preview.isNotEmpty()) {
                    Text(
                        text = preview,
                        style = ZeliumTypography.bodyMedium.copy(color = ZeliumMidGray),
                        modifier = Modifier.padding(bottom = 8.dp),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                
                // Last edited time
                if (lastEdited.isNotEmpty()) {
                    Text(
                        text = lastEdited,
                        style = ZeliumTypography.labelSmall.copy(color = ZeliumMidGray)
                    )
                }
            }
        }
    )
}

/**
 * Compact note card variant (smaller, grid-friendly)
 */
@Composable
fun ZeliumNoteCardCompact(
    title: String,
    emoji: String = "📄",
    coverImageUri: String? = null,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    ZeliumCard(
        modifier = modifier
            .clickable(onClick = onClick),
        backgroundColor = ZeliumWhite,
        onClick = onClick,
        content = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Cover image
                if (!coverImageUri.isNullOrEmpty()) {
                    AsyncImage(
                        model = coverImageUri,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp)
                            .background(color = ZeliumLightGray, shape = RoundedCornerShape(8.dp))
                            .padding(bottom = 8.dp)
                    )
                }
                
                // Emoji + title
                Text(
                    text = emoji,
                    style = ZeliumTypography.displayLarge.copy(
                        fontSize = 32.sp
                    ),
                    modifier = Modifier.padding(vertical = 4.dp)
                )
                
                Text(
                    text = title,
                    style = ZeliumTypography.titleSmall.copy(color = ZeliumBlack),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
        }
    )
}
