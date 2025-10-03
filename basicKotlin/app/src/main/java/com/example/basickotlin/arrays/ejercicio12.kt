package com.example.basickotlin.arrays

/*
Crea un array intArrayOf(9, 1, 5, 3, 7).
Ordénalo de menor a mayor y muestra el resultado.
 */
fun main() {
    val numeros = intArrayOf(9, 1, 5, 3, 7)
    val ordenado = numeros.sorted()
    println("Ordenado: $ordenado")
}