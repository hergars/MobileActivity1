package com.example.equiposbio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.equiposbio.data.local.database.EquiposDatabase
import com.example.equiposbio.data.local.repository.EquipoRepositoryImple
import com.example.equiposbio.ui.screens.AddDeviceScreen
import com.example.equiposbio.ui.screens.DeviceDetailScreen
import com.example.equiposbio.ui.screens.InventoryScreen
import com.example.equiposbio.ui.screens.LoginScreen
import com.example.equiposbio.ui.screens.MaintenanceScreen
import com.example.equiposbio.ui.theme.EquiposBIoTheme
import com.example.equiposbio.viewmodel.InventoryViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

class MainActivity : ComponentActivity() {

    private lateinit var auth : FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        auth = Firebase.auth
        setContent {
            var context = LocalContext.current
            var db = EquiposDatabase.getInstance(context.applicationContext)
            EquiposBIoTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(db,auth)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(db: EquiposDatabase,auth: FirebaseAuth) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(OnNavegarHome = {
                navController.navigate("inventory")
            }, auth)
        }
        composable("inventory") {
            val InventoryViewModel = viewModel<InventoryViewModel>() {
                InventoryViewModel(EquipoRepositoryImple(db.equipoDao()))
            }
            InventoryScreen(
                onDeviceClick = { device ->
                    navController.navigate("detail/${device.id}")
                },
                onAddDeviceClick = {
                    navController.navigate("add_device")
                }
            )
        }
        composable("add_device") {
            AddDeviceScreen(
                onBackClick = { navController.popBackStack() },
                onSaveSuccess = { navController.popBackStack() }
            )
        }
        composable(
            route = "detail/{deviceId}",
            arguments = listOf(navArgument("deviceId") { type = NavType.StringType })
        ) { backStackEntry ->
            val deviceId = backStackEntry.arguments?.getString("deviceId") ?: ""
            DeviceDetailScreen(
                deviceId = deviceId,
                onBackClick = { navController.popBackStack() },
                onMaintenanceClick = { id ->
                    navController.navigate("maintenance/$id")
                }
            )
        }
        /*composable(
            route = "maintenance/{deviceId}",
            arguments = listOf(navArgument("deviceId") { type = NavType.IntType })
        ) { backStackEntry ->
            val deviceId = backStackEntry.arguments?.getInt("deviceId") ?: 0

            MaintenanceScreen(
                deviceId = deviceId,
                onBackClick = { navController.popBackStack() },
                onSaveSuccess = {
                    navController.popBackStack("inventory", inclusive = false)
                }
            )
        }*/
    }
}