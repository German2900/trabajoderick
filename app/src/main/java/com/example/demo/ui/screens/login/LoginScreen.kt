package com.example.demo.ui.screens.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.demo.R
import com.example.demo.ui.screens.login.LoginState
import com.example.motorhub.viewmodel.LoginViewModel

// Recuerda importar R de tu paquete: import com.example.motorhub.R



@Composable
fun LoginScreen(
    viewModel: LoginViewModel = viewModel(),
    onLoginSuccess: () -> Unit,
    onNavigateToRegistro: () -> Unit,
    onNavigateToRecuperacion: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // --- Avatar (usando un placeholder que debes crear en drawable) ---
        Image(
            painter = painterResource(id = R.drawable.persona),
            contentDescription = "Avatar de Usuario",
            modifier = Modifier.size(120.dp).padding(bottom = 24.dp)
        )

        Text(
            text = "iniciar sesion",
            fontSize = 28.sp,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // --- Campo Usuario ---
        LoginTextField(
            label = "usuario:",
            value = state.usuario,
            onValueChange = viewModel::onUsuarioChange
        )

        Spacer(modifier = Modifier.height(16.dp))

        // --- Campo Contraseña ---
        LoginTextField(
            label = "contraseña:",
            value = state.contrasena,
            onValueChange = viewModel::onContrasenaChange,
            isPassword = true
        )

        Spacer(modifier = Modifier.height(32.dp))

        // --- Botón INICIAR ---
        Button(
            onClick = { viewModel.onLoginClicked(onLoginSuccess) },
            enabled = viewModel.isLoginEnabled && !state.isLoading,
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(Modifier.size(24.dp), color = MaterialTheme.colorScheme.onPrimary)
            } else {
                Text("iniciar")
            }
        }

        // --- Enlace Olvidaste tu contra ---
        TextButton(onClick = onNavigateToRecuperacion) {
            Text("olvidaste tu contra?")
        }

        Spacer(modifier = Modifier.weight(1f)) // Espacio flexible para empujar el botón al final

        // --- Mensaje de Error ---
        state.error?.let { error ->
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        // --- Botón CREAR CUENTA ---
        OutlinedButton(
            onClick = onNavigateToRegistro,
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text("crear cuenta")
        }
    }
}

// Componente reutilizable para campos de texto (definido una vez en este archivo)
@Composable
fun LoginTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    isPassword: Boolean = false
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(text = label, style = MaterialTheme.typography.bodyLarge)
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

annotation class LoginScreen
