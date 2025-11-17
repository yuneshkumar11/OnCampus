package com.example.oncampus.ui.campus

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.oncampus.data.TaskItem
import com.example.oncampus.databinding.ItemCampusTaskBinding

class CampusTaskAdapter(
    private val onItemClick: (TaskItem) -> Unit,
    private val onDelete: (TaskItem) -> Unit
) : RecyclerView.Adapter<CampusTaskAdapter.VH>() {

    private val items = ArrayList<TaskItem>()

    fun submitList(list: List<TaskItem>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemCampusTaskBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    inner class VH(private val b: ItemCampusTaskBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(item: TaskItem) {
            b.tvTaskTitle.text = item.title
            b.tvTaskDue.text = "Due: ${item.dueDate}"
            b.tvTaskStatus.text = item.status
            b.progressBar.progress = item.progressPercent
            b.root.setOnClickListener { onItemClick(item) }
            // delete could be bound to a button if you add one
        }
    }
}
