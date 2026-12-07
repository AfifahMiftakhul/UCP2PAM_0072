
package com.example.ucp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.modeldata.DataHewan
import com.example.ucp2.repositori.RepositoryHewan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class EditUiState(
    val loading: Boolean = false,
    val success: Boolean = false,
    val message: String = ""
)

class EditViewModel(
    private val repository: RepositoryHewan
) : ViewModel() {

    private val _uiState = MutableStateFlow(EditUiState())
    val uiState = _uiState.asStateFlow()

    fun updateHewan(
        token: String,
        id: Int,
        hewan: DataHewan
    ) {
        viewModelScope.launch {
            _uiState.value = EditUiState(loading = true)

            try {
                val response = repository.update(token, id, hewan)

                if (response.isSuccessful) {
                    _uiState.value = EditUiState(
                        success = true,
                        message = response.body()?.message
                            ?: "Data berhasil diperbarui"
                    )
                } else {
                    _uiState.value = EditUiState(
                        message = "Gagal memperbarui data: ${response.code()}"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = EditUiState(
                    message = e.message ?: "Terjadi kesalahan"
                )
            }
        }
    }

    fun resetState() {
        _uiState.value = EditUiState()
    }
}
