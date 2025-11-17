package com.example.oncampus.ui.learning

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.oncampus.data.TaskItem
import com.example.oncampus.databinding.ItemLearningTaskBinding

class LearningTaskAdapter(
    private var items: List<TaskItem>,
    private val onDelete: (TaskItem) -> Unit = {},
    private val onClick: (TaskItem) -> Unit = {}
) : RecyclerView.Adapter<LearningTaskAdapter.VH>() {

    inner class VH(val b: ItemLearningTaskBinding) :
        RecyclerView.ViewHolder(b.root) {

        fun bind(t: TaskItem) {
            b.tvTaskTitle.text = t.title
            b.tvDueDate.text = "Due: ${t.dueDate}"
            b.tvProgressPercent.text = "${t.progressPercent}%"
            b.progressBar.progress = t.progressPercent

            b.root.setOnClickListener { onClick(t) }
            b.btnDelete.setOnClickListener { onDelete(t) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemLearningTaskBinding.inflate(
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

    fun update(newList: List<TaskItem>) {
        items = newList
        notifyDataSetChanged()
    }
}
