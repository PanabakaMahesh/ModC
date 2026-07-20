package com.example.modc.models

data class SaveCouponRequest(

    val userId: String,

    val brand: String,

    val couponCode: String,

    val offerText: String,

    val expiry: String

)