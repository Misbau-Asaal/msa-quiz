package com.example.quizapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.quizapp.databinding.ActivityResultBinding

// The results screen
class ResultActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_SCORE = "score"
        const val EXTRA_TOTAL = "total"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val score = intent.getIntExtra(EXTRA_SCORE, 0)
        val total = intent.getIntExtra(EXTRA_TOTAL, allQuestions.size)

        binding.scoreRing.max = total
        binding.scoreRing.setProgressCompat(score, true)
        binding.scoreNumberText.text = score.toString()
        binding.scoreTotalText.text = getString(R.string.score_out_of, total)
        binding.summaryText.text = getString(R.string.result_summary, score, total - score)

        val percent = score * 100 / total
        binding.messageText.setText(
            when {
                percent >= 80 -> R.string.result_excellent
                percent >= 50 -> R.string.result_good
                else -> R.string.result_practise
            }
        )

        // Save the score if it beats the best one so far
        val bestScore = BestScore(this)
        val previousBest = bestScore.get()
        if (score > previousBest) bestScore.save(score)

        binding.bestScoreText.text = if (score > 0 && score > previousBest) {
            getString(R.string.new_best)
        } else {
            getString(R.string.best_score, bestScore.get(), total)
        }

        // Step 10: restart the quiz from the first question with a score of 0
        binding.playAgainButton.setOnClickListener {
            startActivity(Intent(this, QuizActivity::class.java))
            finish()
        }
        binding.homeButton.setOnClickListener { finish() }
    }
}
