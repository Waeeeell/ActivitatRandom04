package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class correcte : AppCompatActivity() {

    private lateinit var botpn: Button
    private lateinit var textoResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_correcte)

        initComponent()
        initListeners()

        val nombre = intent.getStringExtra("nombre") ?: ""
        val numeroIntroducido = intent.getIntExtra("numeroIntroducido", -1)
        val numeroCorrecto = intent.getIntExtra("numeroCorrecto", 3)

        textoResultado.text = "¡Correcto, $nombre!\nHas puesto $numeroIntroducido y era $numeroCorrecto."
    }

    private fun initComponent() {
        botpn = findViewById(R.id.volverPostCorrecto)
        textoResultado = findViewById(R.id.enhorabuena)
    }

    private fun initListeners() {
        botpn.setOnClickListener {
            val intent = Intent(this, SegundaActivity::class.java)
            startActivity(intent)
        }
    }
}
