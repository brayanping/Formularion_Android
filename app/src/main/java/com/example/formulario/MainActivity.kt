package com.example.formulario

import android.os.Bundle
import androidx.activity.ComponentActivity

import androidx.activity.enableEdgeToEdge



import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Referencias a las vistas
        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etCorreo = findViewById<EditText>(R.id.etCorreo)
        val cbDeporte = findViewById<CheckBox>(R.id.cbDeporte)
        val cbMusica = findViewById<CheckBox>(R.id.cbMusica)
        val rgGenero = findViewById<RadioGroup>(R.id.rgGenero)
        val spnPais = findViewById<Spinner>(R.id.spnPais)
        val swNotificaciones = findViewById<Switch>(R.id.swNotificaciones)
        val btnEnviar = findViewById<Button>(R.id.btnEnviar)

        // Configurar Spinner con el array de países
        val adapter = ArrayAdapter.createFromResource(
            this,
            R.array.paises_array,
            android.R.layout.simple_spinner_item
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spnPais.adapter = adapter

        // Evento del botón Enviar
        btnEnviar.setOnClickListener {
            val nombre = etNombre.text.toString()
            val correo = etCorreo.text.toString()

            val gustos = mutableListOf<String>()
            if (cbDeporte.isChecked) gustos.add("Deporte")
            if (cbMusica.isChecked) gustos.add("Música")
            val gustosTexto = if (gustos.isNotEmpty()) gustos.joinToString(", ") else "Ninguno"

            val generoId = rgGenero.checkedRadioButtonId
            val genero = if (generoId != -1)
                findViewById<RadioButton>(generoId).text.toString()
            else
                "No especificado"

            val pais = spnPais.selectedItem.toString()
            val notificaciones = if (swNotificaciones.isChecked) "Sí" else "No"

            val mensaje = """
                Nombre: $nombre
                Correo: $correo
                Gustos: $gustosTexto
                Género: $genero
                País: $pais
                Notificaciones: $notificaciones
            """.trimIndent()

            Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
        }
    }
}
