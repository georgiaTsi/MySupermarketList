package com.example.mysupermarketlist.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.mysupermarketlist.data.repository.ToDoRepository
import com.example.mysupermarketlist.domain.model.ListWithSubtitleAdapter

class ToDoViewModel(
    private val repository: ToDoRepository
) : ViewModel() {

    var list = mutableStateListOf<ListWithSubtitleAdapter.ListItemWithSubtitle>()
        private set

    init {
        loadItems()
    }

    private fun loadItems() {
        list.clear()
        list.addAll(repository.getItems())
    }

    fun updateItemSubtitle(item: ListWithSubtitleAdapter.ListItemWithSubtitle) {
        repository.updateItemSubtitle(item)
        loadItems()
    }

    fun updateItemCheck(item: ListWithSubtitleAdapter.ListItemWithSubtitle) {
        repository.updateItemCheck(item)
        loadItems()
    }

    fun deleteCheckedItems() {
        repository.deleteChecked()
        loadItems()
    }

    fun addItem(title: String, date: Long?) {
        repository.addItem(title, date)
        loadItems()
    }
}