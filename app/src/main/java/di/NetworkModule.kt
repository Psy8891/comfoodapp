package com.example.comfoodapp.di

import com.example.comfoodapp.data.remote.RecipeApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideRecipeRepository(api: RecipeApi): RecipeRepository {
        return RecipeRepository(api)
            .baseUrl("http://192.168.1.170:8080/api/v1/") // Use your NAS IP here
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(RecipeApi::class.java)

    }
}
}