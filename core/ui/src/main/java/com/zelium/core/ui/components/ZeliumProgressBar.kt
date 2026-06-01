package com.zelium.core.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.zelium.core.theme.ZeliumBlack
import com.zelium.core.theme.ZeliumLightGray
import com.zelium.core.theme.ZeliumTypography
import com.zelium.core.theme.ZeliumWhite
import com.zelium.core.theme.ZeliumYellow

/**
 * Animated progress bar with ZELIUM brand styling
 * 
 * Features:
 * - Yellow fill (ZeliumYellow primary color)
 * - Smooth animation on progress change
 * - Optional label/percentage display
 * - Rounded corners
 * 
 * @param progress Progress value (0.0 to 1.0)
 * @param modifier The modifier
 * @param height Bar height
 * @param backgroundColor Background color (unfilled area)
 * @param progressColor Filled progress color
 * @param label Optional text label above bar
 * @param percentageDisplay Whether to show percentage
 * @param animationDuration Animation duration in milliseconds
 */
@Composable
fun ZeliumProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    height: Dp = 8.dp,
    backgroundColor: Color = ZeliumLightGray,
    progressColor: Color = ZeliumYellow,
    label: String? = null,
    percentageDisplay: Boolean = true,
    animationDuration: Int = 500,
) {
    val animatedProgress = remember { Animatable(0f) }
    
    LaunchedEffect(progress) {
        animatedProgress.animateTo(
            targetValue = progress.coerceIn(0f, 1f),
            animationSpec = tween(animationDuration)
        )
    }
    
    Column(modifier = modifier.fillMaxWidth()) {
        if (label != null || percentageDisplay) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                if (label != null) {
                    Text(
                        text = label,
                        style = ZeliumTypography.labelMedium.copy(color = ZeliumBlack)
                    )
                }
                
                if (percentageDisplay) {
                    Text(
                        text = "${(animatedProgress.value * 100).toInt()}%",
                        style = ZeliumTypography.labelMedium.copy(color = ZeliumBlack)
                    )
                }
            }
        }
        
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(height)
                .background(
                    color = backgroundColor,
                    shape = RoundedCornerShape(999.dp)
                )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(animatedProgress.value)
                    .height(height)
                    .background(
                        color = progressColor,
                        shape = RoundedCornerShape(999.dp)
                    )
            )
        }
    }
}

/**
 * Circular progress indicator
 * Used for indeterminate or determinate circular progress
 */
@Composable
fun ZeliumCircularProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
    trackColor: Color = ZeliumLightGray,
    progressColor: Color = ZeliumYellow,
    strokeWidth: Dp = 4.dp,
) {
    Box(
        modifier = modifier.then(Modifier.size(size)),
        contentAlignment = Alignment.Center
    ) {
        androidx.compose.material3.CircularProgressIndicator(
            progress = progress.coerceIn(0f, 1f),
            modifier = Modifier.size(size),
            color = progressColor,
            trackColor = trackColor,
            strokeWidth = strokeWidth
        )
    }
}

/**
 * Multi-segment progress bar (for step completion, e.g., 3/5 steps)
 */
@Composable
fun ZeliumSegmentedProgressBar(
    current: Int,
    total: Int,
    modifier: Modifier = Modifier,
    backgroundColor: Color = ZeliumLightGray,
    progressColor: Color = ZeliumYellow,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(6.dp),
        horizontalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        repeat(total) { index ->
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(6.dp)
                    .background(
                        color = if (index < current) progressColor else backgroundColor,
                        shape = RoundedCornerShape(999.dp)
                    )
            )
        }
    }
}
