package com.example.aurastore

object ConfiguracionBD {
    const val BD_NOMBRE = "AuraStore.db"
    const val BD_VERSION = 1

    object TablaAromas {
        const val TABLA_NOMBRE = "aromas"
        const val COL_ID = "id"
        const val COL_NOMBRE = "nombre"
        const val COL_MARCA = "marca"
        const val COL_PRECIO = "precio"
        const val COL_DESCRIPCION = "descripcion"

        const val COL_STOCK = "stock" // <-- Nueva constante

        const val COL_CATEGORIA = "categoria" // <--- Agrega esto
    }
}