package com.example.mysupermarketlist.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mysupermarketlist.data.model.ListItem
import com.example.mysupermarketlist.data.model.NewListItem
import com.example.mysupermarketlist.data.repository.ListRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ListViewModel(
    private val repository: ListRepository
) : ViewModel() {

    private val _lists = MutableStateFlow<List<NewListItem>>(emptyList())
    val lists: StateFlow<List<NewListItem>> = _lists

    init {
        loadLists()
    }

    private fun loadLists() {
        viewModelScope.launch(Dispatchers.IO) {

            val lists = repository.getAllLists()

            val result = lists.map { (listId, title) ->

                val items = repository.getItemsByList(listId).map {
                    ListItem(
                        id = it.first,
                        listId = listId,
                        title = it.second,
                        isChecked = it.third
                    )
                }

                NewListItem(
                    id = listId,
                    title = title,
                    items = items
                )
            }

            _lists.value = result
        }
    }


    // =========================
    // LISTS
    // =========================

    fun addList(title: String) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.addList(title)
            loadLists()
        }
    }

    fun updateList(id: Long, title: String) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.updateList(id, title)
            loadLists()
        }
    }

    fun deleteList(id: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteList(id)
            loadLists()
        }
    }

    fun renameList(id: Long, title: String) {
        repository.renameList(id, title)
    }

    // =========================
    // ITEMS
    // =========================

    fun addItem(listId: Long, title: String) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.addItem(listId, title, false)
            loadLists()
        }
    }

    fun toggleItem(item: ListItem) {
        viewModelScope.launch(Dispatchers.IO) {
            item.id?.let { repository.updateItemChecked(it, !item.isChecked) }
            loadLists()
        }
    }

    fun updateItem(item: ListItem) {
        viewModelScope.launch(Dispatchers.IO) {
            item.id?.let { repository.updateItem(it, item.title, item.isChecked) }
            loadLists()
        }
    }

    fun deleteItem(itemId: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteItem(itemId)
            loadLists()
        }
    }
}