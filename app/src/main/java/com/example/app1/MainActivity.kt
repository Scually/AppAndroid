package com.example.app1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val cajaTexto = findViewById<EditText>(R.id.cajaTexto)
        val etiquetaTexto = findViewById<TextView>(R.id.etiquetaTexto)
        val botonMover = findViewById<Button>(R.id.botonMover)

        botonMover.setOnClickListener {
            val textoIngresado = cajaTexto.text.toString()

            etiquetaTexto.text = textoIngresado

            val builder = AlertDialog.Builder(this)
            builder.setTitle("¡Éxito!")
            builder.setMessage("El mensaje se ha transferido correctamente.")
            builder.setPositiveButton("Aceptar") { dialog, _ ->
                dialog.dismiss()
            }

            val alerta = builder.create()
            alerta.show()
        }
    }
}