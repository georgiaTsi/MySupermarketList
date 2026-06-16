package com.example.mysupermarketlist.viewmodel

import androidx.lifecycle.ViewModel
import com.example.mysupermarketlist.data.local.ContactsDatabaseHelper
import com.example.mysupermarketlist.data.model.Contacts
import com.example.mysupermarketlist.data.repository.ContactsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ContactsViewModel(
    private val repository: ContactsRepository
) : ViewModel() {

    private val _contacts = MutableStateFlow<Contacts?>(null)
    val contacts: StateFlow<Contacts?> = _contacts

    init {
        loadContacts()
    }

    private fun loadContacts() {
        _contacts.value = repository.getContacts()
    }

    fun updateContacts() {
        val current = _contacts.value ?: Contacts(0, 0, 0)

        val newContacts = Contacts(
            current.right + 1,
            current.left + 1,
            System.currentTimeMillis()
        )

        repository.updateContacts(newContacts)
        _contacts.value = newContacts
    }

    fun updateRight() {
        val current = _contacts.value ?: Contacts(0, 0, 0)

        val newContacts = Contacts(
            current.right + 1,
            current.left,
            current.lastUpdatedDate
        )

        repository.updateContacts(newContacts)
        _contacts.value = newContacts
    }

    fun updateLeft() {
        val current = _contacts.value ?: Contacts(0, 0, 0)

        val newContacts = Contacts(
            current.right,
            current.left + 1,
            current.lastUpdatedDate
        )

        repository.updateContacts(newContacts)
        _contacts.value = newContacts
    }
}