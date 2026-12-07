
package com.example.ucp2.repositori

import android.content.Context
import com.example.ucp2.apiservice.ServiceApiTernak

interface ContainerApp {
    val repositoryAuth: RepositoryAuth
    val repositoryHewan: RepositoryHewan
}

class DefaultContainerApp : ContainerApp {

    private val api = ServiceApiTernak.create()

    override val repositoryAuth: RepositoryAuth by lazy {
        RepositoryAuth(api)
    }

    override val repositoryHewan: RepositoryHewan by lazy {
        RepositoryHewan(api)
    }
}

class SessionManager(context: Context) {

    private val preferences = context.getSharedPreferences(
        "ternakku_session",
        Context.MODE_PRIVATE
    )

    fun saveToken(token: String) {
        preferences.edit()
            .putString("jwt_token", token)
            .apply()
    }

    fun getToken(): String? {
        return preferences.getString("jwt_token", null)
    }

    fun clearToken() {
        preferences.edit()
            .remove("jwt_token")
            .apply()
    }
}
