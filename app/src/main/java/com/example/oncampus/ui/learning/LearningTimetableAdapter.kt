package com.example.oncampus.ui.learning

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.oncampus.data.TimetableItem
import com.example.oncampus.databinding.ItemLearningTimetableBinding

class LearningTimetableAdapter(
    private var items: List<TimetableItem>,
    private val onClick: (TimetableItem) -> Unit = {}
) : RecyclerView.Adapter<LearningTimetableAdapter.VH>() {

    inner class VH(val b: ItemLearningTimetableBinding) :
        RecyclerView.ViewHolder(b.root) {

        fun bind(t: TimetableItem) {
            b.tvTitle.text = t.title
            b.tvTime.text = t.timeRange
            b.tvLocation.text = t.location
            b.root.setOnClickListener { onClick(t) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemLearningTimetableBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    fun update(newList: List<TimetableItem>) {
        items = newList
        notifyDataSetChanged()
    }
}
