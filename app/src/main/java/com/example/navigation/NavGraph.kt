package com.example.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.example.ui.screens.*
import com.example.viewmodel.HopenityViewModel

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Splash : Screen("splash", "Splash", Icons.Default.HourglassEmpty)
    object Onboarding : Screen("onboarding", "Onboarding", Icons.Default.Info)
    object Login : Screen("login", "Login", Icons.Default.Login)
    object Register : Screen("register", "Register", Icons.Default.PersonAdd)
    object ForgotPassword : Screen("forgot_password", "Forgot Password", Icons.Default.LockReset)
    object PinLock : Screen("pin_lock", "PIN Lock", Icons.Default.Lock)

    object Dashboard : Screen("dashboard", "Home", Icons.Default.Home)
    object Sales : Screen("sales", "Sales", Icons.Default.Receipt)
    object Products : Screen("products", "Products", Icons.Default.Inventory)
    object Videos : Screen("videos", "Videos", Icons.Default.PlayCircle)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)

    object AddProduct : Screen("add_product", "Add Product", Icons.Default.Add)
    object Categories : Screen("categories", "Categories", Icons.Default.Category)
    object Customers : Screen("customers", "Customers", Icons.Default.People)
    object Suppliers : Screen("suppliers", "Suppliers", Icons.Default.LocalShipping)
    object CreateInvoice : Screen("create_invoice", "Create Invoice", Icons.Default.AddBox)
    object Purchases : Screen("purchases", "Purchases", Icons.Default.ShoppingBag)
    object Income : Screen("income", "Income", Icons.Default.TrendingUp)
    object Expense : Screen("expense", "Expense", Icons.Default.TrendingDown)
    object Notifications : Screen("notifications", "Notifications", Icons.Default.Notifications)
    object Settings : Screen("settings", "Settings", Icons.Default.Settings)
    object BackupRestore : Screen("backup_restore", "Backup & Restore", Icons.Default.CloudSync)
    object About : Screen("about", "About", Icons.Default.Info)
    object Reports : Screen("reports", "Reports", Icons.Default.BarChart)
    object CreateVideo : Screen("create_video", "Create Video", Icons.Default.VideoCall)
}

@Composable
fun NavGraph(viewModel: HopenityViewModel) {
    val navController = rememberNavController()
    val onboardingCompleted by viewModel.onboardingCompleted.collectAsState()
    val isLoggedIn by viewModel.isLoggedIn.collectAsState()

    val bottomNavItems = listOf(
        Screen.Dashboard,
        Screen.Sales,
        Screen.Products,
        Screen.Videos,
        Screen.Profile
    )

    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route

    val showBottomBar = currentRoute in bottomNavItems.map { it.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    bottomNavItems.forEach { screen ->
                        NavigationBarItem(
                            icon = { Icon(screen.icon, contentDescription = screen.title) },
                            label = { Text(screen.title) },
                            selected = currentRoute == screen.route,
                            onClick = {
                                if (currentRoute != screen.route) {
                                    navController.navigate(screen.route) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            composable(Screen.Splash.route) {
                SplashScreen(
                    onNavigateToNext = { loggedIn, onboarding ->
                        val dest = when {
                            !onboarding -> Screen.Onboarding.route
                            !loggedIn -> Screen.Login.route
                            else -> Screen.Dashboard.route
                        }
                        navController.navigate(dest) {
                            popUpTo(Screen.Splash.route) { inclusive = true }
                        }
                    },
                    viewModel = viewModel
                )
            }
            composable(Screen.Onboarding.route) {
                OnboardingScreen(
                    onFinish = {
                        viewModel.setOnboardingCompleted(true)
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.Onboarding.route) { inclusive = true }
                        }
                    }
                )
            }
            composable(Screen.Login.route) {
                LoginScreen(
                    onLoginSuccess = {
                        navController.navigate(Screen.Dashboard.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    },
                    onNavigateRegister = { navController.navigate(Screen.Register.route) },
                    onNavigateForgot = { navController.navigate(Screen.ForgotPassword.route) },
                    viewModel = viewModel
                )
            }
            composable(Screen.Register.route) {
                RegisterScreen(
                    onRegisterSuccess = {
                        navController.navigate(Screen.Dashboard.route) {
                            popUpTo(Screen.Register.route) { inclusive = true }
                        }
                    },
                    onBack = { navController.popBackStack() },
                    viewModel = viewModel
                )
            }
            composable(Screen.ForgotPassword.route) {
                ForgotPasswordScreen(onBack = { navController.popBackStack() })
            }
            composable(Screen.PinLock.route) {
                PinLockScreen(
                    onUnlock = {
                        navController.navigate(Screen.Dashboard.route) {
                            popUpTo(Screen.PinLock.route) { inclusive = true }
                        }
                    },
                    viewModel = viewModel
                )
            }

            // Bottom Navigation Screens
            composable(Screen.Dashboard.route) {
                DashboardScreen(onNavigate = { route -> navController.navigate(route) }, viewModel = viewModel)
            }
            composable(Screen.Sales.route) {
                SalesScreen(
                    onBack = { navController.popBackStack() },
                    onNavigateCreateInvoice = { navController.navigate(Screen.CreateInvoice.route) },
                    viewModel = viewModel
                )
            }
            composable(Screen.Products.route) {
                ProductsScreen(
                    onBack = { navController.popBackStack() },
                    onNavigateAddProduct = { navController.navigate(Screen.AddProduct.route) },
                    viewModel = viewModel
                )
            }
            composable(Screen.Reports.route) {
                ReportsScreen(onBack = { navController.popBackStack() }, viewModel = viewModel)
            }
            composable(Screen.Videos.route) {
                VideosScreen(onNavigate = { navController.navigate(it) }, viewModel = viewModel)
            }
            composable(Screen.CreateVideo.route) {
                CreateVideoScreen(onBack = { navController.popBackStack() }, viewModel = viewModel)
            }
            composable(Screen.Profile.route) {
                ProfileScreen(
                    onBack = { navController.popBackStack() },
                    onLogout = {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.Dashboard.route) { inclusive = true }
                        }
                    },
                    viewModel = viewModel
                )
            }

            // Additional Screens
            composable(Screen.AddProduct.route) {
                AddEditProductScreen(onBack = { navController.popBackStack() }, viewModel = viewModel)
            }
            composable(Screen.Categories.route) {
                CategoriesScreen(onBack = { navController.popBackStack() }, viewModel = viewModel)
            }
            composable(Screen.Customers.route) {
                CustomersScreen(onBack = { navController.popBackStack() }, viewModel = viewModel)
            }
            composable(Screen.Suppliers.route) {
                SuppliersScreen(onBack = { navController.popBackStack() }, viewModel = viewModel)
            }
            composable(Screen.CreateInvoice.route) {
                CreateInvoiceScreen(onBack = { navController.popBackStack() }, viewModel = viewModel)
            }
            composable(Screen.Purchases.route) {
                PurchaseScreen(onBack = { navController.popBackStack() }, viewModel = viewModel)
            }
            composable(Screen.Income.route) {
                IncomeScreen(onBack = { navController.popBackStack() }, viewModel = viewModel)
            }
            composable(Screen.Expense.route) {
                ExpenseScreen(onBack = { navController.popBackStack() }, viewModel = viewModel)
            }
            composable(Screen.Notifications.route) {
                NotificationsScreen(onBack = { navController.popBackStack() }, viewModel = viewModel)
            }
            composable(Screen.Settings.route) {
                SettingsScreen(onBack = { navController.popBackStack() }, viewModel = viewModel)
            }
            composable(Screen.BackupRestore.route) {
                BackupRestoreScreen(onBack = { navController.popBackStack() }, viewModel = viewModel)
            }
            composable(Screen.About.route) {
                AboutScreen(onBack = { navController.popBackStack() })
            }
        }
    }
}
