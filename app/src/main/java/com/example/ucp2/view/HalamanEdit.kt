
package com.example.ucp2.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.ucp2.modeldata.DataHewan
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanEdit(
    hewan: DataHewan?,
    loading: Boolean,
    message: String,
    onSimpan: (DataHewan) -> Unit,
    onBack: () -> Unit
) {
    var nama by remember(hewan?.id) {
        mutableStateOf(hewan?.nama ?: "")
    }

    var jenis by remember(hewan?.id) {
        mutableStateOf(hewan?.jenis ?: "")
    }

    var tanggal by remember(hewan?.id) {
        mutableStateOf(hewan?.tanggalLahir ?: "")
    }

    var harga by remember(hewan?.id) {
        mutableStateOf(hewan?.harga?.toString() ?: "")
    }

    var status by remember(hewan?.id) {
        mutableStateOf(hewan?.status ?: "tersedia")
    }

    var peringatan by remember { mutableStateOf("") }
    var tampilDatePicker by remember { mutableStateOf(false) }

    val datePickerState = rememberDatePickerState()

    fun formatTanggal(millis: Long): String {
        val formatter = SimpleDateFormat(
            "yyyy-MM-dd",
            Locale.getDefault()
        )
        formatter.timeZone = TimeZone.getTimeZone("UTC")
        return formatter.format(Date(millis))
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        TernakTopAppBar(
            title = "Edit Hewan",
            canNavigateBack = true,
            onBack = onBack
        )

        if (hewan == null) {
            Text("Data hewan belum tersedia")
        } else {
            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = nama,
                onValueChange = {
                    nama = it
                    peringatan = ""
                },
                label = { Text("Nama hewan") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = jenis,
                onValueChange = {
                    jenis = it
                    peringatan = ""
                },
                label = { Text("Jenis hewan") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = tanggal,
                onValueChange = {},
                readOnly = true,
                label = { Text("Tanggal lahir") },
                trailingIcon = {
                    TextButton(
                        onClick = { tampilDatePicker = true }
                    ) {
                        Text("Pilih")
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = harga,
                onValueChange = {
                    if (
                        it.length <= 8 &&
                        it.all { char -> char.isDigit() }
                    ) {
                        harga = it
                        peringatan = ""
                    }
                },
                label = { Text("Harga (Rp)") },
                placeholder = {
                    Text("Minimal 4 digit, maksimal 8 digit")
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(Modifier.height(8.dp))

            Text("Status hewan")

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = status == "tersedia",
                    onClick = { status = "tersedia" }
                )
                Text("Tersedia")

                RadioButton(
                    selected = status == "terjual",
                    onClick = { status = "terjual" }
                )
                Text("Terjual")
            }

            Spacer(Modifier.height(12.dp))

            if (peringatan.isNotBlank()) {
                Text(
                    text = peringatan,
                    color = MaterialTheme.colorScheme.error
                )
                Spacer(Modifier.height(8.dp))
            }

            if (message.isNotBlank()) {
                Text(
                    text = message,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Button(
                onClick = {
                    val nilaiHarga = harga.toIntOrNull()

                    peringatan = when {
                        nama.isBlank() ->
                            "Nama hewan wajib diisi"

                        nama.trim().length < 3 ->
                            "Nama hewan minimal 3 huruf"

                        nama.trim().length > 10 ->
                            "Nama hewan maksimal 10 huruf"

                        jenis.isBlank() ->
                            "Jenis hewan wajib diisi"

                        jenis.trim().length < 3 ->
                            "Jenis hewan minimal 3 huruf"

                        jenis.trim().length > 10 ->
                            "Jenis hewan maksimal 10 huruf"

                        tanggal.isBlank() ->
                            "Tanggal lahir wajib dipilih"

                        harga.isBlank() ->
                            "Harga wajib diisi"

                        harga.length < 4 ->
                            "Harga minimal 4 digit"

                        harga.length > 8 ->
                            "Harga maksimal 8 digit"

                        nilaiHarga == null ->
                            "Harga harus berupa angka"

                        else -> ""
                    }

                    if (peringatan.isBlank() && nilaiHarga != null) {
                        onSimpan(
                            DataHewan(
                                id = hewan.id,
                                nama = nama.trim(),
                                jenis = jenis.trim(),
                                tanggalLahir = tanggal,
                                harga = nilaiHarga,
                                status = status
                            )
                        )
                    }
                },
                enabled = !loading,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (loading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp)
                    )
                } else {
                    Text("Simpan Perubahan")
                }
            }
        }
    }

    if (tampilDatePicker) {
        DatePickerDialog(
            onDismissRequest = {
                tampilDatePicker = false
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let {
                            tanggal = formatTanggal(it)
                            peringatan = ""
                        }
                        tampilDatePicker = false
                    }
                ) {
                    Text("Pilih")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        tampilDatePicker = false
                    }
                ) {
                    Text("Batal")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}
