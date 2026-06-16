package com.example.mysupermarketlist.data.repository

import com.example.mysupermarketlist.data.local.ContactsDatabaseHelper
import com.example.mysupermarketlist.data.model.Contacts

class ContactsRepository(
    private val dbHelper: ContactsDatabaseHelper
) {
    fun getContacts() = dbHelper.readFromDatabase()
    fun updateContacts(contacts: Contacts) = dbHelper.updateDatabase(contacts)
}