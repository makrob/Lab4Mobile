package com.example.lab4mobile.ui.screens.recomendations

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab4mobile.data.models.Recommendation
import com.example.lab4mobile.data.repository.RecommendationsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RecommendationsViewModel : ViewModel() {
    private val repository = RecommendationsRepository()

    private val _recommendations = MutableStateFlow<List<Recommendation>>(emptyList())
    val recommendations: StateFlow<List<Recommendation>> = _recommendations

    private val _selectedRecommendation = MutableStateFlow<Recommendation?>(null)
    val selectedRecommendation: StateFlow<Recommendation?> = _selectedRecommendation

    fun loadRecommendations(categoryId: String) {
        viewModelScope.launch {
            _recommendations.value = repository.getRecommendationsByCategory(categoryId)
        }
    }

    fun loadRecommendationById(recommendationId: String) {
        viewModelScope.launch {
            _selectedRecommendation.value = repository.getRecommendationById(recommendationId)
        }
    }
}