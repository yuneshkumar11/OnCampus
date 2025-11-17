package com.example.oncampus.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.oncampus.data.MessageItem
import com.example.oncampus.databinding.ItemMessageReceivedBinding
import com.example.oncampus.databinding.ItemMessageSentBinding

class MessageAdapter : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val messages = ArrayList<MessageItem>()

    companion object {
        private const val TYPE_SENT = 1
        private const val TYPE_RECEIVED = 2
    }

    // Replace entire list (used when loading from DB)
    fun update(list: List<MessageItem>) {
        messages.clear()
        messages.addAll(list)
        notifyDataSetChanged()
    }

    // Add single message (used when sending)
    fun add(message: MessageItem) {
        messages.add(message)
        notifyItemInserted(messages.size - 1)
    }

    // Read-only snapshot
    fun getAll(): List<MessageItem> = ArrayList(messages)

    override fun getItemViewType(position: Int): Int {
        return if (messages[position].isSent) TYPE_SENT else TYPE_RECEIVED
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == TYPE_SENT) {
            val b = ItemMessageSentBinding.inflate(
                LayoutInflater.from(parent.context), parent, false
            )
            SentVH(b)
        } else {
            val b = ItemMessageReceivedBinding.inflate(
                LayoutInflater.from(parent.context), parent, false
            )
            ReceivedVH(b)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val msg = messages[position]
        if (holder is SentVH) holder.bind(msg)
        else if (holder is ReceivedVH) holder.bind(msg)
    }

    override fun getItemCount(): Int = messages.size

    inner class SentVH(private val b: ItemMessageSentBinding) :
        RecyclerView.ViewHolder(b.root) {
        fun bind(m: MessageItem) {
            b.tvMessage.text = m.message
            b.tvTime.text = m.time
        }
    }

    inner class ReceivedVH(private val b: ItemMessageReceivedBinding) :
        RecyclerView.ViewHolder(b.root) {
        fun bind(m: MessageItem) {
            b.tvMessage.text = m.message
            b.tvTime.text = m.time
        }
    }
}
