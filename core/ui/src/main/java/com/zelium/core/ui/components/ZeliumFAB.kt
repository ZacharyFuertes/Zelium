package com.zelium.core.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.zelium.core.theme.ZeliumBlack
import com.zelium.core.theme.ZeliumLightGray
import com.zelium.core.theme.ZeliumTypography
import com.zelium.core.theme.ZeliumWhite
import com.zelium.core.theme.ZeliumYellow

/**
 * Zelium Floating Action Button (FAB)
 * 
 * Features:
 * - ZELIUM yellow (#FFD000) primary color
 * - Pulse animation behind button
 * - Optional label/tooltip
 * - Smooth click interactions
 * - Black icon color for maximum contrast
 * 
 * @param onClick Click callback
 * @param modifier The modifier
 * @param icon The icon to display
 * @param contentDescription Icon description for accessibility
 * @param backgroundColor FAB background color
 * @param iconColor FAB icon color
 * @param size FAB size
 * @param enablePulse Whether to show pulse animation
 * @param label Optional label text
 */
@Composable
fun ZeliumFAB(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector = Icons.Filled.Add,
    contentDescription: String = "Add",
    backgroundColor: Color = ZeliumYellow,
    iconColor: Color = ZeliumBlack,
    size: Dp = 56.dp,
    enablePulse: Boolean = true,
    label: String? = null,
) {
    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        // Pulse animation background
        if (enablePulse) {
            repeat(3) { pulseIndex ->
                val pulseScale = remember { Animatable(1f) }
                
                LaunchedEffect(Unit) {
                    pulseScale.animateTo(
                        targetValue = 1.8f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(
                                durationMillis = 1000 + (pulseIndex * 200),
                                easing = LinearEasing
                            ),
                            repeatMode = RepeatMode.Restart
                        )
                    )
                }
                
                Box(
                    modifier = Modifier
                        .size(size)
                        .align(Alignment.Center)
                        .graphicsLayer {
                            scaleX = pulseScale.value
                            scaleY = pulseScale.value
                            alpha = (1 - (pulseScale.value - 1) / 0.8f).coerceIn(0f, 1f)
                        }
                        .background(
                            color = backgroundColor.copy(alpha = 0.3f),
                            shape = CircleShape
                        )
                        .zIndex(-1f)
                )
            }
        }
        
        // Main FAB button
        FloatingActionButton(
            onClick = onClick,
            modifier = Modifier.size(size),
            containerColor = backgroundColor,
            contentColor = iconColor,
            shape = CircleShape,
            interactionSource = remember { MutableInteractionSource() }
        ) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = iconColor,
                modifier = Modifier.size(size / 2)
            )
        }
        
        // Label tooltip
        if (label != null) {
            Text(
                text = label,
                style = ZeliumTypography.labelSmall.copy(color = ZeliumBlack),
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .background(
                        color = ZeliumWhite,
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(4.dp)
                    )
                    .padding(4.dp)
            )
        }
    }
}

/**
 * Extended FAB with icon + text
 */
@Composable
fun ZeliumExtendedFAB(
    onClick: () -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    icon: ImageVector = Icons.Filled.Add,
    backgroundColor: Color = ZeliumYellow,
    iconColor: Color = ZeliumBlack,
    textColor: Color = ZeliumBlack,
) {
    androidx.compose.material3.ExtendedFloatingActionButton(
        onClick = onClick,
        modifier = modifier,
        icon = {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = iconColor,
                modifier = Modifier.size(24.dp)
            )
        },
        text = {
            Text(
                text = label,
                style = ZeliumTypography.labelLarge.copy(color = textColor)
            )
        },
        containerColor = backgroundColor,
        contentColor = iconColor,
        shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp)
    )
}

/**
 * Mini FAB - smaller variant
 */
@Composable
fun ZeliumMiniFAB(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector = Icons.Filled.Add,
    contentDescription: String = "Add",
    backgroundColor: Color = ZeliumYellow,
    iconColor: Color = ZeliumBlack,
) {
    FloatingActionButton(
        onClick = onClick,
        modifier = modifier.size(40.dp),
        containerColor = backgroundColor,
        contentColor = iconColor,
        shape = CircleShape
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = iconColor,
            modifier = Modifier.size(20.dp)
        )
    }
}
