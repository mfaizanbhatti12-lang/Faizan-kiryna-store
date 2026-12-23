package com.example.data.model

enum class PaymentMethod(val labelEn: String, val labelUrdu: String) {
    CASH_ON_DELIVERY("Cash on Delivery", "نقد ادائیگی (کیش آن ڈیلیوری)"),
    JAZZCASH_EASYPAISA("JazzCash / EasyPaisa", "جاز کیش / ایزی پیسہ"),
    KHATA_ACCOUNT("Khata / Udhaar Account", "کھاتہ (ماہانہ ادھار بل)")
}

enum class OrderStatus(val titleEn: String, val titleUrdu: String) {
    PLACED("Order Placed", "آرڈر موصول ہو گیا"),
    PREPARING("Packing in Store", "سٹور میں پیکنگ جاری ہے"),
    OUT_FOR_DELIVERY("Out for Delivery", "ڈلیوری کے لیے روانہ"),
    DELIVERED("Delivered", "پہنچا دیا گیا")
}

data class Order(
    val orderId: String,
    val timestamp: Long,
    val items: List<CartItem>,
    val subtotalPkr: Double,
    val deliveryFeePkr: Double,
    val totalAmountPkr: Double,
    val customerName: String,
    val customerPhone: String,
    val deliveryAddress: String,
    val paymentMethod: PaymentMethod,
    val status: OrderStatus = OrderStatus.PLACED,
    val orderNotes: String = ""
)
