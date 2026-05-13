package com.example.yenimobiluygulama.data

data class Product(
    val id: Int,
    val name: String,
    val modelCode: String,
    val description: String,
    val price: Double,
    val features: List<String>,
    val targetAudience: String,
    val imageUrl: String = "",
    val specifications: ProductSpecifications
)

data class ProductSpecifications(
    val dimensions: String,
    val weight: String,
    val powerConsumption: String,
    val capacity: String,
    val armReach: String,
    val maxPayload: String,
    val operatingTemp: String
)

data class Order(
    val id: String = "",
    val userId: String = "",
    val product: Product,
    val quantity: Int = 1,
    val customerInfo: CustomerInfo,
    val deliveryInfo: DeliveryInfo,
    val paymentInfo: PaymentInfo? = null,
    val orderDate: Long = System.currentTimeMillis(),
    val status: OrderStatus = OrderStatus.PENDING,
    val subtotal: Double,
    val taxRate: Double = 0.20, // KDV %20
    val taxAmount: Double,
    val shippingCost: Double = 0.0, // Ücretsiz kargo
    val installationCost: Double = 0.0, // Ücretsiz kurulum
    val total: Double
)

data class CustomerInfo(
    val fullName: String,
    val email: String,
    val phone: String
)

data class DeliveryInfo(
    val address: String,
    val city: String,
    val district: String,
    val postalCode: String,
    val country: String = "Türkiye",
    val deliveryNotes: String = ""
)

data class PaymentInfo(
    val method: PaymentMethod,
    val cardHolderName: String = "",
    val cardNumberLast4: String = "", // Güvenlik için sadece son 4 hane
    val installments: Int = 1
)

enum class PaymentMethod {
    CREDIT_CARD,
    DEBIT_CARD,
    BANK_TRANSFER,
    INSTALLMENT
}

enum class OrderStatus {
    PENDING,
    CONFIRMED,
    PREPARING,
    SHIPPED,
    DELIVERED,
    CANCELLED
}

// Extension function to calculate order totals
fun Product.calculateOrderTotals(quantity: Int = 1, taxRate: Double = 0.20): OrderTotals {
    val subtotal = price * quantity
    val taxAmount = subtotal * taxRate
    val total = subtotal + taxAmount

    return OrderTotals(
        subtotal = subtotal,
        taxAmount = taxAmount,
        shippingCost = 0.0,
        installationCost = 0.0,
        total = total
    )
}

data class OrderTotals(
    val subtotal: Double,
    val taxAmount: Double,
    val shippingCost: Double,
    val installationCost: Double,
    val total: Double
)
