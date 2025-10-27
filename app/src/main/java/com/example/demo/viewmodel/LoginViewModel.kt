package com.example.motorhub.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

// 1. Estado (LoginState)
data class LoginState(
    val usuario: String = "",
    val contrasena: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)

class LoginViewModel : ViewModel() {
    private val _state = MutableStateFlow(LoginState())
    val state: StateFlow<LoginState> = _state

    // -------------------------------------------------------------------
    // SOLUCIÓN: Propiedad 'isLoginEnabled' agregada para habilitar el botón
    // -------------------------------------------------------------------
    val isLoginEnabled: Boolean
        get() = _state.value.usuario.isNotBlank() && _state.value.contrasena.isNotBlank()

    // -------------------------------------------------------------------
    // Handlers de los campos de texto
    // -------------------------------------------------------------------
    fun onUsuarioChange(newUsuario: String) {
        _state.update { it.copy(usuario = newUsuario, error = null) }
    }

    fun onContrasenaChange(newContrasena: String) {
        _state.update { it.copy(contrasena = newContrasena, error = null) }
    }

    // -------------------------------------------------------------------
    // Lógica de Login (Ahora acepta la función de navegación)
    // -------------------------------------------------------------------
    fun onLoginClicked(onLoginSuccess: () -> Unit) {
        if (!isLoginEnabled) return

        _state.update { it.copy(isLoading = true, error = null) }

        // --- Lógica de Autenticación (Simulada) ---
        if (_state.value.usuario == "motor" && _state.value.contrasena == "hub") {
            _state.update { it.copy(isLoading = false) }
            onLoginSuccess() // Éxito: llama a la navegación
        } else {
            _state.update {
                it.copy(
                    isLoading = false,
                    error = "Usuario o contraseña incorrectos. Usa 'motor' / 'hub'."
                )
            }
        }
    }

    // Función necesaria para el botón "Crear Cuenta"
    fun onCreateAccountClicked() {
        // La navegación a la pantalla de Registro se gestiona en el Composable.
    }
}