package com.example.modc

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.modc.utils.SessionManager
import com.example.modc.models.LoginRequest
import com.example.modc.models.LoginResponse
import com.example.modc.network.RetrofitClient

import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText

    private lateinit var btnLogin: Button
    private lateinit var btnRegister: Button

    override fun onCreate(savedInstanceState: Bundle?) {

        val session =
            SessionManager(this)

        if (
            session.getToken() != null
        ) {

            startActivity(
                Intent(
                    this,
                    DashboardActivity::class.java
                )
            )

            finish()

            return
        }

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_login)

        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)

        btnLogin = findViewById(R.id.btnLogin)
        btnRegister = findViewById(R.id.btnRegister)

        btnLogin.setOnClickListener {
            loginUser()
        }

        btnRegister.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    RegisterActivity::class.java
                )
            )

        }
    }

    private fun loginUser() {

        val email =
            etEmail.text.toString().trim()

        val password =
            etPassword.text.toString().trim()

        if (email.isEmpty() || password.isEmpty()) {

            Toast.makeText(
                this,
                "Enter Email and Password",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        val request =
            LoginRequest(email, password)

        RetrofitClient.api
            .login(request)
            .enqueue(
                object : Callback<LoginResponse> {

                    override fun onResponse(
                        call: Call<LoginResponse>,
                        response: Response<LoginResponse>
                    ) {

                        if (
                            response.isSuccessful &&
                            response.body()?.success == true
                        ) {

                            val session =
                                SessionManager(this@LoginActivity)

                            session.saveToken(
                                response.body()?.token ?: ""
                            )

                            session.saveEmail(
                                response.body()?.email ?: ""
                            )

                            session.saveUserId(
                                response.body()?.userId ?: ""
                            )

                            Toast.makeText(
                                this@LoginActivity,
                                "UserId = ${response.body()?.userId}",
                                Toast.LENGTH_LONG
                            ).show()

                            Toast.makeText(
                                this@LoginActivity,
                                "Login Success",
                                Toast.LENGTH_LONG
                            ).show()

                            startActivity(
                                Intent(
                                    this@LoginActivity,
                                    DashboardActivity::class.java
                                )
                            )

                            finish()

                        } else {

                            Toast.makeText(
                                this@LoginActivity,
                                "Invalid Credentials",
                                Toast.LENGTH_LONG
                            ).show()

                        }

                    }

                    override fun onFailure(
                        call: Call<LoginResponse>,
                        t: Throwable
                    ) {

                        Toast.makeText(
                            this@LoginActivity,
                            "Connection Failed",
                            Toast.LENGTH_LONG
                        ).show()

                    }

                }
            )
    }
}