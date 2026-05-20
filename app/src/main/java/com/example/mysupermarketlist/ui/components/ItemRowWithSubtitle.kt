package com.example.mysupermarketlist.ui.components

import android.text.format.DateUtils.DAY_IN_MILLIS
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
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

    val now = System.currentTimeMillis()

    val isOverdue = item.date != null &&
            item.date < now &&
            !isSameDay(item.date, now)

    val isToday = item.date != null && isSameDay(item.date, now)

    val titleColor by animateColorAsState(
        targetValue = if (item.isChecked)
            Color.Gray
        else
            MaterialTheme.colorScheme.onSurface,
        label = "titleColor"
    )

    val dateColor by animateColorAsState(
        targetValue = when {
            isOverdue -> MaterialTheme.colorScheme.error
            isToday -> Color(0xFFFF9800)
            else -> Color.Gray
        },
        label = "dateColor"
    )

    val alpha by animateFloatAsState(
        targetValue = if (item.isChecked) 0.5f else 1f,
        label = "alpha"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 6.dp)
            .combinedClickable(
                onClick = { onClick() },
                onLongClick = { onEdit(item) }
            ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .alpha(alpha),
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
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.bodyLarge,
                    textDecoration = if (item.isChecked) TextDecoration.LineThrough else null,
                    color = titleColor
                )

                if (item.date != null && item.date != 0L) {
                    val dateText = when {
                        isSameDay(item.date, now) -> "Σήμερα"
                        isSameDay(item.date, now + DAY_IN_MILLIS) -> "Αύριο"
                        else -> SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                            .format(Date(item.date))
                    }

                    Text(
                        text = dateText,
                        style = MaterialTheme.typography.bodySmall,
                        color = dateColor
                    )
                }
            }

            Icon(
                imageVector = Icons.Default.Edit,
                contentDescription = "Edit",
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .clickable {
                    onEdit(item)
                }
            )
        }
    }
}

fun isSameDay(d1: Long, d2: Long): Boolean {
    val c1 = java.util.Calendar.getInstance().apply { timeInMillis = d1 }
    val c2 = java.util.Calendar.getInstance().apply { timeInMillis = d2 }

    return c1.get(java.util.Calendar.YEAR) == c2.get(java.util.Calendar.YEAR) &&
            c1.get(java.util.Calendar.DAY_OF_YEAR) == c2.get(java.util.Calendar.DAY_OF_YEAR)
}

@Preview(showBackground = true)
@Composable
fun ItemRowWithSubtitlePreview() {

    val now = System.currentTimeMillis()
    val itemPast = now - 1 * DAY_IN_MILLIS
    val itemFuture = now + 1 * DAY_IN_MILLIS

    val sampleItemChecked = ListWithSubtitleAdapter.ListItemWithSubtitle(
        id = 1,
        title = "Title checked",
        date = itemPast,
        isChecked = true
    )

    val sampleItemUnchecked = ListWithSubtitleAdapter.ListItemWithSubtitle(
        id = 2,
        title = "Title unchecked",
        date = now,
        isChecked = false
    )

    val sampleItemFuture = ListWithSubtitleAdapter.ListItemWithSubtitle(
        id = 3,
        title = "Title future",
        date = itemFuture,
        isChecked = false
    )

    MaterialTheme {
        Column {
            ItemRowWithSubtitle(
                item = sampleItemChecked,
                onClick = {},
                onCheckedChange = {},
                onEdit = {}
            )
            ItemRowWithSubtitle(
                item = sampleItemUnchecked,
                onClick = {},
                onCheckedChange = {},
                onEdit = {}
            )
            ItemRowWithSubtitle(
                item = sampleItemFuture,
                onClick = {},
                onCheckedChange = {},
                onEdit = {}
            )
        }
    }
}