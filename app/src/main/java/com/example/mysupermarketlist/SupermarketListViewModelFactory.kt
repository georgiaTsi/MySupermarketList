package com.example.mysupermarketlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class SupermarketViewModelFactory(
    private val repository: SupermarketListRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return SupermarketListViewModel(repository) as T
    }
}