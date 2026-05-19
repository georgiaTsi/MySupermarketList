package com.example.mysupermarketlist.data.repository

import com.example.mysupermarketlist.data.local.ToDoDatabaseHelper
import com.example.mysupermarketlist.domain.model.ListWithSubtitleAdapter

class ToDoRepository(
    private val dbHelper: ToDoDatabaseHelper
) {
    fun getItems() = dbHelper.readFromDatabase()
    fun updateItemCheck(item: ListWithSubtitleAdapter.ListItemWithSubtitle) = dbHelper.updateItemCheckDatabase(item)
    fun updateItemSubtitle(item: ListWithSubtitleAdapter.ListItemWithSubtitle) = dbHelper.updateItemSubtitleDatabase(item)
    fun deleteChecked() = dbHelper.deleteFromDatabase()
    fun addItem(title: String, date: Long?) = dbHelper.addToDatabase(title, date)
}