package com.example.basickotlin.arrays

/*
Crea un array arrayOf(10, 20, 30, 40).
Pide al usuario un número y muestra en qué posición está, o un mensaje si no existe en el array.
 */
fun main() {
    val numeros = arrayOf(10, 20, 30, 40)
    print("Introduce un número: ")
    val valor = readLine()?.toIntOrNull()

    if (valor != null && valor in numeros) {
        println("Está en la posición: ${numeros.indexOf(valor)}")
    } else {
        println("No se encontró el número")
    }
}