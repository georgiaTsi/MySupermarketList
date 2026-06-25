package com.example.mysupermarketlist.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mysupermarketlist.data.model.ListItem
import com.example.mysupermarketlist.data.model.NewListItem
import com.example.mysupermarketlist.ui.components.AddItemDialogNew
import com.example.mysupermarketlist.ui.components.ListCard

@Composable
fun ListScreen(
    lists: List<NewListItem>,
    onToggle: (ListItem) -> Unit,
    onAddList: (String) -> Unit,
    onAddItemToList: (String, Long) -> Unit,
    onDelete: (Long) -> Unit
) {
    val expandedLists = remember { mutableStateMapOf<Long, Boolean>() }

    Column {
        AddItemDialogNew(onAddList)

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(12.dp)
        ) {
            items(
                items = lists,
                key = { it.id }
            ) { list ->
            val isExpanded = expandedLists[list.id] ?: true

                ListCard(
                    list = list,
                    isExpanded = isExpanded,
                    onExpandToggle = {
                        expandedLists[list.id] = !isExpanded
                    },
                    onToggle = onToggle,
                    onAdd = onAddItemToList
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ListScreenPreview() {

    // fake data
    val fakeLists = listOf(
        NewListItem(
            id = 1,
            title = "Super Market",
            items = listOf(
                ListItem(1, 1, "Milk", false),
                ListItem(2, 1, "Bread", true),
                ListItem(3, 1, "Eggs", false)
            )
        ),
        NewListItem(
            id = 2,
            title = "Other",
            items = listOf(
                ListItem(4, 2, "Soap", false),
                ListItem(5, 2, "Shampoo", true)
            )
        )
    )

    MaterialTheme {
        ListScreen(
            lists = fakeLists,
            onToggle = {},
            onAddList = { _ -> },
            onAddItemToList = { _, _ -> }
        ) {
        }
    }
}