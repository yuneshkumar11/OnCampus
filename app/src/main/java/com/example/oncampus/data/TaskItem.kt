package com.example.oncampus.data

data class TaskItem(
    val id: String,
    val title: String,
    val dueDate: String,
    val progressPercent: Int, // 0..100
    val status: String // "Pending", "In Progress", etc.
)