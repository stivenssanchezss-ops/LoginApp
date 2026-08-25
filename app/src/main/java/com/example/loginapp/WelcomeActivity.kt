package com.example.loginapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {

    private lateinit var tvBienvenida: TextView
    private lateinit var btnCerrarSesion: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        tvBienvenida = findViewById(R.id.tvBienvenida)
        btnCerrarSesion = findViewById(R.id.btnCerrarSesion)

        // Recuperamos el parámetro enviado desde LoginActivity (getStringExtra)
        val nombreUsuario = intent.getStringExtra("EXTRA_USUARIO") ?: "Usuario"

        // Desplegamos el mensaje personalizado
        tvBienvenida.text = "¡Bienvenido/a, $nombreUsuario!"

        // Al presionar "Cerrar Sesión", finalizamos la Activity actual
        // para retornar automáticamente a LoginActivity (que sigue en la pila)
        btnCerrarSesion.setOnClickListener {
            finish()
        }
    }
}
