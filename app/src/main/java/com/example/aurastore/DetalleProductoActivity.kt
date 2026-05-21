package com.example.aurastore

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DetalleProductoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_producto)

        // Recuperar los datos enviados desde el adaptador
        val nombre = intent.getStringExtra("NOMBRE") ?: ""
        val marca = intent.getStringExtra("MARCA") ?: ""
        val precio = intent.getDoubleExtra("PRECIO", 0.0)
        val descripcion = intent.getStringExtra("DESCRIPCION") ?: ""
        val stock = intent.getIntExtra("STOCK", 0)

        // Vincular vistas
        findViewById<TextView>(R.id.tvDetalleNombre).text = nombre
        findViewById<TextView>(R.id.tvDetalleMarca).text = marca
        findViewById<TextView>(R.id.tvDetallePrecio).text = "$$precio"
        findViewById<TextView>(R.id.tvDetalleDescripcion).text = descripcion

        val btnAgregar = findViewById<Button>(R.id.btnAgregarAlCarritoDetalle)

        // Si no hay stock, desactivar botón
        if (stock <= 0) {
            btnAgregar.isEnabled = false
            btnAgregar.text = "Agotado"
            btnAgregar.backgroundTintList = getColorStateList(android.R.color.darker_gray)
        }

        btnAgregar.setOnClickListener {
            // Creamos un objeto temporal para el carrito
            val aromaSeleccionado = Aroma(
                nombre = nombre,
                marca = marca,
                precio = precio,
                descripcion = descripcion,
                stock = stock,
                categoria = ""
            )
            CarritoManager.agregar(aromaSeleccionado)
            Toast.makeText(this, "🛒 $nombre agregado al carrito", Toast.LENGTH_SHORT).show()
            finish() // Opcional: Cerrar la pantalla y volver al catálogo
        }
    }
}