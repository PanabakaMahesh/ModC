package com.example.modc.keyboard

import android.inputmethodservice.InputMethodService
import android.view.KeyEvent
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast

import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

import com.example.modc.R
import com.example.modc.adapter.BrandAdapter
import com.example.modc.models.CouponByBrandResponse
import com.example.modc.models.CouponsResponse
import com.example.modc.network.RetrofitClient
import com.example.modc.utils.SessionManager

import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ModCKeyboardService : InputMethodService() {

    private lateinit var recyclerBrands: RecyclerView
    private lateinit var keyboardContainer: LinearLayout

    private lateinit var btnCoupons: Button
    private lateinit var btnKeyboard: Button


    private lateinit var brandAdapter: BrandAdapter

    private var allBrands = mutableListOf<String>()

    override fun onCreateInputView(): View {

        val view =
            layoutInflater.inflate(
                R.layout.keyboard_view,
                null
            )

        recyclerBrands =
            view.findViewById(
                R.id.recyclerBrands
            )

        keyboardContainer =
            view.findViewById(
                R.id.keyboardContainer
            )

        btnCoupons =
            view.findViewById(
                R.id.btnCoupons
            )

        btnKeyboard =
            view.findViewById(
                R.id.btnKeyboard
            )

        recyclerBrands.layoutManager =
            GridLayoutManager(
                this,
                2
            )

        brandAdapter =
            BrandAdapter(
                mutableListOf()
            ) { brand ->

                fetchCoupon(brand)

            }

        recyclerBrands.adapter =
            brandAdapter

        btnCoupons.setOnClickListener {

            recyclerBrands.visibility =
                View.VISIBLE

            keyboardContainer.visibility =
                View.GONE

        }

        btnKeyboard.setOnClickListener {

            recyclerBrands.visibility =
                View.GONE

            keyboardContainer.visibility =
                View.VISIBLE

        }

        createKeyboard()

        return view

    }

    override fun onStartInputView(
        info: EditorInfo?,
        restarting: Boolean
    ) {

        super.onStartInputView(
            info,
            restarting
        )

        loadBrands()

    }

    private fun createKeyboard() {

        keyboardContainer.removeAllViews()

        val rows = listOf(

            listOf(
                "Q","W","E","R","T",
                "Y","U","I","O","P"
            ),

            listOf(
                "A","S","D","F",
                "G","H","J","K","L"
            ),

            listOf(
                "Z","X","C","V",
                "B","N","M"
            )

        )

        rows.forEach { row ->

            val rowLayout =
                LinearLayout(this)

            rowLayout.orientation =
                LinearLayout.HORIZONTAL

            row.forEach { letter ->

                val button =
                    Button(this)

                button.text = letter

                button.layoutParams =
                    LinearLayout.LayoutParams(
                        0,
                        120,
                        1f
                    )

                button.setOnClickListener {

                    currentInputConnection
                        .commitText(
                            letter,
                            1
                        )

                }

                rowLayout.addView(button)

            }

            keyboardContainer.addView(
                rowLayout
            )

        }

        val bottomRow =
            LinearLayout(this)

        bottomRow.orientation =
            LinearLayout.HORIZONTAL

        val btn123 =
            Button(this)

        btn123.text = "123"

        btn123.layoutParams =
            LinearLayout.LayoutParams(
                0,
                120,
                1f
            )

        btn123.setOnClickListener {

            currentInputConnection
                .commitText(
                    "123",
                    1
                )

        }

        val btnSpace =
            Button(this)

        btnSpace.text = "ModC"

        btnSpace.layoutParams =
            LinearLayout.LayoutParams(
                0,
                120,
                3f
            )

        btnSpace.setOnClickListener {

            currentInputConnection
                .commitText(
                    " ",
                    1
                )

        }

        val btnBack =
            Button(this)

        btnBack.text = "⌫"

        btnBack.layoutParams =
            LinearLayout.LayoutParams(
                0,
                120,
                1f
            )

        btnBack.setOnClickListener {

            currentInputConnection
                .deleteSurroundingText(
                    1,
                    0
                )

        }

        val btnEnter =
            Button(this)

        btnEnter.text = "↵"

        btnEnter.layoutParams =
            LinearLayout.LayoutParams(
                0,
                120,
                1f
            )

        btnEnter.setOnClickListener {

            currentInputConnection
                .sendKeyEvent(
                    KeyEvent(
                        KeyEvent.ACTION_DOWN,
                        KeyEvent.KEYCODE_ENTER
                    )
                )

        }

        bottomRow.addView(btn123)
        bottomRow.addView(btnSpace)
        bottomRow.addView(btnBack)
        bottomRow.addView(btnEnter)

        keyboardContainer.addView(
            bottomRow
        )

    }

    private fun loadBrands() {

        val userId =
            SessionManager(this)
                .getUserId()

        if (
            userId.isNullOrEmpty()
        ) {

            brandAdapter.updateList(
                listOf(
                    "No Coupons Added"
                )
            )

            return

        }

        RetrofitClient.api
            .getMyCoupons(userId)
            .enqueue(

                object :
                    Callback<CouponsResponse> {

                    override fun onResponse(
                        call: Call<CouponsResponse>,
                        response: Response<CouponsResponse>
                    ) {

                        if (
                            response.isSuccessful &&
                            response.body() != null
                        ) {

                            allBrands.clear()

                            allBrands.addAll(
                                response.body()!!
                                    .coupons
                                    .map {
                                        it.brand
                                    }
                                    .distinct()
                            )

                            if (
                                allBrands.isEmpty()
                            ) {

                                brandAdapter.updateList(
                                    listOf(
                                        "No Coupons Added"
                                    )
                                )

                            } else {

                                brandAdapter.updateList(
                                    allBrands
                                )

                            }

                        }

                    }

                    override fun onFailure(
                        call: Call<CouponsResponse>,
                        t: Throwable
                    ) {

                        brandAdapter.updateList(
                            listOf(
                                "No Coupons Added"
                            )
                        )

                    }

                }

            )

    }

    private fun fetchCoupon(
        brand: String
    ) {

        if (
            brand ==
            "No Coupons Added"
        ) return

        val userId =
            SessionManager(this)
                .getUserId()

        if (
            userId.isNullOrEmpty()
        ) return

        RetrofitClient.api
            .getCouponByBrand(
                userId,
                brand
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

                            response.body()
                                ?.coupon
                                ?.couponCode
                                ?.let {

                                    currentInputConnection
                                        .commitText(
                                            it,
                                            1
                                        )

                                }

                        }

                    }

                    override fun onFailure(
                        call: Call<CouponByBrandResponse>,
                        t: Throwable
                    ) {

                        Toast.makeText(
                            this@ModCKeyboardService,
                            "Server Error",
                            Toast.LENGTH_SHORT
                        ).show()

                    }

                }

            )

    }

}