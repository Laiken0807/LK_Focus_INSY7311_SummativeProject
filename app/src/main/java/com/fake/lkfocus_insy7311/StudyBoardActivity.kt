package com.fake.lkfocus_insy7311

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.fake.lkfocus_insy7311.databinding.ActivityStudyBoardBinding

class StudyBoardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStudyBoardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityStudyBoardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupButtons()
        setupNavigation()
    }

    private fun setupButtons() {
        binding.btnAddTask.setOnClickListener {
            Toast.makeText(this, "Add task selected", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupNavigation() {
        binding.bottomNavigation.navHome.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }

        binding.bottomNavigation.navStudyBoard.setOnClickListener {
            // Already on Study Board screen
        }

        binding.bottomNavigation.navFocus.setOnClickListener {
            startActivity(Intent(this, FocusActivity::class.java))
        }

        binding.bottomNavigation.navProgress.setOnClickListener {
            startActivity(Intent(this, ProgressActivity::class.java))
        }

        binding.bottomNavigation.navRewards.setOnClickListener {
            startActivity(Intent(this, RewardsActivity::class.java))
        }
    }
}