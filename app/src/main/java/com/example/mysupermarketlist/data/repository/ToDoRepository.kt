package com.example.mysupermarketlist.data.repository

import com.example.mysupermarketlist.data.local.ToDoDatabaseHelper
import com.example.mysupermarketlist.domain.model.ListWithSubtitleAdapter

class ToDoRepository(
    private val dbHelper: ToDoDatabaseHelper
) {
    fun getItems() = dbHelper.readFromDatabase()
    fun updateItemCheck(item: ListWithSubtitleAdapter.ListItem) = dbHelper.updateItemCheckDatabase(item)
    fun updateItemSubtitle(item: ListWithSubtitleAdapter.ListItem) = dbHelper.updateItemSubtitleDatabase(item)
    fun deleteChecked() = dbHelper.deleteFromDatabase()
    fun addItem(title: String, subtitle: String) = dbHelper.addToDatabase(title, subtitle)
}