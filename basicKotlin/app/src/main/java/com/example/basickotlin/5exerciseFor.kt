fun main() {


    /*
    for con rangos de números
    La forma más básica es iterar sobre un rango (IntRange).
    */
    // Rango inclusivo de 1 a 5
    for (i in 1..5) {
        println("Número: $i")
    }

    /*
    Rango exclusivo (sin incluir el último valor)
     */
    for (i in 1 until 5) {  // from 1 to 4
        println(i)
    }

    /*
     Recorriendo en orden inverso
    */
    for (i in 5 downTo 1) {
        println(i)
    }

    /*
    Con paso (step)
     */
    for (i in 0..10 step 2) {
        println(i)
    }

    /*
    for para recorrer arrays o listas
     */
    var letras = arrayOf("a", "b", "c")

    // Recorrer directamente los valores
    for (letra in letras) {
        println(letra)
    }


    /*
    for con índice y valor (muy útil)
    A veces necesitas saber en qué posición estás. Para eso usamos .withIndex():
     */
    var letras2 = listOf("a", "b", "c")
    for ((index, value) in letras2.withIndex()) {
        println("Índice $index contiene $value")
    }


    /*
    for usando índices manualmente
    Si prefieres trabajar con los índices:
     */
    val letras3 = listOf("a", "b", "c")
    for (i in letras3.indices) {
        println("Índice $i contiene ${letras3[i]}")
    }


    /*
    for en mapas (key → value)
     */
    val mapa = mapOf("nombre" to "Ana", "edad" to 30)
    for ((clave, valor) in mapa) {
        println("$clave : $valor")
    }
}
