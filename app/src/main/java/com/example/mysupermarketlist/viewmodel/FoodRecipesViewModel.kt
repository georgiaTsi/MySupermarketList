package com.example.mysupermarketlist.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.mysupermarketlist.data.repository.FoodRecipesRepository
import com.example.mysupermarketlist.data.repository.Recipe
import com.example.mysupermarketlist.data.repository.StepItem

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
