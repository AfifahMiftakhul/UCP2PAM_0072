
package com.example.ucp2.apiservice

import com.example.ucp2.modeldata.*
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*

interface ServiceApiTernak {

    @POST("auth/register")
    suspend fun register(
        @Body request: RequestRegister
    ): Response<RegisterResponse>

    @POST("auth/login")
    suspend fun login(
        @Body request: RequestLogin
    ): Response<LoginResponse>

    @GET("hewan")
    suspend fun getAllHewan(
        @Header("Authorization") token: String
    ): Response<HewanResponse>

    @GET("hewan/{id}")
    suspend fun getDetailHewan(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<HewanDetailResponse>

    @POST("hewan")
    suspend fun tambahHewan(
        @Header("Authorization") token: String,
        @Body hewan: DataHewan
    ): Response<HewanDetailResponse>

    @PUT("hewan/{id}")
    suspend fun updateHewan(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Body hewan: DataHewan
    ): Response<HewanDetailResponse>

    @DELETE("hewan/{id}")
    suspend fun hapusHewan(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<HapusHewanResponse>

    companion object {

        private const val BASE_URL =
            "http://192.168.1.9:3000/api/v1/"


        fun create(): ServiceApiTernak {
            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(
                    GsonConverterFactory.create()
                )
                .build()
                .create(ServiceApiTernak::class.java)
        }
    }
}
