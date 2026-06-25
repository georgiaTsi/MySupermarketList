package com.example.mysupermarketlist.data.model

data class NewListItem(
    val id: Long,
    val title: String,
    var items: List<ListItem>
)