package com.example.mysupermarketlist.data.model

data class RecipeRaw(
    val title: String,
    val subtitle: String?,
    val ingredients: List<String>,
    val steps: List<String>
)