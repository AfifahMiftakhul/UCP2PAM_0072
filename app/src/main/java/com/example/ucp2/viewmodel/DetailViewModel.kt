
package com.example.ucp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.modeldata.DataHewan
import com.example.ucp2.repositori.RepositoryHewan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class DetailUiState(
    val loading: Boolean = false,
    val data: DataHewan? = null,
    val message: String = ""
)

class DetailViewModel(
    private val repository: RepositoryHewan
) : ViewModel() {

    private val _uiState = MutableStateFlow(DetailUiState())
    val uiState = _uiState.asStateFlow()

    fun loadDetail(token: String, id: Int) {
        viewModelScope.launch {
            _uiState.value = DetailUiState(loading = true)

            try {
                val response = repository.getDetail(token, id)

                if (response.isSuccessful) {
                    _uiState.value = DetailUiState(
                        data = response.body()?.data
                    )
                } else {
                    _uiState.value = DetailUiState(
                        message = "Data tidak ditemukan: ${response.code()}"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = DetailUiState(
                    message = e.message ?: "Terjadi kesalahan"
                )
            }
        }
    }
}
