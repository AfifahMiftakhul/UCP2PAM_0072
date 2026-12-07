
package com.example.ucp2.repositori

import com.example.ucp2.apiservice.ServiceApiTernak
import com.example.ucp2.modeldata.RequestLogin
import com.example.ucp2.modeldata.RequestRegister

class RepositoryAuth(
    private val api: ServiceApiTernak
) {
    suspend fun register(request: RequestRegister) =
        api.register(request)

    suspend fun login(request: RequestLogin) =
        api.login(request)
}
