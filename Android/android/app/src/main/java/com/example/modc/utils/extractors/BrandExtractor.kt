package com.example.modc.utils.extractors

object BrandExtractor {

    fun extract(text: String): String {

        val patterns = listOf(

            Regex(
                "like this\\s*(.*?)\\s*voucher",
                RegexOption.IGNORE_CASE
            ),

            Regex(
                "this\\s*(.*?)\\s*coupon",
                RegexOption.IGNORE_CASE
            ),

            Regex(
                "for\\s*(.*?)\\s*on",
                RegexOption.IGNORE_CASE
            )

        )

        for (pattern in patterns) {

            val match = pattern.find(text)

            if (match != null) {

                return match.groupValues[1]

                    .trim()

            }
        }

        return ""
    }
}