package com.example.mysupermarketlist.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.mysupermarketlist.data.repository.ToDoRepository
import com.example.mysupermarketlist.domain.model.ListWithSubtitleAdapter

open class ToDoViewModel(
    private val repository: ToDoRepository
) : ViewModel() {

    var list = mutableStateListOf<ListWithSubtitleAdapter.ListItemWithSubtitle>()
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
                compareBy<ListWithSubtitleAdapter.ListItemWithSubtitle> {

                    // 1. Αν είναι overdue → πάνω
                    if (it.date != null && it.date <= now && it.date != 0L) {
                        0
                    }
                    // 2. Αν έχει ημερομηνία → μετά
                    else if (it.date != null && it.date != 0L) {
                        1
                    }
                    // 3. Αν δεν έχει ημερομηνία → τελευταία
                    else {
                        2
                    }
                }.thenBy {
                    it.date ?: Long.MAX_VALUE
                }
            )
        )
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