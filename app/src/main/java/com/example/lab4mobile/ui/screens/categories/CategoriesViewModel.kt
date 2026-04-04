package com.example.lab4mobile.ui.screens.categories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab4mobile.data.models.Recommendation
import com.example.lab4mobile.data.repository.RecommendationsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CategoriesViewModel : ViewModel() {
    private val repository = RecommendationsRepository()

    private val _recommendations = MutableStateFlow<List<Recommendation>>(emptyList())
    val recommendations: StateFlow<List<Recommendation>> = _recommendations

    fun loadRecommendations(categoryId: String) {
        viewModelScope.launch {
            _recommendations.value = repository.getRecommendationsByCategory(categoryId)
        }
    }
}