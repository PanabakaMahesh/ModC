package com.example.modc.models

data class Coupon(

    val _id: String,

    val userId: String,

    val brand: String,

    val couponCode: String,

    val offerText: String?,

    val expiry: String?,

    val status: String?

)