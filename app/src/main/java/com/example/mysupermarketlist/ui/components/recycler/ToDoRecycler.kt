package com.example.mysupermarketlist.ui.components.recycler

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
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

@Preview(showBackground = true)
@Composable
fun ItemsWithSubtitleListPreview() {

    val now = System.currentTimeMillis()

    val fakeItems = listOf(
        ListWithSubtitleAdapter.ListItemWithSubtitle(
            id = 1,
            title = "Milk",
            date = now,
            isChecked = false
        ),
        ListWithSubtitleAdapter.ListItemWithSubtitle(
            id = 2,
            title = "Overdue item",
            date = now - 86_400_000,
            isChecked = false
        ),
        ListWithSubtitleAdapter.ListItemWithSubtitle(
            id = 3,
            title = "Checked item",
            date = now + 86_400_000,
            isChecked = true
        )
    )

    MaterialTheme {
        ItemsWithSubtitleList(
            items = fakeItems,
            onUpdate = {},
            onUpdateCheck = {}
        )
    }
}