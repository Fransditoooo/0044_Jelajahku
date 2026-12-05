package com.example.jelajahku.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jelajahku.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(private val repository: AuthRepository? = null) : ViewModel() {
    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn
    private val _message = MutableStateFlow("")
    val message: StateFlow<String> = _message
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun login(email: String, password: String, onComplete: (Boolean) -> Unit = {}) {
        val authRepository = repository ?: run { _message.value = "Sesi autentikasi belum dikonfigurasi"; onComplete(false); return }
        viewModelScope.launch {
            _isLoading.value = true
            val result = authRepository.login(email, password)
            _isLoading.value = false
            _isLoggedIn.value = result.success
            _message.value = result.message
            onComplete(result.success)
        }
    }

    fun logout() { repository?.logout(); _isLoggedIn.value = false; _message.value = "" }
}
