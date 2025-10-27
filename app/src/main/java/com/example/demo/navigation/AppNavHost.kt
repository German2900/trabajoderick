package com.example.demo.navigation


import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.demo.ui.screens.login.LoginScreen
import com.example.demo.ui.screens.login.PrincipalScreen
// Importar las demás pantallas que crearás
import com.example.demo.ui.screens.login.RecuperarCorreoScreen
import com.example.demo.ui.screens.login.NuevaContrasenaScreen
import com.example.demo.ui.screens.login.DetalleCompraScreen
import com.example.demo.ui.screens.login.PagoScreen
import com.example.demo.ui.screens.login.RegistroScreen
import com.example.demo.ui.screens.login.VenderScreen




@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        // --- AUTH FLOW ---
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = { navController.navigate(Screen.Principal.route) },
                onNavigateToRegistro = { navController.navigate(Screen.Registro.route) },
                onNavigateToRecuperacion = { navController.navigate(Screen.RecuperarCorreo.route) }
            )
        }
        composable(Screen.Registro.route) {
            RegistroScreen(
                onRegisterSuccess = { navController.navigate(Screen.Login.route) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.RecuperarCorreo.route) {
            RecuperarCorreoScreen(
                onEmailSent = { navController.navigate(Screen.NuevaContrasena.route) }
            )
        }
        composable(Screen.NuevaContrasena.route) {
            NuevaContrasenaScreen(
                onPasswordChanged = { navController.navigate(Screen.Login.route) }
            )
        }

        // --- PRINCIPAL/COMPRA FLOW ---
        composable(Screen.Principal.route) {
            PrincipalScreen(
                onCarSelected = { carId ->
                    navController.navigate(Screen.DetalleCompra.createRoute(carId))
                },
                onNavigateToVenta = { navController.navigate(Screen.Vender.route) }
            )
        }
        composable(Screen.DetalleCompra.route) { backStackEntry ->
            val carId = backStackEntry.arguments?.getString("carId") ?: "default"
            DetalleCompraScreen(
                carId = carId,
                onBuyClicked = { navController.navigate(Screen.Pago.route) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Pago.route) {
            PagoScreen(
                onPaymentSuccess = { navController.navigate(Screen.Principal.route) }
            )
        }

        // --- VENTA FLOW ---
        composable(Screen.Vender.route) {
            VenderScreen(
                onPublished = { navController.navigate(Screen.Principal.route) },
                onCancel = { navController.popBackStack() }
            )
        }
    }
}