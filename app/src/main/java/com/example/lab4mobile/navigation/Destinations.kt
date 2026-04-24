package com.example.lab4mobile.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.lab4mobile.R

sealed class Destinations(val routeResId: Int, val titleResId: Int, val icon: ImageVector? = null) {
    data object Home : Destinations(R.string.category_home_id, R.string.category_home_name, Icons.Default.Home)
    data object Theaters : Destinations(R.string.category_theaters_id, R.string.category_theaters_name, Icons.Default.Theaters)
    data object Cinemas : Destinations(R.string.category_cinemas_id, R.string.category_cinemas_name, Icons.Default.Movie)
    data object Cafes : Destinations(R.string.category_cafes_id, R.string.category_cafes_name, Icons.Default.Coffee)
    data object Restaurants : Destinations(R.string.category_restaurants_id, R.string.category_restaurants_name, Icons.Default.Restaurant)
    data object Museums : Destinations(R.string.category_museums_id, R.string.category_museums_name, Icons.Default.Museum)
    data object Parks : Destinations(R.string.category_parks_id, R.string.category_parks_name, Icons.Default.Park)
    data object About : Destinations(R.string.category_about_id, R.string.category_about_name)
    data object Settings : Destinations(R.string.category_settings_id, R.string.category_settings_name)

    val route: String get() = routeResId.toString()

    data object RecommendationDetail {
        const val route = "recommendation/{recommendationId}"
        val titleResId = R.string.recommendation_detail_title

        fun passId(id: Int): String = "recommendation/$id"
    }

    data object CategoryDetail {
        const val route = "category/{categoryId}/{categoryName}"
        val titleResId = R.string.category_detail_title

        fun passData(categoryId: Int, categoryNameResId: Int): String = "category/$categoryId/$categoryNameResId"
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