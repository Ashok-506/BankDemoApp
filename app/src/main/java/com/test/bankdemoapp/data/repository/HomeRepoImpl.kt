package com.test.bankdemoapp.data.repository

import com.test.bankdemoapp.common.ApiError
import com.test.bankdemoapp.common.ApiResult
import com.test.bankdemoapp.data.mapper.toDomainDashboardModel
import com.test.bankdemoapp.data.remote.dashboard.HomeApi
import com.test.bankdemoapp.data.remote.dashboard.MockAccountData
import com.test.bankdemoapp.domain.model.HomeModel
import com.test.bankdemoapp.domain.repository.HomeRepository
import retrofit2.HttpException
import java.io.IOException
import java.util.concurrent.ConcurrentHashMap
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.coroutines.cancellation.CancellationException

@Singleton
class HomeRepoImpl @Inject constructor(private val homeApi: HomeApi) : HomeRepository {



    override suspend fun getCustomerDetails(custId: Int): ApiResult<HomeModel> {
        return try {
            val response = homeApi.getCustomerDetails(custId)

            val accountDTO =  MockAccountData.getAccountData()
            val domainUser: HomeModel = response.toDomainDashboardModel(accountDTO)

            ApiResult.Success(domainUser)

        } catch (e: CancellationException) {
            throw e
        } catch (e: HttpException) {
            when (e.code()) {
                400 -> ApiResult.Error(ApiError.BadRequest)
                401 -> ApiResult.Error(ApiError.Unauthorized)
                403 -> ApiResult.Error(ApiError.Forbidden)
                404 -> ApiResult.Error(ApiError.NotFound)
                in 500..599 -> ApiResult.Error(ApiError.Server)
                else -> ApiResult.Error(ApiError.Unknown)
            }
        } catch (e: IOException) {
            ApiResult.Error(ApiError.Network)
        } catch (e: Exception) {
            ApiResult.Error(ApiError.Unknown)
        }
    }
}