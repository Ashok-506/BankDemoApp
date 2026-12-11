package com.test.bankdemoapp.domain.model

data class BankAccount(
    val accountId: String,
    val accountType: String,
    val accountNumber: String,
    val balance: String,
    val currency: String,
    val branch: String,
    val ifsc: String,
    val dob: String
)