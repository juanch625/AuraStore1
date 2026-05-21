package com.example.aurastore

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.net.URLEncoder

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

        adaptador = CarritoAdapter(CarritoManager.productosSeleccionados) { posicion ->
            CarritoManager.productosSeleccionados.removeAt(posicion)
            actualizarInterfaz()
            Toast.makeText(this, "Producto quitado", Toast.LENGTH_SHORT).show()
        }

        rvCarrito.layoutManager = LinearLayoutManager(this)
        rvCarrito.adapter = adaptador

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
        adaptador.notifyDataSetChanged()
        val total = CarritoManager.calcularTotal()
        tvTotal.text = "$$total"
        if (CarritoManager.productosSeleccionados.isEmpty()) {
            Toast.makeText(this, "El carrito está vacío", Toast.LENGTH_SHORT).show()
        }
    }

    private fun procesarVenta() {
        val dao = AromaDAO(this)
        val total = CarritoManager.calcularTotal()
        val mensajeWA = StringBuilder("*--- NUEVO PEDIDO AURA STORE ---*\n\n")

        val agrupados = CarritoManager.productosSeleccionados.groupBy { it.id }

        agrupados.forEach { (_, lista) ->
            val p = lista[0]
            val subtotal = p.precio * lista.size
            mensajeWA.append("✅ *${lista.size}x* ${p.nombre} - $${subtotal}\n")

            for (i in 1..lista.size) {
                dao.venderAroma(p.id, p.stock)
            }
        }

        mensajeWA.append("\n💰 *TOTAL A PAGAR: $$total*")
        mensajeWA.append("\n\n_Por favor, confírmeme la disponibilidad para proceder con el pago._")

        val numeroTelefono = "573000000000" // 👈 Pon tu número real aquí

        try {
            val url = "https://api.whatsapp.com/send?phone=$numeroTelefono&text=" +
                    URLEncoder.encode(mensajeWA.toString(), "UTF-8")
            val intentWA = Intent(Intent.ACTION_VIEW)
            intentWA.data = Uri.parse(url)

            CarritoManager.limpiar()
            startActivity(intentWA)
            finish()
        } catch (e: Exception) {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, mensajeWA.toString())
            }
            startActivity(Intent.createChooser(shareIntent, "Enviar pedido por:"))
            CarritoManager.limpiar()
            finish()
        }
    }
} // <--- Esta llave es la que cierra la clase. ¡Es fundamental!