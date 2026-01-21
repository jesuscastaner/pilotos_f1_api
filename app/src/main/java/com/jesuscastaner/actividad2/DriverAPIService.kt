package com.jesuscastaner.actividad2

import retrofit2.Response
import retrofit2.http.GET

/**
 * Interfaz que define la API de pilotos de Formula 1.
 */
interface DriverAPIService {

    @GET("drivers")
    suspend fun getDrivers(): Response<List<Driver>>
}