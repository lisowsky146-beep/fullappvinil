package com.example.vinylcollection.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.DocumentScanner
import androidx.compose.material.icons.filled.Paid
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.vinylcollection.ui.screens.add.AddRecordScreen
import com.example.vinylcollection.ui.screens.collection.CollectionScreen
import com.example.vinylcollection.ui.screens.estimation.EstimationScreen
import com.example.vinylcollection.ui.screens.ocr.OcrScreen
import com.example.vinylcollection.ui.screens.scan.BarcodeScannerScreen
import com.example.vinylcollection.ui.viewmodel.VinylViewModel

sealed class Screen(val route: String, val label: String) {
    data object Collection : Screen("collection", "Коллекция")
    data object Add : Screen("add", "Добавить")
    data object Scan : Screen("scan", "Штрихкод")
    data object Ocr : Screen("ocr", "OCR")
    data object Estimate : Screen("estimate", "Оценка")
}

@Composable
fun AppNavGraph(viewModel: VinylViewModel) {
    val navController = rememberNavController()
    val items = listOf(Screen.Collection, Screen.Add, Screen.Scan, Screen.Ocr, Screen.Estimate)

    Scaffold(
        bottomBar = {
            NavigationBar {
                val backStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = backStackEntry?.destination?.route
                items.forEach { screen ->
                    val icon = when (screen) {
                        Screen.Collection -> Icons.AutoMirrored.Filled.List
                        Screen.Add -> Icons.Default.Add
                        Screen.Scan -> Icons.Default.CameraAlt
                        Screen.Ocr -> Icons.Default.DocumentScanner
                        Screen.Estimate -> Icons.Default.Paid
                    }
                    NavigationBarItem(
                        selected = currentRoute == screen.route,
                        onClick = {
                            navController.navigate(screen.route) {
                                launchSingleTop = true
                                restoreState = true
                                popUpTo(navController.graph.startDestinationId) { saveState = true }
                            }
                        },
                        icon = { Icon(icon, contentDescription = screen.label) },
                        label = { Text(screen.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Collection.route,
            modifier = Modifier
        ) {
            composable(Screen.Collection.route) { CollectionScreen(viewModel, innerPadding) }
            composable(Screen.Add.route) { AddRecordScreen(viewModel, innerPadding) }
            composable(Screen.Scan.route) { BarcodeScannerScreen(viewModel, innerPadding) }
            composable(Screen.Ocr.route) { OcrScreen(viewModel, innerPadding) }
            composable(Screen.Estimate.route) { EstimationScreen(viewModel, innerPadding) }
        }
    }
}
