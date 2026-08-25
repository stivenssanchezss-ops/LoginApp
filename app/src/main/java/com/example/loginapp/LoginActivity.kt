package com.example.loginapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    // Referencias a los widgets del layout
    private lateinit var etUsuario: EditText
    private lateinit var etPassword: EditText
    private lateinit var tvError: TextView
    private lateinit var btnIngresar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Vinculamos las vistas con sus IDs del XML (findViewById)
        etUsuario = findViewById(R.id.etUsuario)
        etPassword = findViewById(R.id.etPassword)
        tvError = findViewById(R.id.tvError)
        btnIngresar = findViewById(R.id.btnIngresar)

        // Evento OnClickListener del botón "Ingresar"
        btnIngresar.setOnClickListener {
            validarYEnviar()
        }
    }

    private fun validarYEnviar() {
        val usuario = etUsuario.text.toString().trim()
        val password = etPassword.text.toString().trim()

        // Validación: ningún campo debe estar vacío
        if (usuario.isEmpty() || password.isEmpty()) {
            tvError.visibility = View.VISIBLE
            return
        }

        tvError.visibility = View.GONE

        // Creamos un Intent EXPLÍCITO hacia WelcomeActivity
        val intent = Intent(this, WelcomeActivity::class.java)

        // Enviamos el nombre de usuario como parámetro (putExtra)
        intent.putExtra("EXTRA_USUARIO", usuario)

        startActivity(intent)
    }
}
