fun main() {
    val nota = 7

    when (nota) {
        in 9..10 -> println("Sobresaliente")
        in 7..8 -> println("Notable")
        in 5..6 -> println("Aprobado")
        else -> println("Suspenso")
    }
}