package com.example.aurastore

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(
    context,
    ConfiguracionBD.BD_NOMBRE,
    null,
    ConfiguracionBD.BD_VERSION // Asegúrate que en ConfiguracionBD esto sea 4
) {

    override fun onCreate(db: SQLiteDatabase?) {
        // Estructura completa con 8 columnas (incluyendo imagen)
        val crearTablaAromas = "CREATE TABLE ${ConfiguracionBD.TablaAromas.TABLA_NOMBRE} (" +
                "${ConfiguracionBD.TablaAromas.COL_ID} INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "${ConfiguracionBD.TablaAromas.COL_NOMBRE} TEXT, " +
                "${ConfiguracionBD.TablaAromas.COL_MARCA} TEXT, " +
                "${ConfiguracionBD.TablaAromas.COL_PRECIO} REAL, " +
                "${ConfiguracionBD.TablaAromas.COL_DESCRIPCION} TEXT, " +
                "${ConfiguracionBD.TablaAromas.COL_STOCK} INTEGER DEFAULT 0, " +
                "${ConfiguracionBD.TablaAromas.COL_CATEGORIA} TEXT DEFAULT 'General', " +
                "imagenUri TEXT)" // <-- La nueva columna para la ruta de la imagen

        db?.execSQL(crearTablaAromas)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        if (oldVersion < 2) {
            try {
                db?.execSQL("ALTER TABLE ${ConfiguracionBD.TablaAromas.TABLA_NOMBRE} ADD COLUMN ${ConfiguracionBD.TablaAromas.COL_STOCK} INTEGER DEFAULT 0")
            } catch (e: Exception) {}
        }

        if (oldVersion < 3) {
            try {
                db?.execSQL("ALTER TABLE ${ConfiguracionBD.TablaAromas.TABLA_NOMBRE} ADD COLUMN ${ConfiguracionBD.TablaAromas.COL_CATEGORIA} TEXT DEFAULT 'General'")
            } catch (e: Exception) {}
        }

        // --- NUEVA ACTUALIZACIÓN A VERSIÓN 4 ---
        if (oldVersion < 4) {
            try {
                // Añadimos la columna de imagen a las bases de datos existentes
                db?.execSQL("ALTER TABLE ${ConfiguracionBD.TablaAromas.TABLA_NOMBRE} ADD COLUMN imagenUri TEXT")
            } catch (e: Exception) {}
        }
    }
}