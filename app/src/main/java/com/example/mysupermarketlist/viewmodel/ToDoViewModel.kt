package com.example.mysupermarketlist.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.mysupermarketlist.data.repository.ToDoRepository
import com.example.mysupermarketlist.domain.model.ListAdapter

class ToDoViewModel(
    private val repository: ToDoRepository
) : ViewModel() {

    var list = mutableStateListOf<ListAdapter.ListItem>()
        private set

    init {
        loadItems()
    }

    private fun loadItems() {
        list.clear()
        list.addAll(repository.getItems())
    }

    fun updateItem(item: ListAdapter.ListItem) {
        repository.updateItem(item)
        loadItems()
    }

    fun deleteCheckedItems() {
        repository.deleteChecked()
        loadItems()
    }

    fun addItem(title: String) {
        repository.addItem(title)
        loadItems()
    }
}