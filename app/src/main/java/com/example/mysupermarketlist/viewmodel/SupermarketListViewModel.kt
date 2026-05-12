package com.example.mysupermarketlist.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.mysupermarketlist.domain.model.ListAdapter
import com.example.mysupermarketlist.data.repository.SupermarketListRepository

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
        loadItems()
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
