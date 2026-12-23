package com.example.data.model

data class KhataEntry(
    val id: String,
    val dateText: String,
    val description: String,
    val amountPkr: Double,
    val isCreditDebit: Boolean, // true = purchase on credit (+ owe), false = payment received (- owe)
    val orderId: String? = null
)
