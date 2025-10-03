fun main() {
    val numero = 3

    val descripcion = when (numero) {
        1 -> "Primero"
        2 -> "Segundo"
        3 -> "Tercero"
        4 -> "Cuarto"
        else -> "Desconocido"
    }

    println("Número en texto: $descripcion")
}