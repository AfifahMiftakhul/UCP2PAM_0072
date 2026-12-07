
package com.example.ucp2.modeldata

data class DataUser(
    val id: String? = null,
    val username: String,
    val email: String? = null
)

data class RequestRegister(
    val username: String,
    val email: String,
    val password: String
)

data class RequestLogin(
    val email: String,
    val password: String
)

data class RegisterResponse(
    val message: String,
    val data: DataUser? = null
)

data class LoginResponse(
    val message: String,
    val token: String,
    val user: DataUser? = null
)
