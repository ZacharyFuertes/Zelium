package com.zelium.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.zelium.core.theme.ZeliumBlack
import com.zelium.core.theme.ZeliumLightGray
import com.zelium.core.theme.ZeliumMidGray
import com.zelium.core.theme.ZeliumTypography
import com.zelium.core.theme.ZeliumWhite

/**
 * Avatar stack component - displays overlapping user avatars
 * 
 * Features:
 * - Circular avatars with white borders
 * - Negative offset for overlap effect
 * - Shows +N indicator for excess avatars
 * - Handles grayscale images
 * 
 * @param avatarUrls List of avatar image URLs
 * @param size Avatar size (default 32dp)
 * @param overlapFraction How much avatars overlap (0-1, default 0.3)
 * @param maxVisible Maximum avatars to display before +N
 * @param backgroundColor Background for +N indicator
 * @param borderColor Border color around each avatar
 */
@Composable
fun AvatarStack(
    modifier: Modifier = Modifier,
    avatarUrls: List<String>,
    size: Dp = 32.dp,
    overlapFraction: Float = 0.3f,
    maxVisible: Int = 3,
    backgroundColor: Color = ZeliumLightGray,
    borderColor: Color = ZeliumWhite,
) {
    if (avatarUrls.isEmpty()) return
    
    val visibleAvatars = avatarUrls.take(maxVisible)
    val remainingCount = (avatarUrls.size - maxVisible).coerceAtLeast(0)
    
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        visibleAvatars.forEachIndexed { index, avatarUrl ->
            val offsetX = -size.value * overlapFraction * index
            Box(
                modifier = Modifier
                    .size(size)
                    .offset(x = offsetX.dp)
                    .border(
                        width = 2.dp,
                        color = borderColor,
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = avatarUrl,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(size)
                        .background(
                            color = backgroundColor,
                            shape = CircleShape
                        )
                )
            }
        }
        
        // +N indicator for excess avatars
        if (remainingCount > 0) {
            Box(
                modifier = Modifier
                    .size(size)
                    .offset(x = (-size.value * overlapFraction * visibleAvatars.size).dp)
                    .background(
                        color = ZeliumBlack,
                        shape = CircleShape
                    )
                    .border(
                        width = 2.dp,
                        color = borderColor,
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "+$remainingCount",
                    style = ZeliumTypography.labelSmall.copy(color = ZeliumWhite),
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }
}
