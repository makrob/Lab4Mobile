package com.example.lab4mobile.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.lab4mobile.ui.screens.about.AboutScreen
import com.example.lab4mobile.ui.screens.categories.CategoriesScreen
import com.example.lab4mobile.ui.screens.home.HomeScreen
import com.example.lab4mobile.ui.screens.recomendations.RecommendationDetailScreen
import com.example.lab4mobile.ui.screens.settings.SettingsScreen

@Composable
fun NavGraph(
    modifier: Modifier = Modifier,
    navigationActions: NavigationActions
) {
    NavHost(
        navController = navigationActions.navController,
        startDestination = Destinations.Home.route,
        modifier = modifier
    ) {
        composable(route = Destinations.Home.route) {
            HomeScreen(navigationActions = navigationActions)
        }

        composable(route = Destinations.Theaters.route) {
            CategoriesScreen(
                navigationActions = navigationActions,
                categoryId = "theaters",
                categoryName = "Театры"
            )
        }

        composable(route = Destinations.Cinemas.route) {
            CategoriesScreen(
                navigationActions = navigationActions,
                categoryId = "cinemas",
                categoryName = "Кинотеатры"
            )
        }

        composable(route = Destinations.Cafes.route) {
            CategoriesScreen(
                navigationActions = navigationActions,
                categoryId = "cafes",
                categoryName = "Кафе"
            )
        }

        composable(route = Destinations.Restaurants.route) {
            CategoriesScreen(
                navigationActions = navigationActions,
                categoryId = "restaurants",
                categoryName = "Рестораны"
            )
        }

        composable(route = Destinations.Museums.route) {
            CategoriesScreen(
                navigationActions = navigationActions,
                categoryId = "museums",
                categoryName = "Музеи"
            )
        }

        composable(route = Destinations.Parks.route) {
            CategoriesScreen(
                navigationActions = navigationActions,
                categoryId = "parks",
                categoryName = "Парки"
            )
        }

        composable(route = Destinations.About.route) {
            AboutScreen(navigationActions = navigationActions)
        }

        composable(route = Destinations.Settings.route) {
            SettingsScreen(navigationActions = navigationActions)
        }

        composable(
            route = Destinations.CategoryDetail.route,
            arguments = listOf(
                navArgument("categoryId") { type = NavType.StringType },
                navArgument("categoryName") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getString("categoryId") ?: "theaters"
            val categoryName = backStackEntry.arguments?.getString("categoryName") ?: "Категория"
            CategoriesScreen(
                navigationActions = navigationActions,
                categoryId = categoryId,
                categoryName = categoryName
            )
        }

        composable(
            route = Destinations.RecommendationDetail.route,
            arguments = listOf(
                navArgument("recommendationId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val recommendationId = backStackEntry.arguments?.getString("recommendationId") ?: ""
            RecommendationDetailScreen(
                navigationActions = navigationActions,
                recommendationId = recommendationId
            )
        }
    }
}