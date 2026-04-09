package com.example.lab4mobile.data.models

import androidx.compose.ui.graphics.vector.ImageVector

data class Recommendation(
    val id: Int,
    val name: Int,
    val description: Int,
    val shortDescription: Int,
    val address: Int,
    val workingHours: Int,
    val imageResId: Int,
    val icon: ImageVector,
    val categoryId: Int,
    val categoryName: Int
)

data class Category(
    val id: Int,
    val name: Int,
    val icon: ImageVector,
    val description: Int
)