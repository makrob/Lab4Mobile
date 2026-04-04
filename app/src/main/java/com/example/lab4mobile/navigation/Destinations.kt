package com.example.lab4mobile.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Destinations(val route: String, val title: String, val icon: ImageVector? = null) {
    data object Home : Destinations("home", "Главная", Icons.Default.Home)
    data object Theaters : Destinations("theaters", "Театры", Icons.Default.Theaters)
    data object Cinemas : Destinations("cinemas", "Кино", Icons.Default.Movie)
    data object Cafes : Destinations("cafes", "Кафе", Icons.Default.Coffee)
    data object Restaurants : Destinations("restaurants", "Рестораны", Icons.Default.Restaurant)
    data object Museums : Destinations("museums", "Музеи", Icons.Default.Museum)
    data object Parks : Destinations("parks", "Парки", Icons.Default.Park)
    data object About : Destinations("about", "О приложении")
    data object Settings : Destinations("settings", "Настройки")

    data object RecommendationDetail : Destinations("recommendation/{recommendationId}", "Детали") {
        fun passId(id: String): String = "recommendation/$id"
    }

    data object CategoryDetail : Destinations("category/{categoryId}/{categoryName}", "Категория") {
        fun passData(categoryId: String, categoryName: String): String = "category/$categoryId/$categoryName"
    }
}

val bottomNavDestinations = listOf(
    Destinations.Home,
    Destinations.Theaters,
    Destinations.Cinemas,
    Destinations.Cafes,
    Destinations.Restaurants,
    Destinations.Museums,
    Destinations.Parks
)

val drawerDestinations = listOf(
    Destinations.Home,
    Destinations.Theaters,
    Destinations.Cinemas,
    Destinations.Cafes,
    Destinations.Restaurants,
    Destinations.Museums,
    Destinations.Parks,
    Destinations.About,
    Destinations.Settings
)