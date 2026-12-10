package com.test.bankdemoapp.data.remote.login

import retrofit2.http.Body
import retrofit2.http.POST

interface LoginApi {

    @POST("auth/login")
    suspend fun login(
        @Body request: LoginReqDTO
    ): LoginResDTO
}