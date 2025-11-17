package com.example.oncampus.ui.campus

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.oncampus.data.EventItem
import com.example.oncampus.databinding.ItemCampusEventBinding

class CampusEventAdapter(
    private val onClick: (EventItem) -> Unit = {}
) : RecyclerView.Adapter<CampusEventAdapter.VH>() {

    private var items = emptyList<EventItem>()

    fun submitList(list: List<EventItem>) {
        items = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemCampusEventBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    inner class VH(private val b: ItemCampusEventBinding)
        : RecyclerView.ViewHolder(b.root) {

        fun bind(item: EventItem) {
            b.tvEventTitle.text = item.title
            b.tvEventSubtitle.text = item.category
            b.tvEventDate.text = item.date
            b.root.setOnClickListener { onClick(item) }
        }
    }
}

