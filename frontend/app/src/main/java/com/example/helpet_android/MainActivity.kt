package com.example.helpet_android

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.helpet_android.ui.ArticlesActivity
import com.example.helpet_android.ui.SignInActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val userBtn = findViewById<ImageButton>(R.id.user_btn)

        val navbar = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        userBtn.setOnClickListener {
            startActivity(Intent(this, SignInActivity::class.java))
        }

        navbar.selectedItemId = R.id.nav_home

        navbar.setOnItemSelectedListener { item ->
            when(item.itemId) {
                R.id.nav_home -> {
                    true
                }

                R.id.nav_articles -> {
                    startActivity(Intent(this, ArticlesActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}