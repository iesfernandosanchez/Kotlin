package com.example.basickotlin.arrays

/*
Crea un array intArrayOf(3, 7, 1, 9).
Calcula la suma de todos los elementos y muéstrala por pantalla.
 */
fun main() {
    val numeros = intArrayOf(3, 7, 1, 9)
    val suma = numeros.sum()
    println("Suma total: $suma")
}