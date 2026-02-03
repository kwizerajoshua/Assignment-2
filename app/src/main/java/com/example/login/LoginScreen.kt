package com.example.login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginScreen : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.login_screen)

        val usernameEditText = findViewById<EditText>(R.id.editTextUsername)
        val passwordEditText = findViewById<EditText>(R.id.editTextPassword)
        val loginButton = findViewById<Button>(R.id.buttonLogin)
        val signUpButton = findViewById<Button>(R.id.buttonSignUp)

        loginButton.setOnClickListener {
            val username = usernameEditText.text.toString()
            val password = passwordEditText.text.toString()

            var hasError = false
            if (username.isEmpty()) {
                usernameEditText.error = "Username is required"
                hasError = true
            }
            if (password.isEmpty()) {
                passwordEditText.error = "Password is required"
                hasError = true
            }

            if (!hasError) {
                if (UserData.users.containsKey(username) && UserData.users[username] == password) {
                    val intent = Intent(this, UserDetailsScreen::class.java)
                    intent.putExtra("username", username)
                    startActivity(intent)
                    Toast.makeText(this, "Login successful", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Invalid credentials. Please sign up if you don't have an account.", Toast.LENGTH_LONG).show()
                }
            }
        }

        signUpButton.setOnClickListener {
            val intent = Intent(this, SignUpSreen::class.java)
            startActivity(intent)
        }
    }
}
