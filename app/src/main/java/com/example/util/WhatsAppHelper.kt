package com.example.util

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.example.data.SampleData
import com.example.data.model.Order
import java.net.URLEncoder

object WhatsAppHelper {
    fun sendOrderViaWhatsApp(
        context: Context,
        order: Order,
        storeWhatsAppNumber: String = SampleData.STORE_WHATSAPP
    ) {
        val sb = StringBuilder()
        sb.append("🛍️ *نیا کریانہ آرڈر / NEW ORDER*\n")
        sb.append("*${SampleData.STORE_NAME} - Aludewali*\n\n")
        sb.append("📋 *Order ID:* ${order.orderId}\n")
        sb.append("👤 *Customer:* ${order.customerName}\n")
        sb.append("📞 *Phone:* ${order.customerPhone}\n")
        sb.append("📍 *Delivery Address:* ${order.deliveryAddress}\n")
        sb.append("💳 *Payment:* ${order.paymentMethod.labelEn} (${order.paymentMethod.labelUrdu})\n\n")
        sb.append("🛒 *ITEMS / اشیاء:*\n")
        order.items.forEachIndexed { index, item ->
            sb.append("${index + 1}. ${item.product.nameUrdu} (${item.product.nameEn})\n")
            sb.append("   ${item.quantity} x Rs. ${item.product.pricePkr.toInt()} (${item.product.unit}) = *Rs. ${item.totalPricePkr.toInt()}*\n")
        }
        sb.append("\n-------------------------------\n")
        sb.append("💵 Subtotal: Rs. ${order.subtotalPkr.toInt()}\n")
        sb.append("🚚 Delivery Fee: ${if (order.deliveryFeePkr == 0.0) "FREE (مفت ڈلیوری)" else "Rs. ${order.deliveryFeePkr.toInt()}"}\n")
        sb.append("💰 *TOTAL BILL: Rs. ${order.totalAmountPkr.toInt()}*\n")
        if (order.orderNotes.isNotBlank()) {
            sb.append("📝 Note: ${order.orderNotes}\n")
        }
        sb.append("\n_برائے مہربانی آرڈر جلدی روانہ کر دیں۔ شکریہ!_")

        openWhatsApp(context, storeWhatsAppNumber, sb.toString())
    }

    fun sendQuickListViaWhatsApp(
        context: Context,
        customerName: String,
        address: String,
        parchiText: String,
        storeWhatsAppNumber: String = SampleData.STORE_WHATSAPP
    ) {
        val sb = StringBuilder()
        sb.append("📝 *سامان کی پرچی / QUICK GROCERY LIST*\n")
        sb.append("*${SampleData.STORE_NAME} - Aludewali*\n\n")
        if (customerName.isNotBlank()) sb.append("👤 *گاہک:* $customerName\n")
        if (address.isNotBlank()) sb.append("📍 *پتہ (الو دیوالی):* $address\n\n")
        sb.append("📋 *اشیاء کی لسٹ:*\n")
        sb.append(parchiText)
        sb.append("\n\n_فیضان بھائی، سامان کا بل بنا کر بتا دیں اور گھر بھجوا دیں۔ شکریہ!_")

        openWhatsApp(context, storeWhatsAppNumber, sb.toString())
    }

    fun openWhatsAppChat(
        context: Context,
        storeWhatsAppNumber: String = SampleData.STORE_WHATSAPP,
        message: String = "اسلام علیکم فیضان بھائی! مجھے کریانہ سامان کے بارے میں معلومات چاہیے۔"
    ) {
        openWhatsApp(context, storeWhatsAppNumber, message)
    }

    fun dialPhone(context: Context, phoneNumber: String = SampleData.STORE_PHONE) {
        try {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phoneNumber"))
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "Cannot open phone dialer", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openWhatsApp(context: Context, phone: String, message: String) {
        val cleanPhone = phone.replace("+", "").replace(" ", "").replace("-", "")
        val encodedMessage = try {
            URLEncoder.encode(message, "UTF-8")
        } catch (e: Exception) {
            message
        }
        val uri = Uri.parse("https://wa.me/$cleanPhone?text=$encodedMessage")
        val intent = Intent(Intent.ACTION_VIEW, uri)
        try {
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "Opening WhatsApp link...", Toast.LENGTH_SHORT).show()
            try {
                val browserIntent = Intent(Intent.ACTION_VIEW, uri)
                context.startActivity(browserIntent)
            } catch (err: Exception) {
                Toast.makeText(context, "Could not open WhatsApp", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
