package com.example.mysupermarketlist.ui.screens

import com.example.mysupermarketlist.ui.components.recycler.ItemsWithSubtitleList
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.mysupermarketlist.ui.components.dialogs.AddItemWithSubtitleDialog
import com.example.mysupermarketlist.ui.components.FabButtons
import com.example.mysupermarketlist.viewmodel.ToDoViewModel

@Composable
fun ToDoScreen(viewModel: ToDoViewModel) {

    val list = viewModel.list

    var showDialog by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {

        Column {
            ItemsWithSubtitleList(
                items = list,
                onUpdate = { updatedItem ->
                    viewModel.updateItemSubtitle(updatedItem)
                },
                onUpdateCheck = { updatedItem ->
                    viewModel.updateItemCheck(updatedItem)
                }
            )
        }

        FabButtons(
            onAdd = { showDialog = true },
            onDelete = {
                viewModel.deleteCheckedItems()
            }
        )
    }

    if (showDialog) {
        AddItemWithSubtitleDialog(
            onDismiss = { showDialog = false },
            onAdd = { text, subtitle ->
                viewModel.addItem(text, subtitle)
                showDialog = false
            }
        )
    }
}