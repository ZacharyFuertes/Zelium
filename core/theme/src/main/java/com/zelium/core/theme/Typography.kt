package com.zelium.core.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * ZELIUM Typography System
 * 
 * Font families fallback to system defaults:
 * - Barlow Condensed: SansSerif / Default
 * - DM Sans: SansSerif
 * - JetBrains Mono: Monospace
 */

// Font Families - Barlow Condensed (Display/Headings)
val BarlowCondensedFamily = FontFamily.Default

// Font Families - DM Sans (Body/UI Text)
val DMSansFamily = FontFamily.SansSerif

// Font Families - JetBrains Mono (Code)
val JetBrainsMonoFamily = FontFamily.Monospace

val ZeliumTypography = Typography(
    // ========================================================================
    // DISPLAY STYLES - Barlow Condensed Bold for maximum brand impact
    // ========================================================================
    displayLarge = TextStyle(
        fontFamily = BarlowCondensedFamily,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 57.sp,
        lineHeight = 64.sp,
        letterSpacing = (-0.25).sp,
        color = ZeliumBlack,
    ),
    displayMedium = TextStyle(
        fontFamily = BarlowCondensedFamily,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 45.sp,
        lineHeight = 52.sp,
        letterSpacing = 0.sp,
        color = ZeliumBlack,
    ),
    displaySmall = TextStyle(
        fontFamily = BarlowCondensedFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 36.sp,
        lineHeight = 44.sp,
        letterSpacing = 0.sp,
        color = ZeliumBlack,
    ),
    
    // ========================================================================
    // HEADLINE STYLES - Barlow Condensed Bold for page/section headings
    // ========================================================================
    headlineLarge = TextStyle(
        fontFamily = BarlowCondensedFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        lineHeight = 40.sp,
        letterSpacing = 0.sp,
        color = ZeliumBlack,
    ),
    headlineMedium = TextStyle(
        fontFamily = BarlowCondensedFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        lineHeight = 36.sp,
        letterSpacing = 0.sp,
        color = ZeliumBlack,
    ),
    headlineSmall = TextStyle(
        fontFamily = BarlowCondensedFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        lineHeight = 32.sp,
        letterSpacing = 0.sp,
        color = ZeliumBlack,
    ),
    
    // ========================================================================
    // TITLE STYLES - Barlow Condensed for UI elements & component titles
    // ========================================================================
    titleLarge = TextStyle(
        fontFamily = BarlowCondensedFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp,
        color = ZeliumBlack,
    ),
    titleMedium = TextStyle(
        fontFamily = DMSansFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.15.sp,
        color = ZeliumBlack,
    ),
    titleSmall = TextStyle(
        fontFamily = DMSansFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp,
        color = ZeliumBlack,
    ),
    
    // ========================================================================
    // BODY STYLES - DM Sans for excellent readability
    // ========================================================================
    bodyLarge = TextStyle(
        fontFamily = DMSansFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp,
        color = ZeliumBlack,
    ),
    bodyMedium = TextStyle(
        fontFamily = DMSansFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.25.sp,
        color = ZeliumBlack,
    ),
    bodySmall = TextStyle(
        fontFamily = DMSansFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.4.sp,
        color = ZeliumMidGray,
    ),
    
    // ========================================================================
    // LABEL STYLES - DM Sans for UI labels & tags
    // ========================================================================
    labelLarge = TextStyle(
        fontFamily = DMSansFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp,
        color = ZeliumBlack,
    ),
    labelMedium = TextStyle(
        fontFamily = DMSansFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp,
        color = ZeliumBlack,
    ),
    labelSmall = TextStyle(
        fontFamily = DMSansFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp,
        color = ZeliumMidGray,
    ),
)

/**
 * Extended typography for specific use cases (code blocks, etc.)
 * Complements the Material 3 typography system
 */
object ExtendedTypography {
    // Code block styling with monospace font
    val CodeBlock = TextStyle(
        fontFamily = JetBrainsMonoFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.sp,
        color = ZeliumBlack,
    )
    
    // Block-level headings for editor
    val BlockHeading1 = ZeliumTypography.headlineLarge
    val BlockHeading2 = ZeliumTypography.headlineMedium
    val BlockHeading3 = ZeliumTypography.headlineSmall
    
    // Standard block text in editor
    val BlockText = ZeliumTypography.bodyLarge
    
    // Tag labeling
    val TagLabel = ZeliumTypography.labelSmall
    
    // Monospace for inline code snippets
    val InlineCode = TextStyle(
        fontFamily = JetBrainsMonoFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.sp,
        color = ZeliumOrange,
        background = ZeliumLightGray,
    )
}
