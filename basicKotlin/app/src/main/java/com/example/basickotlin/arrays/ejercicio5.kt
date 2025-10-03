package com.example.basickotlin.arrays

/*
Crea un array intArrayOf(10, 5, 22, 7, 1, 8) y muestra:
    • El valor máximo
    • El valor mínimo
    • La diferencia entre ellos
 */
fun main() {
    val numeros = intArrayOf(10, 5, 22, 7, 1, 8)
    val max = numeros.max()
    val min = numeros.min()
    println("Máximo: $max, Mínimo: $min, Diferencia: ${max!! - min!!}")
}