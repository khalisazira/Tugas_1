// file: UserInventory.kt
package com.yourdomain.inventory

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

// Anotasi @OptIn diperlukan untuk menggunakan TopAppBar (seperti yang terlihat di screenshot)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserInventory(
    viewModel: InventoryViewModel,
    onNavigateToAdd: () -> Unit
) {
    Scaffold(
        topBar = {
            // Poin b: Menampilkan nama dari user
            TopAppBar(title = { Text(text = "Inventaris ${viewModel.userName}") })
        },
        floatingActionButton = {
            // Poin c: Tombol tambah barang
            FloatingActionButton(onClick = onNavigateToAdd) {
                Text("+")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 8.dp)
        ) {
            Text(
                text = "Daftar Barang ${viewModel.userName}", // Poin b
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(16.dp)
            )

            InventoryTable(items = viewModel.inventoryList) // Poin c: Tabel/Grid
        }
    }
}

// Poin c: Grid/Tabel Barang
@Composable
fun InventoryTable(items: List<Item>) {
    val borderColor = MaterialTheme.colorScheme.onSurface

    // Header Tabel
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(BorderStroke(2.dp, borderColor)),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text("Nama Barang", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f).padding(8.dp))
        Text("Banyak", fontWeight = FontWeight.Bold, textAlign = TextAlign.End, modifier = Modifier.weight(1f).padding(8.dp))
    }

    // Daftar Barang
    LazyColumn(modifier = Modifier.fillMaxWidth()) {
        items(items) { item ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(BorderStroke(1.dp, borderColor.copy(alpha = 0.5f))),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(item.name, modifier = Modifier.weight(1f).padding(8.dp))
                Text(item.quantity.toString(), textAlign = TextAlign.End, modifier = Modifier.weight(1f).padding(8.dp))
            }
        }
    }
}