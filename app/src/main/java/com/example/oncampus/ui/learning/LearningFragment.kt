package com.example.oncampus.ui.learning

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.GravityCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.oncampus.R
import com.example.oncampus.data.EventItem
import com.example.oncampus.data.TaskItem
import com.example.oncampus.databinding.FragmentLearningBinding

class LearningFragment : Fragment() {

    private var _binding: FragmentLearningBinding? = null
    private val binding get() = _binding!!

    private val vm: LearningViewModel by viewModels()
    private lateinit var eventAdapter: LearningEventAdapter
    private lateinit var taskAdapter: LearningTaskAdapter
    private lateinit var timetableAdapter: LearningTimetableAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLearningBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        setupToolbar()
        setupDrawer()
        setupRecyclerViews()
        observeViewModel()

        vm.loadSampleData()
    }

    private fun setupToolbar() {
        // Open drawer from hamburger icon
        binding.toolbarLearning.setNavigationOnClickListener {
            binding.learningDrawer.openDrawer(GravityCompat.START)
        }

        // Right logo → DO NOTHING (as you requested)
        binding.toolbarLearning.setOnMenuItemClickListener { false }
    }

    private fun setupDrawer() {
        binding.navLearningMenu.setNavigationItemSelectedListener { item ->

            when (item.itemId) {
                R.id.navTaskSchedule -> {}
                R.id.navNotes -> {}
                R.id.navCampusMap -> {}
                R.id.navQuery -> {}
                R.id.navEmergency -> {}
                R.id.navSettings -> {}
                R.id.navTimetable -> {}
                R.id.navEvents -> {}
                R.id.navHelp -> {}
                R.id.navLogout -> {}
            }

            binding.learningDrawer.closeDrawer(GravityCompat.START)
            true
        }
    }

    private fun setupRecyclerViews() {

        eventAdapter = LearningEventAdapter(emptyList()) {}
        taskAdapter = LearningTaskAdapter(emptyList(), onDelete = { onTaskDelete(it) })
        timetableAdapter = LearningTimetableAdapter(emptyList()) {}

        binding.rvEvents.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.rvEvents.adapter = eventAdapter

        binding.rvTasks.layoutManager = LinearLayoutManager(requireContext())
        binding.rvTasks.adapter = taskAdapter

        binding.rvTimetable.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.rvTimetable.adapter = timetableAdapter
    }

    private fun observeViewModel() {
        vm.events.observe(viewLifecycleOwner) { eventAdapter.update(it) }
        vm.tasks.observe(viewLifecycleOwner) { taskAdapter.update(it) }
        vm.timetable.observe(viewLifecycleOwner) { timetableAdapter.update(it) }
    }

    private fun onTaskDelete(t: TaskItem) {
        vm.deleteTask(t.id)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
