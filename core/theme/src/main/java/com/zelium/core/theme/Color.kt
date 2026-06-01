package com.zelium.core.theme

import androidx.compose.ui.graphics.Color

// ============================================================================
// ZELIUM BRAND COLORS (Hex values from brand specification)
// ============================================================================

// Primary Colors - ZELIUM Yellow
val ZeliumYellow = Color(0xFFFFD000)      // Primary action color
val ZeliumYellowLight = Color(0xFFFFE66D)
val ZeliumYellowDark = Color(0xFFCCA300)

// Neutral - Deep Black
val ZeliumBlack = Color(0xFF1A1A1A)       // Primary dark surface
val ZeliumDarkGray = Color(0xFF2C2C2C)
val ZeliumMidGray = Color(0xFF888888)
val ZeliumLightGray = Color(0xFFF5F5F5)
val ZeliumWhite = Color(0xFFFFFFFF)

// Secondary - Orange (Secondary CTA)
val ZeliumOrange = Color(0xFFFF8C00)
val ZeliumOrangeLight = Color(0xFFFFAD33)
val ZeliumOrangeDark = Color(0xFFCC6F00)

// Status Colors
val ZeliumGreen = Color(0xFF00C48C)        // Success / Active
val ZeliumGreenLight = Color(0xFF33D4A8)
val ZeliumGreenDark = Color(0xFF009966)

val ZeliumRed = Color(0xFFFF4757)          // Error / High Priority
val ZeliumRedLight = Color(0xFFFF6E7A)
val ZeliumRedDark = Color(0xFFCC3844)

// Accent Colors
val ZeliumBlue = Color(0xFF378ADD)
val ZeliumBlueLigth = Color(0xFF5FA0E3)
val ZeliumBlueDark = Color(0xFF2A66B0)

val ZeliumPurple = Color(0xFF7C5CFC)
val ZeliumPurpleLight = Color(0xFF9D7FFF)
val ZeliumPurpleDark = Color(0xFF6244C6)

// ============================================================================
// MATERIAL 3 COLOR SCHEME MAPPINGS
// ============================================================================

// Light Theme Colors
val LightPrimary = ZeliumYellow
val LightOnPrimary = ZeliumBlack
val LightPrimaryContainer = ZeliumYellowLight
val LightOnPrimaryContainer = ZeliumBlack

val LightSecondary = ZeliumOrange
val LightOnSecondary = ZeliumWhite
val LightSecondaryContainer = ZeliumOrangeLight
val LightOnSecondaryContainer = ZeliumBlack

val LightTertiary = ZeliumBlue
val LightOnTertiary = ZeliumWhite
val LightTertiaryContainer = ZeliumBlueLigth
val LightOnTertiaryContainer = ZeliumBlack

val LightError = ZeliumRed
val LightOnError = ZeliumWhite
val LightErrorContainer = ZeliumRedLight
val LightOnErrorContainer = ZeliumBlack

val LightBackground = Color(0xFFFAFAFA)
val LightOnBackground = ZeliumBlack
val LightSurface = ZeliumWhite
val LightOnSurface = ZeliumBlack
val LightSurfaceVariant = ZeliumLightGray
val LightOnSurfaceVariant = ZeliumMidGray
val LightOutline = ZeliumMidGray

// Dark Theme Colors
val DarkPrimary = ZeliumYellow
val DarkOnPrimary = ZeliumBlack
val DarkPrimaryContainer = ZeliumYellowDark
val DarkOnPrimaryContainer = ZeliumYellowLight

val DarkSecondary = ZeliumOrangeLight
val DarkOnSecondary = ZeliumBlack
val DarkSecondaryContainer = ZeliumOrangeDark
val DarkOnSecondaryContainer = ZeliumOrangeLight

val DarkTertiary = ZeliumBlueLigth
val DarkOnTertiary = ZeliumBlack
val DarkTertiaryContainer = ZeliumBlueDark
val DarkOnTertiaryContainer = ZeliumBlueLigth

val DarkError = ZeliumRed
val DarkOnError = ZeliumBlack
val DarkErrorContainer = ZeliumRedDark
val DarkOnErrorContainer = ZeliumRedLight

val DarkBackground = ZeliumBlack
val DarkOnBackground = ZeliumWhite
val DarkSurface = ZeliumDarkGray
val DarkOnSurface = ZeliumWhite
val DarkSurfaceVariant = Color(0xFF3F3F3F)
val DarkOnSurfaceVariant = ZeliumLightGray
val DarkOutline = ZeliumMidGray

// ============================================================================
// FUNCTIONAL UI COLORS (Light Theme)
// ============================================================================

val SuccessGreen = ZeliumGreen
val WarningOrange = ZeliumOrange
val InfoBlue = ZeliumBlue
val NeutralGray = ZeliumMidGray

// Block Colors
val BlockBackgroundDefault = ZeliumWhite
val BlockBackgroundAlt = ZeliumLightGray
val BlockBorder = Color(0xFFE0E0E0)
val BlockHoverBackground = Color(0xFFF9F9F9)
val BlockFocusBorder = ZeliumYellow

// Callout Colors
val CalloutInfo = Color(0xFFE3F2FD)
val CalloutSuccess = Color(0xFFC8E6C9)
val CalloutWarning = Color(0xFFFFF3E0)
val CalloutError = Color(0xFFFFEBEE)

// Tag Colors
val TagBackgroundYellow = Color(0xFFFFF4CC)
val TagBackgroundGreen = Color(0xFFCCF5E0)
val TagBackgroundBlue = Color(0xFFCCE8FF)
val TagBackgroundRed = Color(0xFFFFCCCC)

// Overlay Colors
val OverlayDark = Color(0xFF000000).copy(alpha = 0.6f)
val OverlayLight = Color(0xFFFFFFFF).copy(alpha = 0.8f)

// ============================================================================
// ADDITIONAL SEMANTIC COLORS
// ============================================================================

val DividerColor = Color(0xFFE0E0E0)
val DisabledColor = ZeliumLightGray
val DisabledTextColor = Color(0xFF999999)

// Drag & Drop
val DragHandleColor = ZeliumMidGray
val DropZoneHighlight = ZeliumYellow.copy(alpha = 0.2f)

// Cursor & Selection
val SelectionColor = ZeliumYellow.copy(alpha = 0.3f)
val CursorColor = ZeliumBlack
