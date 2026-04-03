import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment

@Composable
fun AddItemDialog(
    onDismiss: () -> Unit,
    onAdd: (String, Boolean) -> Unit
) {
    var text by remember { mutableStateOf("") }
    var isOther by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add") },
        text = {
            Column {
                TextField(value = text, onValueChange = { text = it })

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Άλλα")
                    Checkbox(
                        checked = isOther,
                        onCheckedChange = { isOther = it }
                    )
                }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                if (text.isNotBlank()) {
                    onAdd(text, isOther)
                }
                onDismiss()
            }) {
                Text("OK")
            }
        }
    )
}