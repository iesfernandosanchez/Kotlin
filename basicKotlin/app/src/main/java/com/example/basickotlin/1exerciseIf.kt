fun main() {
    /* Comprobación de valores literales */
    val name = "Fer"
    if(name == "fer"){
        println("es identico")
    }else if(name == "Fernando"){
        println("eres el profesor")
    }else{
        println("Eres alumno")
    }


    /* Comprobación de mayor que */
    var edad = 20   // Declaramos la variable con la palabra reservada var si no queremos que sea de
                    // tipo final, es decir, que pueda modificarse el valor más adelante
    if (edad >= 18) {
        println("Es mayor de edad")
    }

    /* Comprobación principal y alternativa */
    edad = 16
    if (edad >= 18) {
        println("Mayor de edad")
    } else {
        println("Menor de edad")
    }


    /* Comprobación de varias condiciones */
    val nota = 7
    if (nota >= 9) {
        println("Sobresaliente")
    } else if (nota >= 5) {
        println("Aprobado")
    } else {
        println("Suspenso")
    }

    /* Volcando el valor de mediante una asignacion en una variable */
    edad = 20
    val mensaje = if (edad >= 18) "Mayor de edad" else "Menor de edad"
    println(mensaje)

    /* Multilinea en expresion */
    val numero = 10
    val resultado = if (numero % 2 == 0) {
        println("El número es par")
        "PAR"  // ← este valor se asigna a resultado
    } else {
        println("El número es impar")
        "IMPAR"
    }
    println("Resultado: $resultado")

    /* If anidado */
    val x = 10
    val y = 20

    if (x > 0) {
        if (y > 0) {
            println("Ambos son positivos")
        }
    }

}
