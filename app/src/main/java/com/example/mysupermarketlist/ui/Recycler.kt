import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import com.example.mysupermarketlist.ListAdapter

@Composable
fun ItemsList(
    items: List<ListAdapter.ListItem>,
    onClick: (ListAdapter.ListItem) -> Unit
) {
    LazyColumn {
        items(items) { item ->
            ItemRow(item) { onClick(item) }
        }
    }
}