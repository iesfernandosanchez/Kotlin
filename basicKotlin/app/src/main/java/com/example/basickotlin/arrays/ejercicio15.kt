package com.example.basickotlin.arrays

/*
Crea un array arrayOf(1, 2, 3, 4, 5).
Elimina el valor 3 (crea un nuevo array sin él) y muéstralo.
 */
fun main() {
    val numeros = arrayOf(1, 2, 3, 4, 5)
    val sinTres = numeros.filter { it != 3 }.toTypedArray()
    println(sinTres.joinToString()) // 1, 2, 4, 5
}