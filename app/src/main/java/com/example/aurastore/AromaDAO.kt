package com.example.aurastore

import android.content.ContentValues
import android.content.Context

class AromaDAO(context: Context) {
    private val helper = DatabaseHelper(context)

    // INSERTAR: Crear un nuevo producto
    fun insertar(aroma: Aroma): Long {
        val db = helper.writableDatabase
        val values = ContentValues().apply {
            put("nombre", aroma.nombre)
            put("marca", aroma.marca)
            put("descripcion", aroma.descripcion)
            put("precio", aroma.precio)
            put("stock", aroma.stock)
            put("categoria", aroma.categoria)
        }
        return db.insert("aromas", null, values)
    }

    // LEER: Obtener todos los productos
    fun obtenerTodos(): List<Aroma> {
        val lista = mutableListOf<Aroma>()
        val db = helper.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM aromas", null)

        if (cursor.moveToFirst()) {
            do {
                lista.add(Aroma(
                    id = cursor.getInt(0),
                    nombre = cursor.getString(1),
                    marca = cursor.getString(2),
                    precio = cursor.getDouble(3),
                    descripcion = cursor.getString(4),
                    stock = cursor.getInt(5),
                    categoria = if (cursor.columnCount > 6) cursor.getString(6) else "General"
                ))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return lista
    }

    // ACTUALIZAR: Modificar un producto existente (NUEVO)
    fun actualizar(aroma: Aroma): Int {
        val db = helper.writableDatabase
        val values = ContentValues().apply {
            put("nombre", aroma.nombre)
            put("marca", aroma.marca)
            put("precio", aroma.precio)
            put("descripcion", aroma.descripcion)
            put("stock", aroma.stock)
            put("categoria", aroma.categoria)
        }
        // Actualizamos donde el ID coincida
        return db.update("aromas", values, "id=?", arrayOf(aroma.id.toString()))
    }

    // ELIMINAR: Borrar un producto (NUEVO)
    fun eliminar(id: Int?): Int {
        val db = helper.writableDatabase
        return db.delete("aromas", "id=?", arrayOf(id.toString()))
    }

    // Función para descontar stock al vender
    fun venderAroma(id: Int, stockActual: Int) {
        val db = helper.writableDatabase
        val nuevoStock = stockActual - 1
        val values = android.content.ContentValues().apply {
            put("stock", if (nuevoStock > 0) nuevoStock else 0)
        }
        db.update("aromas", values, "id=?", arrayOf(id.toString()))
    }
}