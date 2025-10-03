import java.time.LocalTime

fun main() {
    val opcion = 2 // Esto se puede leer con readLine()!!.toInt()

    when (opcion) {
        1 -> println("¡Hola! Bienvenido")
        2 -> println("La hora actual es: ${LocalTime.now()}")
        3 -> println("Saliendo del programa...")
        else -> println("Opción no válida")
    }
}