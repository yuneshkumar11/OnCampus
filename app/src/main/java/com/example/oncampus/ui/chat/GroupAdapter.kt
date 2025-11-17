package com.example.oncampus.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.oncampus.data.GroupItem
import com.example.oncampus.databinding.ChatUserItemBinding

class GroupAdapter(
    private val onClick: (GroupItem) -> Unit
) : RecyclerView.Adapter<GroupAdapter.VH>() {

    private val items = ArrayList<GroupItem>()

    fun update(list: List<GroupItem>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ChatUserItemBinding.inflate(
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

    inner class VH(private val b: ChatUserItemBinding) : RecyclerView.ViewHolder(b.root) {

        fun bind(item: GroupItem) {
            b.tvName.text = item.groupName
            b.tvMessage.text = item.lastMessage
            b.tvTime.text = item.time

            if (item.unreadCount > 0) {
                b.tvUnread.text = item.unreadCount.toString()
                b.tvUnread.visibility = View.VISIBLE
            } else {
                b.tvUnread.visibility = View.GONE
            }

            b.root.setOnClickListener { onClick(item) }
        }
    }
}
