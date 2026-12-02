package com.example.helpet_android.models

enum class ArticleCategory {
    Dogs,
    Cats,
    Birds,
    Reptiles,
    Rodent
}
data class Article(
    val id: Long,
    val title: String,
    val author: String,
    val category: ArticleCategory,
    val text: String,
    val imageUrl: String? = null
)
