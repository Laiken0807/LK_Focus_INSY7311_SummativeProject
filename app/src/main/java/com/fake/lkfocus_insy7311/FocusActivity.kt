package com.fake.lkfocus_insy7311

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.fake.lkfocus_insy7311.databinding.ActivityFocusBinding
import java.util.Locale

class FocusActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFocusBinding
    private var timer: CountDownTimer? = null
    private var isPaused = false
    private var remainingMillis = 18 * 60 * 1000L + 42 * 1000L
    private val totalMillis = 25 * 60 * 1000L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityFocusBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupButtons()
        updateTimerDisplay()
        startTimer()
    }

    private fun setupButtons() {
        binding.btnPause.setOnClickListener {
            if (isPaused) {
                isPaused = false
                binding.btnPause.text = "Ⅱ   Pause"
                startTimer()
            } else {
                isPaused = true
                binding.btnPause.text = "▶   Resume"
                timer?.cancel()
                Toast.makeText(this, "Focus session paused", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnEndSession.setOnClickListener {
            timer?.cancel()
            startActivity(Intent(this, ProgressActivity::class.java))
        }
    }

    private fun startTimer() {
        timer?.cancel()
        timer = object : CountDownTimer(remainingMillis, 1000L) {
            override fun onTick(millisUntilFinished: Long) {
                remainingMillis = millisUntilFinished
                updateTimerDisplay()
            }

            override fun onFinish() {
                remainingMillis = 0L
                updateTimerDisplay()
                Toast.makeText(this@FocusActivity, "Focus session complete", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this@FocusActivity, ProgressActivity::class.java))
            }
        }.start()
    }

    private fun updateTimerDisplay() {
        val minutes = (remainingMillis / 1000) / 60
        val seconds = (remainingMillis / 1000) % 60
        binding.txtTimer.text = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds)
        binding.timerRingView.setProgress(remainingMillis.toFloat() / totalMillis.toFloat())
    }

    override fun onDestroy() {
        super.onDestroy()
        timer?.cancel()
    }
}