package com.test.bankdemoapp.common

sealed interface ApiError {
    data object BadRequest : ApiError       // HTTP 400
    data object Unauthorized : ApiError     // HTTP 401
    data object Forbidden : ApiError        // HTTP 403
    data object NotFound : ApiError         // HTTP 404
    data object Network : ApiError
    data object Server : ApiError
    data object Unknown : ApiError
}