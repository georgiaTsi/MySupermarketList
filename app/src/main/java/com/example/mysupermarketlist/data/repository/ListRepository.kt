package com.example.mysupermarketlist.data.repository

import com.example.mysupermarketlist.data.local.ListDatabaseHelper

class ListRepository(
    private val dbHelper: ListDatabaseHelper
) {
    fun addList(title: String) = dbHelper.insertList(title)
    fun getAllLists() = dbHelper.getAllLists()
    fun updateList(id: Long, newTitle: String) = dbHelper.updateList(id, newTitle)
    fun deleteList(id: Long) = dbHelper.deleteList(id)
    fun addItem(listId: Long, title: String, isChecked: Boolean) = dbHelper.insertItem(listId, title, isChecked)
    fun getItemsByList(listId: Long) = dbHelper.getItemsByList(listId)
    fun updateItem(id: Long, title: String, isChecked: Boolean) = dbHelper.updateItem(id, title, isChecked)
    fun updateItemChecked(id: Long, isChecked: Boolean) = dbHelper.updateItemChecked(id, isChecked)
    fun deleteItem(id: Long) = dbHelper.deleteItem(id)
    fun renameList(id: Long, title: String) = dbHelper.renameList(id, title)
}
