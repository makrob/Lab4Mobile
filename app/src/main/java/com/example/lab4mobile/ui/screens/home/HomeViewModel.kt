package com.example.lab4mobile.ui.screens.home

import androidx.lifecycle.ViewModel
import com.example.lab4mobile.data.models.Recommendation
import com.example.lab4mobile.data.repository.RecommendationsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class HomeViewModel : ViewModel() {
    private val repository = RecommendationsRepository()

    private val _recommendations = MutableStateFlow<List<Recommendation>>(emptyList())
    val recommendations: StateFlow<List<Recommendation>> = _recommendations

    init {
        loadRecommendations()
    }

    private fun loadRecommendations() {
         _recommendations.value = repository.getRecommendations().take(10)
    }
}