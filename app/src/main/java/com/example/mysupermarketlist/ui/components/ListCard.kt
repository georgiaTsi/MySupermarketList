package com.example.mysupermarketlist.ui.components

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.mysupermarketlist.R
import com.example.mysupermarketlist.data.model.ListItem
import com.example.mysupermarketlist.data.model.NewListItem

@Composable
fun ListCard(
    list: NewListItem,
    isExpanded: Boolean,
    onExpandToggle: () -> Unit,
    onToggle: (ListItem) -> Unit,
    onAdd: (String, Long) -> Unit,
    onEdit: (Long) -> Unit,
    onDelete: (Long) -> Unit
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
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "${list.title} (${list.items.count { it.isChecked }}/${list.items.size})",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f)
                )

                IconButton(
                    onClick = onExpandToggle
                ) {
                    Icon(
                        painter = painterResource(
                            id = if (isExpanded)
                                R.drawable.ic_arrow_up
                            else
                                R.drawable.ic_arrow_down
                        ),
                        contentDescription = null
                    )
                }

                IconButton(
                    onClick = {
                        onEdit(list.id)
                    }
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_edit),
                        contentDescription = "Edit"
                    )
                }

                IconButton(
                    onClick = {
                        onDelete(list.id)
                    }
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_trash),
                        contentDescription = "Delete",
                        tint = Color.Red
                    )
                }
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
