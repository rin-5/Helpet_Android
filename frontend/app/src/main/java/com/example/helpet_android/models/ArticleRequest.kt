package com.example.helpet_android.models

data class ArticleRequest(
    val title: String,
    val author: String,
    val category: ArticleCategory,
    val text: String,
    val imageUrl: String? = null
)
