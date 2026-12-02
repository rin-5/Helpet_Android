package com.example.helpet_android.models

enum
data class Article(
    val id: Long,
    val title: String,
    val author: String,
    val category: String,
    val content: String? = null,
    val imageUrl: String? = null
)
