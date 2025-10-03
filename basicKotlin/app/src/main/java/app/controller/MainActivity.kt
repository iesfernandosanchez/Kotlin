package app.controller

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import app.calculator.CalculadoraActivity
import app.calculator.Calculadorav2Activity
import com.example.basickotlin.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        val btnIrOtraActividad = findViewById<AppCompatButton>(R.id.calculadora)

        btnIrOtraActividad.setOnClickListener {
            val intent = Intent(this, Calculadorav2Activity::class.java)
            startActivity(intent)
        }
    }
}