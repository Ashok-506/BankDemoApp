package com.test.bankdemoapp.domain.repository

import com.test.bankdemoapp.common.ApiResult
import com.test.bankdemoapp.domain.model.LoginUser

interface LoginRepository {
    suspend fun callLoginAuth(username: String, password: String) : ApiResult<LoginUser>
}