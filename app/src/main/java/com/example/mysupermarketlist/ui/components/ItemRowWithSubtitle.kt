package com.example.mysupermarketlist.ui.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.mysupermarketlist.domain.model.ListWithSubtitleAdapter
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ItemRowWithSubtitle(
    item: ListWithSubtitleAdapter.ListItemWithSubtitle,
    onClick: () -> Unit,
    onCheckedChange: (ListWithSubtitleAdapter.ListItemWithSubtitle) -> Unit,
    onEdit: (ListWithSubtitleAdapter.ListItemWithSubtitle) -> Unit
) {
    val isOverdue = item.date != null && item.date <= System.currentTimeMillis()

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 6.dp)
            .combinedClickable(
                onClick = { onClick() },
                onLongClick = { onEdit(item) }
            ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Checkbox(
                checked = item.isChecked,
                onCheckedChange = { isChecked ->
                    onCheckedChange(item.copy(isChecked = isChecked))
                }
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(text = item.title)

                if (item.date != null && item.date != 0.toLong()) {
                    val formatted = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                        .format(Date(item.date))

                    Text(
                        text = formatted,
                        color = if (isOverdue) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Icon(
                imageVector = Icons.Default.Edit,
                contentDescription = "Edit",
                modifier = Modifier.clickable {
                    onEdit(item)
                }
            )
        }
    }
}