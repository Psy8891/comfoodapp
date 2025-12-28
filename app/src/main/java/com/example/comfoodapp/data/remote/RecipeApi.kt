package com.example.comfoodapp.data.remote

import com.example.comfoodapp.model.Recipe
import retrofit2.http.GET
import retrofit2.http.Path

interface RecipeApi {
    @GET("recipes/{id}")
    suspend fun getRecipeById(@Path("id") id: String): Recipe
}
