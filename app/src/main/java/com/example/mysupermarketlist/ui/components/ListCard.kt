package com.example.mysupermarketlist.ui.components

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.mysupermarketlist.data.model.ListItem
import com.example.mysupermarketlist.data.model.NewListItem

@Composable
fun ListCard(
    list: NewListItem,
    isExpanded: Boolean,
    onExpandToggle: () -> Unit,
    onToggle: (ListItem) -> Unit,
    onAdd: (String, Long) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.animateContentSize()) {

            // HEADER
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "${list.title} (${list.items.count { it.isChecked }}/${list.items.size})",
                    style = MaterialTheme.typography.titleMedium
                )
            }

            if (isExpanded) {
                Divider()

                list.items.forEach { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = item.isChecked,
                            onCheckedChange = { onToggle(item) }
                        )

                        Text(
                            text = item.title,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }

                AddItemRow(listId = list.id, onAdd = onAdd)
            }
        }
    }
}
