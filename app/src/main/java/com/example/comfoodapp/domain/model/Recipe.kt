package com.example.comfoodapp.domain.domain.domain

data class Recipe(
    val id: String,
    val title: String,
    val description: String,
    val prepTime: Int,
    val ingredients: List<Ingredient>,
    val instructions: List<String>
)

data class Ingredient(
    val name: String,
    val quantity: Double,
    val unit: String
)