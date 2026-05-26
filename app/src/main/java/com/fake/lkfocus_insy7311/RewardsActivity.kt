package com.fake.lkfocus_insy7311

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.fake.lkfocus_insy7311.databinding.ActivityRewardsBinding

class RewardsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRewardsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityRewardsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupButtons()
        setupNavigation()
    }

    private fun setupButtons() {
        binding.btnClaimReward.setOnClickListener {
            Toast.makeText(this, "Daily reward claimed", Toast.LENGTH_SHORT).show()
        }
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
            startActivity(Intent(this, ProgressActivity::class.java))
        }

        binding.bottomNavigation.navRewards.setOnClickListener {
            // Already on Rewards screen
        }
    }
}