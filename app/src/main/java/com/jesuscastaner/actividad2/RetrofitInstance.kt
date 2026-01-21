package com.jesuscastaner.actividad2

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Proporciona una instancia de Retrofit para acceder a la API de pilotos de Formula 1.
 */
object RetrofitInstance {

    private const val BASE_URL = "https://api.openf1.org/v1/"

    val api: DriverAPIService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(DriverAPIService::class.java)
    }
}