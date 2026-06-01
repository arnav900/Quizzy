package com.example.quizzy

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ResultActivity : AppCompatActivity() {
    private lateinit var nameTextView: TextView
    private lateinit var scoreTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val data = intent.extras
        nameTextView = findViewById(R.id.name)
        scoreTextView = findViewById(R.id.score)

        nameTextView.text = data?.getString(Constants.NAME)
        val message = data?.let {
            val correctAnswers = it.getInt(Constants.CORRECT_ANSWERS)
            val totalQuestions = it.getInt(Constants.TOTAL_QUESTIONS)
            getString(R.string.score, correctAnswers, totalQuestions)
        }
        scoreTextView.text = message
    }
}