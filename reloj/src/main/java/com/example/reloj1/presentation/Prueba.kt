package com.example.reloj1.presentation

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import com.example.reloj1.R

// ¡Importamos las herramientas de Firebase que ya instalaste!
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class Prueba : ComponentActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private var sensorCorazon: Sensor? = null
    private var sensorAcelerometro: Sensor? = null
    private var sensorGiroscopio: Sensor? = null

    private lateinit var tvCorazon: TextView
    private lateinit var tvAcelerometro: TextView
    private lateinit var tvGiroscopio: TextView
    private lateinit var botonEnviar: Button

    // Variable para controlar tu base de datos en la nube
    private lateinit var database: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.ventana2)

        tvCorazon = findViewById(R.id.tvCorazon)
        tvAcelerometro = findViewById(R.id.tvAcelerometro)
        tvGiroscopio = findViewById(R.id.tvGiroscopio)
        botonEnviar = findViewById(R.id.botonEnviar)

        // Inicializamos Firebase. Todo se guardará en una "carpeta" llamada sensor_data
        database = FirebaseDatabase.getInstance().reference.child("sensor_data")

        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        sensorCorazon = sensorManager.getDefaultSensor(Sensor.TYPE_HEART_RATE)
        sensorAcelerometro = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        sensorGiroscopio = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE)
    }

    override fun onResume() {
        super.onResume()
        sensorCorazon?.let { sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_UI) }
        sensorAcelerometro?.let { sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_UI) }
        sensorGiroscopio?.let { sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_UI) }
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event == null) return

        when (event.sensor.type) {
            Sensor.TYPE_HEART_RATE -> {
                val ritmo = event.values[0].toInt()
                tvCorazon.text = "Corazón: $ritmo ppm"

                // Manda el ritmo cardíaco a Firebase en tiempo real
                database.child("ritmo_cardiaco").setValue(ritmo)
            }
            Sensor.TYPE_ACCELEROMETER -> {
                val x = String.format("%.2f", event.values[0])
                val y = String.format("%.2f", event.values[1])
                val z = String.format("%.2f", event.values[2])
                tvAcelerometro.text = "Mov: X:$x Y:$y Z:$z"

                // Empaqueta los 3 ejes y los manda a Firebase
                val datosAcc = mapOf("x" to event.values[0], "y" to event.values[1], "z" to event.values[2])
                database.child("acelerometro").setValue(datosAcc)
            }
            Sensor.TYPE_GYROSCOPE -> {
                val x = String.format("%.2f", event.values[0])
                val y = String.format("%.2f", event.values[1])
                val z = String.format("%.2f", event.values[2])
                tvGiroscopio.text = "Rot: X:$x Y:$y Z:$z"

                // Empaqueta la rotación y la manda a Firebase
                val datosGiro = mapOf("x" to event.values[0], "y" to event.values[1], "z" to event.values[2])
                database.child("giroscopio").setValue(datosGiro)
            }
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
}