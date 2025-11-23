// file: InventoryViewModel.kt
package com.yourdomain.inventory

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

// Model Data untuk Barang
data class Item(
    val name: String,
    val quantity: Int
)

class InventoryViewModel : ViewModel() {
    // Properti internal yang dapat diubah (untuk diakses dari dalam ViewModel)
    var _userName by mutableStateOf("")

    // Poin d: Properti publik yang hanya bisa dibaca (untuk diakses oleh Composable)
    val userName: String
        get() = _userName

    // Poin d: Menyimpan daftar barang
    val inventoryList = mutableStateListOf(
        Item("Keyboard", 10),
        Item("Monitor", 5),
        Item("Mouse", 20)
    )

    // Fungsi untuk mengatur nama user (menggantikan setUserName yang menyebabkan clash)
    fun updateUserName(name: String) {
        _userName = name
    }

    fun addItem(name: String, quantity: Int) {
        inventoryList.add(Item(name, quantity))
    }
}