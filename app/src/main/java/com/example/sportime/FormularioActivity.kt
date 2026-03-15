package com.example.sportime

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class FormularioActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_formulario)

        // Referencias a los elementos del layout
        val nombre = findViewById<EditText>(R.id.etNombre)
        val edad = findViewById<EditText>(R.id.etEdad)
        val correo = findViewById<EditText>(R.id.etCorreo)
        val telefono = findViewById<EditText>(R.id.etTelefono)
        val deporte = findViewById<Spinner>(R.id.spDeporte)
        val btnEnviar = findViewById<Button>(R.id.btnEnviar)

        // Lista de deportes
        val deportes = arrayOf(
            "Seleccione su deporte",
            "Fútbol",
            "Baloncesto",
            "Natación",
            "Atletismo",
            "Voleibol",
            "Tenis",
            "Ciclismo",
            "Boxeo",
            "Gimnasia",
            "Taekwondo",
            "Judo",
            "Béisbol",
            "Rugby",
            "Tenis de mesa",
            "Escalada"
        )

        // Adaptador del Spinner
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            deportes
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        deporte.adapter = adapter

        // Botón enviar: crea Intent hacia ConfirmacionActivity
        btnEnviar.setOnClickListener {
            val intent = Intent(this, ConfirmacionActivity::class.java)

            // Agregar datos al Intent
            intent.putExtra("nombre", nombre.text.toString())
            intent.putExtra("edad", edad.text.toString())
            intent.putExtra("correo", correo.text.toString())
            intent.putExtra("telefono", telefono.text.toString())
            intent.putExtra("deporte", deporte.selectedItem.toString())

            // Iniciar la siguiente pantalla
            startActivity(intent)
        }
    }
}