package com.example.oncampus.data

data class GroupItem(
    val id: String,
    val groupName: String,
    val lastMessage: String,
    val time: String,
    val unreadCount: Int = 0
)
