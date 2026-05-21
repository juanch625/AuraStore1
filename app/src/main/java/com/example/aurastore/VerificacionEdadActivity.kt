package com.example.aurastore

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class VerificacionEdadActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_verificacion_edad)

        val btnSi = findViewById<Button>(R.id.btnSiEdad)
        val btnNo = findViewById<Button>(R.id.btnNoEdad)

        btnSi.setOnClickListener {
            // Ir al nuevo Menú de Inicio (Cliente vs Admin)
            val intent = Intent(this, InicioMenuActivity::class.java)
            startActivity(intent)
            finish()
        }

        btnNo.setOnClickListener {
            Toast.makeText(this, "Lo sentimos, debes ser mayor de edad", Toast.LENGTH_LONG).show()
            finish()
        }
    }
}