package com.example.oncampus.popup

import android.app.Dialog
import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.example.oncampus.R

class CreateGroupDialog(context: Context) : Dialog(context) {

    private lateinit var edtGroupName: EditText
    private lateinit var btnAddMembers: Button
    private lateinit var btnCreate: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.dialog_create_group)

        edtGroupName = findViewById(R.id.edtGroupName)
        btnAddMembers = findViewById(R.id.btnAddMembers)
        btnCreate = findViewById(R.id.btnCreateGroup)

        // Step 1: Add members (open user list)
        btnAddMembers.setOnClickListener {
            Toast.makeText(context, "Open user list to select members", Toast.LENGTH_SHORT).show()
            // TODO: open SelectMembersActivity
        }

        // Step 2: Create group
        btnCreate.setOnClickListener {
            val name = edtGroupName.text.toString().trim()

            if (name.isEmpty()) {
                edtGroupName.error = "Enter a group name"
                return@setOnClickListener
            }

            Toast.makeText(context, "Group created: $name", Toast.LENGTH_SHORT).show()

            // TODO: Send invitations to selected users
            dismiss()
        }
    }
}
