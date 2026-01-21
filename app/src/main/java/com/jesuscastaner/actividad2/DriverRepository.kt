package com.jesuscastaner.actividad2

import retrofit2.Response

class DriverRepository {

    suspend fun getDrivers() : Response<List<Driver>> {
        return RetrofitInstance.api.getDrivers()
    }
}