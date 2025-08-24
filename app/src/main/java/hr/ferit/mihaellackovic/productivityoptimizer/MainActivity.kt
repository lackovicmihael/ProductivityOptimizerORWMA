package hr.ferit.mihaellackovic.productivityoptimizer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import hr.ferit.mihaellackovic.productivityoptimizer.navigation.NavGraph
import hr.ferit.mihaellackovic.productivityoptimizer.ui.components.BottomNavigationBar
import hr.ferit.mihaellackovic.productivityoptimizer.ui.theme.ProductivityOptimizerTheme
import hr.ferit.mihaellackovic.productivityoptimizer.viewmodel.QuoteViewModel
import hr.ferit.mihaellackovic.productivityoptimizer.viewmodel.TaskViewModel
import hr.ferit.mihaellackovic.productivityoptimizer.viewmodel.TimerViewModel

class MainActivity : ComponentActivity() {

    private val timerViewModel: TimerViewModel by viewModels()
    private val taskViewModel: TaskViewModel by viewModels()
    private val quoteViewModel: QuoteViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ProductivityOptimizerTheme {
                val navController = rememberNavController()

                Scaffold(
                    bottomBar = { BottomNavigationBar(navController) }
                ) { innerPadding ->
                    NavGraph(
                        navController = navController,
                        modifier = Modifier.padding(innerPadding),
                        timerViewModel = timerViewModel,
                        taskViewModel = taskViewModel,
                        quoteViewModel = quoteViewModel
                    )
                }
            }
        }
    }
}
