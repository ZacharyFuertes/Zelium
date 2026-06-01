package com.zelium.core.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.zelium.core.theme.ZeliumBlack
import com.zelium.core.theme.ZeliumLightGray
import com.zelium.core.theme.ZeliumTypography
import com.zelium.core.theme.ZeliumWhite
import com.zelium.core.theme.ZeliumYellow

/**
 * Zelium Bottom Navigation - Signature rounded pill-style navigation
 * 
 * Features:
 * - Full-width rounded container (pill shape)
 * - Spring animation on selection
 * - Icon + label display
 * - ZELIUM yellow active state
 * - Brand-aligned styling
 * 
 * @param items Navigation items (icon, label, route/id)
 * @param selectedIndex Currently selected tab index
 * @param onSelectionChange Callback when tab is selected
 * @param modifier The modifier
 * @param activeColor Color when selected
 * @param inactiveColor Color when not selected
 */
@Composable
fun ZeliumBottomNav(
    items: List<BottomNavItem>,
    selectedIndex: Int,
    onSelectionChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    activeColor: Color = ZeliumYellow,
    inactiveColor: Color = ZeliumBlack,
    backgroundColor: Color = ZeliumWhite,
) {
    Box(
        modifier = modifier
            .height(72.dp)
            .background(
                color = backgroundColor,
                shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
            )
            .padding(bottom = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .selectableGroup()
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEachIndexed { index, item ->
                BottomNavPill(
                    icon = item.icon,
                    label = item.label,
                    isSelected = index == selectedIndex,
                    activeColor = activeColor,
                    inactiveColor = inactiveColor,
                    onClick = { onSelectionChange(index) },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

/**
 * Individual bottom nav item/pill
 */
@Composable
fun BottomNavPill(
    icon: ImageVector,
    label: String,
    isSelected: Boolean,
    activeColor: Color = ZeliumYellow,
    inactiveColor: Color = ZeliumBlack,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val backgroundColor = animateColorAsState(
        targetValue = if (isSelected) activeColor else Color.Transparent,
        animationSpec = spring(),
        label = "bottomNavPillBg"
    )
    
    val textColor = animateColorAsState(
        targetValue = if (isSelected) ZeliumBlack else inactiveColor,
        animationSpec = spring(),
        label = "bottomNavPillText"
    )
    
    Box(
        modifier = modifier
            .height(56.dp)
            .background(
                color = backgroundColor.value,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(vertical = 8.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = textColor.value,
                modifier = Modifier.size(24.dp)
            )
            Text(
                text = label,
                style = ZeliumTypography.labelSmall.copy(color = textColor.value)
            )
        }
    }
}

/**
 * Data class for bottom nav items
 */
data class BottomNavItem(
    val icon: ImageVector,
    val label: String,
    val route: String? = null
)
