package com.example.aurastore

data class Aroma(
    val id: Int? = null,
    val nombre: String,
    val marca: String,
    val descripcion: String,
    val precio: Double,
    val stock: Int,
    val categoria: String = "General" // Añadimos esto
)