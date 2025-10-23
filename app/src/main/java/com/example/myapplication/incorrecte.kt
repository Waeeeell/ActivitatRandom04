package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class incorrecte : AppCompatActivity() {

    private lateinit var botonVolver: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_incorrecte)


        initComponent()
        initListeners()
    }

    private fun initComponent(){
        botonVolver = findViewById<Button>(R.id.volverPostIncorrecto)
    }

    private fun initListeners(){
        botonVolver.setOnClickListener {
            intent = Intent(this, SegundaActivity::class.java)
            startActivity(intent)
        }
    }
}