package com.test.bankdemoapp.data.mapper

import com.test.bankdemoapp.data.remote.dashboard.AddressModelDTO
import com.test.bankdemoapp.data.remote.dashboard.BankAccountDTO
import com.test.bankdemoapp.data.remote.dashboard.HomeResDTO
import com.test.bankdemoapp.data.remote.dashboard.MockAccountData
import com.test.bankdemoapp.domain.model.AddressModel
import com.test.bankdemoapp.domain.model.BankAccount
import com.test.bankdemoapp.domain.model.HomeModel


fun AddressModelDTO.toDomainAddressModel(): AddressModel {

    return AddressModel(
        street = street,
        suite = suite,
        city = city,
        zipcode = zipcode
    )
}

fun BankAccountDTO.toDomainBankModel(): BankAccount {

    return BankAccount(
        accountId = accountId,
        accountType = accountType,
        accountNumber = accountNumber,
        balance = balance,
        currency = currency,
        branch = branch,
        ifsc = ifsc,
        dob = dob
    )
}

fun HomeResDTO.toDomainDashboardModel(accounts: List<BankAccountDTO>): HomeModel {

    return HomeModel(
        customerId = id,
        customerName = name.orEmpty(),
        username = username.orEmpty(),
        email = email.orEmpty(),
        phone = phone.orEmpty(),
        address = address.toDomainAddressModel(),
        acctList = accounts.map { it.toDomainBankModel() }
    )
}