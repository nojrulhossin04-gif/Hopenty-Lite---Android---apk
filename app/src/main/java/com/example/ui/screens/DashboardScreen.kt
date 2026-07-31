package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.viewmodel.HopenityViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    onNavigate: (String) -> Unit,
    viewModel: HopenityViewModel
) {
    val sales by viewModel.sales.collectAsState()
    val expenses by viewModel.expenses.collectAsState()
    val products by viewModel.products.collectAsState()
    val customers by viewModel.customers.collectAsState()

    val todaySales = sales.sumOf { it.totalAmount }
    val todayExpense = expenses.sumOf { it.amount }
    val todayProfit = todaySales - todayExpense
    val totalDue = customers.sumOf { it.dueAmount }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Hopenity Dashboard", fontWeight = FontWeight.Bold) },
                actions = {
                    IconButton(onClick = { onNavigate("notifications") }) {
                        Icon(Icons.Default.Notifications, contentDescription = "Notifications")
                    }
                    IconButton(onClick = { onNavigate("settings") }) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text(text = "Business Overview", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                item { DashboardCard("Today's Sales", "৳%.2f".format(todaySales), Icons.Default.TrendingUp, MaterialTheme.colorScheme.primaryContainer) }
                item { DashboardCard("Today's Expense", "৳%.2f".format(todayExpense), Icons.Default.TrendingDown, MaterialTheme.colorScheme.errorContainer) }
                item { DashboardCard("Today's Profit", "৳%.2f".format(todayProfit), Icons.Default.AttachMoney, MaterialTheme.colorScheme.tertiaryContainer) }
                item { DashboardCard("Total Due", "৳%.2f".format(totalDue), Icons.Default.AccountBalanceWallet, MaterialTheme.colorScheme.secondaryContainer) }
                item { DashboardCard("Total Products", "${products.size}", Icons.Default.Inventory, MaterialTheme.colorScheme.surfaceVariant) { onNavigate("products") } }
                item { DashboardCard("Total Customers", "${customers.size}", Icons.Default.People, MaterialTheme.colorScheme.surfaceVariant) { onNavigate("customers") } }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "Quick Actions", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                QuickActionButton("New Sale", Icons.Default.Receipt) { onNavigate("create_invoice") }
                QuickActionButton("Add Product", Icons.Default.AddBox) { onNavigate("products") }
                QuickActionButton("Categories", Icons.Default.Category) { onNavigate("categories") }
                QuickActionButton("Reports", Icons.Default.BarChart) { onNavigate("reports") }
            }
        }
    }
}

@Composable
fun DashboardCard(title: String, value: String, icon: ImageVector, containerColor: androidx.compose.ui.graphics.Color, onClick: (() -> Unit)? = null) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(110.dp)
            .clickable(enabled = onClick != null) { onClick?.invoke() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = title, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(24.dp))
            }
            Text(text = value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun QuickActionButton(label: String, icon: ImageVector, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.primaryContainer,
            modifier = Modifier.size(60.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(imageVector = icon, contentDescription = label, tint = MaterialTheme.colorScheme.onPrimaryContainer)
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = label, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
    }
}
