package com.example.mysupermarketlist.ui.screens

import com.example.mysupermarketlist.ui.components.recycler.ItemsWithSubtitleList
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.mysupermarketlist.data.repository.ToDoRepository
import com.example.mysupermarketlist.domain.model.ListWithSubtitleAdapter
import com.example.mysupermarketlist.ui.components.dialogs.AddItemWithSubtitleDialog
import com.example.mysupermarketlist.ui.components.FabButtons
import com.example.mysupermarketlist.viewmodel.ToDoViewModel

@Composable
fun ToDoScreen(viewModel: ToDoViewModel) {
    ToDoScreenContent(
        list = viewModel.list,
        onAdd = viewModel::addItem,
        onUpdate = viewModel::updateItemSubtitle,
        onUpdateCheck = viewModel::updateItemCheck,
        onDelete = viewModel::deleteCheckedItems
    )
}

@Composable
fun ToDoScreenContent(
    list: List<ListWithSubtitleAdapter.ListItemWithSubtitle>,
    onAdd: (String, Long?) -> Unit,
    onUpdate: (ListWithSubtitleAdapter.ListItemWithSubtitle) -> Unit,
    onUpdateCheck: (ListWithSubtitleAdapter.ListItemWithSubtitle) -> Unit,
    onDelete: () -> Unit
) {
    var showDialog by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {

        Column {
            ItemsWithSubtitleList(
                items = list,
                onUpdate = onUpdate,
                onUpdateCheck = onUpdateCheck
            )
        }

        FabButtons(
            onAdd = { showDialog = true },
            onDelete = onDelete
        )
    }

    if (showDialog) {
        AddItemWithSubtitleDialog(
            onDismiss = { showDialog = false },
            onAdd = { text, date ->
                onAdd(text, date)
                showDialog = false
            }
        )
    }
}


@Preview(showBackground = true)
@Composable
fun ToDoScreenPreview() {

    val now = System.currentTimeMillis()

    val fakeList = listOf(
        ListWithSubtitleAdapter.ListItemWithSubtitle(
            id = 1,
            title = "Milk",
            date = now,
            isChecked = false
        ),
        ListWithSubtitleAdapter.ListItemWithSubtitle(
            id = 2,
            title = "Overdue",
            date = now - 86_400_000,
            isChecked = false
        ),
        ListWithSubtitleAdapter.ListItemWithSubtitle(
            id = 3,
            title = "Future",
            date = now + 86_400_000,
            isChecked = true
        )
    )

    ToDoScreenContent(
        list = fakeList,
        onAdd = { _, _ -> },
        onUpdate = {},
        onUpdateCheck = {},
        onDelete = {}
    )
}
