fun main() {
    val a = 10
    val b = 5
    val operador = '/'

    when (operador) {
        '+' -> println("Suma: ${a + b}")
        '-' -> println("Resta: ${a - b}")
        '*' -> println("Multiplicación: ${a * b}")
        '/' -> if (b != 0) println("División: ${a / b}") else println("No se puede dividir entre 0")
        else -> println("Operador no válido")
    }
}