package com.example.biliotecaandroidstudionueva.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.biliotecaandroidstudionueva.ui.model.Reserva
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ReservaViewModel : ViewModel() {

    private val _reserva = MutableStateFlow(Reserva())
    val reserva: StateFlow<Reserva> = _reserva.asStateFlow()

    fun actualizarFechaReserva(nuevaFecha: String) {
        _reserva.value = _reserva.value.copy(
            fechaReserva = nuevaFecha
        )
    }
}