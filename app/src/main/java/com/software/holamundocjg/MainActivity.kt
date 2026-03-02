package com.software.holamundocjg

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

// Usamos AppCompatActivity para poder usar Layouts XML
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Esta línea es la que conecta con el archivo activity_main.xml
        setContentView(R.layout.activity_main)

        val btnEnviar = findViewById<Button>(R.id.btnEnviar)
        val txtNombre = findViewById<EditText>(R.id.txtNombre)

        btnEnviar.setOnClickListener {
            val nombre = txtNombre.text.toString()
            val intent = Intent(this, SaludoActivity::class.java)
            intent.putExtra("NOMBRE_USUARIO", nombre)
            startActivity(intent)
        }
    }
}