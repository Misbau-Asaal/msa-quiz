package com.example.quizapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.quizapp.databinding.ActivityMainBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

// The home screen
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.builtByText.text = getString(R.string.built_by, getString(R.string.developer_name))
        binding.startButton.setOnClickListener {
            startActivity(Intent(this, QuizActivity::class.java))
        }
        binding.aboutButton.setOnClickListener { showAbout() }
    }

    // Runs every time this screen comes back, so the best score is always up to date
    override fun onResume() {
        super.onResume()
        val best = BestScore(this).get()
        binding.bestScoreText.text = if (best < 0) {
            getString(R.string.no_best_score)
        } else {
            getString(R.string.best_score, best, allQuestions.size)
        }
    }

    private fun showAbout() {
        val version = packageManager.getPackageInfo(packageName, 0).versionName
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.app_name)
            .setMessage(
                getString(
                    R.string.about_message,
                    getString(R.string.developer_name),
                    version
                )
            )
            .setPositiveButton(R.string.close, null)
            .show()
    }
}
