package com.zelium.feature.home.presentation

/**
 * Home Screen User Intent (MVI Pattern)
 * 
 * Sealed class representing all possible user actions on the home screen.
 * Each intent triggers a state update in the ViewModel.
 */
sealed class HomeIntent {
    // ========================================================================
    // LIFECYCLE INTENTS
    // ========================================================================
    
    /**
     * Screen initialized - load initial data
     */
    object ScreenInitialized : HomeIntent()
    
    /**
     * Screen resumed - refresh data if needed
     */
    object ScreenResumed : HomeIntent()
    
    // ========================================================================
    // NOTE/PAGE INTENTS
    // ========================================================================
    
    /**
     * User opened the "Create New Page" dialog
     */
    object OpenNewPageDialog : HomeIntent()
    
    /**
     * User opened the "Create New Task" dialog
     */
    object OpenNewTaskDialog : HomeIntent()
    
    /**
     * User clicked on a recent page to open it
     */
    data class OpenPage(val pageId: String) : HomeIntent()
    
    /**
     * User toggled favorite status on a page
     */
    data class ToggleFavoritePage(val pageId: String) : HomeIntent()
    
    /**
     * User searched for pages
     */
    data class SearchPages(val query: String) : HomeIntent()
    
    // ========================================================================
    // UI NAVIGATION INTENTS
    // ========================================================================
    
    /**
     * User tapped a quick action
     */
    data class QuickActionTapped(val actionId: String) : HomeIntent()
    
    /**
     * User tapped a bottom nav item
     */
    data class BottomNavItemTapped(val index: Int) : HomeIntent()
    
    /**
     * User clicked fab to create new note
     */
    object CreateNewPageFab : HomeIntent()
    
    // ========================================================================
    // SYNC & REFRESH INTENTS
    // ========================================================================
    
    /**
     * User pulled to refresh data
     */
    object RefreshData : HomeIntent()
    
    /**
     * Automatic sync triggered (background)
     */
    object SyncPages : HomeIntent()
    
    // ========================================================================
    // DIALOG/DIALOG INTENTS
    // ========================================================================
    
    /**
     * User dismissed a dialog
     */
    object DismissDialog : HomeIntent()
    
    /**
     * User confirmed dialog action with new page title/task
     */
    data class CreatePageConfirmed(
        val title: String,
        val emoji: String = "📄"
    ) : HomeIntent()
    
    /**
     * User confirmed new task with title
     */
    data class CreateTaskConfirmed(
        val title: String
    ) : HomeIntent()
}
