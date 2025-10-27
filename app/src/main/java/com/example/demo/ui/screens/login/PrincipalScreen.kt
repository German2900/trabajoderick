package com.example.demo.ui.screens.login



import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.demo.viewmodel.PrincipalViewModel
import java.util.Locale

@Composable
fun PrincipalScreen(
    viewModel: PrincipalViewModel = viewModel(),
    onCarSelected: (String) -> Unit,
    onNavigateToVenta: () -> Unit
) {
    val destacados by viewModel.destacados.collectAsState()
    var busqueda by remember { mutableStateOf("") }

    // Simulación de los botones de filtro
    val filtros = listOf("Comprar", "Vender", "Cambio")
    var filtroActivo by remember { mutableStateOf("Comprar") }

    Scaffold(
        topBar = {
            Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
                // Título y Subtítulo
                Text("MotorHub", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
                Text("Transformando", style = MaterialTheme.typography.bodyMedium)

                // Barra de Búsqueda
                OutlinedTextField(
                    value = busqueda,
                    onValueChange = { busqueda = it },
                    label = { Text("Busca por marca") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Buscar") },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp)
                )

                // Botones de Filtro
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    filtros.forEach { filtro ->
                        Button(
                            onClick = {
                                filtroActivo = filtro
                                if (filtro == "Vender") onNavigateToVenta() // Navegación directa al Vender
                            },
                            // Cambia el color si es el filtro activo
                            colors = if (filtroActivo == filtro) ButtonDefaults.buttonColors() else ButtonDefaults.outlinedButtonColors()
                        ) {
                            Text(filtro)
                        }
                    }
                }
            }
        }
    ) { paddingValues ->
        Column(Modifier.padding(paddingValues).padding(horizontal = 16.dp)) {
            Text("Destacados", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(vertical = 8.dp))

            LazyColumn {
                items(destacados.filter {
                    // Filtro simple por búsqueda
                    it.titulo.lowercase(Locale.ROOT).contains(busqueda.lowercase(Locale.ROOT))
                }) { car ->
                    CarroDestacadoCard(
                        carTitle = car.titulo,
                        carDetails = "${car.ano}-${car.kilometraje} km",
                        carPrice = "$${String.format("%,.2f", car.precio)}", // Formato de moneda
                        onClick = { onCarSelected(car.id) }
                    )
                }
            }
        }
    }
}

// Tarjeta para la lista de autos
@Composable
fun CarroDestacadoCard(
    carTitle: String,
    carDetails: String,
    carPrice: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(carTitle, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(4.dp))
            Text(carDetails, style = MaterialTheme.typography.bodyMedium)
            Text(carPrice, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
        }
    }
}