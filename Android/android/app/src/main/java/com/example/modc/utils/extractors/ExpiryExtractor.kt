package com.example.modc.utils.extractors

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

object ExpiryExtractor {

    fun extract(text: String): String {

        val regex = Regex(

            "Expiring\\s*in\\s*(\\d+)\\s*days",

            RegexOption.IGNORE_CASE

        )

        val match = regex.find(text)

        if (match != null) {

            val days = match.groupValues[1].toInt()

            val calendar = Calendar.getInstance()

            calendar.add(

                Calendar.DAY_OF_YEAR,

                days

            )

            return SimpleDateFormat(

                "dd-MM-yyyy",

                Locale.getDefault()

            ).format(calendar.time)

        }

        return ""
    }
}