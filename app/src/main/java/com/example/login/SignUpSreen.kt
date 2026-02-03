package com.example.login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SignUpSreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.sign_up_screen)

        val username = findViewById<EditText>(R.id.editTextUsername)
        val password = findViewById<EditText>(R.id.editTextPassword)
        val confirmPassword = findViewById<EditText>(R.id.editTextConfirmPassword)
        val signUpButton = findViewById<Button>(R.id.buttonSignUp)

        signUpButton.setOnClickListener {
            val usernameValue = username.text.toString()
            val passwordValue = password.text.toString()
            val confirmPasswordValue = confirmPassword.text.toString()

            var hasError = false
            if (usernameValue.isEmpty()) {
                username.error = "Username is required"
                hasError = true
            }
            if (passwordValue.isEmpty()) {
                password.error = "Password is required"
                hasError = true
            }
            if (confirmPasswordValue.isEmpty()) {
                confirmPassword.error = "Confirm Password is required"
                hasError = true
            }

            if (!hasError) {
                if (passwordValue == confirmPasswordValue) {
                    UserData.users[usernameValue] = passwordValue
                    val intent = Intent(this, UserDetailsScreen::class.java)
                    intent.putExtra("username", usernameValue)
                    startActivity(intent)
                    Toast.makeText(this, "Sign-up successful", Toast.LENGTH_SHORT).show()
                } else {
                    confirmPassword.error = "Passwords do not match"
                }
            }
        }
    }
}
