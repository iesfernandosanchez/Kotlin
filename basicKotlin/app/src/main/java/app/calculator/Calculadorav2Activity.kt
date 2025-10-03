package app.calculator

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import com.example.basickotlin.R

class Calculadorav2Activity : AppCompatActivity() {

    private var operador1: Int? = null
    private var operador2: Int? = null
    private var strOperador1 = ""
    private var strOperador2 = ""
    private var operacion: String? = null

    private lateinit var textInput: TextView
    private lateinit var textResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_calculadora)

        // Referencias a vistas
        textInput = findViewById(R.id.input)
        textResult = findViewById(R.id.resultado)

        val btnNum1 = findViewById<AppCompatButton>(R.id.num1)
        val btnNum2 = findViewById<AppCompatButton>(R.id.num2)
        val btnNum3 = findViewById<AppCompatButton>(R.id.num3)
        val btnOpSuma = findViewById<AppCompatButton>(R.id.opSuma)
        val btnOpResult = findViewById<AppCompatButton>(R.id.opResult)

        // Listeners de los números
        val botonesNumeros = listOf(btnNum1, btnNum2, btnNum3)
        botonesNumeros.forEach { boton ->
            boton.setOnClickListener {
                val numero = boton.text.toString()
                if (operacion == null) {
                    strOperador1 += numero
                } else {
                    strOperador2 += numero
                }
                actualizarInput()
            }
        }

        // Listener de la operación suma
        btnOpSuma.setOnClickListener {
            operador1 = strOperador1.toIntOrNull()
            operacion = "+"
            actualizarInput()
        }

        // Listener de resultado
        btnOpResult.setOnClickListener {
            if (operacion == null || strOperador2.isEmpty()) {
                textResult.text = "Falta información para realizar la operación"
                return@setOnClickListener
            }

            operador2 = strOperador2.toIntOrNull() ?: 0
            val resultado = when (operacion) {
                "+" -> (operador1 ?: 0) + operador2!!
                else -> null
            }

            textResult.text = "Resultado de $operador1 $operacion $operador2 = $resultado"
            reset()
        }
    }

    /** Actualiza el TextView de la operación en curso */
    private fun actualizarInput() {
        textInput.text = buildString {
            append(strOperador1)
            if (operacion != null) {
                append(" $operacion")
                if (strOperador2.isNotEmpty()) append(" $strOperador2")
            }
        }
    }

    /** Reinicia el estado para una nueva operación */
    private fun reset() {
        operador1 = null
        operador2 = null
        strOperador1 = ""
        strOperador2 = ""
        operacion = null
    }
}
