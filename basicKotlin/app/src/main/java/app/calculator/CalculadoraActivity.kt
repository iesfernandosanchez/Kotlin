package app.calculator

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import com.example.basickotlin.R

class CalculadoraActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_calculadora)

        var operador1 : Int? = null
        var strOperador1 : String? = ""
        var operador2 : Int? = null
        var strOperador2 : String? = ""
        var operacion : String? = null

        var resultado : Int? = null
        val btnNum1 = findViewById<AppCompatButton>(R.id.num1)
        val btnNum2 = findViewById<AppCompatButton>(R.id.num2)
        val btnNum3 = findViewById<AppCompatButton>(R.id.num3)

        val btnOpSuma = findViewById<AppCompatButton>(R.id.opSuma)
        val btnOpResult = findViewById<AppCompatButton>(R.id.opResult)

        val textInput = findViewById<TextView>(R.id.input)
        val textResult = findViewById<TextView>(R.id.resultado)

        /*btnNum1.setOnClickListener {
            if(operador1 != null){
                operador1 = btnNum1.text.toString().toInt()
            }else{
                operador2 = btnNum1.text.toString().toInt()
            }
        }*/
        val botonesNumeros = listOf(btnNum1, btnNum2, btnNum3)
        botonesNumeros.forEach { boton ->
            boton.setOnClickListener {
                val numero = boton.text.toString()
                if (operador1 == null || operacion == null) {
                    strOperador1 += numero
                    textInput.setText("${strOperador1}")
                } else {
                    strOperador2 += numero
                    textInput.setText("${strOperador1} ${operacion} ${strOperador2}")
                }
            }
        }

        btnOpSuma.setOnClickListener {

            operacion = "+"
            operador1 = try {
                strOperador1?.toInt() ?: 0
            } catch (e: NumberFormatException) {
                0 // valor por defecto si no es un número
            }
            textInput.setText("${strOperador1} ${operacion}")
        }

        btnOpResult.setOnClickListener {
            if(operacion == null){
                textResult.setText("Falta información para realizar la operación")
            }else {
                operador2 = try {
                    strOperador2?.toInt() ?: 0
                } catch (e: NumberFormatException) {
                    0 // valor por defecto si no es un número
                }

                resultado = when (operacion) {
                    "+" -> operador1?.plus(operador2!!)
                    else -> null //else es opcional, pero recomendable para manejar casos no contemplados.
                }
                textResult.setText("Resultado de ${operador1} ${operacion} ${operador2} = ${resultado}")
                operador1 = null
                operador2 = null
                operacion = null
                strOperador1 = ""
                strOperador2 = ""
            }
        }
    }
}