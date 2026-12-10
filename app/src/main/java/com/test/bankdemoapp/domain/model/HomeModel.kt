package com.test.bankdemoapp.domain.model

import com.test.bankdemoapp.data.remote.dashboard.AddressModel
import com.test.bankdemoapp.data.remote.dashboard.BankAccount

data class HomeModel(
    val customerId : String,
    val customerName: String,
    val username: String,
    val email: String,
    val phone: String,
    val address: AddressModel,
    val acctList: List<BankAccount>
)
