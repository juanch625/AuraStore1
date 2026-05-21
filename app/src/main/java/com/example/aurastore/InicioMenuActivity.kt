package com.example.aurastore

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class InicioMenuActivity : AppCompatActivity() {

    private var contadorToques = 0
    private var ultimoToqueTime: Long = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inicio_menu)

        val btnCliente = findViewById<Button>(R.id.btnModoCliente)
        val btnAdmin = findViewById<Button>(R.id.btnModoAdmin)

        // Botón normal para clientes
        btnCliente.setOnClickListener {
            val intent = Intent(this, InventarioActivity::class.java)
            intent.putExtra("ROL", "CLIENTE")
            startActivity(intent)
        }

        // El botón "Secreto" de Términos y Condiciones
        btnAdmin.setOnClickListener {
            val tiempoActual = System.currentTimeMillis()

            // Si pasan más de 1.5 segundos entre toques, se reinicia el contador
            if (tiempoActual - ultimoToqueTime > 1500) {
                contadorToques = 0
            }

            contadorToques++
            ultimoToqueTime = tiempoActual

            if (contadorToques >= 5) {
                contadorToques = 0 // Reiniciar
                solicitarAccesoAdmin()
            } else {
                // Mensaje genérico para no levantar sospechas
                Toast.makeText(this, "Versión del sistema: 1.0.2", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun solicitarAccesoAdmin() {
        val input = EditText(this)
        input.hint = "Introduce PIN"
        // Teclado numérico que oculta los caracteres con asteriscos
        input.inputType = android.text.InputType.TYPE_CLASS_NUMBER or android.text.InputType.TYPE_NUMBER_VARIATION_PASSWORD

        AlertDialog.Builder(this)
            .setTitle("Configuración Avanzada")
            .setMessage("Solo personal autorizado:")
            .setView(input)
            .setCancelable(false)
            .setPositiveButton("Validar") { _, _ ->
                val pin = input.text.toString()
                if (pin == "1234") {
                    val intent = Intent(this, MainActivity::class.java)
                    intent.putExtra("ROL", "ADMIN")
                    startActivity(intent)
                } else {
                    Toast.makeText(this, "Error de autenticación", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cerrar", null)
            .show()
    }
}