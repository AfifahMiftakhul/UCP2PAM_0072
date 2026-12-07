
package com.example.ucp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.modeldata.RequestRegister
import com.example.ucp2.repositori.RepositoryAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class RegisterUiState(
    val loading: Boolean = false,
    val success: Boolean = false,
    val message: String = ""
)

class RegisterViewModel(
    private val repository: RepositoryAuth
) : ViewModel() {

    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState = _uiState.asStateFlow()

    fun register(
        username: String,
        email: String,
        password: String
    ) {
        if (username.isBlank() ||
            email.isBlank() ||
            password.isBlank()
        ) {
            _uiState.value = RegisterUiState(
                message = "Semua data wajib diisi"
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = RegisterUiState(loading = true)

            try {
                val response = repository.register(
                    RequestRegister(username, email, password)
                )

                if (response.isSuccessful) {
                    _uiState.value = RegisterUiState(
                        success = true,
                        message = response.body()?.message
                            ?: "Registrasi berhasil"
                    )
                } else {
                    _uiState.value = RegisterUiState(
                        message = "Registrasi gagal: ${response.code()}"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = RegisterUiState(
                    message = e.message ?: "Tidak dapat terhubung ke server"
                )
            }
        }
    }

    fun resetState() {
        _uiState.value = RegisterUiState()
    }
}
