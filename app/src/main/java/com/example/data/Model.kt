package com.example.data

data class Product(
    val id: String = "",
    val name: String = "",
    val category: String = "",
    val buyPrice: Double = 0.0,
    val sellPrice: Double = 0.0,
    val stock: Int = 0,
    val sku: String = "",
    val imageUrl: String = ""
)

data class Category(
    val id: String = "",
    val name: String = "",
    val description: String = ""
)

data class Customer(
    val id: String = "",
    val name: String = "",
    val phone: String = "",
    val email: String = "",
    val address: String = "",
    val dueAmount: Double = 0.0
)

data class Supplier(
    val id: String = "",
    val name: String = "",
    val phone: String = "",
    val email: String = "",
    val address: String = "",
    val advanceAmount: Double = 0.0
)

data class SaleItem(
    val productId: String = "",
    val productName: String = "",
    val quantity: Int = 1,
    val price: Double = 0.0
)

data class Sale(
    val id: String = "",
    val invoiceNo: String = "",
    val customerName: String = "",
    val items: List<SaleItem> = emptyList(),
    val totalAmount: Double = 0.0,
    val paidAmount: Double = 0.0,
    val dueAmount: Double = 0.0,
    val date: Long = System.currentTimeMillis()
)

data class Purchase(
    val id: String = "",
    val supplierName: String = "",
    val items: List<SaleItem> = emptyList(),
    val totalAmount: Double = 0.0,
    val date: Long = System.currentTimeMillis()
)

data class Income(
    val id: String = "",
    val title: String = "",
    val amount: Double = 0.0,
    val category: String = "",
    val date: Long = System.currentTimeMillis(),
    val note: String = ""
)

data class Expense(
    val id: String = "",
    val title: String = "",
    val amount: Double = 0.0,
    val category: String = "",
    val date: Long = System.currentTimeMillis(),
    val note: String = ""
)

data class NotificationModel(
    val id: String = "",
    val title: String = "",
    val message: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val isRead: Boolean = false
)

data class UserProfile(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val businessName: String = "Hopenity Store",
    val currency: String = "৳"
)

data class VideoModel(
    val id: String = "",
    val title: String = "",
    val authorName: String = "",
    val videoUrl: String = "",
    val thumbnailUrl: String = "",
    val likesCount: Int = 0,
    val commentsCount: Int = 0,
    val timestamp: Long = System.currentTimeMillis()
)

