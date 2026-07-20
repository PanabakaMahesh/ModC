package com.example.modc.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.modc.AddCouponActivity
import com.example.modc.R
import com.example.modc.utils.CouponParser

class ShareReceiverActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_share_receiver)

        if (intent?.action == Intent.ACTION_SEND) {

            val sharedText =

                intent.getStringExtra(
                    Intent.EXTRA_TEXT
                ) ?: ""

            val parsedCoupon =

                CouponParser.parse(
                    sharedText
                )

            val addCouponIntent =

                Intent(
                    this,
                    AddCouponActivity::class.java
                )

            addCouponIntent.putExtra(
                "brand",
                parsedCoupon.brand
            )

            addCouponIntent.putExtra(
                "couponCode",
                parsedCoupon.couponCode
            )

            addCouponIntent.putExtra(
                "expiry",
                parsedCoupon.expiry
            )

            addCouponIntent.putExtra(
                "offer",
                parsedCoupon.offer
            )

            startActivity(
                addCouponIntent
            )

            finish()
        }
    }
}