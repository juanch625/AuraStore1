package com.example.aurastore

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var imagenSeleccionadaUri: String? = null
    private lateinit var ivPreview: ImageView

    // Lanzador para abrir la galería
    private val galleryLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let {
            imagenSeleccionadaUri = it.toString()
            ivPreview.visibility = View.VISIBLE // Ahora se hace visible al elegir la foto
            ivPreview.setImageURI(it)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Vinculamos con los IDs de tu XML
        ivPreview = findViewById(R.id.ivPreview)
        val btnFoto = findViewById<Button>(R.id.btnSeleccionarImagen)
        val btnGuardar = findViewById<Button>(R.id.btnGuardarAroma)
        val btnInventario = findViewById<Button>(R.id.btnVerInventario)

        val etNombre = findViewById<EditText>(R.id.etNombreAroma)
        val etMarca = findViewById<EditText>(R.id.etMarcaAroma)
        val etPrecio = findViewById<EditText>(R.id.etPrecioAroma)
        val etStock = findViewById<EditText>(R.id.etStockAroma)
        val etDesc = findViewById<EditText>(R.id.etDescripcionAroma)
        val etCat = findViewById<EditText>(R.id.etCategoriaAroma)

        val dao = AromaDAO(this)

        btnFoto.setOnClickListener {
            galleryLauncher.launch("image/*") // Abre la galería
        }

        btnGuardar.setOnClickListener {
            // Capturar datos
            val nombre = etNombre.text.toString()
            val marca = etMarca.text.toString()
            val precio = etPrecio.text.toString().toDoubleOrNull() ?: 0.0
            val stock = etStock.text.toString().toIntOrNull() ?: 0
            val descripcion = etDesc.text.toString()
            val categoria = etCat.text.toString()

            if (nombre.isNotEmpty() && marca.isNotEmpty()) {
                val nuevo = Aroma(
                    nombre = nombre,
                    marca = marca,
                    precio = precio,
                    descripcion = descripcion,
                    stock = stock,
                    categoria = categoria,
                    imagenUri = imagenSeleccionadaUri // <--- Aquí guardamos la ruta de la foto
                )

                if (dao.insertar(nuevo) > 0) {
                    Toast.makeText(this, "Aroma guardado con éxito", Toast.LENGTH_SHORT).show()
                    // Limpiar campos
                    etNombre.text.clear()
                    ivPreview.visibility = View.GONE
                    imagenSeleccionadaUri = null
                }
            } else {
                Toast.makeText(this, "Completa nombre y marca", Toast.LENGTH_SHORT).show()
            }
        }

        btnInventario.setOnClickListener {
            val intent = Intent(this, InventarioActivity::class.java)
            intent.putExtra("ROL", "ADMIN") // Para que el Admin pueda editar/borrar
            startActivity(intent)
        }
    }
}