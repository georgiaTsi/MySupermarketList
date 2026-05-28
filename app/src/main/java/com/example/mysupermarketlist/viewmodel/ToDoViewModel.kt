package com.example.mysupermarketlist.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.mysupermarketlist.data.model.ListItemWithSubtitle
import com.example.mysupermarketlist.data.repository.ToDoRepository

open class ToDoViewModel(
    private val repository: ToDoRepository
) : ViewModel() {

    var list = mutableStateListOf<ListItemWithSubtitle>()
        private set

    init {
        loadItems()
    }

    private fun loadItems() {
        val items = repository.getItems()

        list.clear()

        val now = System.currentTimeMillis()

        list.addAll(
            items.sortedWith(
                compareBy<ListItemWithSubtitle> {
                    when {
                        it.isOverdue(now) -> 0
                        it.date != null && it.date != 0L -> 1
                        else -> 2
                    }
                }
                    .thenBy {
                        if (it.isOverdue(now)) it.isChecked else false
                    }
                    .thenBy {
                        it.date ?: Long.MAX_VALUE
                    }
            )
        )
    }

    private fun ListItemWithSubtitle.isOverdue(now: Long): Boolean {
        return date != null && date != 0L && date <= now
    }

    fun updateItemSubtitle(item: ListItemWithSubtitle) {
        repository.updateItemSubtitle(item)
        loadItems()
    }

    fun updateItemCheck(item: ListItemWithSubtitle) {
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