package com.example.repository

import com.example.data.*
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class BusinessRepository {
    private val auth = try { FirebaseAuth.getInstance() } catch (e: Exception) { null }
    private val db = try { FirebaseFirestore.getInstance() } catch (e: Exception) { null }

    // In-memory fallback lists for robust offline / unconfigured demo mode
    private val products = mutableListOf(
        Product("1", "Wireless Earbuds", "Electronics", 25.0, 45.0, 15, "SKU001", ""),
        Product("2", "Smart Watch Series 5", "Electronics", 60.0, 99.0, 8, "SKU002", ""),
        Product("3", "Cotton T-Shirt", "Clothing", 8.0, 15.0, 50, "SKU003", ""),
        Product("4", "Ceramic Coffee Mug", "Home & Kitchen", 3.0, 7.0, 30, "SKU004", "")
    )

    private val categories = mutableListOf(
        Category("1", "Electronics", "Gadgets and electronic devices"),
        Category("2", "Clothing", "Apparel and fashion items"),
        Category("3", "Home & Kitchen", "Household and kitchen utility")
    )

    private val customers = mutableListOf(
        Customer("1", "Rahim Uddin", "01711223344", "rahim@gmail.com", "Dhaka, Bangladesh", 120.0),
        Customer("2", "Karim Ahmed", "01822334455", "karim@gmail.com", "Chittagong, Bangladesh", 0.0)
    )

    private val suppliers = mutableListOf(
        Supplier("1", "TechImport Ltd", "01933445566", "import@tech.com", "Gulshan, Dhaka", 500.0),
        Supplier("2", "Global Textiles", "01655667788", "sales@global.com", "Narayanganj", 0.0)
    )

    private val sales = mutableListOf(
        Sale("1", "INV-1001", "Rahim Uddin", listOf(SaleItem("1", "Wireless Earbuds", 1, 45.0)), 45.0, 45.0, 0.0, System.currentTimeMillis() - 86400000),
        Sale("2", "INV-1002", "Karim Ahmed", listOf(SaleItem("2", "Smart Watch Series 5", 1, 99.0)), 99.0, 50.0, 49.0, System.currentTimeMillis())
    )

    private val purchases = mutableListOf(
        Purchase("1", "TechImport Ltd", listOf(SaleItem("1", "Wireless Earbuds", 10, 25.0)), 250.0, System.currentTimeMillis() - 172800000)
    )

    private val incomes = mutableListOf(
        Income("1", "Service Revenue", 150.0, "Business", System.currentTimeMillis(), "Consultation fee")
    )

    private val expenses = mutableListOf(
        Expense("1", "Shop Rent", 300.0, "Fixed", System.currentTimeMillis(), "Monthly rent"),
        Expense("2", "Electricity Bill", 45.0, "Utilities", System.currentTimeMillis(), "Monthly power bill")
    )

    private val notifications = mutableListOf(
        NotificationModel("1", "Low Stock Alert", "Wireless Earbuds stock is low (15 remaining).", System.currentTimeMillis(), false),
        NotificationModel("2", "Welcome to Hopenity Lite", "Your business suite is ready and synchronized.", System.currentTimeMillis() - 3600000, true)
    )

    private val videos = mutableListOf(
        VideoModel("1", "New Smart Watch Review & Unboxing 🚀", "Hopenity Official", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4", "", 1240, 85, System.currentTimeMillis() - 3600000),
        VideoModel("2", "Top 5 Trending Products for Your Business 💡", "Admin Store", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4", "", 840, 42, System.currentTimeMillis() - 7200000),
        VideoModel("3", "How to Manage Inventory Like a Pro 📈", "Business Guru", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4", "", 3120, 190, System.currentTimeMillis() - 14400000)
    )

    suspend fun getProducts(): List<Product> = products
    suspend fun addProduct(product: Product) {
        val newProd = if (product.id.isEmpty()) product.copy(id = System.currentTimeMillis().toString()) else product
        products.add(newProd)
    }
    suspend fun updateProduct(product: Product) {
        val index = products.indexOfFirst { it.id == product.id }
        if (index != -1) products[index] = product
    }
    suspend fun deleteProduct(id: String) {
        products.removeAll { it.id == id }
    }

    suspend fun getCategories(): List<Category> = categories
    suspend fun addCategory(category: Category) {
        val newCat = if (category.id.isEmpty()) category.copy(id = System.currentTimeMillis().toString()) else category
        categories.add(newCat)
    }
    suspend fun deleteCategory(id: String) { categories.removeAll { it.id == id } }

    suspend fun getCustomers(): List<Customer> = customers
    suspend fun addCustomer(customer: Customer) {
        val newCust = if (customer.id.isEmpty()) customer.copy(id = System.currentTimeMillis().toString()) else customer
        customers.add(newCust)
    }
    suspend fun deleteCustomer(id: String) { customers.removeAll { it.id == id } }

    suspend fun getSuppliers(): List<Supplier> = suppliers
    suspend fun addSupplier(supplier: Supplier) {
        val newSup = if (supplier.id.isEmpty()) supplier.copy(id = System.currentTimeMillis().toString()) else supplier
        suppliers.add(newSup)
    }
    suspend fun deleteSupplier(id: String) { suppliers.removeAll { it.id == id } }

    suspend fun getSales(): List<Sale> = sales
    suspend fun addSale(sale: Sale) {
        val newSale = if (sale.id.isEmpty()) sale.copy(id = System.currentTimeMillis().toString()) else sale
        sales.add(newSale)
    }

    suspend fun getPurchases(): List<Purchase> = purchases
    suspend fun addPurchase(purchase: Purchase) {
        val newPur = if (purchase.id.isEmpty()) purchase.copy(id = System.currentTimeMillis().toString()) else purchase
        purchases.add(newPur)
    }

    suspend fun getIncomes(): List<Income> = incomes
    suspend fun addIncome(income: Income) {
        val newInc = if (income.id.isEmpty()) income.copy(id = System.currentTimeMillis().toString()) else income
        incomes.add(newInc)
    }

    suspend fun getExpenses(): List<Expense> = expenses
    suspend fun addExpense(expense: Expense) {
        val newExp = if (expense.id.isEmpty()) expense.copy(id = System.currentTimeMillis().toString()) else expense
        expenses.add(newExp)
    }

    suspend fun getNotifications(): List<NotificationModel> = notifications
    suspend fun markNotificationRead(id: String) {
        val idx = notifications.indexOfFirst { it.id == id }
        if (idx != -1) notifications[idx] = notifications[idx].copy(isRead = true)
    }

    suspend fun getVideos(): List<VideoModel> = videos
    suspend fun addVideo(video: VideoModel) {
        val newVideo = if (video.id.isEmpty()) video.copy(id = System.currentTimeMillis().toString()) else video
        videos.add(0, newVideo)
    }
    suspend fun likeVideo(id: String) {
        val idx = videos.indexOfFirst { it.id == id }
        if (idx != -1) {
            videos[idx] = videos[idx].copy(likesCount = videos[idx].likesCount + 1)
        }
    }

    suspend fun backupData(): Boolean {
        // Simulates cloud backup to Firebase Storage / Firestore
        return true
    }

    suspend fun restoreData(): Boolean {
        // Simulates restore from cloud
        return true
    }
}
