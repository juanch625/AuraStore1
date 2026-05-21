package com.example.aurastore

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class FinalizarVentaActivity : AppCompatActivity() {

    private lateinit var adaptador: CarritoAdapter
    private lateinit var tvTotal: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_finalizar_venta)

        val rvCarrito = findViewById<RecyclerView>(R.id.rvCarrito)
        tvTotal = findViewById(R.id.tvTotalPagar)
        val btnPagar = findViewById<Button>(R.id.btnConfirmarPago)
        val btnVaciar = findViewById<Button>(R.id.btnVaciarCarrito)

        // 1. Configurar Adaptador con acción de eliminar individualmente
        adaptador = CarritoAdapter(CarritoManager.productosSeleccionados) { posicion ->
            CarritoManager.productosSeleccionados.removeAt(posicion)
            actualizarInterfaz()
            Toast.makeText(this, "Producto quitado", Toast.LENGTH_SHORT).show()
        }

        rvCarrito.layoutManager = LinearLayoutManager(this)
        rvCarrito.adapter = adaptador

        // 2. Acción de Vaciar Carrito Completo
        btnVaciar.setOnClickListener {
            if (CarritoManager.productosSeleccionados.isNotEmpty()) {
                AlertDialog.Builder(this)
                    .setTitle("¿Vaciar carrito?")
                    .setMessage("Se quitarán todos los productos seleccionados.")
                    .setPositiveButton("Sí, vaciar") { _, _ ->
                        CarritoManager.limpiar()
                        actualizarInterfaz()
                    }
                    .setNegativeButton("No", null)
                    .show()
            }
        }

        // 3. Confirmar Venta
        btnPagar.setOnClickListener {
            if (CarritoManager.productosSeleccionados.isNotEmpty()) {
                procesarVenta()
            } else {
                Toast.makeText(this, "El carrito está vacío", Toast.LENGTH_SHORT).show()
            }
        }

        actualizarInterfaz()
    }

    private fun actualizarInterfaz() {
        // Esto refresca la lista visualmente
        adaptador.notifyDataSetChanged()

        // Esto vuelve a sumar los precios y actualiza el TextView del total
        val total = CarritoManager.calcularTotal()
        tvTotal.text = "$$total"

        // Opcional: Si el carrito queda vacío, mostrar un aviso
        if (CarritoManager.productosSeleccionados.isEmpty()) {
            Toast.makeText(this, "El carrito está vacío", Toast.LENGTH_SHORT).show()
        }
    }

    private fun procesarVenta() {
        val dao = AromaDAO(this)
        val resumen = StringBuilder("--- TICKET DE VENTA AURA STORE ---\n\n")

        // Agrupamos para mostrar cantidades en el ticket final
        val agrupados = CarritoManager.productosSeleccionados.groupBy { it.id }

        agrupados.forEach { (_, lista) ->
            val p = lista[0]
            val subtotal = p.precio * lista.size
            resumen.append("${lista.size}x ${p.nombre} - $${subtotal}\n")

            // Descontamos del stock real en la BD una vez por cada unidad
            for (i in 1..lista.size) {
                if (p.id != null) dao.venderAroma(p.id, p.stock)
            }
        }

        resumen.append("\nTOTAL FINAL: $${CarritoManager.calcularTotal()}\n")
        resumen.append("¡Gracias por preferir Aura Store!")

        // Compartir Ticket
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, resumen.toString())
        }

        CarritoManager.limpiar()
        startActivity(Intent.createChooser(intent, "Enviar ticket por:"))
        finish()
    }
}