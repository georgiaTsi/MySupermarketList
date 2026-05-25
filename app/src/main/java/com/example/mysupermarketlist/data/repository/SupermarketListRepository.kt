package com.example.mysupermarketlist.data.repository

import com.example.mysupermarketlist.data.local.SupermarketDatabaseHelper
import com.example.mysupermarketlist.data.model.ListItem

class SupermarketListRepository(
    private val dbHelper: SupermarketDatabaseHelper
) {

    fun getFirstItems() = dbHelper.readFromDatabase()
    fun getSecondItems() = dbHelper.readFromDatabaseOther()
    fun updateItem(item: ListItem) = dbHelper.updateDatabase(item)
    fun deleteChecked() = dbHelper.deleteFromDatabase()
    fun addItem(title: String, isOther: Boolean) =
        dbHelper.addToDatabase(title, isOther)
}