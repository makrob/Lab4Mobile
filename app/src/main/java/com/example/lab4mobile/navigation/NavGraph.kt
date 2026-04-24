package com.example.lab4mobile.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.lab4mobile.R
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
                categoryId = R.string.category_theaters_id,
                categoryNameResId = R.string.category_theaters_name
            )
        }

        composable(route = Destinations.Cinemas.route) {
            CategoriesScreen(
                navigationActions = navigationActions,
                categoryId = R.string.category_cinemas_id,
                categoryNameResId = R.string.category_cinemas_name
            )
        }

        composable(route = Destinations.Cafes.route) {
            CategoriesScreen(
                navigationActions = navigationActions,
                categoryId = R.string.category_cafes_id,
                categoryNameResId = R.string.category_cafes_name
            )
        }

        composable(route = Destinations.Restaurants.route) {
            CategoriesScreen(
                navigationActions = navigationActions,
                categoryId = R.string.category_restaurants_id,
                categoryNameResId = R.string.category_restaurants_name
            )
        }

        composable(route = Destinations.Museums.route) {
            CategoriesScreen(
                navigationActions = navigationActions,
                categoryId = R.string.category_museums_id,
                categoryNameResId = R.string.category_museums_name
            )
        }

        composable(route = Destinations.Parks.route) {
            CategoriesScreen(
                navigationActions = navigationActions,
                categoryId = R.string.category_parks_id,
                categoryNameResId = R.string.category_parks_name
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
                navArgument("categoryId") { type = NavType.IntType },
                navArgument("categoryName") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getInt("categoryId") ?: R.string.category_theaters_id
            val categoryNameResId = backStackEntry.arguments?.getInt("categoryName") ?: R.string.category_theaters_name
            CategoriesScreen(
                navigationActions = navigationActions,
                categoryId = categoryId,
                categoryNameResId = categoryNameResId
            )
        }

        composable(
            route = Destinations.RecommendationDetail.route,
            arguments = listOf(
                navArgument("recommendationId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val recommendationId = backStackEntry.arguments?.getInt("recommendationId") ?: 0
            RecommendationDetailScreen(
                navigationActions = navigationActions,
                recommendationId = recommendationId
            )
        }
    }
}