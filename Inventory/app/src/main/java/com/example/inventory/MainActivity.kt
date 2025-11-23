// file: MainActivity.kt
package com.yourdomain.inventory

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

// --- TEMA HITAM-PUTIH-ABU ---
val DarkColors = darkColorScheme(
    primary = Color.White,
    onPrimary = Color.Black,
    surface = Color.Black,
    onSurface = Color.White,
    background = Color.Black,
    onBackground = Color.White,
    secondary = Color(0xFF888888) // Abu
)
val LightColors = lightColorScheme(
    primary = Color.Black,
    onPrimary = Color.White,
    surface = Color.White,
    onSurface = Color.Black,
    background = Color.White,
    onBackground = Color.Black,
    secondary = Color(0xFF666666) // Abu
)

@Composable
fun InventoryTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors
    // Typography diabaikan untuk menjaga kesederhanaan
    MaterialTheme(colorScheme = colorScheme, content = content)
}
// -----------------------------

object Destinations {
    const val LOGIN = "login_screen"
    const val INVENTORY = "inventory_screen"
    const val ADD_INVENTORY = "add_inventory_screen"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            InventoryTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    // Poin d: Inisialisasi ViewModel
    val viewModel: InventoryViewModel = viewModel()
    val navController = rememberNavController()

    Surface(modifier = Modifier.fillMaxSize()) {
        NavHost(
            navController = navController,
            startDestination = Destinations.LOGIN
        ) {
            // Login Screen (Poin a)
            composable(Destinations.LOGIN) {
                LoginScreen(
                    viewModel = viewModel,
                    onLoginSuccess = {
                        navController.navigate(Destinations.INVENTORY) {
                            popUpTo(Destinations.LOGIN) { inclusive = true }
                        }
                    }
                )
            }

            // Inventory Screen (Poin b & c)
            composable(Destinations.INVENTORY) {
                UserInventory(
                    viewModel = viewModel,
                    onNavigateToAdd = {
                        navController.navigate(Destinations.ADD_INVENTORY)
                    }
                )
            }

            // Add Inventory Screen (Poin c)
            composable(Destinations.ADD_INVENTORY) {
                AddInventoryScreen(
                    viewModel = viewModel,
                    onAddSuccess = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}