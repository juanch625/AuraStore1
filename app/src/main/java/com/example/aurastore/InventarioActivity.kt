package com.example.aurastore

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class InventarioActivity : AppCompatActivity() {

    private lateinit var adaptador: AromaAdapter
    private lateinit var listaCompleta: List<Aroma>
    private lateinit var dao: AromaDAO

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inventario)

        dao = AromaDAO(this)
        val rvAromas = findViewById<RecyclerView>(R.id.rvAromas)
        val svBuscador = findViewById<SearchView>(R.id.svBuscador)
        val fabCarrito = findViewById<FloatingActionButton>(R.id.fabCarrito)

        // 1. Cargar datos iniciales
        listaCompleta = dao.obtenerTodos()
        adaptador = AromaAdapter(listaCompleta)
        rvAromas.layoutManager = LinearLayoutManager(this)
        rvAromas.adapter = adaptador

        // Botones de Filtro
        val btnTodos = findViewById<Button>(R.id.btnFiltroTodos)
        val btnImportados = findViewById<Button>(R.id.btnFiltroImportados)
        val btnNacionales = findViewById<Button>(R.id.btnFiltroNacionales)
        val btnExclusivos = findViewById<Button>(R.id.btnFiltroExclusivos)

        // LÓGICA DE FILTROS MEJORADA
        btnTodos.setOnClickListener {
            adaptador.filtrarLista(listaCompleta)
        }

        // --- BOTÓN IMPORTADOS ---
        btnImportados.setOnClickListener {
            val filtrados = listaCompleta.filter { aroma ->
                aroma.categoria.trim().contains("Importado", ignoreCase = true)
            }
            adaptador.filtrarLista(filtrados)
            if (filtrados.isEmpty()) Toast.makeText(this, "Sin resultados en Importados", Toast.LENGTH_SHORT).show()
        }

// --- BOTÓN NACIONALES ---
        btnNacionales.setOnClickListener {
            val filtrados = listaCompleta.filter { aroma ->
                aroma.categoria.trim().contains("Nacional", ignoreCase = true)
            }
            adaptador.filtrarLista(filtrados)
            if (filtrados.isEmpty()) Toast.makeText(this, "Sin resultados en Nacionales", Toast.LENGTH_SHORT).show()
        }

// --- BOTÓN EXCLUSIVOS ---
        btnExclusivos.setOnClickListener {
            val filtrados = listaCompleta.filter { aroma ->
                aroma.categoria.trim().contains("Exclusivo", ignoreCase = true)
            }
            adaptador.filtrarLista(filtrados)
            if (filtrados.isEmpty()) Toast.makeText(this, "Sin resultados en Exclusivos", Toast.LENGTH_SHORT).show()
        }

        // Buscador
        svBuscador.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false
            override fun onQueryTextChange(newText: String?): Boolean {
                val filtrados = listaCompleta.filter { it.nombre.contains(newText ?: "", ignoreCase = true) }
                adaptador.filtrarLista(filtrados)
                return true
            }
        })

        fabCarrito.setOnClickListener {
            if (CarritoManager.productosSeleccionados.isNotEmpty()) {
                startActivity(Intent(this, FinalizarVentaActivity::class.java))
            } else {
                Toast.makeText(this, "Carrito vacío", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // ESTO ES CLAVE: Si vuelves de registrar un producto, la lista se actualiza
    override fun onResume() {
        super.onResume()
        listaCompleta = dao.obtenerTodos()
        adaptador.filtrarLista(listaCompleta)
    }
}