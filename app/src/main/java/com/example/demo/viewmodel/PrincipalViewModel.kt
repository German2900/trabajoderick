package com.example.demo.viewmodel

import androidx.lifecycle.ViewModel
import com.example.demo.data.Carro
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class PrincipalViewModel : ViewModel() {
    // Simulación de datos estáticos para la lista de destacados
    private val _destacados = MutableStateFlow(listOf(
        Carro("1", "Mercedes clase G53", "G53", 2016, 80000, "negro", 360000.00, "SUV potente."),
        Carro("2", "Tesla Cibertruck", "Cibertruck", 2024, 1000, "gris", 1000000.00, "Camioneta futurista."),
        Carro("3", "Mercedes clase G53", "G53", 2016, 80000, "negro", 360000.00, "SUV potente."),
        Carro("4", "Mercedes clase G53", "G53", 2016, 80000, "negro", 360000.00, "SUV potente.")
    ))
    val destacados: StateFlow<List<Carro>> = _destacados

    // Aquí iría la lógica para buscar, filtrar y cargar datos de una API.
}