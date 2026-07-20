package com.example.modc.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView

import androidx.recyclerview.widget.RecyclerView
import android.widget.Button
import com.example.modc.R
import com.example.modc.models.Coupon

class CouponAdapter(
    private val coupons: List<Coupon>,
    private val onDeleteClick: (Coupon, Int) -> Unit
) : RecyclerView.Adapter<CouponAdapter.ViewHolder>() {

    class ViewHolder(view: View)
        : RecyclerView.ViewHolder(view) {

        val tvBrand: TextView =
            view.findViewById(R.id.tvBrand)

        val tvCouponCode: TextView =
            view.findViewById(R.id.tvCouponCode)

        val btnDelete: Button =
            view.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view =
            LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.item_coupon,
                    parent,
                    false
                )

        return ViewHolder(view)
    }

    override fun getItemCount(): Int {

        return coupons.size
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val coupon =
            coupons[position]

        holder.tvBrand.text =
            coupon.brand

        holder.tvCouponCode.text =
            coupon.couponCode

        holder.btnDelete.setOnClickListener {

            onDeleteClick(
                coupon,
                position
            )
        }
    }
}