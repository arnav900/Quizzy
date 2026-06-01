package com.example.quizzy

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class QuestionsActivity : AppCompatActivity() {
    private lateinit var greetingTextView: TextView
    private lateinit var questionImage: ImageView
    private lateinit var optionsButtons: Array<Button>
    private lateinit var checkAndNextButton: Button
    private lateinit var progressBar: ProgressBar
    private var name: String? = null
    private var currentQuestionIndex = 0
    private var answerSelected = false
    private var answerChecked = false
    private var selectedOption: Int? = null
    private var correctAnswers: Int = 0


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_questions)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        name = intent.getStringExtra(Constants.NAME)
        //Toast.makeText(this@QuestionsActivity, "Hello $name", Toast.LENGTH_SHORT).show()
        val message = getString(R.string.greeting, name)
        greetingTextView = findViewById(R.id.greeting)
        questionImage = findViewById(R.id.questionImage)
        optionsButtons = arrayOf(findViewById(R.id.option1), findViewById(R.id.option2), findViewById(R.id.option3), findViewById(R.id.option4))
        checkAndNextButton = findViewById(R.id.checkAndNext)
        progressBar = findViewById(R.id.progressBar)

        //Toast.makeText(this@QuestionsActivity, message, Toast.LENGTH_SHORT).show()
        greetingTextView.text = message

        loadQuestions()

        updateUI()
    }

    private fun updateUI() {
        val question = questions[currentQuestionIndex]
        questionImage.setImageResource(question.imageId)
        progressBar.progress++
        optionsButtons.forEachIndexed { optionIndex, button ->
            button.text = question.options[optionIndex]
            button.setBackgroundColor(Color.WHITE)
            button.setTextColor(Color.BLACK)
        }
        checkAndNextButton.text = "Check"
        answerSelected = false
        answerChecked = false
        selectedOption = null

        setupListeners()
    }

    private fun setupListeners() {
        val question = questions[currentQuestionIndex]
        optionsButtons.forEachIndexed { optionIndex, button ->
            button.setOnClickListener {
                selectedOption = optionIndex
                answerSelected = true
            }
        }

        checkAndNextButton.setOnClickListener {
            if (answerSelected && !answerChecked) {
                selectedOption?.let {
                    if (question.checkCorrectAnswer(it)) {
                        optionsButtons[it].setBackgroundColor(Color.GREEN)
                        correctAnswers++
                    }
                    else {
                        optionsButtons[it].setBackgroundColor(Color.RED)
                        optionsButtons[question.correctOption].setBackgroundColor(Color.GREEN)
                    }
                    answerChecked = true
                    checkAndNextButton.text = "Next"
                }
            }
            else if (answerChecked) {
                goToNextQuestion()
            }
            else {
                Toast.makeText(this@QuestionsActivity, "Select an option please", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun goToNextQuestion() {
        currentQuestionIndex++
        if (currentQuestionIndex < questions.size) {
            updateUI()
        }
        else {
            val intent = Intent(this@QuestionsActivity, ResultActivity::class.java)
            intent.putExtra(Constants.NAME, name)
            intent.putExtra(Constants.CORRECT_ANSWERS, correctAnswers)
            intent.putExtra(Constants.TOTAL_QUESTIONS, questions.size)
            startActivity(intent)
        }
    }
}