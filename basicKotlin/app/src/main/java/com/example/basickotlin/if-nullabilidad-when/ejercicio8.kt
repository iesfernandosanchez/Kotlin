fun main() {
    val numero = 15

    when {
        numero % 3 == 0 && numero % 5 == 0 -> println("Múltiplo de 3 y 5")
        numero % 3 == 0 -> println("Múltiplo de 3")
        numero % 5 == 0 -> println("Múltiplo de 5")
        else -> println("Ninguno")
    }
}