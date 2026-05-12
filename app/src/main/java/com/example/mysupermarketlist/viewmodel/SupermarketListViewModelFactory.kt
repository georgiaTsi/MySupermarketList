package com.example.mysupermarketlist.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.mysupermarketlist.data.repository.SupermarketListRepository

class SupermarketViewModelFactory(
    private val repository: SupermarketListRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return SupermarketListViewModel(repository) as T
    }
}