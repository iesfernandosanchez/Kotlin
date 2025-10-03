package com.example.basickotlin.arrays

/*
Crea dos arrays de enteros arrayOf(1, 2, 3) y arrayOf(4, 5, 6).
Combínalos en un único array y muéstralo por pantalla.
 */
fun main() {
    val a = arrayOf(1, 2, 3)
    val b = arrayOf(4, 5, 6)
    val combinado = a + b // operador + concatena arrays
    println(combinado.joinToString())
}