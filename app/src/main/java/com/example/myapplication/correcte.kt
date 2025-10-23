package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class correcte : AppCompatActivity() {

    private lateinit var botpn : Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_correcte)

        initComponent()
        initListeners()


    }

    private fun initComponent(){
        botpn = findViewById<Button>(R.id.volverPostCorrecto)

    }

    private fun initListeners(){
        botpn.setOnClickListener {
            intent = Intent(this, SegundaActivity::class.java)
            startActivity(intent)
        }
    }
}