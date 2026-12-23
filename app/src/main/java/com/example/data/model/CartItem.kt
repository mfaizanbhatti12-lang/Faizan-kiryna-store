package com.example.data.model

data class CartItem(
    val product: Product,
    val quantity: Int
) {
    val totalPricePkr: Double
        get() = product.pricePkr * quantity
}
