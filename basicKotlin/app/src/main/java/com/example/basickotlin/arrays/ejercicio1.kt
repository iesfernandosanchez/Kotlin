package com.example.basickotlin.arrays

/*
Crea un array de enteros con los números del 1 al 5 y recórrelo para imprimir cada número en pantalla.
 */
fun main() {
    val numeros = arrayOf(1, 2, 3, 4, 5)

    for (n in numeros) {
        println(n)
    }
}