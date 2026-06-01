package com.example.quizzy

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {
    private lateinit var nameInputBox: EditText
    private lateinit var submitButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        nameInputBox = findViewById(R.id.nameInput)
        submitButton = findViewById(R.id.submitButton)

        submitButton.setOnClickListener {
            if (!nameInputBox.text.isEmpty()) {
                val name = nameInputBox.text.toString()
                val intent = Intent(this@LoginActivity, QuestionsActivity::class.java)
                intent.putExtra(Constants.NAME, name)
                //Toast.makeText(this@LoginActivity, "Hello $name", Toast.LENGTH_SHORT).show()
                startActivity(intent)
            }
            else {
                Toast.makeText(this@LoginActivity, "Type a name please", Toast.LENGTH_SHORT).show()
            }
        }
    }
}