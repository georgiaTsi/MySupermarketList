package com.example.mysupermarketlist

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