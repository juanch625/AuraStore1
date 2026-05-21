package com.example.aurastore

import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class DetalleProductoActivity : AppCompatActivity() {

    // Variable para controlar la cantidad elegida por el usuario
    private var cantidadSeleccionada = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_producto)

        // 1. Recuperar los datos enviados desde el adaptador
        val id = intent.getIntExtra("ID", 0) // Importante recuperar el ID para el descuento de stock
        val nombre = intent.getStringExtra("NOMBRE") ?: ""
        val marca = intent.getStringExtra("MARCA") ?: ""
        val precio = intent.getDoubleExtra("PRECIO", 0.0)
        val descripcion = intent.getStringExtra("DESCRIPCION") ?: ""
        val stock = intent.getIntExtra("STOCK", 0)
        val uriImagen = intent.getStringExtra("IMAGEN_URI")

        // 2. Vincular vistas
        val ivDetalle = findViewById<ImageView>(R.id.ivDetalleImagen)
        val tvNombre = findViewById<TextView>(R.id.tvDetalleNombre)
        val tvMarca = findViewById<TextView>(R.id.tvDetalleMarca)
        val tvPrecio = findViewById<TextView>(R.id.tvDetallePrecio)
        val tvDesc = findViewById<TextView>(R.id.tvDetalleDescripcion)

        val tvCantidad = findViewById<TextView>(R.id.tvCantidadDetalle)
        val btnMas = findViewById<Button>(R.id.btnMas)
        val btnMenos = findViewById<Button>(R.id.btnMenos)
        val btnAgregar = findViewById<Button>(R.id.btnAgregarAlCarritoDetalle)

        // 3. Asignar valores a las vistas
        tvNombre.text = nombre
        tvMarca.text = marca
        tvPrecio.text = "$$precio"
        tvDesc.text = descripcion

        // 4. Cargar imagen con Glide
        Glide.with(this)
            .load(uriImagen)
            .placeholder(R.drawable.ic_launcher_background)
            .error(R.drawable.ic_launcher_background)
            .into(ivDetalle)

        // 5. Lógica del Selector de Cantidad
        btnMas.setOnClickListener {
            if (cantidadSeleccionada < stock) {
                cantidadSeleccionada++
                tvCantidad.text = cantidadSeleccionada.toString()
            } else {
                Toast.makeText(this, "Stock máximo alcanzado ($stock)", Toast.LENGTH_SHORT).show()
            }
        }

        btnMenos.setOnClickListener {
            if (cantidadSeleccionada > 1) {
                cantidadSeleccionada--
                tvCantidad.text = cantidadSeleccionada.toString()
            }
        }

        // 6. Validación de Stock Inicial
        if (stock <= 0) {
            btnAgregar.isEnabled = false
            btnAgregar.text = "Agotado"
            btnAgregar.backgroundTintList = ColorStateList.valueOf(getColor(android.R.color.darker_gray))
            btnMas.isEnabled = false
            btnMenos.isEnabled = false
        }

        // 7. Acción de Agregar al Carrito
        btnAgregar.setOnClickListener {
            // Añadimos el producto al carrito la cantidad de veces seleccionada
            repeat(cantidadSeleccionada) {
                val aromaSeleccionado = Aroma(
                    id = id,
                    nombre = nombre,
                    marca = marca,
                    precio = precio,
                    descripcion = descripcion,
                    stock = stock,
                    categoria = ""
                )
                CarritoManager.agregar(aromaSeleccionado)
            }

            Toast.makeText(this, "🛒 $cantidadSeleccionada unidades de $nombre añadidas", Toast.LENGTH_SHORT).show()

            // Abrimos la pantalla de confirmación/pago
            val intentVenta = Intent(this, FinalizarVentaActivity::class.java)
            startActivity(intentVenta)
            finish()
        }
    }
}