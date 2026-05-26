package com.fake.lkfocus_insy7311

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.fake.lkfocus_insy7311.databinding.ActivityProgressBinding

class ProgressActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProgressBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityProgressBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupNavigation()
    }

    private fun setupNavigation() {
        binding.bottomNavigation.navHome.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }

        binding.bottomNavigation.navStudyBoard.setOnClickListener {
            startActivity(Intent(this, StudyBoardActivity::class.java))
        }

        binding.bottomNavigation.navFocus.setOnClickListener {
            startActivity(Intent(this, FocusActivity::class.java))
        }

        binding.bottomNavigation.navProgress.setOnClickListener {
            // Already on Progress screen
        }

        binding.bottomNavigation.navRewards.setOnClickListener {
            startActivity(Intent(this, RewardsActivity::class.java))
        }
    }
}