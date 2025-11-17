package com.example.oncampus

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.oncampus.adapter.GroupAdapter
import com.example.oncampus.data.GroupItem
import com.example.oncampus.databinding.FragmentChatBinding
import com.example.oncampus.popup.CreateGroupDialog
import kotlin.jvm.java

class ChatFragment : Fragment() {

    private var _binding: FragmentChatBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: GroupAdapter

    // DEMO LIST (replace with Firebase later)
    private val demoList = listOf(
        GroupItem(
            id = "g1",
            groupName = "CS Department 2025",
            lastMessage = "Don't forget tomorrow's assignment!",
            time = "2:30 PM",
            unreadCount = 3
        ),
        GroupItem(
            id = "g2",
            groupName = "Project Team Alpha",
            lastMessage = "Meeting scheduled for 4 PM",
            time = "1:15 PM",
            unreadCount = 0
        ),
        GroupItem(
            id = "g3",
            groupName = "Study Group - Math",
            lastMessage = "Anyone free for group study?",
            time = "11:45 AM",
            unreadCount = 1
        ),
        GroupItem(
            id = "g4",
            groupName = "Sports Club",
            lastMessage = "Practice session tomorrow at 6 AM",
            time = "Yesterday",
            unreadCount = 0
        )
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentChatBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupSearch()
        setupClicks()
    }

    private fun setupRecyclerView() {
        adapter = GroupAdapter { group -> openChat(group) }

        binding.rvGroups.layoutManager = LinearLayoutManager(requireContext())
        binding.rvGroups.adapter = adapter

        adapter.update(demoList)
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener { editable: Editable? ->
            val text = editable?.toString()?.trim()?.lowercase() ?: ""
            filterLocalList(text)
        }
    }

    private fun filterLocalList(query: String) {
        if (query.isEmpty()) {
            adapter.update(demoList)
            return
        }
        val filtered = demoList.filter {
            it.groupName.lowercase().contains(query) ||
                    it.lastMessage.lowercase().contains(query)
        }
        adapter.update(filtered)
    }

    private fun setupClicks() {

        // ⭐ Profile click → open ProfileActivity
        binding.imgProfile.setOnClickListener {
            startActivity(Intent(requireContext(), ProfileActivity::class.java))
        }

        // ⭐ Floating + button → show Create Group Popup
        binding.btnCreateGroup.setOnClickListener {
            val dialog = CreateGroupDialog(requireContext())
            dialog.show()
        }
    }

    private fun openChat(group: GroupItem) {
        val intent = Intent(requireContext(), ChatActivity::class.java)
        intent.putExtra("groupName", group.groupName)
        intent.putExtra("groupId", group.id)
        startActivity(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
