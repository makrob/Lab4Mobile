package com.example.lab4mobile.ui.screens.recomendations

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lab4mobile.navigation.NavigationActions
import com.example.lab4mobile.ui.components.CategoryHeader
import com.example.lab4mobile.ui.components.RecommendationCard
import androidx.compose.ui.res.stringResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecommendationsListScreen(
    navigationActions: NavigationActions,
    categoryId: Int,
    categoryNameResId: Int,
    viewModel: RecommendationsViewModel = viewModel()
) {
    val recommendations by viewModel.recommendations.collectAsState()
    val categoryName = stringResource(categoryNameResId)

    LaunchedEffect(categoryId) {
        viewModel.loadRecommendations(categoryId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(categoryName) },
                navigationIcon = {
                    IconButton(onClick = { navigationActions.navigateBack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            item {
                CategoryHeader(
                    title = categoryName,
                    description = "Лучшие $categoryName в нашем городе"
                )
            }

            items(recommendations.size) { index ->
                val recommendation = recommendations[index]
                RecommendationCard(
                    recommendation = recommendation,
                    onClick = {
                        navigationActions.navigateToDetail(recommendation.id)
                    }
                )
            }
        }
    }
}