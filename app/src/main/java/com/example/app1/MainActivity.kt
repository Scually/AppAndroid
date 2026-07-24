package com.example.app1

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.room.Room
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class MainActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private lateinit var tvDatos: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvDatos = findViewById(R.id.etiquetaTexto)

        // 1. Inicializamos la base de datos local Room (Con permiso para hilo principal)
        db = Room.databaseBuilder(applicationContext, AppDatabase::class.java, "sensores-db")
            .allowMainThreadQueries()
            .build()

        // 2. Conexión a Firebase
        val database = FirebaseDatabase.getInstance().reference.child("sensor_data")

        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    try {
                        // 1. Extraemos cada valor individualmente del JSON
                        val ritmo = snapshot.child("ritmo_cardiaco").value?.toString() ?: "0"

                        // Cortamos los decimales a solo 5 caracteres para que no sature la pantalla
                        val ax = snapshot.child("acelerometro").child("x").value?.toString()?.take(5) ?: "0"
                        val ay = snapshot.child("acelerometro").child("y").value?.toString()?.take(5) ?: "0"
                        val az = snapshot.child("acelerometro").child("z").value?.toString()?.take(5) ?: "0"

                        val gx = snapshot.child("giroscopio").child("x").value?.toString()?.take(5) ?: "0"
                        val gy = snapshot.child("giroscopio").child("y").value?.toString()?.take(5) ?: "0"
                        val gz = snapshot.child("giroscopio").child("z").value?.toString()?.take(5) ?: "0"

                        // 2. Armamos el texto con saltos de línea para que se vea ordenado
                        val textoLimpio = "Corazón: $ritmo ppm\n\n" +
                                "Acelerómetro (Mov):\n" +
                                "X: $ax | Y: $ay | Z: $az\n\n" +
                                "Giroscopio (Rot):\n" +
                                "X: $gx | Y: $gy | Z: $gz"

                        // 3. Lo mostramos en pantalla
                        tvDatos.text = textoLimpio

                        // 4. Guardamos en Room el texto ya limpio
                        val entity = SensorData(tipo = "Lectura", valor = textoLimpio)
                        db.sensorDao().insert(entity)

                    } catch (e: Exception) {
                        // Si algo raro pasa, mostramos los datos crudos
                        tvDatos.text = "Recibiendo: ${snapshot.value.toString()}"
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {}
        })
    }
}