package com.example.mysupermarketlist.ui.components.recycler

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import com.example.mysupermarketlist.domain.model.ListWithSubtitleAdapter
import com.example.mysupermarketlist.ui.components.ItemRowWithSubtitle

@Composable
fun ItemsWithSubtitleList(
    items: List<ListWithSubtitleAdapter.ListItem>,
    onClick: (ListWithSubtitleAdapter.ListItem) -> Unit
) {
    LazyColumn {
        items(items) { item ->
            ItemRowWithSubtitle(item) { onClick(item) }
        }
    }
}