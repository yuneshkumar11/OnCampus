package com.example.oncampus

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.oncampus.databinding.ActivityProfileBinding
import android.widget.TextView

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding
    private val IMAGE_PICK_CODE = 101

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 🔙 Back button
        binding.btnBack.setOnClickListener {
            finish()
        }

        // ✏ Edit profile button
        binding.btnEditProfile.setOnClickListener {
            // Later open EditProfileActivity
            // For now we show placeholder
        }

        // 📷 Edit profile image
        binding.btnEditImage.setOnClickListener {
            pickImageFromGallery()
        }

        // Load dummy user data (replace later with Firebase)
        loadUserInfo()
    }

    private fun loadUserInfo() {

        binding.tvName.text = "John Doe"
        binding.tvRole.text = "Student"

        // ---- Email Row ----
        binding.rowEmail.tvLabel.text = "Email"
        binding.rowEmail.tvValue.text = "john@example.com"

        // ---- Mobile Row ----
        binding.rowMobile.tvLabel.text = "Mobile"
        binding.rowMobile.tvValue.text = "+91 9876543210"

        // ---- Role Row ----
        binding.rowRoleInfo.tvLabel.text = "Role"
        binding.rowRoleInfo.tvValue.text = "Student"
    }


    // -------------------------------
    // Image Picker
    // -------------------------------
    private fun pickImageFromGallery() {
        val intent = Intent(Intent.ACTION_PICK)
        intent.type = "image/*"
        startActivityForResult(intent, IMAGE_PICK_CODE)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (resultCode == Activity.RESULT_OK && requestCode == IMAGE_PICK_CODE) {
            val imageUri: Uri? = data?.data
            imageUri?.let {
                binding.imgProfile.setImageURI(it)
            }
        }
    }
}
