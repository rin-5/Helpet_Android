package com.example.helpet_android.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.helpet_android.R
import com.example.helpet_android.models.RegisterRequest
import com.example.helpet_android.viewmodel.AuthState
import com.example.helpet_android.viewmodel.AuthViewModel
import com.google.android.material.textfield.TextInputEditText

class SignUpActivity: AppCompatActivity() {
    private val viewModel: AuthViewModel by  viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.signup)

        val txfUsername = findViewById<TextInputEditText>(R.id.suFormUsername)
        val txfMail = findViewById<TextInputEditText>(R.id.suFormMail)
        val txfNombre = findViewById<TextInputEditText>(R.id.suFormName)
        val txfPwd = findViewById<TextInputEditText>(R.id.suFormPwd)
        val btnSignUp = findViewById<Button>(R.id.suButton)
        val goToSignInTxt = findViewById<TextView>(R.id.goToSignInTxt)

        btnSignUp.setOnClickListener {
            val username = txfUsername.text?.toString()?.trim().orEmpty()
            val mail = txfMail.text?.toString()?.trim().orEmpty()
            val nombre = txfNombre.text?.toString()?.trim().orEmpty()
            val pwd = txfPwd.text?.toString()?.trim().orEmpty()

            if (username.isEmpty() || mail.isEmpty() || nombre.isEmpty() || pwd.isEmpty()) {
                Toast.makeText(this,"Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewModel.register(
                RegisterRequest(
                    username = username,
                    nombre = nombre,
                    mail = mail,
                    pwd = pwd
                )
            )
        }

        goToSignInTxt.setOnClickListener {
            startActivity(Intent(this, SignInActivity::class.java))
            finish()
        }

        viewModel.authState.observe(this) { state ->
            btnSignUp.isEnabled = state !is AuthState.Loading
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