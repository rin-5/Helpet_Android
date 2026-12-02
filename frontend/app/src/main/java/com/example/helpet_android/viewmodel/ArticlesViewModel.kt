package com.example.helpet_android.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.helpet_android.models.Article
import com.example.helpet_android.models.ArticleRequest
import com.example.helpet_android.repository.ArticleRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


data class ArticlesUiState(
    val articles: List<Article> = emptyList(),
    val searchTerm: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val currentPage: Int = 0,
    val isLastPage: Boolean = false
)


class ArticlesViewModel(
    private val repository: ArticleRepository = ArticleRepository()
): ViewModel() {

    private val _uiState = MutableStateFlow(ArticlesUiState())
    val uiState: StateFlow<ArticlesUiState> = _uiState.asStateFlow()

    init {
        loadNextPage()
    }

    fun loadNextPage() {
        val state = _uiState.value
        if (state.isLoading || state.isLastPage) return

        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = null)
            }

            try {
                val response = repository.getArticles(
                    searchTerm = state.searchTerm,
                    page = state.currentPage,
                    size = 20
                )
                val pageData = response.body()
                if (response.isSuccessful && pageData != null) {
                    _uiState.update {
                        it.copy(
                            articles = it.articles + pageData.content,
                            currentPage = pageData.number +1,
                            isLastPage = pageData.last,
                            isLoading = false
                        )
                    }
                } else {
                    _uiState.update {
                        it.copy(isLoading = false, error = "Error loading articles ${response.code()}")
                    }
                }
            }  catch (e: Exception) {
                _uiState.update {
                    it.copy(isLoading = false, error = e.localizedMessage ?: "Network Error")
                }
            }
        }
    }

    fun onSearchTermChanged(newQuery: String) {
        _uiState.update {
            it.copy(
                searchTerm = newQuery,
                articles = emptyList(),
                currentPage = 0,
                isLastPage = false,
                error = null
            )
        }
        loadNextPage()
    }

    fun refreshArticles() {
        val currentQuery = _uiState.value.searchTerm
        _uiState.update { ArticlesUiState(searchTerm = currentQuery)}
        loadNextPage()
    }

    fun createArticle(request: ArticleRequest) {
        viewModelScope.launch {
            val response = repository.createArticle(request)
            if (response.isSuccessful) refreshArticles()
        }
    }

    fun updateArticle(id: Long, request: ArticleRequest) {
        viewModelScope.launch {
            val response = repository.updateArticle(id, request)
            if (response.isSuccessful) refreshArticles()
        }
    }

    fun deleteArticle(id: Long) {
        viewModelScope.launch {
            val response = repository.deleteArticle(id)
            if (response.isSuccessful) {
                _uiState.update { state->
                    state.copy(articles = state.articles.filterNot { it.id == id})
                }
            }
        }
    }
}