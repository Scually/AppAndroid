package com.example.reloj1.presentation

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.reloj1.R

class MainActivity : ComponentActivity() {

    // Código de identificación único para la petición del permiso
    private val PERMISO_SENSORES_CODE = 100

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Verificamos si ya tenemos el permiso del sensor corporal
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.BODY_SENSORS)
            != PackageManager.PERMISSION_GRANTED) {

            // Si no lo tenemos, se lo pedimos al usuario en pantalla
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.BODY_SENSORS),
                PERMISO_SENSORES_CODE
            )
        }

        val boton: Button = findViewById(R.id.boton)
        boton.setOnClickListener {
            val intent = Intent(this@MainActivity, Prueba::class.java)
            startActivity(intent)
        }
    }

    // Esta función responde automáticamente cuando el usuario acepta o rechaza el permiso
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == PERMISO_SENSORES_CODE) {
            if ((grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED)) {
                Toast.makeText(this, "Permiso del corazón concedido", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "El permiso es necesario para medir el ritmo cardíaco", Toast.LENGTH_LONG).show()
            }
        }
    }
}