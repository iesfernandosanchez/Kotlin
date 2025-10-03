package com.example.basickotlin.arrays

/*
Crea un array arrayOf(1, 2, 2, 3, 2, 4).
Cuenta cuántas veces aparece el número 2.
 */
fun main() {
    val numeros = arrayOf(1, 2, 2, 3, 2, 4)
    val conteo = numeros.count { it == 2 }
    println("El número 2 aparece $conteo veces")
}