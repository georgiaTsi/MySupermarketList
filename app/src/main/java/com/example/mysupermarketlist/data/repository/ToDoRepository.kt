package com.example.mysupermarketlist.data.repository

import com.example.mysupermarketlist.data.local.ToDoDatabaseHelper
import com.example.mysupermarketlist.domain.model.ListAdapter

class ToDoRepository(
    private val dbHelper: ToDoDatabaseHelper
) {

    fun getItems() = dbHelper.readFromDatabase()
    fun updateItem(item: ListAdapter.ListItem) = dbHelper.updateDatabase(item)
    fun deleteChecked() = dbHelper.deleteFromDatabase()
    fun addItem(title: String) = dbHelper.addToDatabase(title)
}