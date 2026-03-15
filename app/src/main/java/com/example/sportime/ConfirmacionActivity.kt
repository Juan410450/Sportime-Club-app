 package com.example.sportime

 import android.annotation.SuppressLint
 import android.content.Intent
 import androidx.appcompat.app.AppCompatActivity
 import android.os.Bundle
 import android.widget.Button
 import android.widget.TextView

 class ConfirmacionActivity : AppCompatActivity() {

     @SuppressLint("SetTextI18n")
     override fun onCreate(savedInstanceState: Bundle?) {
         super.onCreate(savedInstanceState)
         setContentView(R.layout.activity_confirmacion)

         // Referencias
         val tvDatos = findViewById<TextView>(R.id.tvDatos)
         val btnVolver = findViewById<Button>(R.id.btnVolver)

         // Recuperar datos del Intent enviado desde FormularioActivity
         val nombre = intent.getStringExtra("nombre")
         val edad = intent.getStringExtra("edad")
         val correo = intent.getStringExtra("correo")
         val telefono = intent.getStringExtra("telefono")
         val deporte = intent.getStringExtra("deporte")

         // Mostrar los datos en el TextView
         tvDatos.text = """
            Nombre: $nombre
            Edad: $edad
            Correo: $correo
            Teléfono: $telefono
            Deporte: $deporte
        """.trimIndent()

         // Botón para volver al inicio
         btnVolver.setOnClickListener {
             val intent = Intent(this, MainActivity::class.java)
             // Limpiar stack para que no pueda volver a esta pantalla con Back
             intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
             startActivity(intent)
             finish() // Cierra esta activity
         }
     }
 }