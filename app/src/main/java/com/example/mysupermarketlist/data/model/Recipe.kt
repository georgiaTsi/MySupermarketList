package com.example.mysupermarketlist.data.model

data class Recipe(
    val title: String,
    val subtitle: String? = null,
    val ingredients: List<String>,
    val steps: List<StepItem>
)