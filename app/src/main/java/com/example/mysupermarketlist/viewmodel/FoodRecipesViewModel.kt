package com.example.mysupermarketlist.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.mysupermarketlist.data.model.Recipe
import com.example.mysupermarketlist.data.model.StepItem
import com.example.mysupermarketlist.data.repository.FoodRecipesRepository

class FoodRecipesViewModel
    (private val repository: FoodRecipesRepository) : ViewModel() {

    var recipes = mutableStateListOf<Recipe>()
        private set

    init {
        recipes.addAll(repository.loadRecipes())
    }

    fun toggleStep(step: StepItem) {
        step.isChecked = !step.isChecked
    }
}
