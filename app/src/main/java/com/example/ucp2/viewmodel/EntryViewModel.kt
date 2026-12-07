
package com.example.ucp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.modeldata.DataHewan
import com.example.ucp2.repositori.RepositoryHewan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class EntryUiState(
    val loading: Boolean = false,
    val success: Boolean = false,
    val message: String = ""
)

class EntryViewModel(
    private val repository: RepositoryHewan
) : ViewModel() {

    private val _uiState = MutableStateFlow(EntryUiState())
    val uiState = _uiState.asStateFlow()

    fun tambahHewan(token: String, hewan: DataHewan) {
        viewModelScope.launch {
            _uiState.value = EntryUiState(loading = true)

            try {
                val response = repository.tambah(token, hewan)

                if (response.isSuccessful) {
                    _uiState.value = EntryUiState(
                        success = true,
                        message = response.body()?.message
                            ?: "Data berhasil ditambahkan"
                    )
                } else {
                    _uiState.value = EntryUiState(
                        message = "Gagal menambahkan data: ${response.code()}"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = EntryUiState(
                    message = e.message ?: "Terjadi kesalahan"
                )
            }
        }
    }

    fun resetState() {
        _uiState.value = EntryUiState()
    }
}
