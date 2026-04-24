package com.example.lab4mobile.data.repository

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import com.example.lab4mobile.R
import com.example.lab4mobile.data.models.Category
import com.example.lab4mobile.data.models.Recommendation

class RecommendationsRepository {

    fun getCategories(): List<Category> = listOf(
        Category(R.string.category_theaters_id, R.string.category_theaters_name, Icons.Default.Theaters, R.string.category_theaters_desc),
        Category(R.string.category_cinemas_id, R.string.category_cinemas_name, Icons.Default.Movie, R.string.category_cinemas_desc),
        Category(R.string.category_cafes_id, R.string.category_cafes_name, Icons.Default.Coffee, R.string.category_cafes_desc),
        Category(R.string.category_restaurants_id, R.string.category_restaurants_name, Icons.Default.Restaurant, R.string.category_restaurants_desc),
        Category(R.string.category_museums_id, R.string.category_museums_name, Icons.Default.Museum, R.string.category_museums_desc),
        Category(R.string.category_parks_id, R.string.category_parks_name, Icons.Default.Park, R.string.category_parks_desc)
    )

    fun getRecommendations(): List<Recommendation> {
        val listOf = listOf(

            Recommendation(
                id = R.string.theater_1_id,
                name = R.string.theater_1_name,
                description = R.string.theater_1_description,
                shortDescription = R.string.theater_1_short_description,
                address = R.string.theater_1_address,
                workingHours = R.string.theater_1_working_hours,
                imageResId = R.drawable.theater_1,
                icon = Icons.Default.Theaters,
                categoryId = R.string.category_theaters_id,
                categoryName = R.string.category_theaters_name
            ),
            Recommendation(
                id = R.string.theater_2_id,
                name = R.string.theater_2_name,
                description = R.string.theater_2_description,
                shortDescription = R.string.theater_2_short_description,
                address = R.string.theater_2_address,
                workingHours = R.string.theater_2_working_hours,
                imageResId = R.drawable.theater_2,
                icon = Icons.Default.Theaters,
                categoryId = R.string.category_theaters_id,
                categoryName = R.string.category_theaters_name
            ),
            Recommendation(
                id = R.string.theater_3_id,
                name = R.string.theater_3_name,
                description = R.string.theater_3_description,
                shortDescription = R.string.theater_3_short_description,
                address = R.string.theater_3_address,
                workingHours = R.string.theater_3_working_hours,
                imageResId = R.drawable.theater_3,
                icon = Icons.Default.Theaters,
                categoryId = R.string.category_theaters_id,
                categoryName = R.string.category_theaters_name
            ),
            Recommendation(
                id = R.string.theater_4_id,
                name = R.string.theater_4_name,
                description = R.string.theater_4_description,
                shortDescription = R.string.theater_4_short_description,
                address = R.string.theater_4_address,
                workingHours = R.string.theater_4_working_hours,
                imageResId = R.drawable.theater_4,
                icon = Icons.Default.Theaters,
                categoryId = R.string.category_theaters_id,
                categoryName = R.string.category_theaters_name
            ),
            Recommendation(
                id = R.string.cinema_1_id,
                name = R.string.cinema_1_name,
                description = R.string.cinema_1_description,
                shortDescription = R.string.cinema_1_short_description,
                address = R.string.cinema_1_address,
                workingHours = R.string.cinema_1_working_hours,
                imageResId = R.drawable.cinema_1,
                icon = Icons.Default.Theaters,
                categoryId = R.string.category_cinemas_id,
                categoryName = R.string.category_cinemas_name
            ),
            Recommendation(
                id = R.string.cinema_2_id,
                name = R.string.cinema_2_name,
                description = R.string.cinema_2_description,
                shortDescription = R.string.cinema_2_short_description,
                address = R.string.cinema_2_address,
                workingHours = R.string.cinema_2_working_hours,
                imageResId = R.drawable.cinema_2,
                icon = Icons.Default.Theaters,
                categoryId = R.string.category_cinemas_id,
                categoryName = R.string.category_cinemas_name
            ),
            Recommendation(
                id = R.string.cinema_3_id,
                name = R.string.cinema_3_name,
                description = R.string.cinema_3_description,
                shortDescription = R.string.cinema_3_short_description,
                address = R.string.cinema_3_address,
                workingHours = R.string.cinema_3_working_hours,
                imageResId = R.drawable.cinema_3,
                icon = Icons.Default.Theaters,
                categoryId = R.string.category_cinemas_id,
                categoryName = R.string.category_cinemas_name
            ),
            Recommendation(
                id = R.string.cafe_1_id,
                name = R.string.cafe_1_name,
                description = R.string.cafe_1_description,
                shortDescription = R.string.cafe_1_short_description,
                address = R.string.cafe_1_address,
                workingHours = R.string.cafe_1_working_hours,
                imageResId = R.drawable.cafe_1,
                icon = Icons.Default.Theaters,
                categoryId = R.string.category_cafes_id,
                categoryName = R.string.category_cafes_name
            ),
            Recommendation(
                id = R.string.cafe_2_id,
                name = R.string.cafe_2_name,
                description = R.string.cafe_2_description,
                shortDescription = R.string.cafe_2_short_description,
                address = R.string.cafe_2_address,
                workingHours = R.string.cafe_2_working_hours,
                imageResId = R.drawable.cafe_2,
                icon = Icons.Default.Theaters,
                categoryId = R.string.category_cafes_id,
                categoryName = R.string.category_cafes_name
            ),
            Recommendation(
                id = R.string.cafe_3_id,
                name = R.string.cafe_3_name,
                description = R.string.cafe_3_description,
                shortDescription = R.string.cafe_3_short_description,
                address = R.string.cafe_3_address,
                workingHours = R.string.cafe_3_working_hours,
                imageResId = R.drawable.cafe_3,
                icon = Icons.Default.Theaters,
                categoryId = R.string.category_cafes_id,
                categoryName = R.string.category_cafes_name
            ),
            Recommendation(
                id = R.string.cafe_4_id,
                name = R.string.cafe_4_name,
                description = R.string.cafe_4_description,
                shortDescription = R.string.cafe_4_short_description,
                address = R.string.cafe_4_address,
                workingHours = R.string.cafe_4_working_hours,
                imageResId = R.drawable.cafe_4,
                icon = Icons.Default.Theaters,
                categoryId = R.string.category_cafes_id,
                categoryName = R.string.category_cafes_name
            ),
            Recommendation(
                id = R.string.rest_1_id,
                name = R.string.rest_1_name,
                description = R.string.rest_1_description,
                shortDescription = R.string.rest_1_short_description,
                address = R.string.rest_1_address,
                workingHours = R.string.rest_1_working_hours,
                imageResId = R.drawable.rest_1,
                icon = Icons.Default.Theaters,
                categoryId = R.string.category_restaurants_id,
                categoryName = R.string.category_restaurants_name
            ),
            Recommendation(
                id = R.string.rest_2_id,
                name = R.string.rest_2_name,
                description = R.string.rest_2_description,
                shortDescription = R.string.rest_2_short_description,
                address = R.string.rest_2_address,
                workingHours = R.string.rest_2_working_hours,
                imageResId = R.drawable.rest_2,
                icon = Icons.Default.Theaters,
                categoryId = R.string.category_restaurants_id,
                categoryName = R.string.category_restaurants_name
            ),
            Recommendation(
                id = R.string.rest_3_id,
                name = R.string.rest_3_name,
                description = R.string.rest_3_description,
                shortDescription = R.string.rest_3_short_description,
                address = R.string.rest_3_address,
                workingHours = R.string.rest_3_working_hours,
                imageResId = R.drawable.rest_3,
                icon = Icons.Default.Theaters,
                categoryId = R.string.category_restaurants_id,
                categoryName = R.string.category_restaurants_name
            ),
            Recommendation(
                id = R.string.museum_1_id,
                name = R.string.museum_1_name,
                description = R.string.museum_1_description,
                shortDescription = R.string.museum_1_short_description,
                address = R.string.museum_1_address,
                workingHours = R.string.museum_1_working_hours,
                imageResId = R.drawable.museum_1,
                icon = Icons.Default.Theaters,
                categoryId = R.string.category_museums_id,
                categoryName = R.string.category_museums_name
            ),
            Recommendation(
                id = R.string.museum_2_id,
                name = R.string.museum_2_name,
                description = R.string.museum_2_description,
                shortDescription = R.string.museum_2_short_description,
                address = R.string.museum_2_address,
                workingHours = R.string.museum_2_working_hours,
                imageResId = R.drawable.museum_2,
                icon = Icons.Default.Theaters,
                categoryId = R.string.category_museums_id,
                categoryName = R.string.category_museums_name
            ),
            Recommendation(
                id = R.string.museum_3_id,
                name = R.string.museum_3_name,
                description = R.string.museum_3_description,
                shortDescription = R.string.museum_3_short_description,
                address = R.string.museum_3_address,
                workingHours = R.string.museum_3_working_hours,
                imageResId = R.drawable.museum_3,
                icon = Icons.Default.Theaters,
                categoryId = R.string.category_museums_id,
                categoryName = R.string.category_museums_name
            ),
            Recommendation(
                id = R.string.park_1_id,
                name = R.string.park_1_name,
                description = R.string.park_1_description,
                shortDescription = R.string.park_1_short_description,
                address = R.string.park_1_address,
                workingHours = R.string.park_1_working_hours,
                imageResId = R.drawable.park_1,
                icon = Icons.Default.Theaters,
                categoryId = R.string.category_parks_id,
                categoryName = R.string.category_parks_name
            ),
            Recommendation(
                id = R.string.park_2_id,
                name = R.string.park_2_name,
                description = R.string.park_2_description,
                shortDescription = R.string.park_2_short_description,
                address = R.string.park_2_address,
                workingHours = R.string.park_2_working_hours,
                imageResId = R.drawable.park_2,
                icon = Icons.Default.Theaters,
                categoryId = R.string.category_parks_id,
                categoryName = R.string.category_parks_name
            ),
            Recommendation(
                id = R.string.park_3_id,
                name = R.string.park_3_name,
                description = R.string.park_3_description,
                shortDescription = R.string.park_3_short_description,
                address = R.string.park_3_address,
                workingHours = R.string.park_3_working_hours,
                imageResId = R.drawable.park_3,
                icon = Icons.Default.Theaters,
                categoryId = R.string.category_parks_id,
                categoryName = R.string.category_parks_name
            )
        )
        return listOf
    }

    fun getRecommendationsByCategory(categoryId: Int): List<Recommendation> {
        return getRecommendations().filter { it.categoryId == categoryId }
    }

    fun getRecommendationById(id: Int): Recommendation? {
        return getRecommendations().find { it.id == id }
    }
}