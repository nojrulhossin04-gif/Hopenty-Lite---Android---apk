package com.example.utils

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import com.example.data.Sale
import java.io.File
import java.io.FileOutputStream

object PdfGenerator {
    fun generateInvoiceText(sale: Sale): String {
        val sb = StringBuilder()
        sb.append("========================================\n")
        sb.append("          HOPENITY LITE INVOICE         \n")
        sb.append("========================================\n")
        sb.append("Invoice No: ${sale.invoiceNo}\n")
        sb.append("Customer: ${sale.customerName}\n")
        sb.append("Date: ${java.text.DateFormat.getDateInstance().format(sale.date)}\n")
        sb.append("----------------------------------------\n")
        sb.append(String.format("%-20s %-5s %10s\n", "Item", "Qty", "Price"))
        sb.append("----------------------------------------\n")
        for (item in sale.items) {
            sb.append(String.format("%-20s %-5d %10.2f\n", item.productName, item.quantity, item.price * item.quantity))
        }
        sb.append("----------------------------------------\n")
        sb.append(String.format("Total Amount: ৳%.2f\n", sale.totalAmount))
        sb.append(String.format("Paid Amount:  ৳%.2f\n", sale.paidAmount))
        sb.append(String.format("Due Amount:   ৳%.2f\n", sale.dueAmount))
        sb.append("========================================\n")
        sb.append("       Thank you for your business!     \n")
        sb.append("========================================\n")
        return sb.toString()
    }

    fun shareInvoice(context: Context, sale: Sale) {
        val invoiceText = generateInvoiceText(sale)
        val file = File(context.cacheDir, "${sale.invoiceNo}.txt")
        FileOutputStream(file).use { it.write(invoiceText.toByteArray()) }

        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "Invoice ${sale.invoiceNo}")
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, "Share Invoice"))
    }
}
