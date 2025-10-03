package com.example.basickotlin.arrays

/*
Crea un array de enteros arrayOf(2, 5, 8, 11, 14, 17).
Filtra solo los números pares y muéstralos por pantalla.
 */
fun main() {
    val numeros = arrayOf(2, 5, 8, 11, 14, 17)
    val pares = numeros.filter { it % 2 == 0 }
    println("Números pares: $pares")
}