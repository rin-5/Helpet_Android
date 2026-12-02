package com.example.helpet_android.repository

import com.example.helpet_android.models.Article
import com.example.helpet_android.models.ArticleRequest
import com.example.helpet_android.models.PageResponse
import com.example.helpet_android.network.RetrofitClient
import retrofit2.Response

class ArticleRepository {
    private val api = RetrofitClient.apiService

    suspend fun getArticles(
        searchTerm: String? = null,
        page: Int = 0,
        size: Int = 20
    ): Response<PageResponse<Article>> {
        val cleanQuery = searchTerm?.takeIf { it.isNotBlank() }
        return api.getAllArticles(searchTerm = cleanQuery, page = page, size = size)
    }

    suspend fun createArticle(request: ArticleRequest): Response<Article> {
        return api.createArticle(request)
    }

    suspend fun updateArticle(id: Long, request: ArticleRequest): Response<Article> {
        return api.updateArticle(id, request)
    }

    suspend fun deleteArticle(id: Long): Response<Unit> {
        return api.deleteArticle(id)
    }

}