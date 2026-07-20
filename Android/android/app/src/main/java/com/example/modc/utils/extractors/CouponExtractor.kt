package com.example.modc.utils.extractors

object CouponExtractor {

    private val patterns = listOf(

        Regex(
            "Voucher\\s*Code\\s*:?\\s*([A-Za-z0-9\\-]+)",
            RegexOption.IGNORE_CASE
        ),

        Regex(
            "Coupon\\s*Code\\s*:?\\s*([A-Za-z0-9\\-]+)",
            RegexOption.IGNORE_CASE
        ),

        Regex(
            "Promo\\s*Code\\s*:?\\s*([A-Za-z0-9\\-]+)",
            RegexOption.IGNORE_CASE
        ),

        Regex(
            "Use\\s*Code\\s*:?\\s*([A-Za-z0-9\\-]+)",
            RegexOption.IGNORE_CASE
        )

    )

    fun extract(text: String): String {

        for (pattern in patterns) {

            val match = pattern.find(text)

            if (match != null) {

                return match.groupValues[1].trim()

            }

        }

        return ""

    }

}