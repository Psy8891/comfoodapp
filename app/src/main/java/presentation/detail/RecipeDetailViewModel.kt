package com.example.comfoodapp.presentation.detail

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.comfoodapp.common.Resource
import com.example.comfoodapp.data.repository.RecipeRepositoryImpl
import com.example.comfoodapp.domain.model.Recipe
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

// 1. Define the UI State
data class RecipeState(
    val isLoading: Boolean = false,
    val recipe: Recipe? = null,
    val error: String = ""
)

@HiltViewModel
class RecipeDetailViewModel @Inject constructor(
    private val repository: RecipeRepositoryImpl
) : ViewModel() {

    // 2. Single Source of Truth
    private val _state = mutableStateOf(RecipeState())
    val state: State<RecipeState> = _state

    // Toggle this to TRUE to work offline
    private val useMockData = true

    fun getRecipeDetails(id: String) {
        if (useMockData) {
            loadMockData()
            return
        }

        repository.getRecipeById(id).onEach { result ->
            when(result) {
                is Resource.Success -> {
                    _state.value = RecipeState(recipe = result.data)
                }
                is Resource.Error -> {
                    _state.value = RecipeState(error = result.message ?: "Unknown Error")
                }
                is Resource.Loading -> {
                    _state.value = RecipeState(isLoading = true)
                }
            }
        }.launchIn(viewModelScope)
    }

    private fun loadMockData() {
        _state.value = RecipeState(
            recipe = Recipe(
                id = "mock",
                title = "Offline Pasta Mode",
                description = "You are currently offline. This is fake data.",
                prepTime = 15,
                ingredients = listOf(),
                instructions = listOf("Step 1: Relax", "Step 2: Code")
            )
        )
    }
}