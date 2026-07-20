package com.example.modc

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.modc.models.ApiResponse
import com.example.modc.models.SaveCouponRequest
import com.example.modc.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import com.example.modc.utils.SessionManager
import android.app.DatePickerDialog
import java.util.Calendar
class AddCouponActivity : AppCompatActivity() {

    private lateinit var etBrand: EditText

    private lateinit var etCouponCode: EditText

    private lateinit var etOfferText: EditText

    private lateinit var etExpiryDate: EditText

    private lateinit var btnSaveCoupon: Button

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_add_coupon)

        etBrand =
            findViewById(R.id.etBrand)

        etCouponCode =
            findViewById(R.id.etCouponCode)

        etOfferText =
            findViewById(R.id.etOfferText)

        etExpiryDate =
            findViewById(R.id.etExpiryDate)

        etExpiryDate.isFocusable = false

        etExpiryDate.setOnClickListener {

            val calendar = Calendar.getInstance()

            val year = calendar.get(Calendar.YEAR)

            val month = calendar.get(Calendar.MONTH)

            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePicker = DatePickerDialog(

                this,

                { _, selectedYear,
                  selectedMonth,
                  selectedDay ->

                    val selectedDate = String.format(
                        "%02d-%02d-%04d",
                        selectedDay,
                        selectedMonth + 1,
                        selectedYear
                    )

                    etExpiryDate.setText(selectedDate)

                },

                year,

                month,

                day

            )

            datePicker.datePicker.minDate =
                System.currentTimeMillis()

            datePicker.show()

        }

        btnSaveCoupon =
            findViewById(R.id.btnSaveCoupon)

        // Receive parsed data

        val brand =
            intent.getStringExtra("brand")

        val couponCode =
            intent.getStringExtra("couponCode")

        val expiry =
            intent.getStringExtra("expiry")

        val offer =
            intent.getStringExtra("offer")

        // Auto Fill Fields

        etBrand.setText(
            brand ?: ""
        )

        etCouponCode.setText(
            couponCode ?: ""
        )

        etExpiryDate.setText(
            expiry ?: ""
        )

        etOfferText.setText(
            offer ?: ""
        )

        btnSaveCoupon.setOnClickListener {

            saveCoupon()

        }
    }

    private fun saveCoupon() {

        val brand =
            etBrand.text.toString().trim()

        val couponCode =
            etCouponCode.text.toString().trim()

        val offerText =
            etOfferText.text.toString().trim()

        val expiry =
            etExpiryDate.text.toString().trim()

        if (
            brand.isEmpty() ||
            couponCode.isEmpty() ||
            expiry.isEmpty()
        ) {

            Toast.makeText(
                this,
                "Fill all required fields",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        val userId =
            SessionManager(this)
                .getUserId()

        if (userId.isNullOrEmpty()) {

            Toast.makeText(
                this,
                "User Session Expired",
                Toast.LENGTH_LONG
            ).show()

            return
        }

        val request =
            SaveCouponRequest(

                userId = userId,

                brand = brand,

                couponCode = couponCode,

                offerText = offerText,

                expiry = expiry

            )

        RetrofitClient.api
            .saveCoupon(request)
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

                            AlertDialog.Builder(
                                this@AddCouponActivity
                            )
                                .setTitle("Success")
                                .setMessage(
                                    "Coupon Saved Successfully"
                                )
                                .setPositiveButton(
                                    "View Coupons"
                                ) { _, _ ->

                                    startActivity(
                                        Intent(
                                            this@AddCouponActivity,
                                            MyCouponsActivity::class.java
                                        )
                                    )

                                    finish()
                                }
                                .show()

                        } else {

                            Toast.makeText(
                                this@AddCouponActivity,
                                "Save Failed",
                                Toast.LENGTH_LONG
                            ).show()

                        }

                    }

                    override fun onFailure(
                        call: Call<ApiResponse>,
                        t: Throwable
                    ) {

                        Toast.makeText(
                            this@AddCouponActivity,
                            "Connection Failed",
                            Toast.LENGTH_LONG
                        ).show()

                    }

                }

            )
    }
}