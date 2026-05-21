package com.example.aurastore

object CarritoManager {
    // Lista de productos seleccionados
    val productosSeleccionados = mutableListOf<Aroma>()

    fun agregar(aroma: Aroma) {
        productosSeleccionados.add(aroma)
    }

    fun calcularTotal(): Double {
        return productosSeleccionados.sumOf { it.precio }
    }

    fun limpiar() {
        productosSeleccionados.clear()
    }
}