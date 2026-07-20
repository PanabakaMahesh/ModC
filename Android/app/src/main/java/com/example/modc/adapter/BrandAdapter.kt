package com.example.modc.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.recyclerview.widget.RecyclerView
import com.example.modc.R

class BrandAdapter(

    private var brands: List<String>,

    private val onClick:
        (String) -> Unit

) : RecyclerView.Adapter<BrandAdapter.BrandViewHolder>() {

    inner class BrandViewHolder(
        itemView: View
    ) : RecyclerView.ViewHolder(itemView) {

        val btnBrand =
            itemView.findViewById<Button>(
                R.id.btnBrand
            )

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): BrandViewHolder {

        val view =
            LayoutInflater.from(
                parent.context
            ).inflate(
                R.layout.item_brand,
                parent,
                false
            )

        return BrandViewHolder(view)

    }

    override fun onBindViewHolder(
        holder: BrandViewHolder,
        position: Int
    ) {

        val brand =
            brands[position]

        holder.btnBrand.text =
            brand

        holder.btnBrand.setOnClickListener {

            onClick(brand)

        }

    }

    override fun getItemCount() =
        brands.size

    fun updateList(
        newBrands: List<String>
    ) {

        brands = newBrands

        notifyDataSetChanged()

    }

}