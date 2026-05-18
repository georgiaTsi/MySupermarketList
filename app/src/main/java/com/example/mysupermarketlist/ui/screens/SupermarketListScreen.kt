package com.example.mysupermarketlist.ui.screens

import com.example.mysupermarketlist.ui.components.dialogs.AddItemDialog
import com.example.mysupermarketlist.ui.components.FabButtons
import com.example.mysupermarketlist.ui.components.recycler.ItemsList
import com.example.mysupermarketlist.ui.components.OtherHeader
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.mysupermarketlist.viewmodel.SupermarketListViewModel

@Composable
fun SupermarketListScreen(viewModel: SupermarketListViewModel) {

    val firstList = viewModel.firstList
    val secondList = viewModel.secondList

    var isOtherTabOpen by remember { mutableStateOf(true) }
    var showDialog by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {

        Column {
            ItemsList(
                items = firstList,
                onClick = { item ->
                    viewModel.updateItem(
                        item.copy(isChecked = !item.isChecked)
                    )
                }
            )

            OtherHeader(
                isOpen = isOtherTabOpen,
                onClick = { isOtherTabOpen = !isOtherTabOpen }
            )

            if (isOtherTabOpen) {
                ItemsList(
                    items = secondList,
                    onClick = { item ->
                        viewModel.updateItem(
                            item.copy(isChecked = !item.isChecked)
                        )
                    }
                )
            }
        }

        FabButtons(
            onAdd = { showDialog = true },
            onDelete = {
                viewModel.deleteCheckedItems()
            }
        )
    }

    if (showDialog) {
        AddItemDialog(
            onDismiss = { showDialog = false },
            onAdd = { text, isOther ->
                viewModel.addItem(text, isOther)
                showDialog = false
            },
            isOtherVisible = true
        )
    }
}