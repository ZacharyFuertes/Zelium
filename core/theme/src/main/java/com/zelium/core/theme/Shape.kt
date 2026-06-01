package com.zelium.core.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val ZeliumShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(24.dp),
)

// Additional shape definitions for specific components
object ComponentShapes {
    val blockCorner = RoundedCornerShape(8.dp)
    val buttonCorner = RoundedCornerShape(12.dp)
    val cardCorner = RoundedCornerShape(12.dp)
    val dialogCorner = RoundedCornerShape(16.dp)
    val inputFieldCorner = RoundedCornerShape(8.dp)
}
