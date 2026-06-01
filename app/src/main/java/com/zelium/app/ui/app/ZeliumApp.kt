package com.zelium.app.ui.app

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Archive
import androidx.compose.material.icons.filled.Delete
import com.zelium.app.navigation.NavRoute
import com.zelium.app.navigation.Destinations
import com.zelium.feature.home.presentation.screen.HomeScreen
import com.zelium.app.ui.screen.allpages.AllPagesScreen
import com.zelium.app.ui.screen.favorites.FavoritesScreen
import com.zelium.app.ui.screen.archived.ArchivedScreen
import com.zelium.app.ui.screen.trash.TrashScreen
import com.zelium.app.ui.screen.editor.PageEditorScreen
import com.zelium.app.ui.screen.newpage.NewPageScreen
import com.zelium.app.ui.screen.settings.SettingsScreen

/**
 * Main Zelium App UI with bottom navigation and navigation host.
 */
@Composable
fun ZeliumApp(
    onThemeToggle: () -> Unit
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    Scaffold(
        bottomBar = {
            // Show bottom navigation only on main screens
            if (isMainScreen(currentDestination?.route)) {
                NavigationBar {
                    BottomNavItems.forEach { item ->
                        NavigationBarItem(
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) },
                            selected = currentDestination?.hierarchy?.any { it.route == item.route } == true,
                            onClick = {
                                navController.navigate(item.navRoute) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = NavRoute.Home,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable<NavRoute.Home> {
                HomeScreen(
                    onNavigate = { route -> navController.navigate(route) },
                    onThemeToggle = onThemeToggle
                )
            }

            composable<NavRoute.AllPages> {
                AllPagesScreen(
                    onNavigate = { route -> navController.navigate(route) }
                )
            }
            
            composable<NavRoute.Favorites> {
                FavoritesScreen(
                    onNavigate = { route -> navController.navigate(route) }
                )
            }
            
            composable<NavRoute.Archived> {
                ArchivedScreen(
                    onNavigate = { route -> navController.navigate(route) }
                )
            }
            
            composable<NavRoute.Trash> {
                TrashScreen(
                    onNavigate = { route -> navController.navigate(route) }
                )
            }
            
            composable<NavRoute.PageEditor> { backStackEntry ->
                val pageId = backStackEntry.arguments?.getString("pageId") ?: ""
                PageEditorScreen(
                    pageId = pageId,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            
            composable<NavRoute.NewPage> {
                NewPageScreen(
                    onNavigateBack = { navController.popBackStack() },
                    onPageCreated = { pageId ->
                        navController.navigate(NavRoute.PageEditor(pageId)) {
                            popUpTo(NavRoute.Home.javaClass.simpleName) {
                                inclusive = false
                            }
                        }
                    }
                )
            }
            
            composable<NavRoute.Settings> {
                SettingsScreen(
                    onNavigateBack = { navController.popBackStack() },
                    onThemeToggle = onThemeToggle
                )
            }
        }
    }
}

/**
 * Bottom navigation items
 */
private data class BottomNavItem(
    val label: String,
    val icon: ImageVector,
    val route: String,
    val navRoute: NavRoute
)

private val BottomNavItems = listOf(
    BottomNavItem(
        label = "Home",
        icon = Icons.Default.Home,
        route = Destinations.HOME,
        navRoute = NavRoute.Home
    ),
    BottomNavItem(
        label = "All Pages",
        icon = Icons.Default.Home,
        route = Destinations.ALL_PAGES,
        navRoute = NavRoute.AllPages
    ),
    BottomNavItem(
        label = "Favorites",
        icon = Icons.Default.Star,
        route = Destinations.FAVORITES,
        navRoute = NavRoute.Favorites
    ),
    BottomNavItem(
        label = "Archived",
        icon = Icons.Default.Archive,
        route = Destinations.ARCHIVED,
        navRoute = NavRoute.Archived
    ),
    BottomNavItem(
        label = "Trash",
        icon = Icons.Default.Delete,
        route = Destinations.TRASH,
        navRoute = NavRoute.Trash
    ),
)

/**
 * Determine if the current screen is a main navigation screen
 */
private fun isMainScreen(route: String?): Boolean {
    return route in listOf(
        Destinations.HOME,
        Destinations.ALL_PAGES,
        Destinations.FAVORITES,
        Destinations.ARCHIVED,
        Destinations.TRASH
    )
}
