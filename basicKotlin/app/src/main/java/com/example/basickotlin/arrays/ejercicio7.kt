package com.example.basickotlin.arrays

/*
Crea un array intArrayOf(1, 2, 3, 4, 5).
Crea un nuevo array donde cada número esté elevado al cuadrado.
Muestra el resultado.
 */
fun main() {
    val numeros = intArrayOf(1, 2, 3, 4, 5)
    val cuadrados = numeros.map { it * it }
    println("Cuadrados: $cuadrados")
}