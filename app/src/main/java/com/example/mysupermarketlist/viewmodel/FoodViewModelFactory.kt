package com.example.mysupermarketlist.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.mysupermarketlist.data.repository.FoodRecipesRepository

class FoodViewModelFactory(
    private val repository: FoodRecipesRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return FoodRecipesViewModel(repository) as T
    }
}