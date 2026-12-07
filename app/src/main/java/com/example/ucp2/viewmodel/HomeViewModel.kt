
package com.example.ucp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.modeldata.DataHewan
import com.example.ucp2.repositori.RepositoryHewan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class HomeUiState(
    val loading: Boolean = false,
    val data: List<DataHewan> = emptyList(),
    val message: String = ""
)

class HomeViewModel(
    private val repository: RepositoryHewan
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()

    fun loadHewan(token: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                loading = true,
                message = ""
            )

            try {
                val response = repository.getAll(token)

                if (response.isSuccessful) {
                    _uiState.value = HomeUiState(
                        data = response.body()?.data ?: emptyList()
                    )
                } else {
                    _uiState.value = HomeUiState(
                        message = "Gagal mengambil data: ${response.code()}"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = HomeUiState(
                    message = e.message ?: "Terjadi kesalahan"
                )
            }
        }
    }

    fun hapusHewan(token: String, id: Int) {
        viewModelScope.launch {
            try {
                val response = repository.hapus(token, id)

                if (response.isSuccessful) {
                    loadHewan(token)
                } else {
                    _uiState.value = _uiState.value.copy(
                        message = "Gagal menghapus data: ${response.code()}"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    message = e.message ?: "Terjadi kesalahan"
                )
            }
        }
    }
}
