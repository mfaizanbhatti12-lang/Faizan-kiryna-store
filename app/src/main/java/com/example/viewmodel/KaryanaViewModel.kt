package com.example.viewmodel

import androidx.lifecycle.ViewModel
import com.example.data.SampleData
import com.example.data.model.CartItem
import com.example.data.model.Category
import com.example.data.model.KhataEntry
import com.example.data.model.Order
import com.example.data.model.OrderStatus
import com.example.data.model.PaymentMethod
import com.example.data.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

data class KaryanaUiState(
    val products: List<Product> = SampleData.initialProducts,
    val selectedCategory: Category = Category.ALL,
    val searchQuery: String = "",
    val cartItems: Map<String, CartItem> = emptyMap(),
    val orders: List<Order> = emptyList(),
    val khataEntries: List<KhataEntry> = SampleData.sampleKhataEntries,
    val customerName: String = "Muhammad Ali",
    val customerPhone: String = "0301 2345678",
    val customerAddress: String = "Near Jamia Masjid, Aludewali",
    val selectedPaymentMethod: PaymentMethod = PaymentMethod.CASH_ON_DELIVERY,
    val orderNotes: String = "",
    val lastPlacedOrder: Order? = null,
    val quickListText: String = ""
) {
    val totalCartCount: Int
        get() = cartItems.values.sumOf { it.quantity }

    val subtotalPkr: Double
        get() = cartItems.values.sumOf { it.totalPricePkr }

    val deliveryFeePkr: Double
        get() = when {
            cartItems.isEmpty() -> 0.0
            subtotalPkr >= SampleData.FREE_DELIVERY_THRESHOLD -> 0.0
            else -> SampleData.STANDARD_DELIVERY_FEE
        }

    val grandTotalPkr: Double
        get() = subtotalPkr + deliveryFeePkr

    val amountNeededForFreeDelivery: Double
        get() = (SampleData.FREE_DELIVERY_THRESHOLD - subtotalPkr).coerceAtLeast(0.0)

    val khataBalancePkr: Double
        get() {
            var balance = 0.0
            khataEntries.forEach { entry ->
                if (entry.isCreditDebit) {
                    balance += entry.amountPkr
                } else {
                    balance -= entry.amountPkr
                }
            }
            return balance
        }

    val filteredProducts: List<Product>
        get() {
            var list = products
            if (selectedCategory != Category.ALL) {
                list = if (selectedCategory == Category.DEALS) {
                    list.filter { it.isSpecialDeal }
                } else {
                    list.filter { it.category == selectedCategory }
                }
            }
            if (searchQuery.isNotBlank()) {
                val q = searchQuery.trim().lowercase()
                list = list.filter {
                    it.nameEn.lowercase().contains(q) ||
                    it.nameUrdu.contains(q) ||
                    it.description.lowercase().contains(q) ||
                    it.unit.lowercase().contains(q)
                }
            }
            return list
        }
}

class KaryanaViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(KaryanaUiState())
    val uiState: StateFlow<KaryanaUiState> = _uiState.asStateFlow()

    fun selectCategory(category: Category) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun addToCart(product: Product) {
        _uiState.update { state ->
            val existing = state.cartItems[product.id]
            val newQty = (existing?.quantity ?: 0) + 1
            val updatedMap = state.cartItems.toMutableMap()
            updatedMap[product.id] = CartItem(product = product, quantity = newQty)
            state.copy(cartItems = updatedMap)
        }
    }

    fun decrementFromCart(product: Product) {
        _uiState.update { state ->
            val existing = state.cartItems[product.id] ?: return@update state
            val updatedMap = state.cartItems.toMutableMap()
            if (existing.quantity <= 1) {
                updatedMap.remove(product.id)
            } else {
                updatedMap[product.id] = CartItem(product = product, quantity = existing.quantity - 1)
            }
            state.copy(cartItems = updatedMap)
        }
    }

    fun removeFromCart(productId: String) {
        _uiState.update { state ->
            val updatedMap = state.cartItems.toMutableMap()
            updatedMap.remove(productId)
            state.copy(cartItems = updatedMap)
        }
    }

    fun clearCart() {
        _uiState.update { it.copy(cartItems = emptyMap()) }
    }

    fun updateCustomerInfo(name: String, phone: String, address: String) {
        _uiState.update {
            it.copy(
                customerName = name,
                customerPhone = phone,
                customerAddress = address
            )
        }
    }

    fun updatePaymentMethod(method: PaymentMethod) {
        _uiState.update { it.copy(selectedPaymentMethod = method) }
    }

    fun updateOrderNotes(notes: String) {
        _uiState.update { it.copy(orderNotes = notes) }
    }

    fun updateQuickListText(text: String) {
        _uiState.update { it.copy(quickListText = text) }
    }

    fun placeOrder(): Order? {
        val state = _uiState.value
        if (state.cartItems.isEmpty()) return null

        val orderNum = (1000..9999).random()
        val orderId = "FK-$orderNum"
        val timestamp = System.currentTimeMillis()
        val itemsList = state.cartItems.values.toList()

        val order = Order(
            orderId = orderId,
            timestamp = timestamp,
            items = itemsList,
            subtotalPkr = state.subtotalPkr,
            deliveryFeePkr = state.deliveryFeePkr,
            totalAmountPkr = state.grandTotalPkr,
            customerName = state.customerName.ifBlank { "Aludewali Resident" },
            customerPhone = state.customerPhone.ifBlank { "0300 0000000" },
            deliveryAddress = state.customerAddress.ifBlank { "Aludewali Village" },
            paymentMethod = state.selectedPaymentMethod,
            status = OrderStatus.PLACED,
            orderNotes = state.orderNotes
        )

        // If paying via Khata, add entry
        val updatedKhata = state.khataEntries.toMutableList()
        if (state.selectedPaymentMethod == PaymentMethod.KHATA_ACCOUNT) {
            val dateStr = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(timestamp))
            updatedKhata.add(
                0,
                KhataEntry(
                    id = UUID.randomUUID().toString(),
                    dateText = dateStr,
                    description = "Order $orderId (${itemsList.size} items)",
                    amountPkr = state.grandTotalPkr,
                    isCreditDebit = true,
                    orderId = orderId
                )
            )
        }

        _uiState.update {
            it.copy(
                cartItems = emptyMap(),
                orders = listOf(order) + it.orders,
                khataEntries = updatedKhata,
                lastPlacedOrder = order,
                orderNotes = ""
            )
        }

        return order
    }

    fun dismissLastPlacedOrder() {
        _uiState.update { it.copy(lastPlacedOrder = null) }
    }

    fun addManualKhataPayment(amount: Double, note: String) {
        val dateStr = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())
        val entry = KhataEntry(
            id = UUID.randomUUID().toString(),
            dateText = dateStr,
            description = note.ifBlank { "Cash Payment Received" },
            amountPkr = amount,
            isCreditDebit = false
        )
        _uiState.update {
            it.copy(khataEntries = listOf(entry) + it.khataEntries)
        }
    }

    fun advanceOrderStatus(orderId: String) {
        _uiState.update { state ->
            val updated = state.orders.map { order ->
                if (order.orderId == orderId) {
                    val nextStatus = when (order.status) {
                        OrderStatus.PLACED -> OrderStatus.PREPARING
                        OrderStatus.PREPARING -> OrderStatus.OUT_FOR_DELIVERY
                        OrderStatus.OUT_FOR_DELIVERY -> OrderStatus.DELIVERED
                        OrderStatus.DELIVERED -> OrderStatus.DELIVERED
                    }
                    order.copy(status = nextStatus)
                } else {
                    order
                }
            }
            state.copy(orders = updated)
        }
    }
}
