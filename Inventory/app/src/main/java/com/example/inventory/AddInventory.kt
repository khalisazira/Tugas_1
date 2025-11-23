// file: AddInventory.kt
package com.yourdomain.inventory

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

// Poin a: Login Screen (Selalu Sukses)
@Composable
fun LoginScreen(
    viewModel: InventoryViewModel,
    onLoginSuccess: () -> Unit
) {
    var usernameInput by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Login Aplikasi Inventory", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = usernameInput,
            onValueChange = { usernameInput = it },
            label = { Text("Nama User") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                // Poin a: Login selalu diterima
                if (usernameInput.isNotBlank()) {
                    viewModel.updateUserName(usernameInput) // Gunakan fungsi yang sudah diperbaiki
                    onLoginSuccess() // Pindah ke Activity Kedua
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = usernameInput.isNotBlank()
        ) {
            Text("Masuk")
        }
    }
}

// Poin c: Activity Baru untuk Tambah Barang
@Composable
fun AddInventoryScreen(
    viewModel: InventoryViewModel,
    onAddSuccess: () -> Unit
) {
    var itemName by remember { mutableStateOf("") }
    var itemQuantity by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Tambah Barang Baru", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = itemName,
            onValueChange = { itemName = it },
            label = { Text("Nama Barang") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = itemQuantity,
            onValueChange = { newValue ->
                itemQuantity = newValue.filter { it.isDigit() } // Hanya menerima input angka
            },
            label = { Text("Banyaknya Barang") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val quantity = itemQuantity.toIntOrNull() ?: 0
                if (itemName.isNotBlank() && quantity > 0) {
                    viewModel.addItem(itemName, quantity)
                    onAddSuccess() // Kembali ke Inventory Screen
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = itemName.isNotBlank() && itemQuantity.toIntOrNull() != null
        ) {
            Text("Simpan Barang")
        }
    }
}