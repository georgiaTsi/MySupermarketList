package com.example.mysupermarketlist.ui.components.recycler

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.mysupermarketlist.domain.model.ListWithSubtitleAdapter
import com.example.mysupermarketlist.ui.components.ItemRowWithSubtitle
import com.example.mysupermarketlist.ui.components.dialogs.EditItemDialog

@Composable
fun ItemsWithSubtitleList(
    items: List<ListWithSubtitleAdapter.ListItemWithSubtitle>,
    onUpdate: (ListWithSubtitleAdapter.ListItemWithSubtitle) -> Unit,
    onUpdateCheck: (ListWithSubtitleAdapter.ListItemWithSubtitle) -> Unit
) {
    var selectedItem by remember { mutableStateOf<ListWithSubtitleAdapter.ListItemWithSubtitle?>(null) }

    LazyColumn {
        items(items) { item ->
            ItemRowWithSubtitle(
                item = item,
                onClick = { },
                onCheckedChange = { updated ->
                    onUpdateCheck(updated)
                },
                onEdit = {
                    selectedItem = it
                }
            )
        }
    }

    selectedItem?.let { item ->
        EditItemDialog(
            item = item,
            onDismiss = { selectedItem = null },
            onSave = { updated ->
                onUpdate(updated)
                selectedItem = null
            }
        )
    }
}