package com.example.helpet_android.services

import com.example.helpet_android.models.Article
import com.example.helpet_android.models.ArticleRequest
import com.example.helpet_android.models.AuthResponse
import com.example.helpet_android.models.PageResponse
import com.example.helpet_android.models.RegisterRequest
import com.example.helpet_android.models.SignInRequest
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    @POST("api/auth/sign-in")
    suspend fun signIn(@Body request: SignInRequest): Response<AuthResponse>

    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>

    @GET("api/articles")
    suspend fun getAllArticles(
        @Query("page") page: Int = 0,
        @Query("size") size: Int = 10,
        @Query("searchTerm") searchTerm: String? = null
    ): Response <PageResponse<Article>>

    @GET("api/articles/{id}")
    suspend fun getArticleById(@Path("id") id: Long): Response<Article>

    @POST("api/articles")
    suspend fun createArticle(@Body article: ArticleRequest): Response<Article>

    @PUT("api/articles/id")
    suspend fun updateArticle(
        @Path("id") id: Long,
        @Body article: ArticleRequest
    ): Response<Article>

    @DELETE("api/articles/{id}")
    suspend fun deleteArticle(@Path("id") id: Long): Response<Unit>
}