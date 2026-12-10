package com.test.bankdemoapp.data.repository

import com.test.bankdemoapp.common.ApiError
import com.test.bankdemoapp.common.ApiResult
import com.test.bankdemoapp.data.mapper.toDomainLoginModel
import com.test.bankdemoapp.data.remote.login.LoginApi
import com.test.bankdemoapp.data.remote.login.LoginResDTO
import com.test.bankdemoapp.domain.model.LoginUser
import com.test.bankdemoapp.domain.repository.LoginRepository
import kotlinx.coroutines.delay
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException
import kotlin.time.Duration.Companion.milliseconds

class LoginRepoImpl @Inject constructor(private val loginApi: LoginApi) : LoginRepository {

    private val validUsers = mapOf(
        "testuser" to "Password123"
    )

    override suspend fun callLoginAuth(
        username: String,
        password: String
    ): ApiResult<LoginUser> {

        return try {

            /* val response = loginApi.login(
                 LoginReqDTO(
                     username = username,
                     password = password
                 )
             )*/
            val validPwd = validUsers[username]
            if (validPwd != null && password == validPwd) {
                val response = LoginResDTO(
                    userid = "1",
                    username = "Bret",
                    accToken = "eyJhbGc.iOiJIUz.InR5cCI"
                )
                // Map API DTO to domain model
                val domainUser: LoginUser = response.toDomainLoginModel()
                delay(2000.milliseconds)
                ApiResult.Success(domainUser)
            } else {
                ApiResult.Error(ApiError.BadRequest)
            }

        } catch (e: CancellationException) {

            throw e

        } catch (e: HttpException) {

            when (e.code()) {

                400 -> ApiResult.Error(
                    ApiError.BadRequest
                )
                401 -> ApiResult.Error(
                    ApiError.Unauthorized
                )

                403 -> ApiResult.Error(
                    ApiError.Forbidden
                )
                404 -> ApiResult.Error(
                    ApiError.NotFound
                )

                in 500..599 -> ApiResult.Error(
                    ApiError.Server
                )

                else -> ApiResult.Error(
                    ApiError.Unknown
                )
            }

        } catch (e: IOException) {
            ApiResult.Error(ApiError.Network)

        } catch (e: Exception) {
            ApiResult.Error(ApiError.Unknown)
        }
    }
}