package com.example.modc

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast

import androidx.appcompat.app.AppCompatActivity

import com.example.modc.models.CouponByBrandResponse
import com.example.modc.network.RetrofitClient
import com.example.modc.utils.SessionManager

import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DashboardActivity : AppCompatActivity() {

    private lateinit var btnAddCoupon: Button
    private lateinit var btnMyCoupons: Button
    private lateinit var btnLogout: Button

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_dashboard)

        btnAddCoupon =
            findViewById(R.id.btnAddCoupon)

        btnMyCoupons =
            findViewById(R.id.btnMyCoupons)

        btnLogout =
            findViewById(R.id.btnLogout)

        // TEMPORARY TEST
        testCouponApi()

        btnAddCoupon.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AddCouponActivity::class.java
                )
            )

        }

        btnMyCoupons.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    MyCouponsActivity::class.java
                )
            )

        }

        btnLogout.setOnClickListener {

            SessionManager(this)
                .logout()

            startActivity(
                Intent(
                    this,
                    LoginActivity::class.java
                )
            )

            finish()

        }

    }


    private fun testCouponApi() {

        RetrofitClient.api
            .getCouponByBrand(
                "USR001",
                "AJIO"
            )
            .enqueue(

                object :
                    Callback<CouponByBrandResponse> {

                    override fun onResponse(
                        call: Call<CouponByBrandResponse>,
                        response: Response<CouponByBrandResponse>
                    ) {

                        if (
                            response.isSuccessful &&
                            response.body() != null
                        ) {

                            val couponCode =
                                response.body()
                                    ?.coupon
                                    ?.couponCode

                            Toast.makeText(
                                this@DashboardActivity,
                                "Coupon: $couponCode",
                                Toast.LENGTH_LONG
                            ).show()

                        } else {

                            Toast.makeText(
                                this@DashboardActivity,
                                "Coupon Not Found",
                                Toast.LENGTH_LONG
                            ).show()

                        }

                    }

                    override fun onFailure(
                        call: Call<CouponByBrandResponse>,
                        t: Throwable
                    ) {

                        Toast.makeText(
                            this@DashboardActivity,
                            "Error: ${t.message}",
                            Toast.LENGTH_LONG
                        ).show()

                    }

                }

            )

    }

}