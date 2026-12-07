
package com.example.ucp2.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ucp2.modeldata.DataHewan

@Composable
fun HalamanDetail(
    hewan: DataHewan?,
    loading: Boolean,
    message: String,
    onEdit: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        TernakTopAppBar(
            title = "Detail Hewan",
            canNavigateBack = true,
            onBack = onBack
        )

        if (loading) {
            CircularProgressIndicator()
        }

        if (hewan != null) {
            Text("Nama: ${hewan.nama}")
            Text("Jenis: ${hewan.jenis}")
            Text("Tanggal lahir: ${hewan.tanggalLahir ?: "-"}")
            Text("Harga: Rp ${hewan.harga}")
            Text("Status: ${hewan.status}")

            Spacer(Modifier.height(20.dp))

            Button(onClick = onEdit) {
                Text("Edit Data")
            }
        }

        if (message.isNotBlank()) {
            Text(
                text = message,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}
