package com.zelium.app.navigation

import kotlinx.serialization.Serializable

/**
 * Navigation routes for the application using type-safe navigation.
 * Uses Kotlin Serializable for compile-time route validation.
 */

@Serializable
sealed class NavRoute {
    
    @Serializable
    data object Home : NavRoute()
    
    @Serializable
    data object AllPages : NavRoute()
    
    @Serializable
    data object Favorites : NavRoute()
    
    @Serializable
    data object Archived : NavRoute()
    
    @Serializable
    data object Trash : NavRoute()
    
    @Serializable
    data class PageEditor(val pageId: String) : NavRoute()
    
    @Serializable
    data object NewPage : NavRoute()
    
    @Serializable
    data class Search(val query: String = "") : NavRoute()
    
    @Serializable
    data object Settings : NavRoute()
    
    @Serializable
    data class PagePreview(val pageId: String) : NavRoute()
}

/**
 * Screen destinations
 */
object Destinations {
    const val HOME = "home"
    const val ALL_PAGES = "all_pages"
    const val FAVORITES = "favorites"
    const val ARCHIVED = "archived"
    const val TRASH = "trash"
    const val PAGE_EDITOR = "page_editor"
    const val NEW_PAGE = "new_page"
    const val SEARCH = "search"
    const val SETTINGS = "settings"
    const val PAGE_PREVIEW = "page_preview"
}
