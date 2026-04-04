package com.example.lab4mobile.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lab4mobile.navigation.NavigationActions
import com.example.lab4mobile.ui.components.CategoryHeader
import com.example.lab4mobile.ui.components.RecommendationCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navigationActions: NavigationActions,
    viewModel: HomeViewModel = viewModel()
) {
    val recommendations by viewModel.recommendations.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Рекомендации по городу") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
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
                    title = "Добро пожаловать!",
                    description = "Лучшие места города по версии наших пользователей"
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