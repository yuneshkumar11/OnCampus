package com.example.oncampus.data

data class MessageItem(
    val msgId: String = "",
    val senderId: String = "",
    val message: String = "",
    val time: String = "",
    val isSent: Boolean = false,     // true → sent by current user
    val isAi: Boolean = false        // for AI responses
)
