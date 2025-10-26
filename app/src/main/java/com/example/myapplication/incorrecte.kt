package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class incorrecte : AppCompatActivity() {

    private lateinit var botonVolver: Button
    private lateinit var textoResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_incorrecte)

        initComponent()
        initListeners()

        val nombre = intent.getStringExtra("nombre") ?: ""
        val numeroIntroducido = intent.getIntExtra("numeroIntroducido", -1)
        val numeroCorrecto = intent.getIntExtra("numeroCorrecto", 3)

        textoResultado.text = "Incorrecto, $nombre.\nEra $numeroCorrecto y pusiste $numeroIntroducido."
    }

    private fun initComponent() {
        botonVolver = findViewById(R.id.volverPostIncorrecto)
        textoResultado = findViewById(R.id.informaIncorrecto)
    }

    private fun initListeners() {
        botonVolver.setOnClickListener {
            val intent = Intent(this, SegundaActivity::class.java)
            startActivity(intent)
        }
    }
}
