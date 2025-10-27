package com.example.demo.ui.screens.login

// Data class para manejar el estado de la UI

// Define el estado completo de la interfaz de usuario de Login
data class LoginState(
    val usuario: String = "",       // 1. Contenido del campo de texto 'usuario'.
    val contrasena: String = "",    // 2. Contenido del campo de texto 'contraseña'.
    val isLoading: Boolean = false, // 3. Bandera para mostrar el indicador de carga (loader).
    val error: String? = null       // 4. Mensaje de error a mostrar al usuario (ej: "Credenciales incorrectas").
)

// ... el resto del LoginViewModel ...