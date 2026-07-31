package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import com.example.repository.BusinessRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class HopenityViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = BusinessRepository()
    private val prefsManager = PreferencesManager(application)

    // Preferences Flows
    val darkMode = prefsManager.darkModeFlow.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)
    val language = prefsManager.languageFlow.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "en")
    val pinCode = prefsManager.pinFlow.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "")
    val isLoggedIn = prefsManager.isLoggedInFlow.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)
    val onboardingCompleted = prefsManager.onboardingCompletedFlow.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    // Data States
    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products.asStateFlow()

    private val _categories = MutableStateFlow<List<Category>>(emptyList())
    val categories: StateFlow<List<Category>> = _categories.asStateFlow()

    private val _customers = MutableStateFlow<List<Customer>>(emptyList())
    val customers: StateFlow<List<Customer>> = _customers.asStateFlow()

    private val _suppliers = MutableStateFlow<List<Supplier>>(emptyList())
    val suppliers: StateFlow<List<Supplier>> = _suppliers.asStateFlow()

    private val _sales = MutableStateFlow<List<Sale>>(emptyList())
    val sales: StateFlow<List<Sale>> = _sales.asStateFlow()

    private val _purchases = MutableStateFlow<List<Purchase>>(emptyList())
    val purchases: StateFlow<List<Purchase>> = _purchases.asStateFlow()

    private val _incomes = MutableStateFlow<List<Income>>(emptyList())
    val incomes: StateFlow<List<Income>> = _incomes.asStateFlow()

    private val _expenses = MutableStateFlow<List<Expense>>(emptyList())
    val expenses: StateFlow<List<Expense>> = _expenses.asStateFlow()

    private val _notifications = MutableStateFlow<List<NotificationModel>>(emptyList())
    val notifications: StateFlow<List<NotificationModel>> = _notifications.asStateFlow()

    private val _videos = MutableStateFlow<List<VideoModel>>(emptyList())
    val videos: StateFlow<List<VideoModel>> = _videos.asStateFlow()

    init {
        refreshAllData()
    }

    fun refreshAllData() {
        viewModelScope.launch {
            _products.value = repository.getProducts()
            _categories.value = repository.getCategories()
            _customers.value = repository.getCustomers()
            _suppliers.value = repository.getSuppliers()
            _sales.value = repository.getSales()
            _purchases.value = repository.getPurchases()
            _incomes.value = repository.getIncomes()
            _expenses.value = repository.getExpenses()
            _notifications.value = repository.getNotifications()
            _videos.value = repository.getVideos()
        }
    }

    // Preferences actions
    fun setDarkMode(enabled: Boolean) = viewModelScope.launch { prefsManager.setDarkMode(enabled) }
    fun setLanguage(lang: String) = viewModelScope.launch { prefsManager.setLanguage(lang) }
    fun setPin(pin: String) = viewModelScope.launch { prefsManager.setPin(pin) }
    fun setLoggedIn(loggedIn: Boolean) = viewModelScope.launch { prefsManager.setLoggedIn(loggedIn) }
    fun setOnboardingCompleted(completed: Boolean) = viewModelScope.launch { prefsManager.setOnboardingCompleted(completed) }

    // Product actions
    fun addProduct(product: Product) = viewModelScope.launch {
        repository.addProduct(product)
        _products.value = repository.getProducts()
    }
    fun updateProduct(product: Product) = viewModelScope.launch {
        repository.updateProduct(product)
        _products.value = repository.getProducts()
    }
    fun deleteProduct(id: String) = viewModelScope.launch {
        repository.deleteProduct(id)
        _products.value = repository.getProducts()
    }

    // Category actions
    fun addCategory(category: Category) = viewModelScope.launch {
        repository.addCategory(category)
        _categories.value = repository.getCategories()
    }
    fun deleteCategory(id: String) = viewModelScope.launch {
        repository.deleteCategory(id)
        _categories.value = repository.getCategories()
    }

    // Customer actions
    fun addCustomer(customer: Customer) = viewModelScope.launch {
        repository.addCustomer(customer)
        _customers.value = repository.getCustomers()
    }
    fun deleteCustomer(id: String) = viewModelScope.launch {
        repository.deleteCustomer(id)
        _customers.value = repository.getCustomers()
    }

    // Supplier actions
    fun addSupplier(supplier: Supplier) = viewModelScope.launch {
        repository.addSupplier(supplier)
        _suppliers.value = repository.getSuppliers()
    }
    fun deleteSupplier(id: String) = viewModelScope.launch {
        repository.deleteSupplier(id)
        _suppliers.value = repository.getSuppliers()
    }

    // Sales actions
    fun addSale(sale: Sale) = viewModelScope.launch {
        repository.addSale(sale)
        _sales.value = repository.getSales()
    }

    // Purchase actions
    fun addPurchase(purchase: Purchase) = viewModelScope.launch {
        repository.addPurchase(purchase)
        _purchases.value = repository.getPurchases()
    }

    // Income & Expense actions
    fun addIncome(income: Income) = viewModelScope.launch {
        repository.addIncome(income)
        _incomes.value = repository.getIncomes()
    }
    fun addExpense(expense: Expense) = viewModelScope.launch {
        repository.addExpense(expense)
        _expenses.value = repository.getExpenses()
    }

    // Notification actions
    fun markNotificationRead(id: String) = viewModelScope.launch {
        repository.markNotificationRead(id)
        _notifications.value = repository.getNotifications()
    }

    // Video actions
    fun addVideo(video: VideoModel) = viewModelScope.launch {
        repository.addVideo(video)
        _videos.value = repository.getVideos()
    }
    fun likeVideo(id: String) = viewModelScope.launch {
        repository.likeVideo(id)
        _videos.value = repository.getVideos()
    }

    // Backup & Restore
    suspend fun backup(): Boolean = repository.backupData()
    suspend fun restore(): Boolean {
        val success = repository.restoreData()
        if (success) refreshAllData()
        return success
    }
}
