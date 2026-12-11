package com.test.bankdemoapp.data.remote.dashboard


object MockAccountData {

    fun getAccountData(): List<BankAccountDTO> {

        val accounts: List<BankAccountDTO> =
            listOf(
                BankAccountDTO(
                    accountId = "123456",
                    accountType = "Current Account",
                    accountNumber = "12345678901234",
                    balance = "5,250.00",
                    currency = "£",
                    branch = "London",
                    ifsc = "LB00123456",
                    dob = "01 Jan 1990"
                ),
                BankAccountDTO(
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
        return accounts
    }
}