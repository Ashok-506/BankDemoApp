package com.test.bankdemoapp.domain.usecase.login

import com.test.bankdemoapp.common.ApiResult
import com.test.bankdemoapp.domain.model.LoginUser
import com.test.bankdemoapp.domain.repository.LoginRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(private val repo : LoginRepository) {

    suspend operator fun invoke(
        username: String,
        password: String
    ): ApiResult<LoginUser>{

        return repo.callLoginAuth(username.trim(), password)
    }
}