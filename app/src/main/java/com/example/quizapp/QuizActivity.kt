package com.example.quizapp

import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.quizapp.databinding.ActivityQuizBinding
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder

// The quiz screen. The step numbers follow the tutorial.
class QuizActivity : AppCompatActivity() {

    // Step 1: view binding gives access to the views without findViewById()
    private lateinit var binding: ActivityQuizBinding
    private lateinit var optionButtons: List<MaterialButton>

    // Step 2: the questions, in a new random order for every round
    private val questions = allQuestions.shuffled()

    // Step 3: the state of the quiz
    private var currentQuestionIndex = 0
    private var score = 0
    private var answered = false // true once the current question has been answered

    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityQuizBinding.inflate(layoutInflater)
        setContentView(binding.root)
        optionButtons = listOf(binding.option1Button, binding.option2Button, binding.option3Button)
        binding.progressBar.max = questions.size

        // Step 11: show the first question
        displayQuestion()

        // Step 12: connect the buttons to the methods
        optionButtons.forEachIndexed { index, button ->
            button.setOnClickListener { checkAnswer(index) }
        }
        binding.closeButton.setOnClickListener { confirmLeave() }
        onBackPressedDispatcher.addCallback(this) { confirmLeave() }
    }

    override fun onDestroy() {
        // Cancel the one-second delay if the player leaves the quiz
        handler.removeCallbacksAndMessages(null)
        super.onDestroy()
    }

    // Step 4: show an option as correct (green with a tick)
    private fun showCorrect(button: MaterialButton) {
        colorButton(button, R.color.correct_green, R.color.correct_green, R.color.white)
        button.setIconResource(R.drawable.ic_check)
    }

    // Step 5: show an option as wrong (red with a cross)
    private fun showWrong(button: MaterialButton) {
        colorButton(button, R.color.wrong_red, R.color.wrong_red, R.color.white)
        button.setIconResource(R.drawable.ic_wrong)
    }

    // Step 6: put all options back to normal for the next question
    private fun resetButtons() {
        for (button in optionButtons) {
            colorButton(button, R.color.white, R.color.line, R.color.ink)
            button.icon = null
        }
    }

    private fun colorButton(button: MaterialButton, background: Int, border: Int, text: Int) {
        button.backgroundTintList = ColorStateList.valueOf(ContextCompat.getColor(this, background))
        button.strokeColor = ColorStateList.valueOf(ContextCompat.getColor(this, border))
        button.setTextColor(ContextCompat.getColor(this, text))
    }

    // Step 7: open the results screen with the final score
    private fun showResults() {
        val intent = Intent(this, ResultActivity::class.java)
        intent.putExtra(ResultActivity.EXTRA_SCORE, score)
        intent.putExtra(ResultActivity.EXTRA_TOTAL, questions.size)
        startActivity(intent)
        finish()
    }

    // Step 8: show the current question and its options
    private fun displayQuestion() {
        val question = questions[currentQuestionIndex]
        binding.progressText.text =
            getString(R.string.question_progress, currentQuestionIndex + 1, questions.size)
        binding.progressBar.setProgressCompat(currentQuestionIndex + 1, true)
        binding.scoreText.text = getString(R.string.current_score, score)
        binding.topicText.text = question.topic
        binding.questionText.text = question.text

        val letters = listOf("A", "B", "C")
        optionButtons.forEachIndexed { index, button ->
            button.text = getString(R.string.option_label, letters[index], question.options[index])
        }
        resetButtons()
        answered = false
    }

    // Step 9: check the selected option, then move on after one second
    private fun checkAnswer(selectedAnswer: Int) {
        // Ignore extra taps, otherwise one question could be scored more than once
        if (answered) return
        answered = true

        val correctAnswer = questions[currentQuestionIndex].correctAnswer
        if (selectedAnswer == correctAnswer) {
            score++
            binding.scoreText.text = getString(R.string.current_score, score)
        } else {
            showWrong(optionButtons[selectedAnswer])
        }
        showCorrect(optionButtons[correctAnswer])

        handler.postDelayed({ nextQuestion() }, 1000)
    }

    private fun nextQuestion() {
        if (currentQuestionIndex < questions.size - 1) {
            currentQuestionIndex++
            displayQuestion()
        } else {
            showResults()
        }
    }

    // Ask before leaving, so a round is not lost by accident
    private fun confirmLeave() {
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.leave_title)
            .setMessage(R.string.leave_message)
            .setNegativeButton(R.string.stay, null)
            .setPositiveButton(R.string.leave) { _, _ -> finish() }
            .show()
    }
}
