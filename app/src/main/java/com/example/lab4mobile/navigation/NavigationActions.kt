package com.example.lab4mobile.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

@Stable
class NavigationActions(val navController: NavHostController) {

    fun navigateTo(destination: Destinations) {
        navController.navigate(destination.route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun navigateToDetail(recommendationId: String) {
        navController.navigate(Destinations.RecommendationDetail.passId(recommendationId))
    }

    fun navigateBack() {
        navController.popBackStack()
    }

    @Composable
    fun currentRoute(): String? {
        val navBackStackEntry = navController.currentBackStackEntryAsState()
        return navBackStackEntry.value?.destination?.route
    }
}

@Composable
fun rememberNavigationActions(navController: NavHostController = rememberNavController()): NavigationActions {
    return NavigationActions(navController)
}