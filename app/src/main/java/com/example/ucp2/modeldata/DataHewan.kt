
package com.example.ucp2.modeldata

import com.google.gson.annotations.SerializedName

data class DataHewan(
    val id: Int? = null,
    val nama: String,
    val jenis: String,
    @SerializedName("tanggal_lahir")
    val tanggalLahir: String? = null,
    val harga: Int,
    val status: String = "tersedia"
)

data class HewanResponse(
    val success: Boolean,
    val message: String,
    val data: List<DataHewan> = emptyList()
)

data class HewanDetailResponse(
    val success: Boolean,
    val message: String,
    val data: DataHewan? = null
)

data class HapusHewanResponse(
    val success: Boolean,
    val message: String
)
