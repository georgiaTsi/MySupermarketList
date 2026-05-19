package com.example.mysupermarketlist.domain.model

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mysupermarketlist.R
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

interface OnItemWithSubtitleClickListener{
    fun onItemClick(item: ListWithSubtitleAdapter.ListItemWithSubtitle)
}

class ListWithSubtitleAdapter(
    private var dataSet: List<ListItemWithSubtitle>,
    private val onItemWithSubtitleClickListener: OnItemWithSubtitleClickListener
) : RecyclerView.Adapter<ListWithSubtitleAdapter.ViewHolder>() {

    data class ListItemWithSubtitle(
        val id: Long,
        val title: String,
        val date: Long?,
        var isChecked: Boolean
    )

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view){
        val textView: TextView = view.findViewById(R.id.textView)
        val subtitleTextView: TextView = view.findViewById(R.id.subtitleTextView)
        val checkBox: CheckBox = view.findViewById(R.id.checkbox)
    }

    override fun onCreateViewHolder(viewGroup: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(viewGroup.context).inflate(R.layout.text_row_with_subtitle_item, viewGroup, false)

        return ViewHolder(view)
    }

    override fun getItemCount() = dataSet.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val formatted = dataSet[position].date?.let { Date(it) }?.let {
            SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                .format(it)
        }

        holder.textView.text = dataSet[position].title
        holder.subtitleTextView.text = formatted
        holder.checkBox.isChecked = dataSet[position].isChecked

        holder.itemView.setOnClickListener{
            dataSet[position].isChecked = !dataSet[position].isChecked

            onItemWithSubtitleClickListener.onItemClick(dataSet[position])

            notifyItemChanged(position)
        }
    }
}
