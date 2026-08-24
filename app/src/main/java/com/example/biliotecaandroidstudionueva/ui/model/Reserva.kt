package com.example.biliotecaandroidstudionueva.ui.model

data class Reserva(
    val nombreLibro: String = "Clean Code",
    val autor: String = "Robert C. Martin",
    val fechaReserva: String = "15/06/2026",
    val codigoReserva: String = "RES-2026-001",
    val estado: String = "Activa"
)