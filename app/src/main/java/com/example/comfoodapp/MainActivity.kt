package com.example.comfoodapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.comfoodapp.presentation.detail.RecipeDetailScreen
import com.example.comfoodapp.presentation.detail.RecipeDetailViewModel
import com.example.comfoodapp.ui.theme.ComfoodappTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: RecipeDetailViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Use the ID you found in your browser from the NAS JSON output
        viewModel.getRecipeDetails("PASTE_YOUR_UUID_HERE")

        setContent {
            ComfoodappTheme {
                val recipe = viewModel.recipe.value
                val isLoading = viewModel.isLoading.value

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    when {
                        isLoading -> {
                            CircularProgressIndicator() // The spinning wheel
                        }
                        recipe != null -> {
                            RecipeDetailScreen(recipe = recipe)
                        }
                        else -> {
                            Text(text = "Unable to connect to NAS. Check IP address.")
                        }
                    }
                }
            }
        }
    }
}