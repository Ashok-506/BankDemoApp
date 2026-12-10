package com.test.bankdemoapp.data.mapper

import com.test.bankdemoapp.data.remote.login.LoginResDTO
import com.test.bankdemoapp.domain.model.LoginUser

fun LoginResDTO.toDomainLoginModel(): LoginUser {

    return LoginUser(
        userid = userid,
        username = username,
        accToken = accToken
    )
}
