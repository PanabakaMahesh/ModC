package com.example.modc.models

data class ParsedCoupon(

    val brand: String = "",

    val couponCode: String = "",

    val offer: String = "",

    val expiry: String = "",

    val confidence: Int = 0

)