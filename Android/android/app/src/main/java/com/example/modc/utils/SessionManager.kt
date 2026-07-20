package com.example.modc.utils

import android.content.Context
import android.content.SharedPreferences

class SessionManager(
    context: Context
) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(
            "modc_session",
            Context.MODE_PRIVATE
        )

    fun saveToken(token: String) {

        prefs.edit()
            .putString("token", token)
            .apply()
    }

    fun getToken(): String? {

        return prefs.getString(
            "token",
            null
        )
    }

    fun saveEmail(email: String) {

        prefs.edit()
            .putString("email", email)
            .apply()
    }

    fun getEmail(): String? {

        return prefs.getString(
            "email",
            null
        )
    }

    fun saveUserId(userId: String) {

        prefs.edit()
            .putString("userId", userId)
            .apply()
    }

    fun getUserId(): String? {

        return prefs.getString(
            "userId",
            null
        )
    }

    fun logout() {

        prefs.edit()
            .clear()
            .apply()
    }
}