package com.example.mysupermarketlist.data.model

data class ListItem(
    val id: Long? = null,
    val listId: Long? = null,
    val title: String,
    var isChecked: Boolean
)