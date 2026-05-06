package com.example.simplecashierapp.data

import com.example.simplecashierapp.model.Product

object DummyProductData {
    val products = listOf(
        Product(1, "Nasi Goreng", 15000),
        Product(2, "Mie Goreng", 12000),
        Product(3, "Es Teh", 5000),
        Product(4, "Air Mineral", 4000),
        Product(5, "Ayam Geprek", 18000)
    )
}
