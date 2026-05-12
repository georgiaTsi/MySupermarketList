package com.example.mysupermarketlist.data.repository

import com.example.mysupermarketlist.domain.model.ListAdapter
import com.example.mysupermarketlist.data.local.SupermarketDatabaseHelper

class SupermarketListRepository(
    private val dbHelper: SupermarketDatabaseHelper
) {

    fun getFirstItems() = dbHelper.readFromDatabase()
    fun getSecondItems() = dbHelper.readFromDatabaseOther()
    fun updateItem(item: ListAdapter.ListItem) = dbHelper.updateDatabase(item)
    fun deleteChecked() = dbHelper.deleteFromDatabase()
    fun addItem(title: String, isOther: Boolean) =
        dbHelper.addToDatabase(title, isOther)
}