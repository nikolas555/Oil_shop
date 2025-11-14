package com.example.oil_shop.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.oil_shop.MainActivity
import com.example.oil_shop.R
import com.google.android.material.button.MaterialButton


class ProductFragment : Fragment(R.layout.fragment_product) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val addToCartButton = view.findViewById<MaterialButton>(R.id.button)
        val price = 120

        addToCartButton.setOnClickListener {
            val bundle = Bundle().apply {
                putInt("product_price", price)
            }
            val cartFragment = MyCartFragment()
            cartFragment.arguments = bundle

            (activity as MainActivity).replaceFragment(cartFragment)
        }
    }
}