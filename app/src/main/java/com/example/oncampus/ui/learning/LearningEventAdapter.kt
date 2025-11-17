package com.example.oncampus.ui.learning

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.oncampus.data.EventItem
import com.example.oncampus.databinding.ItemLearningEventBinding

class LearningEventAdapter(
    private var events: List<EventItem>,
    private val onClick: (EventItem) -> Unit = {}
) : RecyclerView.Adapter<LearningEventAdapter.VH>() {

    inner class VH(val b: ItemLearningEventBinding) :
        RecyclerView.ViewHolder(b.root) {

        fun bind(item: EventItem) {
            b.tvCategory.text = item.category
            b.tvEventTitle.text = item.title
            b.tvEventDate.text = item.date
            b.root.setOnClickListener { onClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemLearningEventBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(events[position])
    }

    override fun getItemCount(): Int = events.size

    fun update(newList: List<EventItem>) {
        events = newList
        notifyDataSetChanged()
    }
}
