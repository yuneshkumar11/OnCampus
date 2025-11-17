package com.example.oncampus

import android.media.Image
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.oncampus.databinding.ActivityHomeBinding
import com.example.oncampus.ui.campus.CampusFragment
import com.example.oncampus.ui.learning.LearningFragment

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Load default fragment
        loadFragment(CampusFragment())

//        binding.bottomNav.setOnItemSelectedListener { item ->
//            when (item.itemId) {
//                R.id.menu_learning -> {
//                    loadFragment(LearningFragment())
//                    true
//                }
//                R.id.menu_campus -> {
//                    loadFragment(CampusFragment())
//                    true
//                }
//                R.id.menu_chat -> {
//                    loadFragment(ChatFragment())
//                    true
//                }
//                else -> false
//            }
//        }
        val button1= findViewById<ImageView>(R.id.iconLearning)
        val button2= findViewById<ImageView>(R.id.iconCampus)
        val button3= findViewById<ImageView>(R.id.iconChat)

        button1.setOnClickListener {
            loadFragment(LearningFragment())
        }
        button2.setOnClickListener {
            loadFragment(CampusFragment())
        }
        button3.setOnClickListener {
            loadFragment(ChatFragment())
        }

    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }

}
