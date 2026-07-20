package com.example.modc.utils.extractors

object OfferExtractor {

    fun extract(text: String): String {

        val lines = text
            .lines()
            .map { it.trim() }
            .filter { it.isNotEmpty() }

        for (line in lines) {

            if (
                line.contains("voucher", true) ||
                line.contains("google pay", true) ||
                line.contains("expiring", true) ||
                line.contains("voucher code", true) ||
                line.startsWith("http", true)
            ) {
                continue
            }

            return line
        }

        return ""
    }
}