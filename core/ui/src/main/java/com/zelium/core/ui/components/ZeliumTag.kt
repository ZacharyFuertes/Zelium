package com.zelium.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.zelium.core.theme.ZeliumBlack
import com.zelium.core.theme.ZeliumGreen
import com.zelium.core.theme.ZeliumLightGray
import com.zelium.core.theme.ZeliumOrange
import com.zelium.core.theme.ZeliumPurple
import com.zelium.core.theme.ZeliumRed
import com.zelium.core.theme.ZeliumTypography
import com.zelium.core.theme.ZeliumWhite
import com.zelium.core.theme.ZeliumYellow

/**
 * Tag/badge component for categorization and status
 * 
 * Features:
 * - Rounded pill shape
 * - Multiple preset colors
 * - Optional close button for removal
 * - Flexible sizing
 * 
 * @param text Tag text content
 * @param modifier The modifier
 * @param backgroundColor Tag background color
 * @param textColor Tag text color
 * @param type Predefined tag type (info, success, warning, error, neutral)
 * @param onClose Optional callback for close button
 * @param size Compact or normal sizing
 */
@Composable
fun ZeliumTag(
    text: String,
    modifier: Modifier = Modifier,
    backgroundColor: Color? = null,
    textColor: Color? = null,
    type: TagType = TagType.NEUTRAL,
    onClose: (() -> Unit)? = null,
    size: TagSize = TagSize.NORMAL,
) {
    val (bgColor, fgColor) = when {
        backgroundColor != null && textColor != null -> {
            backgroundColor to textColor
        }
        else -> {
            when (type) {
                TagType.INFO -> ZeliumBlack to ZeliumWhite
                TagType.SUCCESS -> ZeliumGreen to ZeliumWhite
                TagType.WARNING -> ZeliumOrange to ZeliumWhite
                TagType.ERROR -> ZeliumRed to ZeliumWhite
                TagType.NEUTRAL -> ZeliumLightGray to ZeliumBlack
                TagType.ACCENT -> ZeliumYellow to ZeliumBlack
            }
        }
    }
    
    val (horizontalPadding, verticalPadding, textStyle) = when (size) {
        TagSize.COMPACT -> Triple(8.dp, 4.dp, ZeliumTypography.labelSmall)
        TagSize.NORMAL -> Triple(12.dp, 6.dp, ZeliumTypography.labelMedium)
    }
    
    Row(
        modifier = modifier
            .background(
                color = bgColor,
                shape = RoundedCornerShape(999.dp)
            )
            .padding(horizontal = horizontalPadding, vertical = verticalPadding),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = text,
            style = textStyle.copy(color = fgColor)
        )
        
        if (onClose != null) {
            Icon(
                imageVector = Icons.Filled.Close,
                contentDescription = "Remove tag",
                tint = fgColor,
                modifier = Modifier
                    .size(16.dp)
                    .clickable(onClick = onClose)
            )
        }
    }
}

/**
 * Tag type variants
 */
enum class TagType {
    INFO,
    SUCCESS,
    WARNING,
    ERROR,
    NEUTRAL,
    ACCENT,
}

/**
 * Tag size variants
 */
enum class TagSize {
    COMPACT,
    NORMAL,
}

/**
 * Horizontal scrollable tag list
 */
@Composable
fun ZeliumTagRow(
    tags: List<String>,
    modifier: Modifier = Modifier,
    onTagRemove: ((String) -> Unit)? = null,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        tags.forEach { tag ->
            ZeliumTag(
                text = tag,
                onClose = if (onTagRemove != null) {
                    { onTagRemove(tag) }
                } else null
            )
        }
    }
}
