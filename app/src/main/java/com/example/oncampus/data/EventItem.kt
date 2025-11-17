package com.example.oncampus.data

data class EventItem(
    val id: String,
    val category: String,
    val title: String,
    val date: String,
    val imageUrl: String? = null
)