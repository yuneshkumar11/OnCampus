package com.example.oncampus.ui.learning

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.oncampus.data.EventItem
import com.example.oncampus.data.TaskItem
import com.example.oncampus.data.TimetableItem

class LearningViewModel : ViewModel() {

    private val _events = MutableLiveData<List<EventItem>>(emptyList())
    val events: LiveData<List<EventItem>> = _events

    private val _tasks = MutableLiveData<List<TaskItem>>(emptyList())
    val tasks: LiveData<List<TaskItem>> = _tasks

    private val _timetable = MutableLiveData<List<TimetableItem>>(emptyList())
    val timetable: LiveData<List<TimetableItem>> = _timetable

    // Example: load sample data (replace with repository later)
    fun loadSampleData() {
        _events.value = listOf(
            EventItem("e1","Tech","Workshop: React Basics","Nov 18, 2025"),
            EventItem("e2","Career","Career Fair 2025","Nov 22, 2025"),
            EventItem("e3","Sports","Sports Week","Nov 25, 2025")
        )

        _tasks.value = listOf(
            TaskItem("t1","Complete Data Structures Assignment","Nov 14, 2025",60,"Pending"),
            TaskItem("t2","Read Chapter 5 - Operating Systems","Nov 15, 2025",30,"In Progress"),
            TaskItem("t3","Prepare Presentation for Seminar","Nov 20, 2025",0,"Pending")
        )

        _timetable.value = listOf(
            TimetableItem("tt1","Mathematics","9:00 AM - 10:00 AM","Room 101"),
            TimetableItem("tt2","Physics","10:15 AM - 11:15 AM","Lab 2"),
            TimetableItem("tt3","Web Development","2:00 PM - 3:00 PM","Room 205")
        )
    }

    // basic local updates
    fun deleteTask(taskId: String) {
        _tasks.value = _tasks.value?.filterNot { it.id == taskId }
    }

    fun deleteEvent(eventId: String) {
        _events.value = _events.value?.filterNot { it.id == eventId }
    }

    fun deleteTimetableItem(id: String) {
        _timetable.value = _timetable.value?.filterNot { it.id == id }
    }
}
