package com.test.bankdemoapp.domain.usecase.home

import com.test.bankdemoapp.common.ApiResult
import com.test.bankdemoapp.domain.model.HomeModel
import com.test.bankdemoapp.domain.repository.HomeRepository
import javax.inject.Inject

class HomeUseCase @Inject constructor(private val repo: HomeRepository) {

    suspend operator fun invoke(custId: Int): ApiResult<HomeModel> {

        return repo.getCustomerDetails(custId)

    }
}
