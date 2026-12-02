package com.example.helpet_android.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.helpet_android.R
import com.example.helpet_android.models.SignInRequest
import com.example.helpet_android.viewmodel.AuthState
import com.example.helpet_android.viewmodel.AuthViewModel
import com.google.android.material.textfield.TextInputEditText

class SignInActivity: AppCompatActivity() {
    private val viewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.signin)

        val txInpUsername = findViewById<TextInputEditText>(R.id.siFormUsername)
        val txInpPwd = findViewById<TextInputEditText>(R.id.siFormPwd)
        val btnSignIn = findViewById<Button>(R.id.siButton)
        val goToSignUpTxt = findViewById<TextView>(R.id.goToSignUpTxt)

        btnSignIn.setOnClickListener {
            val username = txInpUsername.text?.toString()?.trim().orEmpty()
            val pwd = txInpPwd.text?.toString()?.trim().orEmpty()

            if (username.isEmpty() || pwd.isEmpty()) {
                Toast.makeText(this, "Please, fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewModel.signIn(SignInRequest(username = username, pwd = pwd))
        }

        goToSignUpTxt.setOnClickListener {
            startActivity(Intent(this, SignUpActivity::class.java))
            finish()
        }

        viewModel.authState.observe(this) { state ->
            btnSignIn.isEnabled = state !is AuthState.Loading
            when (state) {
                is AuthState.Success -> {
                    Toast.makeText(this, state.message, Toast.LENGTH_SHORT).show()
                    finish()
                }
                is AuthState.Error -> {
                    Toast.makeText(this, state.message, Toast.LENGTH_SHORT).show()
                }
                else -> Unit
            }
        }
    }
}