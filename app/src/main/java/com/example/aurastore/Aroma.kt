package com.example.aurastore

data class Aroma(
    val id: Int = 0,
    val nombre: String,
    val marca: String,
    val precio: Double,
    val descripcion: String,
    val stock: Int,
    val categoria: String,
    val imagenUri: String? = null
)