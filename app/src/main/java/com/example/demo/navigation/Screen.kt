package com.example.demo.navigation


sealed class Screen(val route: String) {
    // Autenticación
    object Login : Screen("login")
    object Registro : Screen("registro")
    object RecuperarCorreo : Screen("recuperar_correo")
    object NuevaContrasena : Screen("nueva_contrasena")

    // Principal y Compra
    object Principal : Screen("principal")
    object DetalleCompra : Screen("detalle_compra/{carId}") {
        // Permite construir la ruta pasando el ID del carro
        fun createRoute(carId: String) = "detalle_compra/$carId"
    }
    object Pago : Screen("pago")

    // Venta
    object Vender : Screen("vender")
}