package com.example.aurastore

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(
    context,
    ConfiguracionBD.BD_NOMBRE,
    null,
    ConfiguracionBD.BD_VERSION
) {

    override fun onCreate(db: SQLiteDatabase?) {
        // Estructura completa con 7 columnas
        val crearTablaAromas = "CREATE TABLE ${ConfiguracionBD.TablaAromas.TABLA_NOMBRE} (" +
                "${ConfiguracionBD.TablaAromas.COL_ID} INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "${ConfiguracionBD.TablaAromas.COL_NOMBRE} TEXT, " +
                "${ConfiguracionBD.TablaAromas.COL_MARCA} TEXT, " +
                "${ConfiguracionBD.TablaAromas.COL_PRECIO} REAL, " +
                "${ConfiguracionBD.TablaAromas.COL_DESCRIPCION} TEXT, " +
                "${ConfiguracionBD.TablaAromas.COL_STOCK} INTEGER DEFAULT 0, " +
                "${ConfiguracionBD.TablaAromas.COL_CATEGORIA} TEXT DEFAULT 'General')"

        db?.execSQL(crearTablaAromas)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        // Si el usuario viene de la versión 1 o 2, añadimos lo que falta
        if (oldVersion < 2) {
            // Esto por si no tenían el stock antes
            try {
                db?.execSQL("ALTER TABLE ${ConfiguracionBD.TablaAromas.TABLA_NOMBRE} ADD COLUMN ${ConfiguracionBD.TablaAromas.COL_STOCK} INTEGER DEFAULT 0")
            } catch (e: Exception) {}
        }

        if (oldVersion < 3) {
            // ESTA ES LA LÍNEA CLAVE: Añade la categoría a la base de datos existente
            db?.execSQL("ALTER TABLE ${ConfiguracionBD.TablaAromas.TABLA_NOMBRE} ADD COLUMN ${ConfiguracionBD.TablaAromas.COL_CATEGORIA} TEXT DEFAULT 'General'")
        }
    }
}