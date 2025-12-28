package com.example.comfoodapp.detail

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.comfoodapp.common.Resource
import com.example.comfoodapp.data.repository.RecipeRepository
import com.example.comfoodapp.model.Recipe
import com.example.comfoodapp.model.Ingredient
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

// 1. Define the UI State to represent the screen at any given moment
data class RecipeState(
    val isLoading: Boolean = false,
    val recipe: Recipe? = null,
    val error: String = ""
)

@HiltViewModel
class RecipeDetailViewModel @Inject constructor(
    private val repository: RecipeRepository
) : ViewModel() {

    // 2. State exposed to the UI (Compose)
    private val _state = mutableStateOf(RecipeState())
    val state: State<RecipeState> = _state

    // Set to TRUE to show dummy data while you are away from your NAS network
    private val useMockData = true

    fun getRecipeDetails(id: String) {
        if (useMockData) {
            loadMockData()
            return
        }

        // Collect the Flow from the repository
        repository.getRecipeById(id).onEach { result ->
            when(result) {
                is Resource.Success -> {
                    _state.value = RecipeState(recipe = result.data)
                }
                is Resource.Error -> {
                    _state.value = RecipeState(error = result.message ?: "An unexpected error occurred")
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
                id = "mock-123",
                title = "Offline Pasta Mode",
                description = "This is fake data being shown because 'useMockData' is set to true. Perfect for UI design!",
                prepTime = 15,
                ingredients = listOf(
                    Ingredient("Pasta", 200.0, "g"),
                    Ingredient("Tomato Sauce", 1.0, "jar")
                ),
                instructions = listOf(
                    "Open Android Studio",
                    "Wait to get back to the NAS network",
                    "Enjoy your real data!"
                )
            )
        )
    }
}
