package com.fake.lkfocus_insy7311

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.fake.lkfocus_insy7311.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupButtons()
        setupNavigation()
    }

    private fun setupButtons() {
        binding.btnStartFocus.setOnClickListener {
            startActivity(Intent(this, FocusActivity::class.java))
        }
    }

    private fun setupNavigation() {
        binding.bottomNavigation.navHome.setOnClickListener {
            // Already on Home screen
        }

        binding.bottomNavigation.navStudyBoard.setOnClickListener {
            startActivity(Intent(this, StudyBoardActivity::class.java))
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