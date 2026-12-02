package com.example.helpet_android.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.helpet_android.models.RegisterRequest
import com.example.helpet_android.models.SignInRequest
import com.example.helpet_android.network.RetrofitClient
import kotlinx.coroutines.launch

sealed class AuthState {
    object Idle: AuthState()
    object Loading: AuthState()
    data class Success(val message: String) : AuthState()
    data class Error(val message: String) : AuthState()
}

class AuthViewModel: ViewModel() {

    private val _authState = MutableLiveData<AuthState>(AuthState.Idle)
    val authState: LiveData<AuthState> = _authState

    fun signIn(request: SignInRequest) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            try {
                val response = RetrofitClient.apiService.signIn(request)
                if (response.isSuccessful && response.body() != null) {
                    val body = response.body()!!
                    RetrofitClient.saveToken(body.token)
                    _authState.value = AuthState.Success(body.message)
                } else {
                    _authState.value = AuthState.Error("Sign in failed(${response.code()})")
                }
            } catch (e: Exception) {
                _authState.value = AuthState.Error(e.localizedMessage?: "Network Error")
            }
        }
    }

    fun register(request: RegisterRequest) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            try {
                val response = RetrofitClient.apiService.register(request)
                val body = response.body()
                if (response.isSuccessful && response.body() != null) {
                    val body = response.body()!!
                    RetrofitClient.saveToken(body.token)
                    _authState.value = AuthState.Success(body.message)
                } else {
                    _authState.value = AuthState.Error("Sign up failed(${response.code()})")
                }
            } catch (e: Exception) {
                _authState.value = AuthState.Error(e.localizedMessage?: "Network Error")
            }
        }
    }
}