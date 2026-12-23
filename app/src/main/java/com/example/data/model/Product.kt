package com.example.data.model

data class Product(
    val id: String,
    val nameEn: String,
    val nameUrdu: String,
    val category: Category,
    val pricePkr: Double,
    val originalPricePkr: Double? = null,
    val unit: String,
    val description: String,
    val isSpecialDeal: Boolean = false,
    val isPopular: Boolean = false,
    val inStock: Boolean = true,
    val stockQuantityText: String = "In Stock (دسترس میں)"
) {
    val discountPercent: Int
        get() = if (originalPricePkr != null && originalPricePkr > pricePkr) {
            (((originalPricePkr - pricePkr) / originalPricePkr) * 100).toInt()
        } else 0
}
