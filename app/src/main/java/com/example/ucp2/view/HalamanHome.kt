
package com.example.ucp2.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ucp2.modeldata.DataHewan

@Composable
fun HalamanHome(
    loading: Boolean,
    data: List<DataHewan>,
    message: String,
    onTambah: () -> Unit,
    onDetail: (Int) -> Unit,
    onHapus: (Int) -> Unit,
    onLogout: () -> Unit
) {
    Scaffold(
        topBar = {
            TernakTopAppBar(
                title = "Katalog Ternak",
                actions = {
                    TextButton(onClick = onLogout) {
                        Text("Keluar")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onTambah) {
                Text("+")
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            if (loading) {
                CircularProgressIndicator()
            }

            if (message.isNotBlank()) {
                Text(
                    text = message,
                    color = MaterialTheme.colorScheme.error
                )
            }

            if (!loading && data.isEmpty()) {
                Text("Belum ada data hewan")
            }

            LazyColumn {
                items(data) { hewan ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .clickable {
                                hewan.id?.let(onDetail)
                            }
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = hewan.nama,
                                style = MaterialTheme.typography.titleLarge
                            )

                            Text("Jenis: ${hewan.jenis}")
                            Text("Harga: Rp ${hewan.harga}")
                            Text("Status: ${hewan.status}")

                            Row {
                                TextButton(
                                    onClick = {
                                        hewan.id?.let(onDetail)
                                    }
                                ) {
                                    Text("Detail")
                                }

                                TextButton(
                                    onClick = {
                                        hewan.id?.let(onHapus)
                                    }
                                ) {
                                    Text("Hapus")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
