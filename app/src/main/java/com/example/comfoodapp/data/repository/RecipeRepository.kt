package com.example.comfoodapp.data.repository

import com.example.comfoodapp.common.Resource
import com.example.comfoodapp.data.remote.RecipeApi
import com.example.comfoodapp.model.Recipe
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

/**
 * This class is the "Single Source of Truth" for data.
 * It decides whether to fetch from the network or (later) a local database.
 */
class RecipeRepository @Inject constructor(
    private val api: RecipeApi
) {
    // Flow is like a pipe that streams data.
    // It will first "drip" a Loading state, then the final Data or Error.
    fun getRecipeById(id: String): Flow<Resource<Recipe>> = flow {
        try {
            emit(Resource.Loading()) // Tell the UI to start the spinner

            val recipe = api.getRecipeById(id)

            emit(Resource.Success(recipe)) // Send the data to the UI
        } catch (e: HttpException) {
            // This happens if the NAS is reachable but returns an error (like 404 or 500)
            emit(Resource.Error(message = "Server Error: ${e.code()}. Check your Go backend."))
        } catch (e: IOException) {
            // This happens if the Mac/Phone can't see the NAS at all (No internet/wrong IP)
            emit(Resource.Error(message = "Could not reach the NAS. Ensure you are on the same Wi-Fi."))
        } catch (e: Exception) {
            // Catch-all for any other weird bugs
            emit(Resource.Error(message = "An unexpected error occurred: ${e.localizedMessage}"))
        }
    }
}
