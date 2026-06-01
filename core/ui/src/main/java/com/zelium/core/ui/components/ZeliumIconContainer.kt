package com.zelium.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.zelium.core.theme.ZeliumBlack
import com.zelium.core.theme.ZeliumLightGray
import com.zelium.core.theme.ZeliumMidGray
import com.zelium.core.theme.ZeliumTypography
import com.zelium.core.theme.ZeliumWhite
import com.zelium.core.theme.ZeliumYellow

/**
 * Icon container with colored background tint
 * 
 * Features:
 * - Circular or rounded square container
 * - Icon with color tinting
 * - Optional label below
 * - Flexible sizing
 * 
 * @param modifier The modifier
 * @param icon The icon to display
 * @param backgroundColor Background color (usually a tint)
 * @param iconColor Icon color
 * @param label Optional text label
 * @param size Container size (default 56dp)
 * @param cornerRadius Corner radius for shape
 * @param onClick Optional click handler
 */
@Composable
fun ZeliumIconContainer(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    backgroundColor: Color = ZeliumYellow,
    iconColor: Color = ZeliumBlack,
    label: String? = null,
    size: Dp = 56.dp,
    cornerRadius: Dp = 12.dp,
    onClick: (() -> Unit)? = null,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            modifier = Modifier
                .size(size)
                .background(
                    color = backgroundColor,
                    shape = RoundedCornerShape(cornerRadius)
                )
                .then(
                    if (onClick != null) {
                        Modifier.clickable(onClick = onClick)
                    } else {
                        Modifier
                    }
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = iconColor,
                modifier = Modifier.size(size / 2)
            )
        }
        
        if (label != null) {
            Text(
                text = label,
                style = ZeliumTypography.labelSmall,
                color = ZeliumBlack
            )
        }
    }
}

/**
 * Image-based icon container with rounded corners
 * 
 * @param imageUrl URL or URI to the image
 * @param backgroundColor Background if image fails to load
 * @param label Optional text label
 * @param size Container size
 * @param onClick Optional click handler
 */
@Composable
fun ZeliumImageIconContainer(
    modifier: Modifier = Modifier,
    imageUrl: String,
    backgroundColor: Color = ZeliumLightGray,
    label: String? = null,
    size: Dp = 56.dp,
    onClick: (() -> Unit)? = null,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            modifier = Modifier
                .size(size)
                .background(
                    color = backgroundColor,
                    shape = RoundedCornerShape(12.dp)
                )
                .then(
                    if (onClick != null) {
                        Modifier.clickable(onClick = onClick)
                    } else {
                        Modifier
                    }
                )
        ) {
            AsyncImage(
                model = imageUrl,
                contentDescription = label,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(size)
            )
        }
        
        if (label != null) {
            Text(
                text = label,
                style = ZeliumTypography.labelSmall,
                color = ZeliumBlack
            )
        }
    }
}
