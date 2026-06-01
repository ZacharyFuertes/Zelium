package com.zelium.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.zelium.core.theme.ZeliumBlack
import com.zelium.core.theme.ZeliumLightGray
import com.zelium.core.theme.ZeliumWhite
import com.zelium.core.theme.ZeliumYellow

/**
 * Base Zelium card component with optional left border accent
 * 
 * Features:
 * - Rounded corners (12dp default)
 * - Optional colored left border for visual hierarchy
 * - Shadows for depth
 * - Flexible content slot
 * 
 * @param modifier Modifier for the card
 * @param borderColor Optional left border color (null = no border)
 * @param borderWidth Width of left border (default 4dp)
 * @param backgroundColor Card background color
 * @param onClick Optional click callback
 * @param content The card content
 */
@Composable
fun ZeliumCard(
    modifier: Modifier = Modifier,
    borderColor: Color? = null,
    borderWidth: Dp = 4.dp,
    backgroundColor: Color = ZeliumWhite,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit,
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .then(
                if (onClick != null) {
                    Modifier.clickable(onClick = onClick)
                } else {
                    Modifier
                }
            ),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
    ) {
        if (borderColor != null) {
            Row(modifier = Modifier.fillMaxWidth()) {
                // Left border accent
                Box(
                    modifier = Modifier
                        .background(borderColor)
                        .fillMaxWidth(borderWidth / (borderWidth + 200.dp))
                        .padding(end = borderWidth)
                )
                
                // Content wrapper
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    content()
                }
            }
        } else {
            // No border - just content
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                content()
            }
        }
    }
}

/**
 * Hero action card (primary CTA)
 * Used for prominent actions like "Create Note" on home screen
 */
@Composable
fun ZeliumActionCard(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String = "",
    backgroundColor: Color = ZeliumYellow,
    textColor: Color = ZeliumBlack,
    onClick: () -> Unit = {},
) {
    ZeliumCard(
        modifier = modifier.clickable(onClick = onClick),
        backgroundColor = backgroundColor,
        content = {
            Column {
                androidx.compose.material3.Text(
                    text = title,
                    style = com.zelium.core.theme.ExtendedTypography.BlockHeading2.copy(color = textColor),
                )
                if (subtitle.isNotEmpty()) {
                    androidx.compose.material3.Text(
                        text = subtitle,
                        style = com.zelium.core.theme.ZeliumTypography.bodySmall.copy(color = textColor),
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
        }
    )
}
