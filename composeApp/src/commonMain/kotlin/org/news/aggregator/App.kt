package org.news.aggregator

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.news.aggregator.controller.DetailsController
import org.news.aggregator.controller.HomeController
import org.news.aggregator.ui.DetailsScreen
import org.news.aggregator.ui.HomeScreen
import org.news.aggregator.ui.SplashScreen

@Composable
@Preview
fun App() {
    MaterialTheme {
        val navController = rememberNavController()
        val homeController: HomeController = viewModel { HomeController() }
        val detailsController: DetailsController = viewModel { DetailsController() }

        NavHost(navController = navController, startDestination = "splash") {
            composable("splash") {
                SplashScreen(navController)
            }
            composable("home") {
                HomeScreen(navController, homeController)
            }
            composable("details") {
                DetailsScreen(navController, homeController)
            }
        }
    }
}