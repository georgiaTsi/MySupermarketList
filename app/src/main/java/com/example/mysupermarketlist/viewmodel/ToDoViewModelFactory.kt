package com.example.mysupermarketlist.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.mysupermarketlist.data.repository.ToDoRepository

class ToDoViewModelFactory(
    private val repository: ToDoRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return ToDoViewModel(repository) as T
    }
}