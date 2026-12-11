package com.test.bankdemoapp.data.remote.dashboard

data class HomeResDTO(
    val id : String,
    val name: String,
    val username: String,
    val email: String,
    val phone: String,
    val address: AddressModelDTO,
    val accountDetails: List<BankAccountDTO> = emptyList()
)
