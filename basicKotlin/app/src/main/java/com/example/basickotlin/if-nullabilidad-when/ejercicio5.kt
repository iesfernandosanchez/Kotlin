fun main() {
    val temperatura = 30

    when {
        temperatura < 0 -> println("Congelado")
        temperatura in 0..15 -> println("Frío")
        temperatura in 16..25 -> println("Templado")
        else -> println("Calor")
    }
}

