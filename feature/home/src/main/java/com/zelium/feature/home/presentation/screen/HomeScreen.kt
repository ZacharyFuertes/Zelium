package com.zelium.feature.home.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.zelium.core.theme.ZeliumBlack
import com.zelium.core.theme.ZeliumGreen
import com.zelium.core.theme.ZeliumLightGray
import com.zelium.core.theme.ZeliumMidGray
import com.zelium.core.theme.ZeliumTypography
import com.zelium.core.theme.ZeliumWhite
import com.zelium.core.theme.ZeliumYellow
import com.zelium.core.ui.components.ZeliumActionCard
import com.zelium.core.ui.components.ZeliumNoteCard
import com.zelium.core.ui.components.ZeliumProgressBar
import com.zelium.feature.home.presentation.HomeIntent
import com.zelium.feature.home.presentation.HomeUiState
import com.zelium.feature.home.presentation.PageUiModel
import com.zelium.feature.home.presentation.HomeViewModel

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    onNavigate: (String) -> Unit = {},
    onThemeToggle: () -> Unit = {},
) {
    val uiState by viewModel.uiState.collectAsState()
    
    LaunchedEffect(Unit) {
        viewModel.processIntent(HomeIntent.ScreenInitialized)
    }
    
    Scaffold(
        modifier = Modifier.fillMaxSize(),
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(color = ZeliumWhite)
                .padding(paddingValues),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            // ================================================================
            // HEADER SECTION (Black background, white text)
            // ================================================================
            item {
                HomeHeader(
                    onSearchClick = { onNavigate("search") },
                    onNotificationsClick = { /* TODO: Show notifications */ }
                )
            }
            
            // ================================================================
            // USER GREETING & AVATAR
            // ================================================================
            item {
                UserGreetingSection(
                    userName = uiState.userName,
                    userAvatarUrl = uiState.userAvatarUrl,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
            
            // ================================================================
            // HERO ACTION CARDS
            // ================================================================
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    ZeliumActionCard(
                        title = "Create Note",
                        subtitle = "Start documenting",
                        backgroundColor = ZeliumYellow,
                        textColor = ZeliumBlack,
                        onClick = {
                            viewModel.processIntent(HomeIntent.OpenNewPageDialog)
                        },
                        modifier = Modifier.weight(1f)
                    )
                    
                    ZeliumActionCard(
                        title = "Create Task",
                        subtitle = "Add to your list",
                        backgroundColor = ZeliumBlack,
                        textColor = ZeliumWhite,
                        onClick = {
                            viewModel.processIntent(HomeIntent.OpenNewTaskDialog)
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            
            // ================================================================
            // PROFILE PROGRESS CARD
            // ================================================================
            item {
                ProfileProgressCard(
                    completionPercent = uiState.profileCompletionPercent,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                )
            }
            
            // ================================================================
            // QUICK ACTIONS GRID
            // ================================================================
            item {
                QuickActionsGrid(
                    onActionTapped = { actionId ->
                        viewModel.processIntent(HomeIntent.QuickActionTapped(actionId))
                    },
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)
                )
            }
            
            // ================================================================
            // RECENT NOTES SECTION
            // ================================================================
            if (uiState.recentPages.isNotEmpty()) {
                item {
                    SectionHeader("Recent Notes")
                }
                
                items(uiState.recentPages) { page ->
                    ZeliumNoteCard(
                        title = page.title,
                        emoji = page.emoji,
                        preview = page.preview,
                        lastEdited = formatTimeAgo(page.lastEdited),
                        coverImageUri = page.coverImageUri,
                        isFavorite = page.isFavorite,
                        onClick = {
                            viewModel.processIntent(HomeIntent.OpenPage(page.id))
                        },
                        onFavoriteClick = { isFav ->
                            viewModel.processIntent(HomeIntent.ToggleFavoritePage(page.id))
                        },
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
            }
            
            // ================================================================
            // EMPTY STATE
            // ================================================================
            if (uiState.recentPages.isEmpty() && !uiState.isLoading) {
                item {
                    EmptyState(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp)
                    )
                }
            }
        }
    }
}

// ============================================================================
// HELPER COMPOSABLES
// ============================================================================

@Composable
private fun HomeHeader(
    onSearchClick: () -> Unit,
    onNotificationsClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = ZeliumBlack)
            .padding(vertical = 16.dp, horizontal = 16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // ZELIUM wordmark
            Text(
                text = "ZELIUM",
                style = ZeliumTypography.headlineSmall.copy(
                    color = ZeliumYellow,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 20.sp
                )
            )
            
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Search button
                IconButton(
                    onClick = onSearchClick,
                    modifier = Modifier.size(40.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = "Search",
                        tint = ZeliumWhite,
                        modifier = Modifier.size(24.dp)
                    )
                }
                
                // Notifications button
                IconButton(
                    onClick = onNotificationsClick,
                    modifier = Modifier.size(40.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Notifications,
                        contentDescription = "Notifications",
                        tint = ZeliumWhite,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun UserGreetingSection(
    userName: String,
    userAvatarUrl: String?,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Avatar
            if (!userAvatarUrl.isNullOrEmpty()) {
                AsyncImage(
                    model = userAvatarUrl,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            color = ZeliumLightGray,
                            shape = RoundedCornerShape(12.dp)
                        )
                )
            } else {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            color = ZeliumYellow,
                            shape = RoundedCornerShape(12.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = userName.first().toString(),
                        style = ZeliumTypography.headlineSmall.copy(color = ZeliumBlack)
                    )
                }
            }
            
            // Greeting text
            Text(
                text = "Hey, $userName ⚡",
                style = ZeliumTypography.headlineSmall.copy(color = ZeliumBlack)
            )
        }
    }
}

@Composable
private fun ProfileProgressCard(
    completionPercent: Int,
    modifier: Modifier = Modifier,
) {
    com.zelium.core.ui.components.ZeliumCard(
        modifier = modifier.fillMaxWidth(),
        backgroundColor = ZeliumLightGray,
        content = {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Profile Completion",
                        style = ZeliumTypography.titleMedium.copy(color = ZeliumBlack)
                    )
                    
                    Text(
                        text = "$completionPercent%",
                        style = ZeliumTypography.bodySmall.copy(color = ZeliumMidGray)
                    )
                }
                
                ZeliumProgressBar(
                    progress = completionPercent / 100f,
                    height = 6.dp,
                    backgroundColor = ZeliumWhite,
                    progressColor = ZeliumYellow,
                    percentageDisplay = false
                )
            }
        }
    )
}

@Composable
private fun QuickActionsGrid(
    onActionTapped: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = "Quick Actions",
            style = ZeliumTypography.titleMedium.copy(color = ZeliumBlack),
            modifier = Modifier.padding(bottom = 12.dp)
        )
        
        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
        ) {
            items(4) { index ->
                val actions = listOf(
                    Triple("📝", "Write", "note"),
                    Triple("✓", "Tasks", "task"),
                    Triple("📷", "Media", "media"),
                    Triple("⚙️", "More", "more")
                )
                
                val (emoji, label, actionId) = actions[index]
                
                Column(
                    modifier = Modifier
                        .clickable {
                            onActionTapped(actionId)
                        },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(
                                color = listOf(
                                    ZeliumYellow,
                                    ZeliumBlack,
                                    com.zelium.core.theme.ZeliumGreen,
                                    ZeliumLightGray
                                )[index],
                                shape = RoundedCornerShape(12.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = emoji,
                            style = ZeliumTypography.headlineSmall.copy(fontSize = 20.sp)
                        )
                    }
                    
                    Text(
                        text = label,
                        style = ZeliumTypography.labelSmall.copy(color = ZeliumBlack),
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(
        text = title,
        style = ZeliumTypography.titleLarge.copy(color = ZeliumBlack),
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
    )
}

@Composable
private fun EmptyState(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "📚",
            style = ZeliumTypography.displayLarge.copy(fontSize = 48.sp),
            modifier = Modifier.padding(vertical = 16.dp)
        )
        
        Text(
            text = "No notes yet",
            style = ZeliumTypography.titleMedium.copy(color = ZeliumBlack)
        )
        
        Text(
            text = "Create your first note to get started",
            style = ZeliumTypography.bodySmall.copy(color = ZeliumMidGray),
            modifier = Modifier.padding(horizontal = 16.dp)
        )
    }
}

private fun formatTimeAgo(dateTime: java.time.LocalDateTime): String {
    val now = java.time.LocalDateTime.now()
    val duration = java.time.temporal.ChronoUnit.MINUTES.between(dateTime, now)
    
    return when {
        duration < 1 -> "Just now"
        duration < 60 -> "$duration min ago"
        duration < 1440 -> "${duration / 60}h ago"
        else -> "${duration / 1440}d ago"
    }
}
