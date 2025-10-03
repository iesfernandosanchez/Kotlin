package app.calculator

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.appcompat.widget.AppCompatEditText
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.basickotlin.R

class CalculatorActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_calculator)

        var btnNum1 = findViewById<AppCompatButton>(R.id.btnNum1)
        btnNum1.setOnClickListener {  }

/*
        var labelResultado = findViewById<TextView>(R.id.resultado)

        var btnAccion = findViewById<AppCompatButton>(R.id.btnAccion)
        var editText = findViewById<AppCompatEditText>(R.id.texto)
        btnAccion.setOnClickListener {
            Log.i("consola",editText.text.toString())
            labelResultado.setText(editText.text.toString())
            editText.setText("")

        }
        */
     }
}