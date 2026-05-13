package com.example.yenimobiluygulama.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.yenimobiluygulama.data.Recipe
import com.example.yenimobiluygulama.data.repository.MutfagimRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class RecipeUiState {
    object Loading : RecipeUiState()
    data class Success(val recipes: List<Recipe>, val fromApi: Boolean) : RecipeUiState()
    data class Error(val message: String, val recipes: List<Recipe>) : RecipeUiState()
}

class RecipeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<RecipeUiState>(RecipeUiState.Loading)
    val uiState: StateFlow<RecipeUiState> = _uiState.asStateFlow()

    private val _categories = MutableStateFlow<List<String>>(listOf("Tümü"))
    val categories: StateFlow<List<String>> = _categories.asStateFlow()

    init {
        loadData()
    }

    fun loadData() {
        viewModelScope.launch {
            _uiState.value = RecipeUiState.Loading

            // Kategorileri yükle
            val cats = MutfagimRepository.getKategoriIsimleri()
            _categories.value = listOf("Tümü") + cats

            // Tarifleri yükle
            MutfagimRepository.getTarifler().fold(
                onSuccess = { recipes ->
                    _uiState.value = RecipeUiState.Success(recipes, fromApi = true)
                },
                onFailure = { error ->
                    val fallback = MutfagimRepository.getTariflerFallback()
                    _uiState.value = RecipeUiState.Error(
                        message = error.message ?: "Bağlantı hatası",
                        recipes = fallback
                    )
                }
            )
        }
    }

    fun getRecipeById(id: Int): Recipe? = MutfagimRepository.getRecipeById(id)

    fun allRecipes(): List<Recipe> = when (val s = _uiState.value) {
        is RecipeUiState.Success -> s.recipes
        is RecipeUiState.Error   -> s.recipes
        else -> emptyList()
    }
}
