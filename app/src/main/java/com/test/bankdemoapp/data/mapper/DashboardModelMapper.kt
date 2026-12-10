package com.test.bankdemoapp.data.mapper

import com.test.bankdemoapp.data.remote.dashboard.BankAccount
import com.test.bankdemoapp.data.remote.dashboard.HomeResDTO
import com.test.bankdemoapp.domain.model.HomeModel

fun HomeResDTO.toDomainDashboardModel(): HomeModel {

    val accounts = if (accountDetails.isNullOrEmpty()) {
        listOf(
            BankAccount(
                accountId = "123456",
                accountType = "Current Account",
                accountNumber = "12345678901234",
                balance = "5,250.00",
                currency = "£",
                branch = "London",
                ifsc = "LB00123456",
                dob = "01 Jan 1990"
            ),
            BankAccount(
                accountId = "789123",
                accountType = "Savings Account",
                accountNumber = "98765432105678",
                balance = "12,750.00",
                currency = "£",
                branch = "Manchester",
                ifsc = "MB0078969",
                dob = "01 Feb 1995"
            )
        )
    } else {
        accountDetails // Or map DTO items to BankAccount if they are different classes
    }

    return HomeModel(
        customerId = id,
        customerName = name.orEmpty(),
        username = username.orEmpty(),
        email = email.orEmpty(),
        phone = phone.orEmpty(),
        address = address,
        acctList = accounts
    )
}