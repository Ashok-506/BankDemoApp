package com.test.bankdemoapp.data.remote.dashboard

import retrofit2.http.GET
import retrofit2.http.Path

interface HomeApi {

    @GET("users/{id}")
    suspend fun getCustomerDetails(
        @Path("id") customerId : Int
    ): HomeResDTO
}