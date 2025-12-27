package com.example.comfoodapp.data.repository

import com.example.comfoodapp.common.Resource
import com.example.comfoodapp.data.remote.RecipeApi
import com.example.comfoodapp.domain.model.Recipe
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class RecipeRepositoryImpl @Inject constructor(
    private val api: RecipeApi
) {
    fun getRecipeById(id: String): Flow<Resource<Recipe>> = flow {
        emit(Resource.Loading(true)) // 1. Signal Loading
        try {
            val recipe = api.getRecipeById(id)
            emit(Resource.Success(recipe)) // 2. Signal Success
        } catch(e: HttpException) {
            emit(Resource.Error("Server Error: ${e.message()}")) // 3. Signal Server Error (404/500)
        } catch(e: IOException) {
            emit(Resource.Error("Could not reach NAS. Check your connection.")) // 4. Signal Network Error
        }
    }
}