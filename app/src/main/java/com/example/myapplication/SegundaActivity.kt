package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class SegundaActivity : AppCompatActivity() {

    private lateinit var volver: Button
    private lateinit var numeroIntroducido: EditText
    private lateinit var comprobarButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_segunda)

        val nombre = intent.getStringExtra("nombre") ?: "Ningún nombre"
        val nombreMostrar = findViewById<TextView>(R.id.mostrarNombre)
        nombreMostrar.text = "Perfecto, $nombre, te toca adivinar un número entre el 1 y el 3"

        initComponent()
        initListeners()
    }

    private fun initComponent() {
        volver = findViewById(R.id.volver)
        numeroIntroducido = findViewById(R.id.introduceNumero)
        comprobarButton = findViewById(R.id.comprobarButton)
    }

    private fun initListeners() {
        volver.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        comprobarButton.setOnClickListener {
            comprovaNumero()
        }
    }

    private fun comprovaNumero() {
        val digit = numeroIntroducido.text.toString().trim()
        val numeroConvertido = digit.toIntOrNull()
        val nombre = intent.getStringExtra("nombre") ?: "Ningún nombre"

        if (numeroConvertido in 1..3) {
            if (numeroConvertido == 3) {
                val intent = Intent(this, correcte::class.java)
                intent.putExtra("nombre", nombre)
                intent.putExtra("numeroIntroducido", numeroConvertido)
                intent.putExtra("numeroCorrecto", 3)
                startActivity(intent)
            } else {
                val intent = Intent(this, incorrecte::class.java)
                intent.putExtra("nombre", nombre)
                intent.putExtra("numeroIntroducido", numeroConvertido)
                intent.putExtra("numeroCorrecto", 3)
                startActivity(intent)
            }
        } else {
            numeroIntroducido.error = "Error, escoge del 1 al 3"
        }
    }
}
