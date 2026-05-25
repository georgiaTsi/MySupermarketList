package com.example.mysupermarketlist.data.repository

import com.example.mysupermarketlist.data.local.ToDoDatabaseHelper
import com.example.mysupermarketlist.data.model.ListItemWithSubtitle

class ToDoRepository(
    private val dbHelper: ToDoDatabaseHelper
) {
    fun getItems() = dbHelper.readFromDatabase()
    fun updateItemCheck(item: ListItemWithSubtitle) = dbHelper.updateItemCheckDatabase(item)
    fun updateItemSubtitle(item: ListItemWithSubtitle) = dbHelper.updateItemDateDatabase(item)
    fun deleteChecked() = dbHelper.deleteFromDatabase()
    fun addItem(title: String, date: Long?) = dbHelper.addToDatabase(title, date)
}