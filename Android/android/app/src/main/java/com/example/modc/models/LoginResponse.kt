package com.example.modc.models

data class LoginResponse(

    val success: Boolean,

    val token: String?,

    val userId: String?,

    val email: String?,

    val name: String?

)