
package com.example.ucp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.modeldata.RequestLogin
import com.example.ucp2.repositori.RepositoryAuth
import com.example.ucp2.repositori.SessionManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class LoginUiState(
    val loading: Boolean = false,
    val success: Boolean = false,
    val message: String = ""
)

class LoginViewModel(
    private val repository: RepositoryAuth,
    private val session: SessionManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState = _uiState.asStateFlow()

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _uiState.value = LoginUiState(
                message = "Email dan password wajib diisi"
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = LoginUiState(loading = true)

            try {
                val response = repository.login(
                    RequestLogin(email, password)
                )

                if (response.isSuccessful) {
                    val result = response.body()

                    if (result != null && result.token.isNotBlank()) {
                        session.saveToken(result.token)

                        _uiState.value = LoginUiState(
                            success = true,
                            message = result.message
                        )
                    } else {
                        _uiState.value = LoginUiState(
                            message = "Token login tidak ditemukan"
                        )
                    }
                } else {
                    _uiState.value = LoginUiState(
                        message = "Login gagal. Periksa email dan password."
                    )
                }
            } catch (e: Exception) {
                _uiState.value = LoginUiState(
                    message = e.message ?: "Tidak dapat terhubung ke server"
                )
            }
        }
    }

    fun resetState() {
        _uiState.value = LoginUiState()
    }
}
