package com.example.oncampus

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.oncampus.adapter.MessageAdapter
import com.example.oncampus.data.MessageItem
import com.example.oncampus.databinding.ActivityChatBinding

class ChatActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChatBinding
    private lateinit var adapter: MessageAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChatBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val groupName = intent.getStringExtra("groupName") ?: "Chat"
        binding.tvGroupName.text = groupName

        adapter = MessageAdapter()
        binding.rvMessages.layoutManager = LinearLayoutManager(this)
        binding.rvMessages.adapter = adapter

        binding.btnBack.setOnClickListener { finish() }

        loadDemoMessages()

        binding.btnSend.setOnClickListener {
            val msg = binding.etMessage.text.toString().trim()
            if (msg.isNotEmpty()) {
                sendMessage(msg)
                binding.etMessage.text.clear()
            }
        }
    }

//    private fun loadDemoMessages() {
//        adapter.update(
//            listOf(
//                MessageItem("1", "user2", "Hey, what's up?", "2:30 PM", false),
//                MessageItem("2", "me", "All good!", "2:31 PM", true)
//            )
//        )
//    }
//
//    private fun sendMessage(text: String) {
//        val newList = ArrayList<MessageItem>()
//        newList.addAll((adapter).messages)
//        newList.add(
//            MessageItem(
//                msgId = System.currentTimeMillis().toString(),
//                senderId = "me",
//                message = text,
//                time = "now",
//                isSent = true
//            )
//        )
//        adapter.update(newList)
//        binding.rvMessages.scrollToPosition(newList.size - 1)
//    }
    // inside ChatActivity

    private fun loadDemoMessages() {
        val demo = listOf(
            MessageItem("1", "user2", "Hey, what's up?", "2:30 PM", false),
            MessageItem("2", "me", "All good!", "2:31 PM", true)
        )
        adapter.update(demo)
        binding.rvMessages.scrollToPosition(demo.size - 1)
    }

    private fun sendMessage(text: String) {
        val msg = MessageItem(
            msgId = System.currentTimeMillis().toString(),
            senderId = "me",
            message = text,
            time = "now",
            isSent = true
        )
        // Use adapter.add() instead of touching adapter.messages
        adapter.add(msg)
        binding.rvMessages.scrollToPosition(adapter.itemCount - 1)
    }

}
