package com.example.oil_shop.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import com.example.oil_shop.MainActivity
import com.example.oil_shop.R


class MyCartFragment : Fragment(R.layout.fragment_my_cart) {

    private var productPrice = 0
    private var quantity = 1

    private lateinit var quantityText: TextView
    private lateinit var totalText: TextView
    private lateinit var priceText: TextView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        productPrice = arguments?.getInt("product_price") ?: 0

        priceText = view.findViewById(R.id.textView12)
        quantityText = view.findViewById(R.id.textView13)
        totalText = view.findViewById(R.id.textView16)

        priceText.text = "$$productPrice"
        quantityText.text = quantity.toString()
        totalText.text = "$${productPrice * quantity}"

        val plusButton = view.findViewById<ImageView>(R.id.imageView11)
        plusButton.setOnClickListener {
            quantity++
            quantityText.text = quantity.toString()
            totalText.text = "$${productPrice * quantity}"
        }

        val minusButton = view.findViewById<ImageView>(R.id.imageView7)
        minusButton.setOnClickListener {
            if (quantity > 1) {
                quantity--
                quantityText.text = quantity.toString()
                totalText.text = "$${productPrice * quantity}"
            }
        }

        val placeOrderButton = view.findViewById<com.google.android.material.button.MaterialButton>(R.id.button5)
        placeOrderButton.setOnClickListener {
            (activity as MainActivity).replaceFragment(successfulyFragment())
        }
        val backButton = view.findViewById<ImageView>(R.id.imageView13)
        backButton.setOnClickListener {
            (activity as MainActivity).replaceFragment(ProductFragment())
        }
    }
}