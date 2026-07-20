package com.example.modc.utils.normalizer

object TextNormalizer {

    fun normalize(text: String): String {

        return text
            .replace("\r", "")
            .trim()

    }
}