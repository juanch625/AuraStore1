package com.example.aurastore

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Referencias a los campos existentes
        val etNombre = findViewById<EditText>(R.id.etNombreAroma)
        val etMarca = findViewById<EditText>(R.id.etMarcaAroma)
        val etPrecio = findViewById<EditText>(R.id.etPrecioAroma)
        val etDescripcion = findViewById<EditText>(R.id.etDescripcionAroma)
        val etStock = findViewById<EditText>(R.id.etStockAroma)

        // REFERENCIA AL NUEVO CAMPO (Asegúrate de tener este ID en tu XML)
        val etCategoria = findViewById<EditText>(R.id.etCategoriaAroma)

        val btnGuardar = findViewById<Button>(R.id.btnGuardarAroma)
        val btnVerInventario = findViewById<Button>(R.id.btnVerInventario)

        val aromaDAO = AromaDAO(this)

        btnGuardar.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val marca = etMarca.text.toString().trim()
            val precioStr = etPrecio.text.toString()
            val desc = etDescripcion.text.toString().trim()
            val stockStr = etStock.text.toString()
            val categoria = etCategoria.text.toString().trim() // Capturamos la categoría

            // Validamos que el nombre, precio y categoría no estén vacíos
            if (nombre.isNotEmpty() && precioStr.isNotEmpty() && categoria.isNotEmpty()) {
                val precio = precioStr.toDouble()
                val stock = if (stockStr.isNotEmpty()) stockStr.toInt() else 0

                val nuevoAroma = Aroma(
                    nombre = nombre,
                    marca = marca,
                    precio = precio,
                    descripcion = desc,
                    stock = stock,
                    categoria = categoria // Pasamos la categoría al objeto
                )

                val id = aromaDAO.insertar(nuevoAroma)

                if (id > 0) {
                    Toast.makeText(this, "Registrado en $categoria", Toast.LENGTH_SHORT).show()

                    // Limpiar todos los campos
                    etNombre.text.clear()
                    etMarca.text.clear()
                    etPrecio.text.clear()
                    etDescripcion.text.clear()
                    etStock.text.clear()
                    etCategoria.text.clear()
                }
            } else {
                Toast.makeText(this, "Nombre, Precio y Categoría son obligatorios", Toast.LENGTH_SHORT).show()
            }
        }

        btnVerInventario.setOnClickListener {
            val intent = Intent(this, InventarioActivity::class.java)
            intent.putExtra("ROL", "ADMIN") // Siempre pasamos el ROL para mantener la seguridad
            startActivity(intent)
        }
    }
}