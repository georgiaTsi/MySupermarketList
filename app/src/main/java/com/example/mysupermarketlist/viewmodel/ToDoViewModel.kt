package com.example.mysupermarketlist.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.mysupermarketlist.data.repository.ToDoRepository
import com.example.mysupermarketlist.domain.model.ListWithSubtitleAdapter

class ToDoViewModel(
    private val repository: ToDoRepository
) : ViewModel() {

    var list = mutableStateListOf<ListWithSubtitleAdapter.ListItem>()
        private set

    init {
        loadItems()
    }

    private fun loadItems() {
        list.clear()
        list.addAll(repository.getItems())
    }

    fun updateItem(item: ListWithSubtitleAdapter.ListItem) {
        repository.updateItem(item)
        loadItems()
    }

    fun deleteCheckedItems() {
        repository.deleteChecked()
        loadItems()
    }

    fun addItem(title: String, subtitle: String) {
        repository.addItem(title, subtitle)
        loadItems()
    }
}