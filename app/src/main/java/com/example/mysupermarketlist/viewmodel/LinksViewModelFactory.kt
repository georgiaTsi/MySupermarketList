package com.example.mysupermarketlist.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.mysupermarketlist.data.repository.LinksRepository

class LinksViewModelFactory(
    private val repository: LinksRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return LinksViewModel(repository) as T
    }
}