package com.example.mysupermarketlist

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class SupermarketListViewModel(
    private val repository: SupermarketListRepository
) : ViewModel() {

    var firstList = mutableStateListOf<ListAdapter.ListItem>()
        private set

    var secondList = mutableStateListOf<ListAdapter.ListItem>()
        private set

    init {
        loadItems()
    }

    private fun loadItems() {
        firstList.clear()
        firstList.addAll(repository.getFirstItems())

        secondList.clear()
        secondList.addAll(repository.getSecondItems())
    }

    fun updateItem(item: ListAdapter.ListItem) {
        repository.updateItem(item)
        loadItems() // refresh
    }

    fun deleteCheckedItems() {
        repository.deleteChecked()
        loadItems()
    }

    fun addItem(title: String, isOther: Boolean) {
        repository.addItem(title, isOther)
        loadItems()
    }
}
