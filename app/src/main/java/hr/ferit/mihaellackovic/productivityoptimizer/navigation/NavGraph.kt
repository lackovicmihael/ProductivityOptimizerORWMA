package hr.ferit.mihaellackovic.productivityoptimizer.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import hr.ferit.mihaellackovic.productivityoptimizer.ui.screens.*
import hr.ferit.mihaellackovic.productivityoptimizer.viewmodel.*

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    timerViewModel: TimerViewModel,
    taskViewModel: TaskViewModel,
    quoteViewModel: QuoteViewModel
) {
    NavHost(
        navController = navController,
        startDestination = NavigationItem.Home.route,
        modifier = modifier
    ) {
        composable(NavigationItem.Home.route) {
            HomeScreen(navController = navController, quoteViewModel = quoteViewModel)
        }
        composable(NavigationItem.Timer.route) {
            TimerScreen(timerViewModel = timerViewModel, taskViewModel = taskViewModel)
        }
        composable(NavigationItem.Quotes.route) {
            QuoteScreen(quoteViewModel = quoteViewModel)
        }
        composable(NavigationItem.Help.route) {
            HelpScreen()
        }
    }
}
