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
import com.example.mysupermarketlist.ListAdapter
import com.example.mysupermarketlist.SupermarketDatabaseHelper


@Composable
fun MainScreen(databaseHelper: SupermarketDatabaseHelper) {

    // datasets (αντί για adapters)
    val firstList = remember {
        mutableStateListOf(*databaseHelper.readFromDatabase().toTypedArray())
    }

    val secondList = remember {
        mutableStateListOf(*databaseHelper.readFromDatabaseOther().toTypedArray())
    }

    var isOtherTabOpen by remember { mutableStateOf(true) }
    var showDialog by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {

        Column {

            // ========== ΠΡΩΤΗ ΛΙΣΤΑ ==========
            ItemsList(
                items = firstList,
                onClick = { databaseHelper.updateDatabase(it) }
            )

            // ========== HEADER "ΑΛΛΑ" ==========
            OtherHeader(
                isOpen = isOtherTabOpen,
                onClick = { isOtherTabOpen = !isOtherTabOpen }
            )

            // ========== ΔΕΥΤΕΡΗ ΛΙΣΤΑ ==========
            if (isOtherTabOpen) {
                ItemsList(
                    items = secondList,
                    onClick = { databaseHelper.updateDatabase(it) }
                )
            }
        }

        // ========== FABs ==========
        FabButtons(
            onAdd = { showDialog = true },
            onDelete = {
                databaseHelper.deleteFromDatabase()
                firstList.apply {
                    clear()
                    addAll(databaseHelper.readFromDatabase())
                }
                secondList.apply {
                    clear()
                    addAll(databaseHelper.readFromDatabaseOther())
                }
            }
        )
    }

    if (showDialog) {
        AddItemDialog(
            onDismiss = { showDialog = false },
            onAdd = { text, isOther ->
                databaseHelper.addToDatabase(text, !isOther)

                if (isOther) {
                    secondList.add(ListAdapter.ListItem(text, false))
                } else {
                    firstList.add(ListAdapter.ListItem(text, false))
                }
            }
        )
    }
}