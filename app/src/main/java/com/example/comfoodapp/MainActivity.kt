package com.example.comfoodapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.LaunchedEffect
import com.example.comfoodapp.presentation.detail.RecipeDetailScreen
import com.example.comfoodapp.presentation.detail.RecipeDetailViewModel
import com.example.comfoodapp.ui.theme.ComfoodappTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: RecipeDetailViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ComfoodappTheme {
                val state = viewModel.state.value

                // This triggers the fetch when the screen first opens
                LaunchedEffect(Unit) {
                    viewModel.getRecipeDetails("PASTE_YOUR_UUID_HERE")
                }

                RecipeDetailScreen(
                    state = state,
                    onRefresh = {
                        viewModel.getRecipeDetails("PASTE_YOUR_UUID_HERE")
                    }
                )
            }
        }
    }
}