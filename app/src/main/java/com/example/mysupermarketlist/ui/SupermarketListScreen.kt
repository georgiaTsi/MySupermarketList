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
import com.example.mysupermarketlist.SupermarketListViewModel

@Composable
fun SupermarketListScreen(viewModel: SupermarketListViewModel) {

    val firstList = viewModel.firstList
    val secondList = viewModel.secondList

    var isOtherTabOpen by remember { mutableStateOf(true) }
    var showDialog by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {

        Column {

            // ========== ΠΡΩΤΗ ΛΙΣΤΑ ==========
            ItemsList(
                items = firstList,
                onClick = { viewModel.updateItem(it) }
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
                    onClick = { viewModel.updateItem(it) }
                )
            }
        }

        // ========== FABs ==========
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
            }
        )
    }
}