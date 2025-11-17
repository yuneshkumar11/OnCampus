package com.example.oncampus.ui.campus

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSnapHelper
import com.example.oncampus.data.EventItem
import com.example.oncampus.data.TaskItem
import com.example.oncampus.data.TimetableItem
import com.example.oncampus.databinding.FragmentCampusBinding

class CampusFragment : Fragment() {

    private var _binding: FragmentCampusBinding? = null
    private val binding get() = _binding!!

    private lateinit var eventsAdapter: CampusEventAdapter
    private lateinit var tasksAdapter: CampusTaskAdapter
    private lateinit var timetableAdapter: CampusTimetableAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCampusBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        // Events list (horizontal)
        eventsAdapter = CampusEventAdapter { event -> onEventClick(event) }
        binding.rvEvents.apply {
            adapter = eventsAdapter
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            val snapHelper = LinearSnapHelper()
            snapHelper.attachToRecyclerView(this)
        }

        // Tasks list (vertical)
        tasksAdapter = CampusTaskAdapter(
            onItemClick = { task -> onTaskClick(task) },
            onDelete = { task -> onTaskDelete(task) }
        )
        binding.rvTasks.apply {
            adapter = tasksAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }

        // Timetable list
        timetableAdapter = CampusTimetableAdapter { tt -> onTimetableClick(tt) }
        binding.rvTimetable.apply {
            adapter = timetableAdapter
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        }

        // load sample data for now
        loadSampleData()
    }

    private fun loadSampleData() {
        val events = listOf(
            EventItem("e1","Tech Fest 2025", "Annual technology festival with workshops and competitions","Nov 20, 2025", null),
            EventItem("e2","Guest Lecture: AI in Education", "Join Dr. Smith for an insightful session on AI applications","Nov 15, 2025", null),
            EventItem("e3","Sports Week","Inter-departmental sports competition starts next week","Nov 25, 2025", null)
        )

        val tasks = listOf(
            TaskItem("t1","Submit Math Assignment","Nov 14, 2025",60,"Pending"),
            TaskItem("t2","Prepare for Physics Quiz","Nov 13, 2025",40,"In Progress"),
            TaskItem("t3","Complete Lab Report","Nov 16, 2025",0,"Pending")
        )

        val timetable = listOf(
            TimetableItem("tt1","Mathematics","9:00 AM - 10:00 AM","Room 101"),
            TimetableItem("tt2","Physics","11:00 AM - 12:00 PM","Lab 2"),
            TimetableItem("tt3","Web Development","2:00 PM - 3:00 PM","Room 205")
        )

        eventsAdapter.submitList(events)
        tasksAdapter.submitList(tasks)
        timetableAdapter.submitList(timetable)
    }

    private fun onEventClick(event: EventItem) {
        // TODO: open event detail
    }

    private fun onTaskClick(task: TaskItem) {
        // TODO: open task editor
    }

    private fun onTaskDelete(task: TaskItem) {
        // TODO: confirm and delete
    }

    private fun onTimetableClick(tt: TimetableItem) {
        // TODO: open timetable detail
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
