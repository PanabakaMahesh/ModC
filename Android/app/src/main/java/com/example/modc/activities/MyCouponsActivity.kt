package com.example.modc

import android.os.Bundle
import android.widget.Toast

import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

import com.example.modc.adapter.CouponAdapter
import com.example.modc.models.ApiResponse
import com.example.modc.models.Coupon
import com.example.modc.models.CouponsResponse
import com.example.modc.network.RetrofitClient
import com.example.modc.utils.SessionManager

import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MyCouponsActivity : AppCompatActivity() {

    private lateinit var recycler: RecyclerView

    private var coupons =
        mutableListOf<Coupon>()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_my_coupons)

        recycler =
            findViewById(R.id.recyclerCoupons)

        recycler.layoutManager =
            LinearLayoutManager(this)

        loadCoupons()
    }

    private fun loadCoupons() {

        val userId =
            SessionManager(this)
                .getUserId()

        if (userId.isNullOrEmpty()) {

            Toast.makeText(
                this,
                "User not logged in",
                Toast.LENGTH_LONG
            ).show()

            return
        }

        RetrofitClient.api
            .getMyCoupons(userId)
            .enqueue(

                object : Callback<CouponsResponse> {

                    override fun onResponse(
                        call: Call<CouponsResponse>,
                        response: Response<CouponsResponse>
                    ) {

                        if (
                            response.isSuccessful &&
                            response.body() != null
                        ) {

                            coupons.clear()

                            coupons.addAll(
                                response.body()!!.coupons
                            )

                            recycler.adapter =
                                CouponAdapter(
                                    coupons
                                ) { coupon, position ->

                                    coupon._id?.let {

                                        deleteCoupon(
                                            it,
                                            position
                                        )

                                    }

                                }

                        } else {

                            Toast.makeText(
                                this@MyCouponsActivity,
                                "No Coupons Found",
                                Toast.LENGTH_LONG
                            ).show()

                        }

                    }

                    override fun onFailure(
                        call: Call<CouponsResponse>,
                        t: Throwable
                    ) {

                        Toast.makeText(
                            this@MyCouponsActivity,
                            "Error: ${t.message}",
                            Toast.LENGTH_LONG
                        ).show()

                    }

                }

            )

    }

    private fun deleteCoupon(
        couponId: String,
        position: Int
    ) {

        RetrofitClient.api
            .deleteCoupon(couponId)
            .enqueue(

                object : Callback<ApiResponse> {

                    override fun onResponse(
                        call: Call<ApiResponse>,
                        response: Response<ApiResponse>
                    ) {

                        if (
                            response.isSuccessful &&
                            response.body()?.success == true
                        ) {

                            coupons.removeAt(position)

                            recycler.adapter
                                ?.notifyItemRemoved(position)

                            Toast.makeText(
                                this@MyCouponsActivity,
                                "Coupon Deleted",
                                Toast.LENGTH_SHORT
                            ).show()

                        } else {

                            Toast.makeText(
                                this@MyCouponsActivity,
                                "Delete Failed",
                                Toast.LENGTH_SHORT
                            ).show()

                        }

                    }

                    override fun onFailure(
                        call: Call<ApiResponse>,
                        t: Throwable
                    ) {

                        Toast.makeText(
                            this@MyCouponsActivity,
                            "Server Error",
                            Toast.LENGTH_SHORT
                        ).show()

                    }

                }

            )

    }
}