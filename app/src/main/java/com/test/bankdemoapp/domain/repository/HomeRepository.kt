package com.test.bankdemoapp.domain.repository

import com.test.bankdemoapp.common.ApiResult
import com.test.bankdemoapp.data.remote.dashboard.BankAccount
import com.test.bankdemoapp.domain.model.HomeModel

interface HomeRepository {
    suspend fun getCustomerDetails(custId: Int): ApiResult<HomeModel>
}
