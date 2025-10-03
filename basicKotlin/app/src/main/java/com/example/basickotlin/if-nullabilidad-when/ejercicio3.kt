fun main() {
    val caracter = 'x'

    when (caracter) {
        'a', 'e', 'i', 'o', 'u' -> println("Es una vocal")
        in 'a'..'z', in 'A'..'Z' -> println("Es una consonante")
        else -> println("No es una letra")
    }
}