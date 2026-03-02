package com.software.holamundocjg

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SaludoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_saludo)

        val nombre = intent.getStringExtra("NOMBRE_USUARIO")
        val txtSaludo = findViewById<TextView>(R.id.txtSaludo)
        txtSaludo.text = "¡Hola $nombre, bienvenida a HolaMundoCJG!"
    }
}