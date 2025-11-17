package com.example.oncampus.ui.campus

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.oncampus.data.TimetableItem
import com.example.oncampus.databinding.ItemCampusTimetableBinding

class CampusTimetableAdapter(
    private val onClick: (TimetableItem) -> Unit
) : RecyclerView.Adapter<CampusTimetableAdapter.VH>() {

    private val items = ArrayList<TimetableItem>()
    fun submitList(list: List<TimetableItem>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemCampusTimetableBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(items[position])
    override fun getItemCount(): Int = items.size

    inner class VH(private val b: ItemCampusTimetableBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(item: TimetableItem) {
            b.tvTimetableTitle.text = item.title
            b.tvTimetableTime.text = item.timeRange
            b.tvTimetableLocation.text = item.location
            b.root.setOnClickListener { onClick(item) }
        }
    }
}
