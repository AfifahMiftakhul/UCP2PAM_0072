
package com.example.ucp2.repositori

import com.example.ucp2.apiservice.ServiceApiTernak
import com.example.ucp2.modeldata.DataHewan

class RepositoryHewan(
    private val api: ServiceApiTernak
) {
    suspend fun getAll(token: String) =
        api.getAllHewan(token)

    suspend fun getDetail(token: String, id: Int) =
        api.getDetailHewan(token, id)

    suspend fun tambah(
        token: String,
        hewan: DataHewan
    ) = api.tambahHewan(token, hewan)

    suspend fun update(
        token: String,
        id: Int,
        hewan: DataHewan
    ) = api.updateHewan(token, id, hewan)

    suspend fun hapus(token: String, id: Int) =
        api.hapusHewan(token, id)
}
