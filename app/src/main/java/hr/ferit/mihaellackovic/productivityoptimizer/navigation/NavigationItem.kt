package hr.ferit.mihaellackovic.productivityoptimizer.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class NavigationItem(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    object Home : NavigationItem("home", "Home", Icons.Default.Home)
    object Timer : NavigationItem("timer", "Timer", Icons.Default.Timer)
    object Quotes : NavigationItem("quotes", "Quotes", Icons.Default.FormatQuote)
    object Help : NavigationItem("help", "Help", Icons.Default.Info)

    companion object {
        val bottomNavItems = listOf(Home, Timer, Quotes, Help)
    }
}
