package com.example.modc.utils

import com.example.modc.models.ParsedCoupon
import com.example.modc.utils.extractors.BrandExtractor
import com.example.modc.utils.extractors.CouponExtractor
import com.example.modc.utils.extractors.ExpiryExtractor
import com.example.modc.utils.extractors.OfferExtractor
import com.example.modc.utils.normalizer.TextNormalizer

object CouponParser {

    fun parse(

        rawText: String

    ): ParsedCoupon {

        val text =

            TextNormalizer
                .normalize(rawText)

        val brand =
            BrandExtractor.extract(text)

        val couponCode =
            CouponExtractor.extract(text)

        val offer =
            OfferExtractor.extract(text)

        val expiry =
            ExpiryExtractor.extract(text)

        var confidence = 0

        if (brand.isNotBlank())
            confidence += 25

        if (couponCode.isNotBlank())
            confidence += 40

        if (offer.isNotBlank())
            confidence += 15

        if (expiry.isNotBlank())
            confidence += 20

        return ParsedCoupon(

            brand = brand,

            couponCode = couponCode,

            offer = offer,

            expiry = expiry,

            confidence = confidence

        )
    }
}