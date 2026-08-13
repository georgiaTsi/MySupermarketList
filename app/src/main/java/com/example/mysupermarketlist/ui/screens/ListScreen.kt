package com.example.mysupermarketlist.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
    onDelete: (Long) -> Unit,
    onEdit: (Long, String) -> Unit
) {
    val expandedLists = remember { mutableStateMapOf<Long, Boolean>() }

    var showEditDialog by remember { mutableStateOf(false) }
    var editingListId by remember { mutableStateOf<Long?>(null) }
    var editTitle by remember { mutableStateOf("") }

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
                    onAdd = onAddItemToList,
                    onEdit = { id ->
                        editingListId = id
                        editTitle = list.title
                        showEditDialog = true
                    },
                    onDelete = onDelete
                )
            }
        }

        if (showEditDialog) {
            AlertDialog(
                onDismissRequest = {
                    showEditDialog = false
                },
                title = {
                    Text("Rename List")
                },
                text = {
                    OutlinedTextField(
                        value = editTitle,
                        onValueChange = {
                            editTitle = it
                        },
                        label = {
                            Text("List Name")
                        },
                        singleLine = true
                    )
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            editingListId?.let { id ->
                                onEdit(id, editTitle)
                            }
                            showEditDialog = false
                        }
                    ) {
                        Text("Save")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            showEditDialog = false
                        }
                    ) {
                        Text("Cancel")
                    }
                }
            )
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
            onAddItemToList = { _, _ -> },
            onDelete = { _ -> },
            onEdit = { _, _ -> }
        )
    }
}