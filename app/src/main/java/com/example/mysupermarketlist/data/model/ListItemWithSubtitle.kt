package com.example.mysupermarketlist.data.model

data class ListItemWithSubtitle(
    val id: Long,
    val title: String,
    val date: Long?,
    var isChecked: Boolean
)