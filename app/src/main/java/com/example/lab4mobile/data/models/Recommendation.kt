package com.example.lab4mobile.data.models

import androidx.compose.ui.graphics.vector.ImageVector

data class Recommendation(
    val id: String,
    val name: String,
    val description: String,
    val shortDescription: String,
    val address: String,
    val workingHours: String,
    val imageResId: Int,
    val icon: ImageVector,
    val categoryId: String,
    val categoryName: String
)

data class Category(
    val id: String,
    val name: String,
    val icon: ImageVector,
    val description: String
)